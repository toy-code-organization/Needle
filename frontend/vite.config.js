import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  server: {
    // 개발 서버(localhost:5173)로 들어온 /api 요청을 백엔드(localhost:8080)로 대신 전달합니다.
    // 브라우저 입장에서는 같은 주소로 요청하는 것이라 CORS 에러가 나지 않습니다.
    // 예: fetch('/api/users')  →  http://localhost:8080/api/users
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
    },
  },
  // 테스트 설정 (npm test 할 때만 사용)
  test: {
    environment: 'jsdom', // 브라우저 대신 가짜 화면(jsdom)에서 실행
    globals: true, // 테스트가 끝날 때마다 화면을 자동으로 정리
    setupFiles: './src/setupTests.js',
  },
})
