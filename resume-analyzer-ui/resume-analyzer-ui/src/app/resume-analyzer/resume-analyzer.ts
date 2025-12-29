import { Component, ChangeDetectorRef } from '@angular/core';
import { Resume } from '../resume';

@Component({
  selector: 'app-resume-analyzer',
  standalone: false,
  templateUrl: './resume-analyzer.html',
  styleUrls: ['./resume-analyzer.css']
})
export class ResumeAnalyzer {

  // Job description text
  jobDescription: string = '';

  // Selected resume files
  selectedFiles: File[] = [];

  // Backend response
  results: any[] = [];

  // UI states
  loading: boolean = false;
  aiMessage: string = '';

  // Theme
  isDark: boolean = true;

  constructor(
    private resumeService: Resume,
    private cdr: ChangeDetectorRef
  ) {}

  // 📁 Append files (do not replace previous)
  onFileChange(event: any) {
    const files: File[] = Array.from(event.target.files);

    files.forEach(file => {
      if (!this.selectedFiles.some(f => f.name === file.name)) {
        this.selectedFiles.push(file);
      }
    });

    event.target.value = '';
  }

  // 🌙 Dark / Light toggle
  toggleTheme() {
    this.isDark = !this.isDark;
    document.body.classList.toggle('light-theme', !this.isDark);
  }

  // 🤖 Typing animation like ChatGPT
  typeWriter(text: string) {
    this.aiMessage = '';
    let i = 0;

    const interval = setInterval(() => {
      this.aiMessage += text.charAt(i);
      i++;

      if (i === text.length) {
        clearInterval(interval);
      }
    }, 18);
  }

  // 🔍 Analyze resumes against Job Description
  analyze() {

    if (!this.jobDescription.trim()) {
      alert('Please paste job description');
      return;
    }

    if (this.selectedFiles.length === 0) {
      alert('Please upload resumes');
      return;
    }

    this.results = [];
    this.aiMessage = '';
    this.loading = true;

    const formData = new FormData();
    formData.append('jobDescription', this.jobDescription);

    this.selectedFiles.forEach(file =>
      formData.append('files', file)
    );

    this.resumeService.analyzeResume(formData).subscribe({
      next: (res) => {

        this.results = [...res];

        const msg =
          `🤖 AI Analysis Complete\n\n` +
          `🏆 Best Resume: ${res[0].fileName}\n` +
          `📊 JD Match: ${res[0].jdMatchScore.toFixed(1)}%\n\n` +
          `✅ ${res.filter((r: any) => r.shortlisted).length} resume(s) shortlisted`;

        this.typeWriter(msg);

        this.loading = false;
        this.cdr.detectChanges();
      },
      error: () => {
        this.aiMessage = '❌ AI analysis failed. Please try again.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }
}
