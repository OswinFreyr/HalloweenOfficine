import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.NoSuchElementException;

public class OfficineTest {
    private Officine officine;

    @BeforeEach
    public void before() {
        officine = new Officine();
    }

    @Test
    void testInitOfficine() {
        assertEquals(0, officine.quantite("œil de grenouille"));
        assertEquals(0, officine.quantite("larme de brume funèbre"));
        assertEquals(0, officine.quantite("radicelle de racine hurlante"));
        assertEquals(0, officine.quantite("pincée de poudre de lune"));
        assertEquals(0, officine.quantite("croc de troll"));
        assertEquals(0, officine.quantite("fragment d'écaille de dragonnet"));
        assertEquals(0, officine.quantite("goutte de sang de citrouille"));
        assertEquals(0, officine.quantite("fiole de glaires purulentes"));
        assertEquals(0, officine.quantite("bille d'âme évanescente"));
        assertEquals(0, officine.quantite("soupçon de sels suffocants"));
        assertEquals(0, officine.quantite("baton de pâte sépulcrale"));
        assertEquals(0, officine.quantite("bouffée d'essence de cauchemar"));
    }
    @Test
    void testPluriel() {
        officine.rentrer("1 oeil de grenouille");
        officine.rentrer("1 larme de brume funèbre");
        officine.rentrer("1 radicelle de racine hurlante");
        officine.rentrer("1 pincée de poudre de lune");
        officine.rentrer("1 croc de troll");
        officine.rentrer("1 fragment d'écaille de dragonnet");
        officine.rentrer("1 goutte de sang de citrouille");
        officine.rentrer("1 fiole de glaires purulentes");
        officine.rentrer("1 bille d'âme évanescente");
        officine.rentrer("1 soupçon de sels suffocants");
        officine.rentrer("1 baton de pâte sépulcrale");
        officine.rentrer("1 bouffée d'essence de cauchemar");

        assertEquals(officine.quantite("œil de grenouille"), officine.quantite("yeux de grenouille"));
        assertEquals(officine.quantite("larme de brume funèbre"), officine.quantite("larmes de brume funèbre"));
        assertEquals(officine.quantite("radicelle de racine hurlante"), officine.quantite("radicelles de racine hurlante"));
        assertEquals(officine.quantite("pincée de poudre de lune"), officine.quantite("pincées de poudre de lune"));
        assertEquals(officine.quantite("croc de troll"), officine.quantite("crocs de troll"));
        assertEquals(officine.quantite("fragment d'écaille de dragonnet"), officine.quantite("fragments d'écaille de dragonnet"));
        assertEquals(officine.quantite("goutte de sang de citrouille"), officine.quantite("gouttes de sang de citrouille"));
        assertEquals(officine.quantite("fiole de glaires purulentes"), officine.quantite("fioles de glaires purulentes"));
        assertEquals(officine.quantite("bille d'âme évanescente"), officine.quantite("billes d'âme évanescente"));
        assertEquals(officine.quantite("soupçon de sels suffocants"), officine.quantite("soupçons de sels suffocants"));
        assertEquals(officine.quantite("baton de pâte sépulcrale"), officine.quantite("batons de pâte sépulcrale"));
        assertEquals(officine.quantite("bouffée d'essence de cauchemar"), officine.quantite("bouffées d'essence de cauchemar"));
    }

    @Test
    void testQuantite() {
        officine.rentrer("3 yeux de grenouille");
        assertDoesNotThrow(() -> officine.quantite("yeux de grenouille"));
        assertEquals(3, officine.quantite("yeux de grenouille"));
    }
    @Test
    void testRentrer() {
        assertDoesNotThrow(() -> officine.rentrer("2 yeux de grenouille"));
    }
    @Test
    void testPreparer() {
        officine.rentrer("2 pincées de poudre de lune");
        officine.rentrer("2 larmes de brume funèbre");
        assertDoesNotThrow(() -> officine.preparer("bouffée d'essence de cauchemar"));

    }

    @Test
    void testRentrerQteZero() {
        officine.rentrer("0 yeux de grenouille");
        assertEquals(0, officine.quantite("yeux de grenouille"));
    }
    @Test
    void testRentrerQteNegative() {
        assertThrows(IllegalArgumentException.class, () -> officine.rentrer("-2 yeux de grenouille"));
    }
    @Test
    void testPreparerQteZero() {
        officine.rentrer("2 pincées de poudre de lune");
        officine.rentrer("2 larmes de brume funèbre");
        int nb = officine.preparer("0 bouffée d'essence de cauchemar");
        assertEquals(0, nb);
        // stock should remain unchanged
        assertEquals(2, officine.quantite("pincées de poudre de lune"));
        assertEquals(2, officine.quantite("larmes de brume funèbre"));
    }
    @Test
    void testPreparerQteNegative() {
        officine.rentrer("2 pincées de poudre de lune");
        officine.rentrer("2 larmes de brume funèbre");
        assertThrows(IllegalArgumentException.class, () -> officine.preparer("-1 bouffée d'essence de cauchemar"));
    }

    @Test
    void testQuantiteItemNonExistant() {
        assertThrows(NoSuchElementException.class, () -> officine.quantite("potion magique"));
    }
    @Test
    void testRentrerItemNonExistant() {
        assertThrows(IllegalArgumentException.class, () -> officine.rentrer("5 poussiere de fee"));
    }
    @Test
    void testPreparerItemNonExistant() {
        assertThrows(NoSuchElementException.class, () -> officine.preparer("2 potion impossible"));
    }

    @Test
    void testRentrerSansQuantite() {
        officine.rentrer("oeil de grenouille");
        assertEquals(1, officine.quantite("oeil de grenouille"));
    }
    @Test
    void testPreparerSansQuantite() {
        // recette: fiole de glaires purulentes <- 2 larmes + 1 goutte
        officine.rentrer("2 larmes de brume funèbre");
        officine.rentrer("1 goutte de sang de citrouille");
        int nb = officine.preparer("fiole de glaires purulentes");
        assertEquals(1, nb);
        assertEquals(1, officine.quantite("fiole de glaires purulentes"));
        assertEquals(0, officine.quantite("larmes de brume funèbre"));
        assertEquals(0, officine.quantite("gouttes de sang de citrouille"));
    }

    @Test
    void testRentrerAccumulates() {
        officine.rentrer("2 oeil de grenouille");
        officine.rentrer("3 yeux de grenouille");
        assertEquals(5, officine.quantite("oeil de grenouille"));
    }

    @Test
    void testQuantiteKnownZero() {
        // known item but never added
        assertEquals(0, officine.quantite("pincée de poudre de lune"));
    }

    @Test
    void testNormalizationRoundTrip() {
        officine.rentrer("2 yeux de grenouille");
        assertEquals(2, officine.quantite("œil de grenouille"));
        officine.rentrer("1 oeil de grenouille");
        assertEquals(3, officine.quantite("yeux de grenouille"));
    }

    @Test
    void testPreparerPartialAvailability() {
        // recipe for bouffée d'essence de cauchemar: 2 pincées + 2 larmes
        officine.rentrer("3 pincées de poudre de lune");
        officine.rentrer("3 larmes de brume funèbre");
        int nb = officine.preparer("5 bouffées d'essence de cauchemar");
        assertEquals(1, nb);
        assertEquals(1, officine.quantite("bouffée d'essence de cauchemar"));
        assertEquals(1, officine.quantite("pincée de poudre de lune"));
        assertEquals(1, officine.quantite("larme de brume funèbre"));
    }

    @Test
    void testPreparerMultipleUnits() {
        officine.rentrer("4 pincées de poudre de lune");
        officine.rentrer("4 larmes de brume funèbre");
        int nb = officine.preparer("2 bouffées d'essence de cauchemar");
        assertEquals(2, nb);
        assertEquals(2, officine.quantite("bouffée d'essence de cauchemar"));
        assertEquals(0, officine.quantite("pincée de poudre de lune"));
        assertEquals(0, officine.quantite("larme de brume funèbre"));
    }

    @Test
    void testNoSideEffectsOnFailedPrepare() {
        officine.rentrer("2 pincées de poudre de lune"); // missing larmes
        assertThrows(IllegalStateException.class, () -> officine.preparer("1 bouffée d'essence de cauchemar"));
        // ensure stock unchanged after failed prepare
        assertEquals(2, officine.quantite("pincée de poudre de lune"));
        assertEquals(0, officine.quantite("larmes de brume funèbre"));
    }

    @Test
    void testRentrerDefaultsToOne() {
        officine.rentrer("oeil de grenouille");
        assertEquals(1, officine.quantite("oeil de grenouille"));
    }

    @Test
    void testPreparerDefaultsToOne() {
        officine.rentrer("2 larmes de brume funèbre");
        officine.rentrer("1 goutte de sang de citrouille");
        int nb = officine.preparer("fiole de glaires purulentes");
        assertEquals(1, nb);
    }

    @Test
    void testRentrerUnknownItemMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> officine.rentrer("5 ectoplasme"));
        assertTrue(ex.getMessage().contains("Item inconnu"));
    }

}
