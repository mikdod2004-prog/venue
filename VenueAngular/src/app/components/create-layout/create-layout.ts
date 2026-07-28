import { Component, inject } from '@angular/core';
import { FormBuilder, FormGroup, FormArray, ReactiveFormsModule, Validators } from '@angular/forms';
import { EventLayoutService } from '../../services/event-layout.service';

@Component({
  selector: 'app-create-layout',
  imports: [ReactiveFormsModule],
  templateUrl: './create-layout.html',
  styleUrl: './create-layout.css',
})
export class CreateLayout {
  private fb = inject(FormBuilder);
  private service = inject(EventLayoutService);

  layoutForm: FormGroup = this.fb.group({
    conformation: ['', Validators.required],
    samePrice: [false],
    globalPrice: [0],
    priceTiers: this.fb.array([])
  });

  get priceTiers(): FormArray {
    return this.layoutForm.get('priceTiers') as FormArray;
  }

  getRows(tierIndex: number): FormArray {
    return this.priceTiers.at(tierIndex).get('rows') as FormArray;
  }

  addPriceTier(): void {
    const tierGroup = this.fb.group({
      price: [0],
      rows: this.fb.array([])
    });
    this.priceTiers.push(tierGroup);
  }

  removePriceTier(index: number): void {
    this.priceTiers.removeAt(index);
  }

  addRow(tierIndex: number): void {
    const rowGroup = this.fb.group({
      seats: [0, Validators.required]
    });
    this.getRows(tierIndex).push(rowGroup);
  }

  removeRow(tierIndex: number, rowIndex: number): void {
    this.getRows(tierIndex).removeAt(rowIndex);
  }

  onSubmit(): void {
    const formValue = {
      ...this.layoutForm.value,
      globalPrice: this.layoutForm.value.samePrice ? this.layoutForm.value.globalPrice : null,
      priceTiers: this.layoutForm.value.samePrice ? [] : this.layoutForm.value.priceTiers
    };

    if (this.layoutForm.valid) {
      this.service.createEventLayout(formValue).subscribe({
        next: (res) => console.log('Created:', res),
        error: (err) => console.error('Full error details:', err)
      });
    }
  }
}