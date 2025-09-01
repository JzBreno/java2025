package Seção11_TopicosEspeciaisEmJava_DataHora;

import java.time.Instant;
import java.util.Date;

public class TrabalhandoComDate {
    public static void main(String[] args) {
//        SimpleDateFormat
//        definindo padrões
//        padrao ISO 8601  e classe instante

//        formato: yyyy-MM-ddTHH:mm:ssZ
//        armazenamos com fuso e apresentamos com o horario local formatado
        Date y3 = Date.from(Instant.parse("2025-08-25T10:00:00Z"))  ;
    }
}
