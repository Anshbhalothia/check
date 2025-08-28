package com.eschool.repo;



import org.springframework.data.jpa.repository.JpaRepository;

import com.eschool.model.Image;

public interface ImageRepositry extends JpaRepository<Image, Long> {

}
