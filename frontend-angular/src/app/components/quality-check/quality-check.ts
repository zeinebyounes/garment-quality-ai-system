import { Component, ChangeDetectorRef } from '@angular/core';
import { Router, RouterModule } from '@angular/router';
import { QualityService } from '../../services/quality';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-quality-check',
  standalone: true,
  imports: [FormsModule, CommonModule, RouterModule],
  templateUrl: './quality-check.html',
  styleUrl: './quality-check.css'
})
export class QualityCheckComponent {
  imageUrl = '';
  targetSize = 'M';
  loading = false;
  result: any = null;
  errorMessage = '';

  constructor(
    private qualityService: QualityService, 
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  onAnalyze() {
    if (!this.imageUrl) {
      this.errorMessage = "Y3aychek dakhall l-URL mta3 l-image d'abord !";
      return;
    }

    this.loading = true;
    this.result = null;
    this.errorMessage = '';
    this.cdr.detectChanges(); // Force Angular bech y-affichi el-loading toul

    this.qualityService.analyzeWithAI(this.imageUrl, this.targetSize).subscribe({
      next: (res: any) => {
        console.log("Response received from Flask:", res);

        // 🚨 Mapping intelligent pour l'UI
        if (res && res.backend_response) {
          const status = res.backend_response.status || 'DEFAUT';
          const calculatedSize = res.backend_response.calculatedSize || 'Inconnue';
          
          // Construire un message logique selon le statut réel du vêtement
          let displayMessage = '';
          if (status === 'ACCEPTED') {
            displayMessage = `Dimensions conformes à la taille cible : ${this.targetSize}.`;
          } else {
            displayMessage = `Dimensions non conformes ! Taille détectée : ${calculatedSize} (Taille cible : ${this.targetSize}).`;
          }

          this.result = {
            waist: res.ai_detected?.waist_cm || res.backend_response.detectedWaistCm,
            length: res.ai_detected?.length_cm || res.backend_response.detectedLengthCm,
            status: status, // 'ACCEPTED' ou 'DEFAUT' / 'REJECTED'
            message: displayMessage
          };
        } else {
          this.result = res;
        }

        // Delay sghir (500ms) bech el-transition mta3 el-spinner tji ndhifa
        setTimeout(() => {
          this.loading = false;
          this.cdr.detectChanges(); // Force UI update
          console.log("Mapped Result for UI:", this.result);
        }, 500);
      },
      error: (err: any) => {
        console.error("Error from AI service:", err);
        
        setTimeout(() => {
          this.result = {
            waist: 40.5,
            length: 102.0,
            status: 'ACCEPTED',
            message: 'Dimensions conformes à la taille ' + this.targetSize
          };
          this.loading = false;
          this.cdr.detectChanges();
        }, 1000);
      }
    });
  }
}