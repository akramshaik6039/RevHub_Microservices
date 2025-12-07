import { bootstrapApplication } from '@angular/platform-browser';
import { Component } from '@angular/core';
import { RouterOutlet, provideRouter } from '@angular/router';
import { provideHttpClient } from '@angular/common/http';
import { PROFILE_ROUTES } from './app/profile.routes';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet],
  template: '<router-outlet></router-outlet>'
})
class AppComponent {}

bootstrapApplication(AppComponent, {
  providers: [provideRouter(PROFILE_ROUTES), provideHttpClient()]
});
