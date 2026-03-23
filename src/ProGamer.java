import java.math.BigDecimal;
import java.math.RoundingMode;

public class ProGamer extends Gamer {

    private int rank;
    private int registeredYears;

    public ProGamer() {
    }

    public ProGamer(String id, String name, int age, int rank, int registeredYears) {
        super(id, name, age);
        this.rank = rank;
        this.registeredYears = registeredYears;
        genCode();
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public int getRegisteredYears() {
        return registeredYears;
    }

    public void setRegisteredYears(int registeredYears) {
        this.registeredYears = registeredYears;
    }

    @Override
    public void genCode() {
        String firstPart = twoDigits(rank) + twoDigits(getAge());
        String lastPart = twoDigits(registeredYears);
        setCode("P" + firstPart + "-" + lastPart);
    }

    @Override
    public BigDecimal calculateDiscount(BigDecimal fee) {
        if (fee == null || fee.compareTo(BigDecimal.ZERO) < 0) {
            return BigDecimal.ZERO;
        }

        int yearsForDiscount = Math.min(registeredYears, 10);
        BigDecimal rate = new BigDecimal("0.05").multiply(BigDecimal.valueOf(yearsForDiscount));

        return fee.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return String.format("%-10s %-12s %-20s %-8d %-8d",
                getCode(), getId(), getName(), registeredYears, rank);
    }
}