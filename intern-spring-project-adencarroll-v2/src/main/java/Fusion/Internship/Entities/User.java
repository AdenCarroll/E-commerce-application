package Fusion.Internship.Entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "metaData_id")
    private UserMetaData userInfo;

    @OneToMany(mappedBy = "user", fetch = FetchType.EAGER)
   // @JoinColumn(name = "user_id")
    private List<Orders> orders;


    public User() {}

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id;
    }

    public UserMetaData getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(UserMetaData userInfo) {
        this.userInfo = userInfo;
    }

    public List<Orders> getOrders() {
        return orders;
    }

    public void setOrders(List<Orders> orders) {
        this.orders = orders;
    }

}
