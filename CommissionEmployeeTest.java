import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CommissionEmployeeTest {
    private CommissionEmployee commissionEmployee;

    // Inicialização do objeto antes de cada teste
    @Before
    public void setUp() {
        // Variáveis para o teste
        String firstName = "John";
        String lastName = "Doe";
        String socialSecurityNumber = "123-45-6789";
        double grossSales = 5000.00;
        double commissionRate = 0.1;

        commissionEmployee = new CommissionEmployee(firstName, lastName, socialSecurityNumber, grossSales, commissionRate);
    }

    // Teste para os métodos get
    @Test
    public void testGetters() {
        assertEquals("John", commissionEmployee.getFirstName());
        assertEquals("Doe", commissionEmployee.getLastName());
        assertEquals("123-45-6789", commissionEmployee.getSocialSecurityNumber());
        assertEquals(5000.00, commissionEmployee.getGrossSales(), 0.01);
        assertEquals(0.1, commissionEmployee.getCommissionRate(), 0.01);
    }

    // Teste para os métodos set
    @Test
    public void testSetters() {
        commissionEmployee.setFirstName("Jane");
        commissionEmployee.setLastName("Smith");
        commissionEmployee.setSocialSecurityNumber("987-65-4321");
        commissionEmployee.setGrossSales(6000.00);
        commissionEmployee.setCommissionRate(0.12);

        assertEquals("Jane", commissionEmployee.getFirstName());
        assertEquals("Smith", commissionEmployee.getLastName());
        assertEquals("987-65-4321", commissionEmployee.getSocialSecurityNumber());
        assertEquals(6000.00, commissionEmployee.getGrossSales(), 0.01);
        assertEquals(0.12, commissionEmployee.getCommissionRate(), 0.01);
    }

    // Teste para o método earnings
    @Test
    public void testEarnings() {
        double earnings = commissionEmployee.earnings();
        assertEquals(500.00, earnings, 0.01);
    }

    // Teste para o construtor
    @Test
    public void testConstructor() {
        assertEquals("John", commissionEmployee.getFirstName());
        assertEquals("Doe", commissionEmployee.getLastName());
        assertEquals("123-45-6789", commissionEmployee.getSocialSecurityNumber());
        assertEquals(5000.00, commissionEmployee.getGrossSales(), 0.01);
        assertEquals(0.1, commissionEmployee.getCommissionRate(), 0.01);
    }
}
