# RevHub Frontend Development Guide

## 📋 Phase-by-Phase Implementation

### ✅ Phase 1: Infrastructure Setup (COMPLETED)

#### Shell Application
- [x] Angular 18 workspace with standalone components
- [x] Module Federation configuration
- [x] Routing setup for remote modules
- [x] Shared navigation component
- [x] Authentication service and interceptor
- [x] Bootstrap 5 integration

#### Micro-frontend Projects
- [x] Auth MFE (4201) - Login, Register
- [x] Feed MFE (4202) - Feed, Create Post, Post Card
- [x] Profile MFE (4203) - User Profile
- [x] Chat MFE (4204) - Messaging
- [x] Notifications MFE (4205) - Notifications

### ✅ Phase 2: Core Components (COMPLETED)

#### Authentication MFE
- [x] Login component with form validation
- [x] Register component with form validation
- [x] Error handling and loading states
- [x] Integration with User Service API

#### Feed MFE
- [x] Feed component with infinite scroll capability
- [x] Create post component
- [x] Post card component with like/comment actions
- [x] Integration with Feed Service and Post Service APIs

#### Profile MFE
- [x] Profile view component
- [x] Follow/Unfollow functionality
- [x] User posts display
- [x] Integration with User Service and Social Service APIs

#### Chat MFE
- [x] Conversation list
- [x] Chat window with message display
- [x] Send message functionality
- [x] Integration with Chat Service API

#### Notifications MFE
- [x] Notifications list
- [x] Mark as read functionality
- [x] Mark all as read
- [x] Integration with Notification Service API

### 🔄 Phase 3: Integration & Enhancement (TODO)

#### Shared Services
- [ ] Create shared event bus for cross-MFE communication
- [ ] Implement shared state management (Signals/NgRx)
- [ ] Add WebSocket service for real-time updates
- [ ] Create shared utility functions

#### Styling & Theming
- [ ] Finalize shared CSS variables
- [ ] Add dark mode support
- [ ] Create shared component library
- [ ] Implement responsive design improvements

#### Testing
- [ ] Unit tests for each component
- [ ] Integration tests for MFE communication
- [ ] E2E tests for user flows
- [ ] Performance testing

## 🛠️ Development Workflow

### Starting Development

1. **Start Backend Services**
```bash
cd e:\RevHub-Microservices
docker-compose up -d
```

2. **Start Frontend Services**
```bash
cd e:\RevHub-Microservices\frontend-services
npm run start:all
```

3. **Access Application**
- Shell: http://localhost:4200
- Auth MFE: http://localhost:4201
- Feed MFE: http://localhost:4202
- Profile MFE: http://localhost:4203
- Chat MFE: http://localhost:4204
- Notifications MFE: http://localhost:4205

### Making Changes

#### Adding a New Component to Existing MFE

1. Navigate to MFE directory
```bash
cd feed-mfe
```

2. Create component
```bash
ng generate component components/new-component --standalone
```

3. Import and use in routes or parent components

#### Adding a New Route to MFE

1. Create component
2. Add route to `{mfe}.routes.ts`
```typescript
export const FEED_ROUTES: Routes = [
  { path: '', component: FeedComponent },
  { path: 'new-route', component: NewComponent }
];
```

3. Access via shell: `http://localhost:4200/feed/new-route`

#### Creating a New Micro-frontend

1. Create directory structure
```bash
mkdir new-mfe
cd new-mfe
```

2. Create `package.json`
```json
{
  "name": "new-mfe",
  "version": "1.0.0",
  "scripts": {
    "start": "ng serve --port 4206",
    "build": "ng build"
  }
}
```

3. Create `webpack.config.js`
```javascript
const ModuleFederationPlugin = require("webpack/lib/container/ModuleFederationPlugin");

module.exports = {
  plugins: [
    new ModuleFederationPlugin({
      name: "newMfe",
      filename: "remoteEntry.js",
      exposes: {
        './Routes': './src/app/new.routes.ts',
      },
      shared: {
        "@angular/core": { singleton: true, strictVersion: true },
        "@angular/common": { singleton: true, strictVersion: true },
        "@angular/router": { singleton: true, strictVersion: true }
      }
    })
  ]
};
```

4. Update shell's `webpack.config.js`
```javascript
remotes: {
  "newMfe": "http://localhost:4206/remoteEntry.js"
}
```

5. Add route in shell's `app.routes.ts`

## 🔌 API Integration

### Backend Services Endpoints

#### User Service (8081)
- POST `/api/users/register` - Register user
- POST `/api/users/login` - Login user
- GET `/api/users/{id}` - Get user by ID
- GET `/api/users/username/{username}` - Get user by username
- PUT `/api/users/{id}` - Update user

#### Post Service (8082)
- POST `/api/posts` - Create post
- GET `/api/posts/{id}` - Get post
- GET `/api/posts/user/{userId}` - Get user posts
- DELETE `/api/posts/{id}` - Delete post

#### Social Service (8083)
- POST `/api/social/like` - Like/Unlike post
- POST `/api/social/follow` - Follow/Unfollow user
- GET `/api/social/followers/{userId}` - Get followers
- GET `/api/social/following/{userId}` - Get following

#### Chat Service (8084)
- POST `/api/chat/send` - Send message
- GET `/api/chat/messages/{userId1}/{userId2}` - Get conversation
- GET `/api/chat/conversations/{userId}` - Get all conversations
- PUT `/api/chat/read/{messageId}` - Mark as read

#### Notification Service (8085)
- GET `/api/notifications/user/{userId}` - Get notifications
- GET `/api/notifications/user/{userId}/unread` - Get unread
- PUT `/api/notifications/{id}/read` - Mark as read
- PUT `/api/notifications/user/{userId}/read-all` - Mark all as read

#### Feed Service (8086)
- GET `/api/feed/user/{userId}?page={page}&size={size}` - Get user feed

### Making API Calls

```typescript
import { HttpClient } from '@angular/common/http';
import { environment } from '../environments/environment';

constructor(private http: HttpClient) {}

// GET request
this.http.get(`${environment.apiGateway}/api/users/${id}`)
  .subscribe(data => console.log(data));

// POST request
this.http.post(`${environment.apiGateway}/api/posts`, postData)
  .subscribe(response => console.log(response));
```

## 🎨 Styling Guidelines

### CSS Variables
```css
:root {
  --primary-color: #1da1f2;
  --secondary-color: #14171a;
  --background-color: #ffffff;
  --text-color: #14171a;
  --border-color: #e1e8ed;
  --hover-color: #f5f8fa;
}
```

### Bootstrap Classes
- Use Bootstrap 5 utility classes
- Consistent spacing: `mb-3`, `mt-4`, `p-3`
- Responsive grid: `col-lg-8`, `col-md-6`

### Component Styling
- Each component has its own CSS file
- Use BEM naming convention for custom classes
- Leverage CSS variables for theming

## 🧪 Testing Strategy

### Unit Tests
```typescript
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { LoginComponent } from './login.component';

describe('LoginComponent', () => {
  let component: LoginComponent;
  let fixture: ComponentFixture<LoginComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [LoginComponent]
    }).compileComponents();

    fixture = TestBed.createComponent(LoginComponent);
    component = fixture.componentInstance;
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
```

### E2E Tests (Cypress)
```javascript
describe('Login Flow', () => {
  it('should login successfully', () => {
    cy.visit('http://localhost:4200/auth/login');
    cy.get('#username').type('testuser');
    cy.get('#password').type('password123');
    cy.get('button[type="submit"]').click();
    cy.url().should('include', '/feed');
  });
});
```

## 🚀 Deployment

### Build for Production
```bash
npm run build:all
```

### Deploy Individual MFE
```bash
cd feed-mfe
npm run build
# Deploy dist/feed-mfe to CDN or server
```

### Environment Configuration
Update `environment.prod.ts` in each MFE:
```typescript
export const environment = {
  production: true,
  apiGateway: 'https://api.revhub.com'
};
```

## 📊 Performance Optimization

### Lazy Loading
- All MFEs are lazy loaded via Module Federation
- Routes are loaded on demand

### Bundle Size
- Shared dependencies reduce duplication
- Tree shaking removes unused code
- Production builds are optimized

### Caching
- Service worker for offline support (future)
- HTTP caching headers
- LocalStorage for user data

## 🐛 Common Issues

### Issue: MFE not loading
**Solution**: Ensure MFE is running on correct port and webpack config is correct

### Issue: CORS errors
**Solution**: Configure API Gateway to allow frontend origin

### Issue: Authentication not persisting
**Solution**: Check localStorage and token expiration

### Issue: Module Federation errors
**Solution**: Verify all shared dependencies have same version

## 📚 Resources

- [Angular Documentation](https://angular.io/docs)
- [Module Federation](https://webpack.js.org/concepts/module-federation/)
- [Bootstrap 5](https://getbootstrap.com/docs/5.3/)
- [RxJS](https://rxjs.dev/)

## 🤝 Contributing

1. Create feature branch
2. Make changes
3. Test thoroughly
4. Submit pull request
5. Code review
6. Merge to main

---

**Happy Coding! 🚀**
