package com.social.media.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SocialUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @OneToOne(mappedBy = "socialUser" , cascade = { CascadeType.REMOVE ,CascadeType.PERSIST , CascadeType.MERGE})
//    @JoinColumn(name = "social_profile")
    private SocialProfile socialProfile;

    @OneToMany(mappedBy = "socialUser" , cascade = CascadeType.ALL)
    private List<Post> post = new ArrayList<>();

    @ManyToMany()
    @JoinTable(
            name = "user_group" ,

            joinColumns = @JoinColumn(name = "user_ID"),
            inverseJoinColumns = @JoinColumn(name = "group_Id")
    )

    private Set<SocialGroups> socialGroups = new HashSet<>();

    @Override
    public int hashCode(){
        return Objects.hash(Id);
    }


}


