package ohgiraffers.com.section;

public enum MenuEnum {
    INPUT(1),
    SEARCH(2),
    DELETE(3),
    PRINT(4),
    EXIT(5);

    private final int code;

    MenuEnum(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    // 숫자 코드로 enum 찾기
    public static MenuEnum fromCode(int code) {
        for (MenuEnum m : MenuEnum.values()) {
            if (m.getCode() == code) {
                return m;
            }
        }

        return null; // 없는 값이면 null 반환
    }
}
