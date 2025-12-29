import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class Resume {
 private API_URL = 'http://localhost:8080/api/resume/analyze';

  constructor(private http: HttpClient) {}

  analyzeResume(formData: FormData): Observable<any[]> {
  return this.http.post<any[]>(
    'http://localhost:8080/api/resume/analyze',
    formData
  );
}

}
