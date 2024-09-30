package mk.ukim.finki.izborzvanje.service;

public interface UserFirstTimeLoginService {
    void checkIfUserExistsInList(String username);
    void addUser(String username);
}
