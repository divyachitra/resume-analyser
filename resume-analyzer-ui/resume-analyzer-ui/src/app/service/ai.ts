import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class Ai {

  private API_URL = 'http://localhost:8080/api/ai/analyze';

  constructor(private http: HttpClient) {}

  sendPrompt(prompt: string): Observable<string> {
    return this.http.post<string>(
      this.API_URL,
      { prompt },
      { responseType: 'text' as 'json' }
    );
  }

}
