package com.venue.app.service;

import com.venue.app.model.dto.EventLayoutDTORequest;
import com.venue.app.model.dto.LayoutRowDTORequest;
import com.venue.app.model.dto.PriceTierDTORequest;
import com.venue.app.model.dto.EventLayoutDTOResponse;
import com.venue.app.model.dto.LayoutRowDTOResponse;
import com.venue.app.model.dto.PriceTierDTOResponse;
import com.venue.app.model.entity.EventLayout;
import com.venue.app.model.entity.LayoutRow;
import com.venue.app.model.entity.PriceTier;
import com.venue.app.repository.EventLayoutRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EventLayoutService {

    private final EventLayoutRepository eventLayoutRepository;

    public EventLayoutService(EventLayoutRepository eventLayoutRepository) {
        this.eventLayoutRepository = eventLayoutRepository;
    }

    @Transactional
    public EventLayoutDTOResponse createEventLayout(EventLayoutDTORequest request) {
        EventLayout layout = new EventLayout();
        updateLayoutFromRequest(layout, request);

        EventLayout savedLayout = eventLayoutRepository.save(layout);
        return mapToResponse(savedLayout);
    }

    public List<EventLayoutDTOResponse> getAllEventLayouts() {
        return eventLayoutRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public Optional<EventLayoutDTOResponse> getEventLayoutById(Long id) {
        return eventLayoutRepository.findById(id)
                .map(this::mapToResponse);
    }

    @Transactional
    public Optional<EventLayoutDTOResponse> updateEventLayout(Long id, EventLayoutDTORequest request) {
        Optional<EventLayout> existingLayoutOpt = eventLayoutRepository.findById(id);

        if (existingLayoutOpt.isPresent()) {
            EventLayout layout = existingLayoutOpt.get();
            updateLayoutFromRequest(layout, request);

            EventLayout updatedLayout = eventLayoutRepository.save(layout);
            return Optional.of(mapToResponse(updatedLayout));
        }
        return Optional.empty();
    }

    public boolean deleteEventLayout(Long id) {
        if (eventLayoutRepository.existsById(id)) {
            eventLayoutRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private void updateLayoutFromRequest(EventLayout layout, EventLayoutDTORequest request) {
        layout.setConformation(request.getConformation());
        layout.setSamePrice(request.getSamePrice());
        layout.setGlobalPrice(request.getGlobalPrice());

        if (layout.getPriceTiers() != null) {
            layout.getPriceTiers().clear();
        } else {
            layout.setPriceTiers(new ArrayList<>());
        }

        if (request.getPriceTiers() != null) {
            int tIndex = 0;
            for (PriceTierDTORequest tDto : request.getPriceTiers()) {
                PriceTier tier = new PriceTier();
                tier.setEventLayout(layout);
                tier.setTierIndex(tIndex++);
                tier.setPrice(tDto.getPrice());

                List<LayoutRow> rows = new ArrayList<>();
                if (tDto.getRows() != null) {
                    int rIndex = 0;
                    for (LayoutRowDTORequest rDto : tDto.getRows()) {
                        LayoutRow row = new LayoutRow();
                        row.setPriceTier(tier);
                        row.setRowIndex(rIndex++);
                        row.setSeats(rDto.getSeats());
                        rows.add(row);
                    }
                }
                tier.setLayoutRows(rows);
                layout.getPriceTiers().add(tier);
            }
        }
    }

    private EventLayoutDTOResponse mapToResponse(EventLayout layout) {
        EventLayoutDTOResponse response = new EventLayoutDTOResponse();
        response.setId(layout.getId());
        response.setConformation(layout.getConformation());
        response.setSamePrice(layout.getSamePrice());
        response.setGlobalPrice(layout.getGlobalPrice());

        if (layout.getPriceTiers() != null) {
            List<PriceTierDTOResponse> tierDtos = new ArrayList<>();
            for (PriceTier tier : layout.getPriceTiers()) {
                PriceTierDTOResponse tDto = new PriceTierDTOResponse();
                tDto.setId(tier.getId());
                tDto.setTierIndex(tier.getTierIndex());
                tDto.setPrice(tier.getPrice());

                List<LayoutRowDTOResponse> rowDtos = new ArrayList<>();
                if (tier.getLayoutRows() != null) {
                    for (LayoutRow row : tier.getLayoutRows()) {
                        LayoutRowDTOResponse rDto = new LayoutRowDTOResponse();
                        rDto.setId(row.getId());
                        rDto.setRowIndex(row.getRowIndex());
                        rDto.setSeats(row.getSeats());
                        rowDtos.add(rDto);
                    }
                }
                tDto.setLayoutRows(rowDtos);
                tierDtos.add(tDto);
            }
            response.setPriceTiers(tierDtos);
        }
        return response;
    }
}