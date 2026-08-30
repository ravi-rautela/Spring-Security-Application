package com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.controllers;

import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.dto.PostDTO;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping
    public List<PostDTO> getAllPosts(){
        return postService.getAllPosts();
    }

    @GetMapping("/{postId}")
    public PostDTO getPostById(@PathVariable Long postId){
        return postService.getPostById(postId);
    }

    @PostMapping
    public PostDTO createNewPost(@RequestBody PostDTO postDto){
        return postService.createNewPost(postDto);

    }

}
