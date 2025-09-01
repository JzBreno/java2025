package Seção12_Enumeracões_Composição.exercicio1.entities.enums;

public enum WorkerLevel {

    JUNIOR(1),
    MID_LEVEL(2),
    SENIOR(3);

    private int code;

    WorkerLevel(int i) {
        this.code = i;
    }
    public int getCode() {
        return code;
    }

}
