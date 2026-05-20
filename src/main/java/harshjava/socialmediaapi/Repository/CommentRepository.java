package harshjava.socialmediaapi.Repository;

import harshjava.socialmediaapi.Entity.Comments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRepository extends JpaRepository<Comments,Long> {
     int countByPostIdAndAuthortype(long postId,String authortype);

}
