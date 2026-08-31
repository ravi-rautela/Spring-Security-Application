package com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.services;

import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.dto.PostDTO;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.entities.PostEntity;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.entities.User;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.exceptions.ResourceNotFoundException;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.repositories.PostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostServiceImpl implements PostService{

    private final PostRepository postRepository;
    private final ModelMapper modelMapper;


    @Override
    public List<PostDTO> getAllPosts() {
        return postRepository
                .findAll()
                .stream()
                .map(postEntity -> modelMapper.map(postEntity,PostDTO.class))
                .toList();
    }

    @Override
    public PostDTO createNewPost(PostDTO postDTO) {
        PostEntity postEntity = modelMapper.map(postDTO,PostEntity.class);
        return modelMapper.map(postRepository.save(postEntity), PostDTO.class);
    }

    @Override
    public PostDTO getPostById(Long postId) {

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        log.info("user {}", user);

        PostEntity postEntity = postRepository.findById(postId)
                .orElseThrow(()->new ResourceNotFoundException("Post not found with id " + postId));
        return modelMapper.map(postEntity, PostDTO.class);
    }
}
