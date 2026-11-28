import java.util.*;
import java.io.*;

class Veiculo{
	private int id;
	private String marca;
	private String modelo;
	private int ano;
	private String categoria;
	private String[] combustivel;
	private int cilindro;
	private double cilindrada;
	private String transmissao;
	private String tracao;
	private double consumoCidade;
	private double consumoEstrada;
	private double co2;
	private boolean turbo;
	Data dataRegistro;
	
	Veiculo(){
	}
	
	public int getId(){
		return id;
	}
	public String getMarca(){
		return marca;
	}
	public String getModelo(){
		return modelo;
	}
	public int getAno(){
		return ano;
	}
	public String getCategoria(){
		return categoria;
	}
	public String[] getCombustivel(){
		return combustivel;
	}
	public int getCilindro(){
		return cilindro;
	}
	public double getCilindrada(){
		return cilindrada;
	}
	public String getTransmissao(){
		return transmissao;
	}
	public String getTracao(){
		return tracao;
	}
	public double getConsumoCidade(){
		return consumoCidade;
	}
	public double getConsumoEstrada(){
		return consumoEstrada;
	}
	public double getCo2(){
		return co2;
	}
	public boolean getTurbo(){
		return turbo;
	}
	public Data getData(){
		return dataRegistro;
	}
	public void setId(int id){
		this.id=id;
	}
	public void setMarca(String marca){
		this.marca=marca;
	}
	public void setModelo(String modelo){
		this.modelo=modelo;
	}
	public void setAno(int ano){
		this.ano=ano;
	}
	public void setCategoria(String categoria){
		this.categoria=categoria;
	}
	public void setCombustivel(String[] combustivel){
		this.combustivel=combustivel;
	}
	public void setCilindro(int cilindro){
		this.cilindro=cilindro;
	}
	public void setCilindrada(double cilindrada){
		this.cilindrada=cilindrada;
	}
	public void setTransmissao(String transmissao){
		this.transmissao=transmissao;
	}
	public void setTracao(String tracao){
		this.tracao=tracao;
	}
	public void setConsumoCidade(double consumoCidade){
		this.consumoCidade=consumoCidade;
	}
	public void setConsumoEstrada(double consumoEstrada){
		this.consumoEstrada=consumoEstrada;
	}
	public void setCo2(double co2){
		this.co2=co2;
	}
	public void setTurbo(boolean turbo){
		this.turbo=turbo;
	}
	public void setData(Data dataRegistro){
		this.dataRegistro=dataRegistro;
	}
	
	public static Veiculo parseVeiculo(String s){
		Veiculo carro=new Veiculo();
		String[] dados=s.split(",");
		carro.setData(Data.parseData(dados[14]));
		carro.setId(Integer.parseInt(dados[0]));
		carro.setMarca(dados[1]);
		carro.setModelo(dados[2]);
		carro.setAno(Integer.parseInt(dados[3]));
		carro.setCategoria(dados[4]);
		carro.setCombustivel(dados[5].split(";"));
		carro.setCilindro(Integer.parseInt(dados[6]));
		carro.setCilindrada(Double.parseDouble(dados[7]));
		carro.setTransmissao(dados[8]);
		carro.setTracao(dados[9]);
		carro.setConsumoCidade(Double.parseDouble(dados[10]));
		carro.setConsumoEstrada(Double.parseDouble(dados[11]));
		carro.setCo2(Double.parseDouble(dados[12]));
		carro.setTurbo(Boolean.parseBoolean(dados[13]));
		return carro;
	}
	
	public String format() {
		String strCombustivel = "[";
		for(int i=0;i<combustivel.length;i++){
			strCombustivel += combustivel[i];
			if(i<combustivel.length-1){
				strCombustivel+=",";
			}
		}
		strCombustivel+="]";
		return String.format(Locale.US,"[%s ## %s ## %s ## %d ## %s ## %s ## %s ## %s ## %s ## %s ## %.2f ## %.2f ## %s ## %s ## %s]",
			getId(), getMarca(), getModelo(), getAno(), getCategoria(),
			strCombustivel, getCilindro(), getCilindrada(), getTransmissao(),
			getTracao(), getConsumoCidade(), getConsumoEstrada(), getCo2(),
			getTurbo(), getData().format());
	}
}

class Data{
	private int ano;
	private int mes;
	private int dia;
	
	public Data(){
	}
	
	public Data(int ano,int mes,int dia){
		this.ano=ano;
		this.mes=mes;
		this.dia=dia;
	}
	
	public int getAno(){
		return ano;
	}
	public int getDia(){
		return dia;
	}
	public int getMes(){
		return mes;
	}
	public void setAno(int ano){
		this.ano=ano;
	}
	public void setMes(int mes){
		this.mes=mes;
	}
	public void setDia(int dia){
		this.dia=dia;
	}
	
	public static Data parseData(String s){
		int dia,mes,ano;
		String[] split= s.split("-");
		ano=Integer.parseInt(split[0]);
		mes=Integer.parseInt(split[1]);
		dia=Integer.parseInt(split[2]);
		return new Data(ano,mes,dia);
	}
	
	public String format(){
		return String.format("%02d/%02d/%04d",dia,mes,ano);
	}
}

class Leitor{
	public static Veiculo[] ler(String caminho){
		Veiculo[] veiculos=new Veiculo[500];
		try{
			File file=new File(caminho);
			Scanner scanner=new Scanner(file);
			if(scanner.hasNextLine()) scanner.nextLine();

			int cont=0;
			while(scanner.hasNextLine()){
				String linha=scanner.nextLine();
				veiculos[cont]=Veiculo.parseVeiculo(linha);
				cont++;
			}
			scanner.close();
		}
		catch (Exception e){
			return new Veiculo[0];
		}
		return veiculos;
	}
	
	public static Veiculo[] ler(){
		return ler("../tmp/veiculos.csv");
	}
}

public class Q4{
	public static void swap(Veiculo[] vetor, int a, int b){
		Veiculo tmp=vetor[a];
		vetor[a]=vetor[b];
		vetor[b]=tmp;
	}
	
	public static Veiculo[] construir(Veiculo[] vetor, int j){
		int tam=j;
		for(int i=tam-1; i>0 && (
			(vetor[i].getCo2() > vetor[(i-1)/2].getCo2()) || 
			(vetor[i].getCo2() == vetor[(i-1)/2].getCo2() && vetor[i].getTransmissao().compareToIgnoreCase(vetor[(i-1)/2].getTransmissao()) > 0)
		); i=(i-1)/2){
			swap(vetor, i, (i-1)/2);
		}
		return vetor;
	}
	
	public static int getMaiorFilho(Veiculo[] vetor, int i, int tam){
		int dir=2*i+2, esq=2*i+1;
		if(dir>=tam) return esq;
		
		if(vetor[esq].getCo2() > vetor[dir].getCo2()) return esq;
		else if(vetor[esq].getCo2() < vetor[dir].getCo2()) return dir;
		else{
			if(vetor[esq].getTransmissao().compareToIgnoreCase(vetor[dir].getTransmissao()) >= 0) return esq;
			else return dir;
		}
	}
	
	public static boolean hasFilho(int i, int tam){
		return (2*i+1) < tam;
	}
	
	public static Veiculo[] reconstruir(Veiculo[] vetor, int tam){
		int i=0;
		while(hasFilho(i, tam)){
			int filho=getMaiorFilho(vetor, i, tam);
			boolean trocar = false;
			
			if(vetor[i].getCo2() < vetor[filho].getCo2()){
				trocar = true;
			} else if(vetor[i].getCo2() == vetor[filho].getCo2()){
				if(vetor[i].getTransmissao().compareToIgnoreCase(vetor[filho].getTransmissao()) < 0){
					trocar = true;
				}
			}
			
			if(trocar){
				swap(vetor, i, filho);
				i=filho;
			} else {
				i=tam;
			}
		}
		return vetor;
	}
	
	public static Veiculo[] heap(Veiculo[] vetor, int n,int k){
		for(int tam=1; tam<=k; tam++){
			vetor=construir(vetor, tam);
		}
        for(int i=k;i<n;i++){
            if(vetor[i].getCo2()<vetor[0].getCo2() || (vetor[i].getCo2()==vetor[0].getCo2() && vetor[i].getTransmissao().compareToIgnoreCase(vetor[0].getTransmissao())<0)){
                swap(vetor,0,i);
                reconstruir(vetor,k);
            }
        }
        int tam=k;
		while(tam>0){
			swap(vetor, 0, --tam);
			vetor=reconstruir(vetor, tam);
		}
		return vetor;
	}
	
	public static void main(String[] args){
		Veiculo[] array=Leitor.ler();
		Scanner sc=new Scanner(System.in);
		Veiculo[] vetor=new Veiculo[500];
		int j=0;
		
		int numeroId=sc.nextInt();
		while(numeroId!=-1){
			for(int i=0; i<array.length; i++){
				if(array[i] != null && array[i].getId()==numeroId){
					vetor[j]=array[i];
					i=array.length;
					j++;
				}
			}
			numeroId=sc.nextInt();
		}
		sc.close();
		
		Veiculo[] fim=new Veiculo[j];
		for(int i=0; i<j; i++){
			fim[i]=vetor[i];	
		}
		
		Veiculo[] a=heap(fim, j,10);
		for(int i=0; i<10; i++){
			System.out.println(a[i].format());
		}
	}
}