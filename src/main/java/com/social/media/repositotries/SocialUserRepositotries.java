package com.social.media.repositotries;

import com.social.media.models.SocialUser;
import lombok.Data;
import org.springframework.data.jpa.repository.JpaRepository;



public interface SocialUserRepositotries  extends JpaRepository<SocialUser,Long> {
}
