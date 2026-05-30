package com.social.media.repositotries;

import com.social.media.models.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepositotries  extends JpaRepository<Post, Long> {
}
