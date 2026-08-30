package com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.repositories;

import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.entities.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<PostEntity, Long> {
}
