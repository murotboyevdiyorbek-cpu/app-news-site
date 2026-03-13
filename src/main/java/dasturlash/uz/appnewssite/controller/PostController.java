package dasturlash.uz.appnewssite.controller;


import dasturlash.uz.appnewssite.dto.ApiResponse;
import dasturlash.uz.appnewssite.dto.PostDTO;
import dasturlash.uz.appnewssite.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/post")
public class PostController {

    private final PostService postService;


    @PostMapping
    public PostDTO addPost(@Valid @RequestBody PostDTO postDTO){

       return postService.addPost(postDTO);
    }

    @GetMapping
    public List<PostDTO> getPosts(){

       return postService.getAllPost();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deletePost(@PathVariable Long id){
        ApiResponse apiResponse = postService.deletePost(id);
        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updatePost(@PathVariable Long id,
            @Valid @RequestBody PostDTO postDTO){
        ApiResponse apiResponse = postService.updatePost(id, postDTO);
        return ResponseEntity.ok(apiResponse);

    }

}
