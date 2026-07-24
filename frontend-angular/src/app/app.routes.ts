import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login';
import { DashboardComponent } from './components/dashboard/dashboard';
import { QualityCheckComponent } from './components/quality-check/quality-check';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'dashboard', component: DashboardComponent },
  { path: 'quality-check', component: QualityCheckComponent },
  { path: '**', redirectTo: 'login' } // Ken l-user dakhall path ghalt yerja3 lil login
];