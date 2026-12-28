package main;
import java.util.Scanner;

public class Atividade{ 
        public String nome; // ex: p1, ed3 etc
        public Questao[] questao;
	public int qtd_questao;
        public double valor;
        public double peso;
        public double nota;
        public String conteudo;
        public int dia; //mais facil de alterar assim
        public int mes;

	public Atividade(String nome,double valor,double peso){

		this.nome = nome;
		this.valor = valor;
		this.peso = peso;
		//somente o que nao é instancia do aluno
		//questoes a parte pois pode se saber a data antes
	}

	//set_lista deve ficar na Main
	private void exibe(){ 
		System.out.println(nome + "\t\t " + "\t[" + nota + "/" + valor + "]");
		System.out.println("Conteudo: " + conteudo + "\t[peso: " + peso + "]");
		System.out.println(dia + "/" + mes + "\n");
	}
	public void exibe_atividade(){
		exibe();
		for(int i = 0;i < questao.length;i++){
			this.questao[i].exibe_questao();
		}

	/*
	Nome                   [nota/valor]
	conteudo: conteudo     [peso: peso]
	dia/mes


	questao 1  versao com detalhes x sem

	questao 2

	...
	questao n




	*/
	};
	public void exibe_respondida(){
		exibe();
		for(int i = 0; i < questao.length; i++){
			this.questao[i].exibe_resposta();
		}

	}
	public void set_questoes(){
		this.questao = new Questao[qtd_questao];
	}
	//melhor deixar so dois itens privados

	/*
	public void set_conteudo(String conteudo){
		this.conteudo = conteudo;

	}
	public void set_dia(int dia){
		this.dia = dia
	}
	public void set_mes(int mes){
		this.mes = mes;
	}
	*/



}
