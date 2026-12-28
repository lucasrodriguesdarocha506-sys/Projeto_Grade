package main;

public class Main{
	public static void main(String[] args){
		System.out.println("Hello World!");
		Periodo[] periodo = new Periodo[1];
		periodo[0] = new Periodo(1,1);
		periodo[0].materia[0] = new Materia("ICP-136","IPD",9.0);
		periodo[0].materia[0].qtd_prova = 1;
		periodo[0].materia[0].set_provas();
		periodo[0].materia[0].prova[0] = new Atividade("P1",10,1);
		periodo[0].materia[0].prova[0].qtd_questao = 1;
		periodo[0].materia[0].prova[0].set_questoes();
		periodo[0].materia[0].prova[0].questao[0] = new Questao("p1q1",1.0, "quanto é 1+1?", "uma reta com pontos ABC, AB = 1, BC = 1, AC =?", 2.5,1.0 );
		periodo[0].materia[0].qtd_ed =1;
		periodo[0].materia[0].set_ed();
		periodo[0].materia[0].ed[0] = new  Atividade("ed1",10,1);
		periodo[0].materia[0].ed[0].qtd_questao = 1;
		periodo[0].materia[0].ed[0].set_questoes();
		periodo[0].materia[0].ed[0].questao[0] = new Questao("ed1q1",1.0,"quanto é 2+2?","",10,2);

		periodo[0].exibe_periodo();
		System.out.println("\n\nMateria:");

		periodo[0].materia[0].exibe_materia();
		System.out.println("\n\n" + periodo[0].materia[0].prova[0].nome);

		periodo[0].materia[0].prova[0].exibe_atividade();
	
	}



}
