package sistema_oficina.model;

public class Carro extends Veiculo {

	private int numeroPortas;
	private String tipoCambio;
	private int aro;

	public Carro(int id, int ano, 
			String tipo, String marca, 
			String modelo, String chassi, 
			String placa, int numeroPortas,
			String tipoCambio, int aro) {
		super(id, ano, tipo, marca, modelo, chassi, placa);
		
		this.numeroPortas = numeroPortas;
		this.tipoCambio = tipoCambio;
		this.aro = aro;
		
			}

	public int getNumeroPortas() {
		return numeroPortas;
	}

	public void setNumeroPortas(int numeroPortas) {
		this.numeroPortas = numeroPortas;
	}

	public String getTipoCambio() {
		return tipoCambio;
	}

	public void setTipoCambio(String tipoCambio) {
		this.tipoCambio = tipoCambio;
	}

	public int getAro() {
		return aro;
	}

	public void setAro(int aro) {
		this.aro = aro;
	}
	
	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("Número de Portas: " + this.numeroPortas);
		System.out.println("Tipo de Câmbio: " + this.tipoCambio);
		System.out.println("Tipo de aro: " + this.aro);
		
	}

}
