package com.JAVAtraining.FirstApplication.firstController;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/reels")

public class ReelsController {
	@GetMapping()
	public String GetReels() {

		return "Reels Got!";
	}
	@PostMapping("/create")
	public String CreateReels() {

		return "Reels Created!";
	}
	@PatchMapping("/edit")
	public String EditReels() {

		return "Reels Edited";
	}
	@DeleteMapping("/delete")
	public String DeleteReels() {

		return "Reels Deleted";
	}
}
