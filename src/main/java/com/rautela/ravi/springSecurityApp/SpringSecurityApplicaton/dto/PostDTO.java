package com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostDTO {
    private Long Id;
    private String title;
    private String description;

}
