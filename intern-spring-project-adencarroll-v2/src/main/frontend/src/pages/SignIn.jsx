import { useState, useContext } from 'react';
import { FormGroup, Label, Input } from 'reactstrap';
import '../App.css';
import { useNavigate } from 'react-router-dom'
import { AuthContext } from '../contexts/AuthProvider.jsx';
import { GoogleLogin } from "@react-oauth/google";

export default function SignIn() {
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const navigate = useNavigate();

    const {signIn, googleLogin} = useContext(AuthContext);

    async function handleSubmit(e) {
        e.preventDefault();
    
        const signInData = {
          email: email,
          password: password
        };
    
        try {
          const response = await signIn(signInData);
          console.log("Sign in successful:", response);
           navigate('/shopdashboard');
        } catch (error) {
          console.error("Sign in failed:", error);
        }
      };


    return (
        <>
      <div
        className="myContainer"
        style={{
          backgroundColor: '#ccc',
          paddingTop: '150px',
          minHeight: '100vh',
          width: '100%',
          display: 'flex',
          flexDirection: 'column',
          alignItems: 'center',
        }}
      >
        <div className="header" style={{marginTop: '150px'}}/>
        <div className="text">
          <h1 className="display-1 animated-heading">Login</h1>
        </div>
        <div className="underline" />
        <form
          onSubmit={handleSubmit}
           className="inputs"  style={{
              margin: '20px',
              width: '400px',
              backgroundColor: 'white',
              padding: '20px',
              borderRadius: '10px',
              boxShadow: '0 4px 10px rgba(0, 0, 0, 0.1)'
          }}>
            <div className="input" style={{ marginTop: '15px' }}>
              <input
                type="text"
                placeholder="Email"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                style={{ width: '100%', padding: '10px' }}
              />
            </div>
            <div className="input" style={{ marginTop: '15px' }}>
              <input
                type="password"
                placeholder="Password"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                style={{ width: '100%', padding: '10px' }}
              />
            </div>

            <div className="input">
              <GoogleLogin
                onSuccess={(credentialResponse) => {
                  console.log("Google credential response:", credentialResponse);
                  googleLogin(credentialResponse.credential);
                }}
                onError={() => alert("Google login failed")}
              />
            </div>

            <div className="submit-container" style={{ marginTop: '30px' }}>
            <button
              className="button"
              style={{
                backgroundColor: '#383b40',
                color: '#7BC248',
                padding: '10px 20px',
                border: 'none',
                cursor: 'pointer',
              }}
            >
            <span className="lead">Login</span>
            </button>
            </div>
        </form>
      </div>
    </>
    )
}