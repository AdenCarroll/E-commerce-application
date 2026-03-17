package Fusion.Internship.DTO;

public class EditUserInfoRequest {

    private String name;
    private String email;
    private int age;
    private String sex;
    private String race;

    public EditUserInfoRequest(){

    }

    public EditUserInfoRequest(String name, String email, int age, String sex, String race)
    {
        this.name = name;
        this.email = email;
        this.age = age;
        this.sex = sex;
        this.race = race;
 
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }

    public String getSex(){
        return sex;
    }

    public void setSex(String sex){
        this.sex = sex;
    }
    public String getRace(){
        return race;
    }

    public void setRace(String race){
        this.race = race;
    }
    
}
