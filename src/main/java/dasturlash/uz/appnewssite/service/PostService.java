package dasturlash.uz.appnewssite.service;


import dasturlash.uz.appnewssite.dto.ApiResponse;
import dasturlash.uz.appnewssite.dto.PostDTO;
import dasturlash.uz.appnewssite.entity.PostEntity;
import dasturlash.uz.appnewssite.exception.type.ResourceNotFountException;
import dasturlash.uz.appnewssite.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;

    public PostDTO addPost(PostDTO postDTO) {

        PostEntity post = new PostEntity();
        post.setTitle(postDTO.title());
        post.setText(postDTO.text());

        PostEntity savedPost = postRepository.save(post);

        return new PostDTO(
                savedPost.getTitle(),
                savedPost.getText()
        );
    }

    public List<PostDTO> getAllPost() {
        return postRepository.findAll()
                .stream()
                .map(post -> new PostDTO(
                        post.getTitle(),
                        post.getText()
                ))
                .toList();
    }

    public ApiResponse deletePost(Long id) {

        PostEntity post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFountException("Post not found id: " + id));

        postRepository.delete(post);
        return new ApiResponse("Post delete", true,id);
    }

    public ApiResponse updatePost(Long id, PostDTO postDTO) {

        PostEntity post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFountException("Post not found id: " + id));

        post.setTitle(postDTO.title());
        post.setText(postDTO.text());

        postRepository.save(post);

        return new ApiResponse("Post edited", true);
    }
}
