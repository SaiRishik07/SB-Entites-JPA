package com.social.media;


import com.social.media.models.Post;
import com.social.media.models.SocialGroups;
import com.social.media.models.SocialProfile;
import com.social.media.models.SocialUser;
import com.social.media.repositotries.PostRepositotries;
import com.social.media.repositotries.SocialGroupRepositotries;
import com.social.media.repositotries.SocialProfileRepositotries;
import com.social.media.repositotries.SocialUserRepositotries;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration


public class DataInitializer {

    private SocialUserRepositotries socialUserRepositotries;
    private SocialGroupRepositotries socialGroupRepositotries;
    private PostRepositotries postRepositotries;
    private SocialProfileRepositotries socialProfileRepositotries;

    public DataInitializer(SocialUserRepositotries socialUserRepositotries, SocialGroupRepositotries socialGroupRepositotries,
                           PostRepositotries postRepositotries, SocialProfileRepositotries socialProfileRepositotries) {
        this.socialUserRepositotries = socialUserRepositotries;
        this.socialGroupRepositotries = socialGroupRepositotries;
        this.postRepositotries = postRepositotries;
        this.socialProfileRepositotries = socialProfileRepositotries;
    }

    @Bean
    public CommandLineRunner initializeData() {
        return args -> {

            SocialUser user1 = new SocialUser();
            SocialUser user2 = new SocialUser();
            SocialUser user3 = new SocialUser();

            socialUserRepositotries.save(user1);
            socialUserRepositotries.save(user2);
            socialUserRepositotries.save(user3);

            SocialGroups group1 = new SocialGroups();
            SocialGroups group2 = new SocialGroups();


            group1.getSocialUsers().add(user1);
            group1.getSocialUsers().add(user2);

            group2.getSocialUsers().add(user2);
            group2.getSocialUsers().add(user3);

            socialGroupRepositotries.save(group1);
            socialGroupRepositotries.save(group2);


            user1.getSocialGroups().add(group1);
            user2.getSocialGroups().add(group1);
            user2.getSocialGroups().add(group2);
            user3.getSocialGroups().add(group2);


            socialUserRepositotries.save(user1);
            socialUserRepositotries.save(user2);
            socialUserRepositotries.save(user3);

            Post post1 = new Post();
            Post post2 = new Post();
            Post post3 = new Post();

            post1.setSocialUser(user1);
            post2.setSocialUser(user2);
            post3.setSocialUser(user3);

            postRepositotries.save(post1);
            postRepositotries.save(post2);
            postRepositotries.save(post3);

            SocialProfile profile1 = new SocialProfile();
            SocialProfile profile2 = new SocialProfile();
            SocialProfile profile3 = new SocialProfile();

            profile1.setSocialUser(user1);
            profile2.setSocialUser(user2);
            profile3.setSocialUser(user3);

            socialProfileRepositotries.save(profile1);
            socialProfileRepositotries.save(profile2);
            socialProfileRepositotries.save(profile3);




        };


    }
}