package Fusion.Internship.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class UserMetaData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private Integer age;
    private String sex;
    private String race;
    private Timestamp lastLogin;
    private String googleId; 

    @Column(columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean isOauth2UserOnly;
    
    
    @JsonIgnore
    private String password;

    @OneToOne(mappedBy = "userInfo")
    @JsonIgnore
    private User user;
    

    public UserMetaData() {}


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGoogleId() {
        return googleId;
    }

    public void setGoogleId(String googleId) {
        this.googleId = googleId;
    }

    public boolean getIsOauth2UserOnly() {
        return isOauth2UserOnly;
    }

    public void setIsOauth2UserOnly(Boolean oauth2UserOnly) {
        isOauth2UserOnly = oauth2UserOnly;
    }

    public Timestamp getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(Timestamp lastLogin) {
        this.lastLogin = lastLogin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRace() {
        return race;
    }

    public void setRace(String race) {
        this.race = race;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }
}
