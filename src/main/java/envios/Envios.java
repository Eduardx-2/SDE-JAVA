/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package envios;

import com.util.JpaUtil;
import jakarta.persistence.EntityManager;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Random;

/**
 *
 * @author eduardx_2
 */
public class Envios {
    
    public enum Estado{
        ENPROCESO,
        ENVIADO,
        SINPROCESO
    }
    
    private static final char[] BASE32_ALPHABET = "ABCDEFGHJKMNPQRSTVWXYZayhjukiopwxcvbnfgd".toCharArray();
    private static final int BASE32_RADIX = BASE32_ALPHABET.length;
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final DateTimeFormatter FECHA_CORTA = DateTimeFormatter
            .ofPattern("dd/MM/uu").withResolverStyle(ResolverStyle.STRICT);
    
    private static String generateRandomString(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(BASE32_ALPHABET[RANDOM.nextInt(BASE32_RADIX)]);
        }
        return sb.toString();
    }
    
    public static String dataCodeFormat(int[] datos_secuencia){
        //\C = 2B - A + d_2
        int[] d2_sec = {3,-3,-10,4,-5,-2,10};
        Random darand = new Random();
        int d2Ob = d2_sec[darand.nextInt(d2_sec.length)];
        int d2_result = 2 * datos_secuencia[1] - datos_secuencia[0]+d2Ob;
        int result_a = 3 * d2_result - 3 * datos_secuencia[1] + datos_secuencia[0];
        int data = d2_result + result_a * 4 * datos_secuencia[1] * 2;
        
        String d = null;
        if (data < 1000){
            int n = data * data;
            d = n + "-" + generateRandomString(4);
        }else{
            d = data + "-" + generateRandomString(4);
        }
        return d;
       
    }
    
    
    public static LocalDate convert_fecha(String fecha){
        return LocalDate.parse(fecha, fecha.contains("/")
                ? FECHA_CORTA : DateTimeFormatter.ISO_LOCAL_DATE);
    }
    
}
