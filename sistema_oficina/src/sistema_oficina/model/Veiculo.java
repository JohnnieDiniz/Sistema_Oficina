package sistema_oficina.model;

public abstract class Veiculo {

	private int id;
	private int ano;
	private String tipo;
	private String marca;
	private String modelo;
	private String chassi;
	private String placa;

	public Veiculo(int id, int ano, String tipo, String marca, String modelo, String chassi, String placa) {
		this.id = id;
		this.ano = ano;
		this.tipo = tipo;
		this.marca = marca;
		this.modelo = modelo;
		this.chassi = chassi;
		this.placa = placa;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getChassi() {
		return chassi;
	}

	public void setChassi(String chassi) {
		this.chassi = chassi;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}
	
	public void visualizar() {
		
		System.out.println("ID: " + this.id);
		System.out.println("Ano: " + this.ano);
		System.out.println("Tipo: " + this.tipo);
		System.out.println("Marca: " + this.marca);
		System.out.println("Modelo: " + this.modelo);
		System.out.println("Chassi: " + this.chassi);
		System.out.println("Placa: " + this.placa);
		
		
	}

}
