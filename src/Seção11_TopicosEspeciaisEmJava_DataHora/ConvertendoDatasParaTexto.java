package Seção11_TopicosEspeciaisEmJava_DataHora;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ConvertendoDatasParaTexto {
    public static void main(String[] args) {
//        Instanciando datas por hora
        LocalDate data = LocalDate.parse("2021-01-01");
        LocalDateTime dataHora = LocalDateTime.parse("2021-01-01T10:00:00");
        Instant insanteFuzoHorario = Instant.parse("2021-01-01T10:00:00Z");

//        fazendo dateFormatters para transformar em texto
        DateTimeFormatter formato1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println(data.format(formato1));




    }
}
