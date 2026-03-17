package Fusion.Internship.DTO;

public class PasswordChangeRequestDTO {

    private long id;
    private String currentPassword;
    private String newPassword;

    public PasswordChangeRequestDTO() { 
    }

    public PasswordChangeRequestDTO(long id, String currentPassword, String newPassword) {
        this.id = id;
        this.currentPassword = currentPassword;
        this.newPassword = newPassword;
    }

    public long getId(){
        return id;
    }

    public void setId(long id){
        this.id = id;
    }

    public void setCurrentPassword(String currentPassword){
        this.currentPassword = currentPassword;
    }

    public String getCurrentPassword(){
        return currentPassword;
    }

    public String getNewPassword(){
        return newPassword;
    }

    public void setNewPassword(String newPassword){
        this.newPassword = newPassword;
    }
}
