package main;
import java.util.Scanner;
public class Materia{
	// os dados padrao serao instanciados internamente
	// os outros dados serao na Main
     	public String id;
        public String nome;
        public Atividade[] prova;
	public Atividade[] ed;
	public Atividade pf;
	public int qtd_prova;
	public int qtd_ed;
        public double media;
	public String tipo_media;
        public double meta;

	public Materia(String id,String nome,double meta){
		this.id = id;
		this.nome = nome;
		// somente o que não é instancia do aluno
	}
	//melhor que as entradas Scanner sejam feitas na Main


	public void exibe_atividades(Atividade atividade[]){
		if (atividade.length >1){
			System.out.print("[");
			for (int i = 0; i < atividade.length; i++){
				if (i + 1 == atividade.length){
					System.out.println(atividade[i+1].nome + "]");
				}
				else{
					System.out.print(atividade[i].nome + " ,");
				}
			}
		}
		else{
			if(atividade.length == 0){
				System.out.println("[]");
			}
			else{
				System.out.println("[" + atividade[0].nome + "]");
			}
		}
	}
	public void exibe_materia(){
		System.out.print("Nome: " + this.nome);
		System.out.println("\tid: " + this.id);
		System.out.print("Provas: ");
		exibe_atividades(this.prova);
		System.out.print("EDs: ");
		exibe_atividades(this.ed);
		if (pf != null){
			System.out.println("PF: " + this.pf);
		}
		System.out.println("Media: " + this.media);
		System.out.println("Calculo para media: " + this.tipo_media);
		System.out.println("Meta para a media: " + this.meta);

	/*
	Nome: nome id:id
	Provas: prova[prova[0-i].nome]
	EDs: ed[ed[0-i].nome]
	pf: pf(se houver)
	Media: media
	Calculo da media: tipo_media
	Meta para a media: meta
	*/
	}
	public void set_provas(){
		this.prova = new Atividade[this.qtd_prova];
	}
	public void set_ed(){
		this.ed = new Atividade[this.qtd_ed];
	}
}
