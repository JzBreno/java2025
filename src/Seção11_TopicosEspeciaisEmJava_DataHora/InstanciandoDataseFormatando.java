package Seção11_TopicosEspeciaisEmJava_DataHora;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.jar.JarOutputStream;

public class Main {
    public static void main(String[] args) {
//        Instanaciando datas apartir de agora
        LocalDate dataAtual = LocalDate.now();
        LocalDateTime dataHoraAtual = LocalDateTime.now();
        LocalTime horaAtual = LocalTime.now();
        Instant insanteFuzoHorario = Instant.now();

        System.out.println("LocalDate: "+dataAtual);
        System.out.println("LocalDateTime: "+dataHoraAtual);
        System.out.println("LocalTime: "+horaAtual);
        System.out.println("Instant: "+insanteFuzoHorario);

//        inserindo apartir de texto
        LocalDate data = LocalDate.parse("2021-01-01");
        LocalTime dataHora = LocalTime.parse("10:00:00");
        LocalDateTime dataHoraCompleta = LocalDateTime.of(data, dataHora);
        LocalDateTime dataHoraCompleta2 = LocalDateTime.parse("2021-01-01T10:00:00");
        Instant insanteFuzoHorario2 = Instant.parse("2021-01-01T10:00:00Z");
        System.out.println(" ");
        System.out.println("LocalDateTexto: "+data);
        System.out.println("LocalTimeTexto: "+dataHora);
        System.out.println("LocalDateTimeTexto: "+dataHoraCompleta);
        System.out.println("localDateTimeTexto2: "+dataHoraCompleta2);
        System.out.println("InstantTexto: "+insanteFuzoHorario2);

//        Especifcando formatos de datas genericos com o DateTimeFormatter
        DateTimeFormatter dataFormato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter horaFormato = DateTimeFormatter.ofPattern("HH:mm:ss");
        DateTimeFormatter dataHoraFormato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        LocalDate dataFormatada = LocalDate.parse("01/01/2021", dataFormato);


        System.out.println(" ");
        System.out.println("DataFormato: "+dataFormato.format(dataAtual));
        System.out.println("HoraFormato: "+horaFormato.format(horaAtual));
        System.out.println("DataHoraFormato: "+dataHoraFormato.format(dataHoraAtual));
        System.out.println("DataFormatada: "+dataFormatada);

        String dataEmString = dataFormatada.toString();
        System.out.println("DataEmString: "+dataEmString);
        System.out.println(dataEmString.getClass().getSimpleName());

    }
}
