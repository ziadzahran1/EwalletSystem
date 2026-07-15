package service;

public class ValidationServiceImpl implements ValidationService {
    @Override
    public boolean validateUSerName(String username) {
        if (username == null || username.isEmpty()) {
            return false;
        }
        if (username.length() < 3) {
            return false;
        }

        if (!Character.isUpperCase(username.charAt(0))) {
            return false;
        }

        return true;
    }

}
