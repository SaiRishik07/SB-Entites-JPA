package com.social.media.social;

import com.social.media.models.SocialUser;
import com.social.media.repositotries.SocialUserRepositotries;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class SocialService {

    @Autowired
    SocialUserRepositotries socialUserRepositotries;




    public List<SocialUser> getAllUsers() {
        return socialUserRepositotries.findAll();
    }

    public SocialUser saveUser(SocialUser socialUser) {
       return socialUserRepositotries.save(socialUser);
    }
}
