package com.eschool.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import com.eschool.model.Image; 

import com.eschool.repo.ImageRepositry;

@Controller
public class ImageController {
	@Autowired
	private  ImageRepositry imageRepo;
	
	 @Value("${file.upload-dir}")
	 private String uploadDir;
	 
	 @GetMapping("/")
	    public String home(Model model) {
//		 List<Image> images = imageRepo.findAll();
//	        model.addAttribute("images", images);
	        return "index";
	    }
	 @PostMapping("/upload")
	    public String uploadImage(@RequestParam("file") MultipartFile file) {
	        try {
	            // create uploads folder if missing
	            File dir = new File(uploadDir);
	            if (!dir.exists()) dir.mkdirs();

	            // make unique file name
	            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
	            Path filePath = Paths.get(uploadDir, fileName);

	            // save file to disk
	            file.transferTo(filePath.toFile());

	            // save record in DB
	            Image image = new Image();
	            image.setName(file.getOriginalFilename());
	            image.setPath("/uploads/" + fileName);
	            System.out.println(image.getPath());

	            imageRepo.save(image);

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        return "redirect:/";
	    }

}
