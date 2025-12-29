import { Component, ChangeDetectorRef } from '@angular/core';
import { Ai } from '../service/ai';

@Component({
  selector: 'app-ai-chat',
  standalone: false,
  templateUrl: './ai-chat.html',
  styleUrl: './ai-chat.css',
})
export class AiChat {

  userMessage = '';
  chat: any[] = [];
  loading = false;

  constructor(
    private aiService: Ai,
    private cdr: ChangeDetectorRef
  ) {}

  sendMessage() {
    if (!this.userMessage.trim()) return;

    this.chat.push({ from: 'user', text: this.userMessage });
    this.loading = true;

    this.aiService.sendPrompt(this.userMessage).subscribe({
      next: (res: any) => {
        this.chat.push({ from: 'ai', text: res });
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: () => {
        this.chat.push({ from: 'ai', text: '❌ AI failed. Backend error.' });
        this.loading = false;
        this.cdr.detectChanges();
      }
    });

    this.userMessage = '';
  }

}
