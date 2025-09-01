package Seção11_TopicosEspeciaisEmJava_DataHora;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CalculosDataHora {
    public static void main(String[] args) {
        //Instanciando datas
        LocalDate data1 = LocalDate.parse("2021-01-01");
        LocalDateTime data2 = LocalDateTime.parse("2021-01-01T10:00:00");
        LocalDateTime data3 = LocalDateTime.now();
        Instant instanteFuzoHorario = Instant.now();

        LocalDate semanaPassada = data1.minusDays(7);
        LocalDate proximaSemana = data1.plusDays(7);

        System.out.println(semanaPassada);
        System.out.println(proximaSemana);

        Duration duracao = Duration.between(data2, data2.plusDays(7));
        System.out.println(duracao.toDays());
    }
}
