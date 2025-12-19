package com.JAVAtraining.FirstApplication.Insta;

import com.JAVAtraining.FirstApplication.DTO.ReelsPatchDTO;
import com.JAVAtraining.FirstApplication.models.Reels;
import com.JAVAtraining.FirstApplication.repositories.ReelsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final ReelsRepository reelsRepository;

    @Autowired
    public PostController(ReelsRepository reelsRepository) {
        this.reelsRepository = reelsRepository;
    }

    // GET all posts
    @GetMapping
    public List<Reels> getPosts() {
        return reelsRepository.findAll();
    }

    // GET post by ID
    @GetMapping("/{id}")
    public Optional<Reels> getPostById(@PathVariable @NonNull Integer id) {
        return reelsRepository.findById(id);
    }

    // CREATE post
    @PostMapping("/create")
    public Reels createPost(@RequestBody @NonNull Reels newReelData) {
        return reelsRepository.save(newReelData);
    }

    // UPDATE post (PATCH)
    @SuppressWarnings("null")
	@PatchMapping("/update/{id}")
    public String updatePost(
            @PathVariable @NonNull Integer id,
            @RequestBody @NonNull ReelsPatchDTO newData) {

        Optional<Reels> optionalReel = reelsRepository.findById(id);

        if (optionalReel.isEmpty()) {
            return "Post with ID " + id + " not found";
        }

        Reels reel = optionalReel.get();

        // partial update
        if (newData.getReelsData() != null) {
            reel.setReelsData(newData.getReelsData());
        }


        if (newData.getLikes() != null) {
            reel.setLikes(newData.getLikes());
        }

        reelsRepository.save(reel);
        return "Post updated successfully";
    }

    // DELETE post
    @DeleteMapping("/{id}")
    public String deletePost(@PathVariable @NonNull Integer id) {
        reelsRepository.deleteById(id);
        return "Post with ID " + id + " deleted successfully";
    }
}
