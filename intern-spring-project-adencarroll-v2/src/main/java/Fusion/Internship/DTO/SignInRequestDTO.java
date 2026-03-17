package Fusion.Internship.DTO;

public class SignInRequestDTO {
    private String email;
    private String password;

     public SignInRequestDTO() {
    
    }

    public SignInRequestDTO(String email, String password)
    {
        this.email = email;
        this.password = password;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password = password;
    }
    
}
