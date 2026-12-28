package main;


public class Periodo{
	public int numero;
        public Materia[] materia;
	public int qtd_materia;
        public double cr;
        public double meta;

	public Periodo(int numero,int qtd_materia){
		this.numero = numero;
		this.qtd_materia = qtd_materia;
		this.materia = new Materia[qtd_materia];
	}
	public void exibe_materias(){
		if(this.materia.length >1){
			System.out.print("Materias:[");
			for(int i = 0; i < this.materia.length; i++){
				if(i +1 == materia.length){
					System.out.println(this.materia[i+1].nome + "]");

				}
				else{
					System.out.print(this.materia[i].nome + " ,");
				}
			}
		}
		else{
			if(this.materia.length == 0){
				System.out.println("[]");
			}
			else{
				System.out.println("[" +this.materia[0].nome + "]");
			}
		}
	}
	public void exibe_periodo(){
	System.out.println(numero + " Periodo");
	exibe_materias();
	System.out.println("CR: " + cr);
	System.out.println("Meta para o CR: " + meta);

	/*
	numero Periodo
	Materias: [materia[0-i].nome]
	CR: cr
	Meta para o CR:meta
	*/
	}
	
}
