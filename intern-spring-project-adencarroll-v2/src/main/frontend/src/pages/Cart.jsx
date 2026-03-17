import React, { useEffect, useContext } from 'react';
import { useCart } from '../contexts/CartContext';
import { submitOrder } from '../api/calls';
import { getCurrentUser } from '../api/calls';
import { AuthContext } from "../contexts/AuthProvider.jsx";
import { useNavigate } from "react-router-dom";

export default function Cart() {
  const { cart, clearCart, getItemCount } = useCart();
  
  let totalAmount = 0;
  for (let i = 0; i < cart.length; i++) {
    const item = cart[i];
    const quantity = getItemCount(item.id); 
    totalAmount += item.price * quantity;
  }
  const navigate = useNavigate();
   const {isAuthenticated, authLoading} = useContext(AuthContext);
 
   useEffect(() => {
     if (!isAuthenticated && !authLoading) {
         navigate("/signIn");
     }
   }, [isAuthenticated, navigate, authLoading]);

  return (
    <div className='myContainerCart'>
        <div className='myContainer'>
        <div>
        <h1 className="display-5 animated-heading" style={{ marginTop: '75px', marginBottom: "30px" }}>Your Cart</h1>
        </div>

        {cart.length === 0 ? (
        <p style={{ textAlign: 'center', marginTop: '20px' }}>
            <h1 className="display-6 animated-heading">Your Cart is Empty</h1>
        </p>
        ) : (
        <ul style={{ listStyle: "none", padding: 10 }}>
            {cart.map((p) => (
            <li key={p.id} style={{ marginBottom: "30px" }}>
                <h3 className="display-6">{p.name} - x{getItemCount(p.id)}</h3>
                <h3 className="display-6">${p.price * getItemCount(p.id)}</h3>
                <div style={{ display: "flex", flexWrap: "wrap", gap: "10px" }}>
                {p.images && p.images.length > 0 ? (
                    <div style={{ width: "300px", margin: "10px auto" }}>
                    <img
                        className="d-block w-100"
                        src={`data:image/png;base64,${p.images[0].imageData}`}
                        alt={p.name}
                        style={{ height: "200px", objectFit: "cover", borderRadius: "8px" }}
                    />
                    </div>
                ) : (
                    <p style={{ textAlign: "center" }}>No images available</p>
                )}
                </div>
            </li>
            ))}

            <h2 className="display-6">Cart Total: ${totalAmount.toFixed(2)}</h2>
            <div>
            <button
            type="submit"
            className="button"
            style={{
                backgroundColor: '#7CC248',
                color: '#383b40',
                padding: '10px 20px',
                border: 'none',
                cursor: 'pointer',
            }}
            onClick={async () => {
            try {
                const user = await getCurrentUser();
                const userId = user.id;
                
                const orderData = {
                id: userId,
                cartItems: cart.map(item => ({
                    id: item.id,
                    quantity: getItemCount(item.id)
                }))
                };

                const response = await submitOrder(orderData);
                console.log("Order submitted:", response);
                alert("Order submitted successfully!");
                clearCart();
            } catch (err) {
                console.error("Error submitting order:", err);
                alert("Order submission failed");
            }
            }}
            >
            <span className="lead">Submit Purchase</span>
            </button>
            </div>
            <div>
            <button
                type="submit"
                className="button"
                style={{
                color: '#383b40',
                padding: '10px 20px',
                border: 'none',
                cursor: 'pointer',
                }}
                onClick={() => clearCart()}>
                <span className="lead">Clear Cart</span>
            </button>
            </div>
            </ul>
      )}
    </div>
    </div>
  );
}
