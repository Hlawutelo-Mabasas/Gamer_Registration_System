import java.math.BigDecimal;

public abstract class Gamer implements GamerActions {

    private String id;
    private String name;
    private String code;
    private int age;

    public Gamer() {
    }

    public Gamer(String id, String name, int age) {
    setId(id);
    setName(name);
    setAge(age);
}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    protected String twoDigits(int value) {
        return String.format("%02d", value);
    }

    @Override
    public abstract void genCode();

    @Override
    public abstract BigDecimal calculateDiscount(BigDecimal fee);
}