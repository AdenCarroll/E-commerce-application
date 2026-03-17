import { Routes, Route } from "react-router-dom";
import Navbar from "./components/Navbar";
import Home from "./pages/Home";
import SignUp from "./pages/SignUp";
import SignIn from "./pages/SignIn";
import ShopDashboard from "./pages/ShopDashboard";
import Cart from "./pages/Cart";
import AccountHome from "./pages/Account";
import "./App.css";

function App() {
  return (
    <>
      <Navbar />
      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/signUp" element={<SignUp />} />
        <Route path="/signIn" element={<SignIn />} />
        <Route path="/shopDashboard" element={<ShopDashboard />} />
        <Route path="/cart" element={<Cart />} />
        <Route path="/account" element={<AccountHome />} />
      </Routes> 
    </>
  );
}

export default App;
