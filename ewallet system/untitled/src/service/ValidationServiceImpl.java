package service;

public class ValidationServiceImpl implements ValidationService {
    @Override
    public boolean validateUSerName(String username) {
        if (username.length() > 3) {
            return true;
        }
        return false;
    }
}
