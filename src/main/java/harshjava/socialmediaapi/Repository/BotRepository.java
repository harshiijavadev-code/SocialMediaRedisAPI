package harshjava.socialmediaapi.Repository;

import harshjava.socialmediaapi.Entity.Bot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  BotRepository extends JpaRepository<Bot,Long> {
}
