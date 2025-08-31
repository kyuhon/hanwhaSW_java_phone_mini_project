package ohgiraffers.com.section;

//Object는 기본적으로 만들어지는 클래스들이 extends 타이핑 없어도 상속된다
public class Phone extends Object{
    private String name;
    private String phoneNumber;  //pk(null X) = uk(null)

    public Phone() {
        this(null, null);
    }
    public Phone(String name, String phoneNumber) {
        super();
        this.name = name;
        this.phoneNumber = phoneNumber;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    @Override
    public String toString() {
        return "[" + name + ", " + phoneNumber ;
    }

}
