# Testes JUnit - Commission Employee

Este projeto contém as classes `CommissionEmployee` e `BasePlusCommissionEmployee` com seus respectivos testes unitários.

## Arquivos do Projeto

- `CommissionEmployee.java` - Classe principal
- `BasePlusCommissionEmployee.java` - Classe que herda de CommissionEmployee
- `CommissionEmployeeTest.java` - Testes para CommissionEmployee
- `BasePlusCommissionEmployeeTest.java` - Testes para BasePlusCommissionEmployee
- `junit-4.13.2.jar` - Biblioteca JUnit
- `hamcrest-core-1.3.jar` - Biblioteca Hamcrest (dependência do JUnit)

## Como Executar

### 1. Compilar todas as classes:
Windows:
```bash
javac -cp "junit-4.13.2.jar;hamcrest-core-1.3.jar" *.java
```
Linux:
```
javac -cp "junit-4.13.2.jar:hamcrest-core-1.3.jar" *.java
```

### 2. Executar os testes:

**Teste da classe CommissionEmployee:**

Windows:
```bash
java -cp ".;junit-4.13.2.jar;hamcrest-core-1.3.jar" org.junit.runner.JUnitCore CommissionEmployeeTest
```
Linux:
```
java -cp ".:junit-4.13.2.jar:hamcrest-core-1.3.jar" org.junit.runner.JUnitCore CommissionEmployeeTest
```

**Teste da classe BasePlusCommissionEmployee:**

Windows:
```bash
java -cp ".;junit-4.13.2.jar;hamcrest-core-1.3.jar" org.junit.runner.JUnitCore BasePlusCommissionEmployeeTest
```
Linux:
```
java -cp ".:junit-4.13.2.jar:hamcrest-core-1.3.jar" org.junit.runner.JUnitCore BasePlusCommissionEmployeeTest
```

## Resultado Esperado

Quando os testes executarem com sucesso, você verá uma saída similar a:
```
JUnit version 4.13.2
.....
Time: 0.012

OK (X tests)
```

Onde X é o número de testes executados em cada classe.

## Observações

- Certifique-se de que todos os arquivos estejam no mesmo diretório
- Os comandos acima são para Windows. Para Linux/Mac, substitua os `;` por `:`
- Todos os testes devem passar sem falhas se as classes estão implementadas corretamente
