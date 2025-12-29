import { NgModule, provideBrowserGlobalErrorListeners } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing-module';
import { App } from './app';
import { ResumeAnalyzer } from './resume-analyzer/resume-analyzer';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { AiChat } from './ai-chat/ai-chat';


@NgModule({
  declarations: [
    App,
    ResumeAnalyzer,
    AiChat
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    FormsModule
  ],
  providers: [
    provideBrowserGlobalErrorListeners()
  ],
  bootstrap: [App]
})
export class AppModule { }
