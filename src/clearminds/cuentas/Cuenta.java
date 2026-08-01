package clearminds.cuentas;

public class Cuenta {
	
	private String id;
	private String tipo = "A";
	private double saldo;
	
	public Cuenta(String id) {
		this.id = id;
	}
	
	public Cuenta(String id, String tipo, double saldo) {
		this.id = id;
		this.tipo = tipo;
		this.saldo = saldo;
	}


	public void imprimir() {
        System.out.println("************************");
        System.out.println("CUENTA");
        System.out.println("************************");
        System.out.println("Número de Cuenta: " + id);
        System.out.println("Tipo: " + tipo);
        System.out.println("Saldo: USD " + saldo);
        System.out.println("************************\n");
    }

    public void imprimirConMiEstilo() {
        System.out.println("=== [ DETALLE DE CUENTA ] ===");
        System.out.println("ID Cuenta -> " + id);
        System.out.println("Categoría -> " + tipo);
        System.out.println("Monto Disponible -> $" + saldo);
        System.out.println("=============================\n");
    }
	
	public String getId() {
		return id;
	}
	
	public String getTipo() {
		return tipo;
	}
	
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	public double getSaldo() {
		return saldo;
	}
	
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

}
