import { request } from './client.js'

// [공부 메모] 세션 로그인 흐름 정리
// 1. 로그인: 이메일/비번을 POST로 보냄 → 서버가 세션을 만들고 쿠키(세션 ID)를 응답에 실어줌
// 2. 내 정보 확인: 쿠키가 자동으로 같이 가니까, 서버가 세션을 보고 누구인지 알려줌
// 3. 로그아웃: 서버가 세션을 지워버림 → 쿠키가 있어도 이제 아무 의미 없음
// 토큰(JWT) 방식이랑 다르게 프론트에서 토큰을 localStorage에 저장할 필요가 없음!
// 쿠키는 브라우저가 알아서 관리해줌.

// [공부 메모] 백엔드 로그인 API가 아직 없어서 목업(가짜) 모드를 만들어 둠.
// .env에 VITE_USE_MOCK_AUTH=false 로 적으면 진짜 백엔드(/api/auth/...)로 요청함.
// 환경변수는 항상 문자열이라서 'false'(글자)랑 비교해야 함.
const USE_MOCK = import.meta.env.VITE_USE_MOCK_AUTH !== 'false'

// ---------------- 진짜 백엔드용 (세션 방식) ----------------

// 로그인: 성공하면 서버가 세션 쿠키를 심어주고, 사용자 정보를 돌려준다고 약속함
async function serverLogin(email, password) {
  return request('/auth/login', { method: 'POST', body: { email, password } })
}

// 내 정보: 새로고침해도 로그인이 유지되는지 확인할 때 씀
// 세션이 없으면 서버가 401(인증 안 됨)을 줌 → 에러를 던지는 대신 null(로그인 안 됨)로 바꿔줌
async function serverGetMe() {
  try {
    return await request('/auth/me')
  } catch (err) {
    console.log('로그인 안 된 상태:', err.message)
    return null
  }
}

// 로그아웃: 서버에 "내 세션 지워줘"라고 요청
async function serverLogout() {
  await request('/auth/logout', { method: 'POST' })
}

// ---------------- 목업용 (백엔드 없을 때) ----------------

const TEST_USER = {
  email: 'test@needle.com',
  password: '1234',
}

// 일부러 1초 기다리게 해서 진짜 서버랑 통신하는 느낌을 냄 (로딩 화면 테스트용)
const wait = (ms) => new Promise((resolve) => setTimeout(resolve, ms))

// [공부 메모] 진짜 세션은 서버에 저장되지만, 목업에서는 서버가 없으니까
// sessionStorage에 "서버 세션인 척" 저장함.
// sessionStorage는 탭을 닫으면 사라져서 세션이랑 느낌이 비슷함.
const MOCK_SESSION_KEY = 'mock-session-user'

async function mockLogin(email, password) {
  await wait(1000)

  if (email !== TEST_USER.email || password !== TEST_USER.password) {
    throw new Error('이메일 또는 비밀번호가 올바르지 않습니다.')
  }
  const user = { name: '테스트 사용자', email, role: 'EMPLOYEE' }
  // 객체는 그대로 저장 못 해서 JSON 문자열로 바꿔서 저장
  sessionStorage.setItem(MOCK_SESSION_KEY, JSON.stringify(user))
  return user
}

async function mockGetMe() {
  const saved = sessionStorage.getItem(MOCK_SESSION_KEY)
  // 저장된 게 있으면 다시 객체로 바꿔서 돌려주고, 없으면 null
  return saved ? JSON.parse(saved) : null
}

async function mockLogout() {
  sessionStorage.removeItem(MOCK_SESSION_KEY)
}

// ---------------- 밖에서 쓰는 함수들 ----------------
// [공부 메모] 화면(Login.jsx, App.jsx)은 목업인지 진짜인지 몰라도 되게
// 같은 이름의 함수로 감싸서 내보냄. 나중에 목업 지울 때 여기만 고치면 됨!

export function login(email, password) {
  return USE_MOCK ? mockLogin(email, password) : serverLogin(email, password)
}

export function getMe() {
  return USE_MOCK ? mockGetMe() : serverGetMe()
}

export function logout() {
  return USE_MOCK ? mockLogout() : serverLogout()
}
