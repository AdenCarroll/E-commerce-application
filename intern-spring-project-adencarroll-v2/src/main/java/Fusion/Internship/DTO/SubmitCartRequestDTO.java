package Fusion.Internship.DTO;

import java.util.List;

import Fusion.Internship.Entities.CartItem;

public class SubmitCartRequestDTO {
    

    private long id;
    private List<CartItem> cartItems;

    public SubmitCartRequestDTO(long id, List<CartItem> cartItems)
    {
        this.id = id;
        this.cartItems = cartItems;
    }

    public long getId(){
        return id;
    }

    public void setId(long id){
        this.id = id;
    }

    public List<CartItem> getCartItems(){
        return cartItems;
    }

    public void setCartItems(List<CartItem> cartItems){
        this.cartItems = cartItems;
    }
    
}
