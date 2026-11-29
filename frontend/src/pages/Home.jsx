import { useState } from 'react'
import Button from '../components/Button.jsx'

// Home 페이지 컴포넌트입니다.
// [공부 메모] user, onLogout은 App에서 props로 받아옴
// 받은 값은 읽기만 하고, 바꾸고 싶으면 부모가 준 함수(onLogout)를 불러야 함
function Home({ user, onLogout }) {
  // useState: 컴포넌트가 기억하는 값(상태)을 만듭니다.
  // count는 현재 값, setCount는 값을 바꾸는 함수입니다.
  // setCount로 값을 바꾸면 React가 화면을 자동으로 다시 그립니다(리렌더링).
  const [count, setCount] = useState(0)

  const handleIncrease = () => {
    setCount(count + 1)
  }

  const handleReset = () => {
    setCount(0)
  }

  return (
    <main style={{ padding: '32px' }}>
      <h1>Needle</h1>
      {/* 세션에서 가져온 로그인 사용자 이름 표시 */}
      <p>{user.name}님, 환영합니다!</p>
      <Button label="로그아웃" onClick={onLogout} />

      <p>버튼을 클릭한 횟수: {count}</p>

      {/* 같은 Button 컴포넌트를 props만 바꿔서 두 번 재사용합니다. */}
      <div style={{ display: 'flex', gap: '8px' }}>
        <Button label="+1 올리기" onClick={handleIncrease} />
        <Button label="초기화" onClick={handleReset} />
      </div>
    </main>
  )
}

export default Home
