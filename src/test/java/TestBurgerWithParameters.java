import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class TestBurgerWithParameters {

    private final float bunPrice;
    private final float saucePrice;
    private final float fillingPrice;
    private final float totalPrice;

    @Mock
    private Bun bun;
    @Mock
    private Ingredient sauceIngredient;
    @Mock
    private Ingredient fillingIngredient;



    public TestBurgerWithParameters(float bunPrice, float saucePrice, float fillingPrice, float totalPrice) {
        this.bunPrice = bunPrice;
        this.saucePrice = saucePrice;
        this.fillingPrice = fillingPrice;
        this.totalPrice = totalPrice;
    }

    @Parameterized.Parameters(name = "bunPrice: {0}, saucePrice: {1}, fillingPrice: {2}, totalPrice: {3}")
    public static Object[][] getCredentials() {
        return new Object[][]{
                {100f, 20f, 80f, 300f},
                {100.01f, 20.01f, 80.01f, 300.04f},
                {150f, 21.45f, 79.95f, 401.4f}

        };
    }

    @Test
    public void testCheckCorrectPriceInReceipt(){
        MockitoAnnotations.openMocks(this);
        Burger burger = new Burger();

        Mockito.when(bun.getPrice()).thenReturn(bunPrice);
        Mockito.when(sauceIngredient.getPrice()).thenReturn(saucePrice);
        Mockito.when(fillingIngredient.getPrice()).thenReturn(fillingPrice);

        burger.setBuns(bun);
        burger.addIngredient(sauceIngredient);
        burger.addIngredient(fillingIngredient);

        assertEquals(burger.getPrice(),
                totalPrice, 0.01f);
    }
}
