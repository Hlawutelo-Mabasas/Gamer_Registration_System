import java.math.BigDecimal;
import java.math.RoundingMode;

public class AmGamer extends Gamer {

    private int category;

    public AmGamer() {
    }

    public AmGamer(String id, String name, int age, int category) {
        super(id, name, age);
        this.category = category;
        genCode();
    }

    public int getCategory() {
        return category;
    }

    public void setCategory(int category) {
        this.category = category;
    }

    @Override
    public void genCode() {
        setCode("A" + getId() + "-" + category);
    }

    @Override
    public BigDecimal calculateDiscount(BigDecimal fee) {
        if (fee == null || fee.compareTo(BigDecimal.ZERO) < 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal rate = BigDecimal.ZERO;

        if (category == 2) {
            rate = new BigDecimal("0.20");
        } else if (category == 1) {
            if (getAge() >= 16) {
                rate = new BigDecimal("0.30");
            } else {
                rate = new BigDecimal("0.40");
            }
        } else if (category == 3) {
            rate = BigDecimal.ZERO;
        }

        return fee.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return String.format("%-12s %-12s %-20s %-10d",
                getCode(), getId(), getName(), category);
    }
}