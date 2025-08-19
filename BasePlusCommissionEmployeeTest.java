import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class BasePlusCommissionEmployeeTest {
    private BasePlusCommissionEmployee basePlusCommissionEmployee;

    // Inicialização do objeto antes de cada teste
    @Before
    public void setUp() {
        // Variáveis para o teste
        String firstName = "John";
        String lastName = "Doe";
        String socialSecurityNumber = "123-45-6789";
        double grossSales = 5000.00;
        double commissionRate = 0.1;
        double baseSalary = 1000.00;

        basePlusCommissionEmployee = new BasePlusCommissionEmployee(firstName, lastName, socialSecurityNumber, grossSales, commissionRate, baseSalary);
    }

    // Teste para os métodos get (incluindo os herdados)
    @Test
    public void testGetters() {
        assertEquals("John", basePlusCommissionEmployee.getFirstName());
        assertEquals("Doe", basePlusCommissionEmployee.getLastName());
        assertEquals("123-45-6789", basePlusCommissionEmployee.getSocialSecurityNumber());
        assertEquals(5000.00, basePlusCommissionEmployee.getGrossSales(), 0.01);
        assertEquals(0.1, basePlusCommissionEmployee.getCommissionRate(), 0.01);
        assertEquals(1000.00, basePlusCommissionEmployee.getBaseSalary(), 0.01);
    }

    // Teste para os métodos set (incluindo os herdados)
    @Test
    public void testSetters() {
        basePlusCommissionEmployee.setFirstName("Jane");
        basePlusCommissionEmployee.setLastName("Smith");
        basePlusCommissionEmployee.setSocialSecurityNumber("987-65-4321");
        basePlusCommissionEmployee.setGrossSales(6000.00);
        basePlusCommissionEmployee.setCommissionRate(0.12);
        basePlusCommissionEmployee.setBaseSalary(1500.00);
        basePlusCommissionEmployee.setBaseSalary(2000.00);

        assertEquals("Jane", basePlusCommissionEmployee.getFirstName());
        assertEquals("Smith", basePlusCommissionEmployee.getLastName());
        assertEquals("987-65-4321", basePlusCommissionEmployee.getSocialSecurityNumber());
        assertEquals(6000.00, basePlusCommissionEmployee.getGrossSales(), 0.01);
        assertEquals(0.12, basePlusCommissionEmployee.getCommissionRate(), 0.01);
        assertEquals(2000.00, basePlusCommissionEmployee.getBaseSalary(), 0.01);
    }

    // Teste para o método earnings sobrescrito
    @Test
    public void testEarnings() {
        double earnings = basePlusCommissionEmployee.earnings();
        assertEquals(1500.00, earnings, 0.01); // 2000 + (5000 * 0.1) = 2500
    }

    // Teste para o construtor da classe BasePlusCommissionEmployee
    @Test
    public void testConstructor() {
        assertEquals("John", basePlusCommissionEmployee.getFirstName());
        assertEquals("Doe", basePlusCommissionEmployee.getLastName());
        assertEquals("123-45-6789", basePlusCommissionEmployee.getSocialSecurityNumber());
        assertEquals(5000.00, basePlusCommissionEmployee.getGrossSales(), 0.01);
        assertEquals(0.1, basePlusCommissionEmployee.getCommissionRate(), 0.01);
        assertEquals(1000.00, basePlusCommissionEmployee.getBaseSalary(), 0.01);
    }
}