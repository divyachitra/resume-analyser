import { Component, OnInit, signal } from '@angular/core';

declare var particlesJS: any;

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrls: ['./app.css'],
  standalone: false
})
export class App implements OnInit {

  title = signal("resume-analyzer-ui");

  ngOnInit(): void {

    setTimeout(() => {
      particlesJS('particles-js', {
        particles: {
          number: { value: 80, density: { enable: true, value_area: 800 }},
          color: { value: '#00e5ff' },
          shape: { type: 'circle' },
          opacity: { value: 0.5 },
          size: { value: 3, random: true },
          line_linked: {
            enable: true,
            distance: 150,
            color: '#00e5ff',
            opacity: 0.4,
            width: 1
          },
          move: { enable: true, speed: 1.5 }
        },
        interactivity: {
          events: {
            onhover: { enable: true, mode: 'repulse' },
            onclick: { enable: true, mode: 'push' }
          }
        },
        retina_detect: true
      });
    }, 300);
  }
}
