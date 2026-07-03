import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;
import static org.junit.Assert.*;

public class TestBurger {

    private static final float BUN_PRICE = 100f;
    private static final float SAUCE_PRICE = 20f;
    private static final float FILLING_PRICE = 80f;
    private static final float TOTAL_PRICE = 300f;

    private Burger burger;
    @Mock
    private Bun bun;
    @Mock
    private Ingredient sauceIngredient;
    @Mock
    private Ingredient fillingIngredient;

    @Before
    public void setUp(){
        MockitoAnnotations.openMocks(this);
        burger = new Burger();
        burger.setBuns(bun);
        Mockito.when(bun.getName()).thenReturn("sesame bun");
        Mockito.when(bun.getPrice()).thenReturn(BUN_PRICE);

        Mockito.when(sauceIngredient.getName()).thenReturn("ketchup");
        Mockito.when(sauceIngredient.getType()).thenReturn(IngredientType.SAUCE);
        Mockito.when(sauceIngredient.getPrice()).thenReturn(SAUCE_PRICE);

        Mockito.when(fillingIngredient.getName()).thenReturn("cutlet");
        Mockito.when(fillingIngredient.getType()).thenReturn(IngredientType.FILLING);
        Mockito.when(fillingIngredient.getPrice()).thenReturn(FILLING_PRICE);
    }

    @Test
    public void testSetBuns(){
        Burger burger = new Burger();
        Bun bun = new Bun("sesame bun", 100f);
        burger.setBuns(bun);
        assertEquals(200f, burger.getPrice(), 0.01f);
    }

    @Test
    public void testAddIngredientSauce(){
        burger.addIngredient(sauceIngredient);
        assertEquals(sauceIngredient, burger.ingredients.get(0));
    }

    @Test
    public void testAddIngredientFilling(){
        burger.addIngredient(fillingIngredient);
        assertEquals(fillingIngredient, burger.ingredients.get(0));
    }

    @Test
    public void testRemoveIngredient(){
        burger.addIngredient(sauceIngredient);
        burger.addIngredient(fillingIngredient);
        burger.removeIngredient(0);
        assertFalse(burger.ingredients.contains(sauceIngredient));
    }

    @Test
    public void testMoveIngredient(){
        burger.addIngredient(sauceIngredient);
        burger.addIngredient(fillingIngredient);
        burger.moveIngredient(0, 1);
        assertEquals(fillingIngredient, burger.ingredients.get(0));
    }

    @Test
    public void testGetPrice(){
        burger.addIngredient(sauceIngredient);
        burger.addIngredient(fillingIngredient);
        assertEquals(TOTAL_PRICE, burger.getPrice(), 0.01f);
    }

    @Test
    public void testGetReceipt(){
        burger.setBuns(bun);
        burger.addIngredient(sauceIngredient);
        burger.addIngredient(fillingIngredient);
        burger.setBuns(bun);

        String result = burger.getReceipt();

        assertTrue(result.contains("Price: 300"));
    }
}
