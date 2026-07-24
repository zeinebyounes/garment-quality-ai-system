import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class QualityService {
  private apiUrl = 'http://localhost:8080/api/quality';

  constructor(private http: HttpClient) { }

  getHistory(): Observable<any> {
    return this.http.get(`${this.apiUrl}/history`);
  }

  // Requête li bch t-aba9the lil AI python service (port 5000)
  analyzeWithAI(imageUrl: string, targetSize: string): Observable<any> {
    return this.http.post('http://localhost:5000/api/ai/analyze', { imageUrl, targetSize });
  }
}