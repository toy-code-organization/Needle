import { useState } from "react";
import Button from "../components/Button.jsx";
import { login } from "../api/auth.js";
import './Login.css'

// 이메일, 비밀번호, 에러메세지, 로그인 요청 중인지
// [공부 메모] onLogin은 부모(App)가 넘겨준 함수.
// 로그인 성공하면 이걸 호출해서 "로그인 됐어요!"라고 부모한테 알려줌 (자식 → 부모 소통 방법)
function Login({ onLogin }) {
    const [email, setEmail] = useState('')
    const [password, setPassword] = useState('')
    const [error, setError] = useState('')
    const [isLoading, setIsLoading] = useState(false)

    // 로그인 버튼을 누르면 실행(= form 제출시)
    const handleSubmit = async (e) => {
        e.preventDefault()
        // form 제출시 페이지 새로고침(기본동작) 막음

        if (!email || !password) {
            setError('이메일과 비밀번호를 모두 입력해주세요')
            return 
        }

        setIsLoading(true)
        setError('')

        try {
            // 로그인 요청 → 성공하면 서버가 세션 쿠키를 브라우저에 저장해줌
            const user = await login(email, password)
            // alert 대신 부모(App)한테 사용자 정보를 넘겨서 홈 화면으로 바뀌게 함
            onLogin(user)
        } catch (err) {
            setError(err.message)
        } finally {
            setIsLoading(false)
        }
    }

    return (
        <main className="login-page">
            <form className="login-form" onSubmit={handleSubmit}>
                <h1>Needle 로그인</h1>

                <label htmlFor="email">이메일</label>
                <input 
                    id="email"
                    type="email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    placeholder="test@needle.com"
                    autoComplete="email" 
                />

                <label htmlFor="password">비밀번호</label>
                <input 
                    id="password"
                    type="password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    autoComplete="current-password" 
                />

                {/* 에러에 글자가 있을때만 <p>가 화면에 나옴 */}
                {error && <p className="login-error">{error}</p>}

                <Button
                    type="submit"
                    label={isLoading ? '로그인 중...' : '로그인'}
                    disabled={isLoading}
                />
            </form>
        </main>
    )
}

export default Login