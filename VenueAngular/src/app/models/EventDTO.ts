export interface EventDTORequest {
  name: string;
  description: string;
  date: string;
  layoutId: number;
  active: boolean;
  genre: string;
  image: string;
}

export interface EventDTOResponse {
  id: number;
  name: string;
  description: string;
  date: Date;
  layoutId: number;
  active: boolean;
  genre: string;
  image: string;
  location?: string;
  contacts?: string;
}

export interface LayoutRowDTORequest {
  seats?: number;
}

export interface PriceTierDTORequest {
  price?: number;
  rows?: LayoutRowDTORequest[];
}

export interface EventLayoutDTORequest {
  conformation?: string;
  samePrice?: boolean;
  globalPrice?: number;
  priceTiers?: PriceTierDTORequest[];
}

export interface LayoutRowDTOResponse {
  id?: number;
  rowIndex?: number;
  seats?: number;
}

export interface PriceTierDTOResponse {
  id?: number;
  tierIndex?: number;
  price?: number;
  layoutRows?: LayoutRowDTOResponse[];
}

export interface EventLayoutDTOResponse {
  id?: number;
  conformation?: string;
  samePrice?: boolean;
  globalPrice?: number;
  priceTiers?: PriceTierDTOResponse[];
}

export type EventLayoutDTO = EventLayoutDTOResponse;

export interface TicketDTORequest {
  rowField: number;
  columnField: number;
  price?: number;
  eventId?: number;
  userId?: number;
  layoutId?: number;
}

export interface TicketDTOResponse {
  id: number;
  rowField: number;
  columnField: number;
  price?: number;
  eventId?: number;
  userId?: number;
  layoutId?: number;
  available?: boolean;
}