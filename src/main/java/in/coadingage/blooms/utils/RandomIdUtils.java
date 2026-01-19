package in.coadingage.blooms.utils;

public class RandomIdUtils {

    public static  String generateRandomId(int length){
        StringBuilder sb = new StringBuilder();
        String characeter = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        for (int i = 0; i<length; i++){
            int index = (int) (Math.random()*characeter.length());
            sb.append(characeter.charAt(index));
        }
        return sb.toString();
    }

}
