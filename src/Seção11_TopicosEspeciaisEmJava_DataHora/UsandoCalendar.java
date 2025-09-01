package Seção11_TopicosEspeciaisEmJava_DataHora;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Calendar;
import java.util.Date;

public class UsandoCalendar {
    public static void main(String[] args) {
//        serve para especificar um formato de data
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//        instanciando um Date com o Instant.parse passando um texto como argumento
        Date dataNova = Date.from(Instant.parse("2021-01-01T10:00:00Z"));
        System.out.println(sdf.format(dataNova));
//        somando valores inteiros em codigos obsoletos, CALENDAR

        Calendar calendario = Calendar.getInstance();
        Calendar calendario2 = Calendar.getInstance();
//        inserindo valores diretamente com a classe calendar
        calendario.add(Calendar.DAY_OF_MONTH, 0);
        calendario.add(Calendar.MONTH, 0);
        calendario.add(Calendar.YEAR, 1);

//        mostrando o objeto apos os calculos
        calendario2.set(Calendar.HOUR_OF_DAY, 10);
        calendario2.set(Calendar.MINUTE, 0);
        calendario2.set(Calendar.SECOND, 0);
        System.out.println(sdf.format(calendario.getTime()));
        System.out.println(sdf.format(calendario2.getTime()));

//        PEGANDO UNIDADES DE VALOR APARTIR DE DATE
//                EX? QUANTOS MINUTOS TEM NAQUELA HORA REPRESENTADA
        int valorMinutos = calendario.get(Calendar.MINUTE);
        System.out.println("Valor em Minutos: "+valorMinutos);

    }
}
