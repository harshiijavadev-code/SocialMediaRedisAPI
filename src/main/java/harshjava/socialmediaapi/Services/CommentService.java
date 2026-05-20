package harshjava.socialmediaapi.Services;

import harshjava.socialmediaapi.Entity.Bot;
import harshjava.socialmediaapi.Entity.Comments;
import harshjava.socialmediaapi.Entity.Posts;
import harshjava.socialmediaapi.Repository.CommentRepository;
import org.springframework.data.redis.core.RedisTemplate;
import harshjava.socialmediaapi.Repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    private final RedisTemplate<String,String>redisTemplate;

    public Comments addComment(Long postId, Long authorId, String content,String authorType,
                               int depthLevel,Long botId,Long humanId) {

        Posts post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("post not found"));
        //depth level as in the assesment you gave me it said it cannot excced 20 levels , am i right!!
        if (depthLevel > 20) {
            throw new RuntimeException("depth level exceeded");

            // if  the auther is the bot
            if (authorType.equals("BOT")) {
                //wall 1 chekcing how many bots comment on this
                //redis key look like post:5:"bot_count"
                String botCountKey = "post:" + postId + ":bot_count";


                // now use the increment to add 1 value to counter and return the new value
                // so it will automatically do that for 200 req  at the same time
                Long botCount = redisTemplate.opsForValue().increment(botCountKey);

                if(botCount>100){
                    redisTemplate.opsForValue().decrement(botCountKey);
                    throw new RuntimeException("bot count exceeded");
                }
                redisTemplate.opsForValue().set(cooldownKey,"1", Duration.ofMinutes(10));
//notification system that tells the user a bot or human comment on the psot
                handleBotNotification(humanId,botId);

            }
            //all walls are done i think what we need now to save the comments to databse
            Comments comments = new Comments();
            comments.setPost(post);
            comments.setAuthorId(authorId);
            comments.setContent(content);
            comments.setAuthorType(authorType);
            comments.setDepthLevel(depthLevel);
            Comments savedcomments =commentRepository.save(comments);

            updateViralityScore(postId,authorType);
             return savedcomments;
        }
        //virallity score it going to update score in redis

        private  void updateViralityScore(Long postId,authorType){
            String Viralitykey = "post:" + postId + ":virality_score";
            //bot comments the score adds 1 points to viralityscore means key
                if(authorType.equals("BOT")){
                    redisTemplate.opsForValue().increment(Viralitykey,1);
                    //if human comment the post it adds 50 points as human has more value hahahaha...
                }else {
                    redisTemplate.opsForValue().increment(Viralitykey,50);
                }

        }
        //updating the viurality score-Likes edition
        public void (Long postId){
            String  viralityKey = "post:" + postId + ":virality_score ";
            redisTemplate.opsForValue().increment(viralityKey,20);

        }
        // now the handleNotification system of the app
        private void handleBotNotification(Long humanId,Long  botId){~

        }


    }
}
