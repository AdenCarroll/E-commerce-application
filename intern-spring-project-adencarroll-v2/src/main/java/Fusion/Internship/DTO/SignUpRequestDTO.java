package Fusion.Internship.DTO;

import java.sql.Timestamp;

import jakarta.annotation.Nonnull;

public class SignUpRequestDTO {


    private String name;
    private String email;
    private Integer age;
    private String sex;
    private String race;
    private Timestamp lastLogin;
    private String googleId;
    @Nonnull
    private Boolean isOauth2UserOnly;
    private String password;

    public SignUpRequestDTO() {
        
    }

    public SignUpRequestDTO(String name, String email, Integer age, String sex, String race,
                           Timestamp lastLogin, String googleId, Boolean isOauth2UserOnly, String password) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.sex = sex;
        this.race = race;
        this.lastLogin = lastLogin;
        this.googleId = googleId;
        this.isOauth2UserOnly = isOauth2UserOnly;
        this.password = password;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getRace() {
        return race;
    }

    public void setRace(String race) {
        this.race = race;
    }

    public Timestamp getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(Timestamp lastLogin) {
        this.lastLogin = lastLogin;
    }

    public String getGoogleId() {
        return googleId;
    }

    public void setGoogleId(String googleId) {
        this.googleId = googleId;
    }

    public Boolean getIsOauth2UserOnly() {
        return isOauth2UserOnly;
    }

    public void setIsOauth2UserOnly(Boolean isOauth2UserOnly) {
        this.isOauth2UserOnly = isOauth2UserOnly;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

