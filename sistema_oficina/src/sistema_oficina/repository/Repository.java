package sistema_oficina.repository;

import sistema_oficina.model.Carro;

public interface Repository {
	
	public void listarTodas();
	public void cadastrarVeiculo(Carro carro);
	public void procurarPorID(int id);
	public void atualizar(Carro carro); 
	public void remover(int id);

}
