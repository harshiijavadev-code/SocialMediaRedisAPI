package harshjava.socialmediaapi.Repository;

import harshjava.socialmediaapi.Entity.Posts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Posts,Long> {


}
