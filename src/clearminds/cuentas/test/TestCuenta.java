package clearminds.cuentas.test;

import clearminds.cuentas.Cuenta;

public class TestCuenta {

    public static void main(String[] args) {
        // 1. Creación de instancias con diferentes constructores
        Cuenta cuenta1 = new Cuenta("03476");
        cuenta1.setSaldo(675);

        Cuenta cuenta2 = new Cuenta("03476", "C", 98);

        Cuenta cuenta3 = new Cuenta("03476");
        cuenta3.setTipo("C");

        // 2. Visualización inicial
        System.out.println("------- Valores Iniciales -------");
        cuenta1.imprimir();
        cuenta2.imprimir();
        cuenta3.imprimir();

        // 3. Modificación de valores (probando encapsulamiento)
        System.out.println("------- Valores Modificados -------");
        cuenta1.setSaldo(1200.50);
        cuenta2.setTipo("A");
        cuenta3.setSaldo(500.0);

        cuenta1.imprimir();
        cuenta2.imprimir();
        cuenta3.imprimir();

        // 4. Reto Adicional: Cuentas 4, 5 y 6
        System.out.println("------- Cuentas Adicionales (Estilo Personalizado) -------");
        Cuenta cuenta4 = new Cuenta("09912", "A", 250.0);
        Cuenta cuenta5 = new Cuenta("08834");
        Cuenta cuenta6 = new Cuenta("07756", "C", 1500.75);

        cuenta4.imprimirConMiEstilo();
        cuenta5.imprimirConMiEstilo();
        cuenta6.imprimirConMiEstilo();
    }
}