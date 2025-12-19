package com.JAVAtraining.FirstApplication.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="reelsDa")
public class Reels {

    @Id // <-- This is required by JPA
    @GeneratedValue(strategy = GenerationType.IDENTITY) // <-- This makes MySQL auto-increment the ID
	private int id;
	private String reelsData;
	private int likes;

	public Reels()	{}

	// You might need to adjust the constructor if you use GenerationType.IDENTITY, 
    // as you won't pass 'id' manually anymore.
	public Reels(String reelsData, int likes)
	{
		this.likes=likes;
		this.reelsData=reelsData;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getReelsData() {
		return reelsData;
	}
	public void setReelsData(String reelsData) {
		this.reelsData = reelsData;
	}
	public int getLikes() {
		return likes;
	}
	public void setLikes(int likes) {
		this.likes = likes;
	}

}
