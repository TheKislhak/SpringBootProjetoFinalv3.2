package com.backlogin.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backlogin.entities.Login;
import com.backlogin.repository.LoginRepository;

@Service
public class LoginService {

    @Autowired
    private LoginRepository loginRepository;


    public Login authenticate(String username, String password) {
        Login user = loginRepository.findByName(username);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public Login saveUser(Login login) {
        return loginRepository.save(login);
    }
    
    public LoginService(LoginRepository loginRepository) {
    	this.loginRepository = loginRepository;
    }
    
    public List<Login> buscarTodosLogin() {
    	return loginRepository.findAll();
    }
    
    public Login buscarLoginPorId(Long idUser) {
    	Optional<Login> login = loginRepository.findById(idUser);
    	return login.orElse(null);
    }
    
    public Login atualizarLogin(Long idUser, Login atLogin) {
    	Optional<Login> exeLogin = loginRepository.findById(idUser);
    	if (exeLogin.isPresent()) {
    		atLogin.setIdUser(idUser);
    		return loginRepository.save(atLogin);
    	} else {
    		return null;
    	}
    }
    
    public Boolean apagarLogin(Long idUser) {
        Optional<Login> exeLogin = loginRepository.findById(idUser);

        if (exeLogin.isPresent()) {
            loginRepository.deleteById(idUser);  // 🔥 aqui realmente apaga
            return true;
        } else {
            return false;
        }
    }

}
