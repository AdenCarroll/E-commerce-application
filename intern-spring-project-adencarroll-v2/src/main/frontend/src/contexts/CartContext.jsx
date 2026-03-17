import React, { createContext, useContext, useState } from 'react';
import { AuthContext } from "./AuthProvider.jsx";

// Creates a context to share cart state and functions across components
const CartContext = createContext(undefined);

// Custom hook to access CartContext
export const useCart = () => useContext(CartContext);

// Provides cart state and methods to child components
export const CartProvider = ({ children }) => {

    const [cart, setCart] = useState([]);
    const [cartCount, setCartCount] = useState(0);
    const {isAuthenticated} = useContext(AuthContext);

    function addToCart(product){ 
        if(isAuthenticated){
            console.log("Adding to cart:", product);

            const newCart = [...cart];

            const itemFound = newCart.find(
                function(item){
                    return item.id === product.id;
            });

            if(itemFound){
                itemFound.quantity = itemFound.quantity + 1;
            }

            else{
                const newItem = {...product, quantity: 1};
                newCart.push(newItem);
            }
            console.log("Current Cart:", newCart);

            setCart(newCart);
            setCartCount(cartCount + 1);
    }
    else{
        alert("Must be signed in to add an item to cart!")
    }
    }

    function getItemCount(id){


        const itemFound = cart.find(
            function(item){
                return id === item.id;
        });

        if(itemFound){
            return itemFound.quantity;
        }

        else{
            return 0;
        }
    }

    function clearCart(){
        setCart([]);
        setCartCount(0); 
    }

    // Provides cart data and methods to children via context
    return (
        <CartContext.Provider value={{cart,  cartCount, addToCart, getItemCount, clearCart}}>
            {children}
        </CartContext.Provider>
    );
};