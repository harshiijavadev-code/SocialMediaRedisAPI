package harshjava.socialmediaapi.Services;

import harshjava.socialmediaapi.Entity.User;
import harshjava.socialmediaapi.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

//creating the object for user to create name and check if is premium or not
     public User createUSer(String username, boolean isPremium) {
         User user =new User();
         user.setUsername(username);
         user.setPremium(isPremium);
         return userRepository.save(user);
     }// object for gething the user by user in the by findBy method of jpa repo and if npt there get an messga
    // of user not found using runtime exception
     public User getUserById(Long id) {
         return userRepository.findById(id).orElseThrow(()-> new RuntimeException("User not found!"));
     }
}
