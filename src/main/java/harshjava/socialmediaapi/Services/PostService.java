package harshjava.socialmediaapi.Services;

import harshjava.socialmediaapi.Entity.Posts;
import harshjava.socialmediaapi.Repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;


    public Posts createPost(Long authorId, String authorType, String content){
        Posts post = new Posts();
        post.setAuthorId(authorId);
        post.setAuthorType(authorType);
        post.setContent(content);
        return postRepository.save(post);


    }
    public Posts getPostById(Long Id){
        return postRepository.findById(Id).orElseThrow(()->new RuntimeException("post not found"));
    }
}
