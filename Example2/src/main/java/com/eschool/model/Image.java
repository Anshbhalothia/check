package com.eschool.model;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "images")
public class Image {
	
		public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}
		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String name; 
	    private String path;
		public Image(Long id, String name, String path) {
			
			this.id = id;
			this.name = name;
			this.path = path;
		}
		public Image() {
			// TODO Auto-generated constructor stub
		}

}
