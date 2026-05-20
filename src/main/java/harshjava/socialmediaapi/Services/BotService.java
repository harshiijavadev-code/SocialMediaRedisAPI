package harshjava.socialmediaapi.Services;

import harshjava.socialmediaapi.Entity.Bot;
import harshjava.socialmediaapi.Repository.BotRepository;
import harshjava.socialmediaapi.Repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BotService {
     private final BotRepository botRepository;

     public Bot createBot(String name, String personDescription) {
         Bot bot = new Bot();
         bot.setName(name );
         bot.setPersondescription(personDescription);
         return botRepository.save(bot);

     } public Bot getById(Long id){
         return botRepository.findById(id).orElseThrow(()-> new RuntimeException("bot not found "));
     }
}
