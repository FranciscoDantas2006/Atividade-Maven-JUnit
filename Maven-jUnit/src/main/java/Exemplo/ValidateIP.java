package Exemplo;

public class ValidateIP {

    public static boolean validate(String ip) {
        String regex =
            "^((25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])\\.){3}" +
            "(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])$";

        return ip.matches(regex);
    }
}