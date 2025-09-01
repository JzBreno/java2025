package Seção12_Enumeracões_Composição.exerciciofixacao.entities.enums;

public enum OrderStatus {

       PENDING_PAYMENT(1),
    PROCESSING(2),
    SHIPPED(3),
    DELIVERED(4);

    private int code;

    OrderStatus(int i) {
        this.code = i;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code){
        this.code = code;

    }

}
