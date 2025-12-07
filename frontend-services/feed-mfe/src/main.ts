import { bootstrapApplication } from '@angular/platform-browser';
import { Component } from '@angular/core';
import { RouterOutlet, provideRouter } from '@angular/router';
import { provideHttpClient } from '@angular/common/http';
import { FEED_ROUTES } from './app/feed.routes';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet],
  template: '<router-outlet></router-outlet>'
})
class AppComponent {}

bootstrapApplication(AppComponent, {
  providers: [provideRouter(FEED_ROUTES), provideHttpClient()]
});
