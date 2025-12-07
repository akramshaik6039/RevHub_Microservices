import { bootstrapApplication } from '@angular/platform-browser';
import { Component } from '@angular/core';
import { RouterOutlet, provideRouter } from '@angular/router';
import { provideHttpClient } from '@angular/common/http';
import { AUTH_ROUTES } from './app/auth.routes';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet],
  template: '<router-outlet></router-outlet>'
})
class AppComponent {}

bootstrapApplication(AppComponent, {
  providers: [provideRouter(AUTH_ROUTES), provideHttpClient()]
});
