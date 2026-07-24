import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class LoginComponent {
  // 🛠️ Baddelna 'username' b 'email' kima y7ebb el-Backend
  credentials = { username: '', password: '' };
  errorMessage = '';

  constructor(private authService: AuthService, private router: Router) {}

  onSubmit() {
    this.errorMessage = '';

    // Hna l-credentials bch tatba3th fiha { email, password } s7i7a
    this.authService.login(this.credentials).subscribe({
      next: (response) => {
        console.log('Backend response:', response); 
        
        const token = response.token || response.accessToken || response.jwt || response.jwtToken;
        
        if (token) {
          this.authService.saveToken(token);
        }
        
        // 🚀 Redirection direct lil Dashboard
        this.router.navigate(['/dashboard']);
      },
      error: (err) => {
        console.error(err);
        this.errorMessage = 'Email ou Password invalide !';
      }
    });
  }
}