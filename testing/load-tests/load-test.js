import http from 'k6/http';
import { check, sleep } from 'k6';

export let options = {
  stages: [
    { duration: '2m', target: 10 }, // Ramp up
    { duration: '5m', target: 50 }, // Stay at 50 users
    { duration: '2m', target: 100 }, // Ramp up to 100 users
    { duration: '5m', target: 100 }, // Stay at 100 users
    { duration: '2m', target: 0 }, // Ramp down
  ],
  thresholds: {
    http_req_duration: ['p(95)<500'], // 95% of requests under 500ms
    http_req_failed: ['rate<0.1'], // Error rate under 10%
  },
};

const BASE_URL = 'http://localhost:8080';

export default function () {
  // Test user registration
  let registerPayload = JSON.stringify({
    username: `user_${Math.random().toString(36).substr(2, 9)}`,
    email: `test_${Math.random().toString(36).substr(2, 9)}@example.com`,
    password: 'password123',
    firstName: 'Load',
    lastName: 'Test'
  });

  let registerResponse = http.post(`${BASE_URL}/api/users/register`, registerPayload, {
    headers: { 'Content-Type': 'application/json' },
  });

  check(registerResponse, {
    'registration status is 201': (r) => r.status === 201,
    'registration response time < 500ms': (r) => r.timings.duration < 500,
  });

  sleep(1);

  // Test post creation
  let postPayload = JSON.stringify({
    content: `Load test post ${Math.random()}`,
    authorId: 1
  });

  let postResponse = http.post(`${BASE_URL}/api/posts`, postPayload, {
    headers: { 'Content-Type': 'application/json' },
  });

  check(postResponse, {
    'post creation status is 201': (r) => r.status === 201,
    'post response time < 300ms': (r) => r.timings.duration < 300,
  });

  sleep(1);

  // Test feed retrieval
  let feedResponse = http.get(`${BASE_URL}/api/feed/user/1`);

  check(feedResponse, {
    'feed retrieval status is 200': (r) => r.status === 200,
    'feed response time < 200ms': (r) => r.timings.duration < 200,
  });

  sleep(2);
}