package demodatabase.example.demodatabase.service;

import demodatabase.example.demodatabase.dto.request.UserCreationRequest;
import demodatabase.example.demodatabase.entity.User;
import demodatabase.example.demodatabase.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired //tự tạo một đối tượng mới từ repository và gán vào biến userRepository
    private UserRepository userRepository;

    public User createUser(UserCreationRequest request) {
        User user = new User();

        user.setUsername(request.getUsername()); //lấy dữ liệu từ request và gán vào user
        user.setPassword(request.getPassword());
        user.setFirtName(request.getFirtName());
        user.setLastName(request.getLastName());
        user.setDob(request.getDob());

        return userRepository.save(user); //lưu lại vào database
    }
}
