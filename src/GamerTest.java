import java.math.BigDecimal;
import org.junit.Test;
import org.junit.Assert;


public class GamerTest {

    @Test
    public void testGenCode() {
        // Amateur gamers
        AmGamer vuyoLukhele = new AmGamer("981211", "Vuyo Lukhele", 25, 3);
        AmGamer dumisaneMab = new AmGamer("090725", "Dumisane Mab", 14, 1);
        AmGamer goldenSimilo = new AmGamer("020412", "Golden Similo", 21, 2);

        // Professional gamers
        ProGamer vuyoHlungwani = new ProGamer("870725", "Vuyelo Hlungwani", 36, 56, 2);
        ProGamer pfarelo = new ProGamer("890428", "Pfarelo Ramat", 34, 75, 18);

        Assert.assertEquals("A981211-3", vuyoLukhele.getCode());
        Assert.assertEquals("A090725-1", dumisaneMab.getCode());
        Assert.assertEquals("A020412-2", goldenSimilo.getCode());
        Assert.assertEquals("P5636-02", vuyoHlungwani.getCode());
        Assert.assertEquals("P7534-18", pfarelo.getCode());
    }

    @Test
    public void testCalculateDiscount() {
        BigDecimal amateurFee = new BigDecimal("250.00");
        BigDecimal professionalFee = new BigDecimal("500.00");

        // Professional gamers
        ProGamer angela = new ProGamer("980826", "Angela Diale", 25, 34, 8);
        ProGamer james = new ProGamer("940929", "James Machana", 29, 65, 13);
        ProGamer ngqabutho = new ProGamer("020515", "Ngqabutho Nyathi", 21, 25, 4);

        // Amateur gamers
        AmGamer khuliso = new AmGamer("951116", "Khuliso Mudau", 28, 3);
        AmGamer dumisane = new AmGamer("090725", "Dumisane Mab", 14, 1);
        AmGamer vuyo = new AmGamer("981211", "Vuyo Lukhele", 25, 3);

        Assert.assertEquals(new BigDecimal("200.00"), angela.calculateDiscount(professionalFee));
        Assert.assertEquals(new BigDecimal("250.00"), james.calculateDiscount(professionalFee));
        Assert.assertEquals(new BigDecimal("100.00"), ngqabutho.calculateDiscount(professionalFee));

        Assert.assertEquals(new BigDecimal("0.00"), khuliso.calculateDiscount(amateurFee));
        Assert.assertEquals(new BigDecimal("100.00"), dumisane.calculateDiscount(amateurFee));
        Assert.assertEquals(new BigDecimal("0.00"), vuyo.calculateDiscount(amateurFee));
    }
}