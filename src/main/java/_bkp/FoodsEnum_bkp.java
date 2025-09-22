package _bkp;

public enum FoodsEnum_bkp {
    KOREAN(10),
    CHINESE(20),
    JAPANESE(30),
    WESTERN(40);

    // 각 카테고리별 코드를 적용해보자
    private final int categoryCode;

    // Enum Constructor
    FoodsEnum_bkp(int code) {
        this.categoryCode = code;
    }

    // Getter to access the value safely
    public int getCode() {
        return this.categoryCode;
    }

}
