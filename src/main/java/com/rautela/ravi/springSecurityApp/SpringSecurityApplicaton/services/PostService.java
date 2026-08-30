package com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.services;

import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.dto.PostDTO;

import java.util.List;

public interface PostService {

    List<PostDTO> getAllPosts();

    PostDTO createNewPost(PostDTO postDTO);

    PostDTO getPostById(Long postId);
}
