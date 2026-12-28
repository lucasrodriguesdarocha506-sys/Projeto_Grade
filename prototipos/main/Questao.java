package main;

public class Questao{
	// os dados padroes serao preenchidos por metodos internos
	// ja os outros serao opcoes da Main
	public String id;  //l[x]q[y]
        public double numero; //ex:2.1 = 2 letra a
        public int acertou; //  //boolean + 2 = meio certo
        public double peso;
        public double valor;
        public String conteudo; //
        public String comentarios; //
        public String comentprof; //
        public String resposta;	//
        public String gabarito; //
	public String enunciado;
	public String detalhes; //em caso de um enunciado + figura, por ex

	public Questao(String id,double numero,
		String enunciado, String detalhes,
		 double valor,double peso){
		//somente os dados essenciais,o resto
		//sera por metodos setu

		this.id = id;
		this.numero = numero;
		this.enunciado = enunciado;
		this.detalhes = detalhes;
		this.valor = valor;
		this.peso = peso;
		//somente dados que nao sao instancias do aluno
	}
	public void exibe_questao(){
		System.out.println("Questao " +
		this.numero + ")" +
		this.enunciado + "(" + this.valor + " pts):");
		System.out.println(this.detalhes);
		//Questao n) enunciadob(v pts):
		// detalhes,em caso de enunciado + figura,por ex
		
		// melhor separar em com e sem esses dados
		
		//conteudo: conteudo | peso: peso
		// acertou: acertou
		// resposta: resposta
		// gabarito: gabarito
		// comentarios do professor
		//comentarios pessoais
	}

	public void exibe_resposta(){
		exibe_questao();
		System.out.println("Conteudo: " + this.conteudo
		+ " | Peso: " + peso);
		if (acertou == 0){
			if (acertou  == 2){
				System.out.println("Meio certo");
			}
			else{
				System.out.println("Acertou");
			}
		}
		else{
			System.out.println("Errou");
		}
		System.out.println("Resposta do aluno: ");
		System.out.println(resposta);
		System.out.println("Gabarito: ");
		System.out.println(gabarito);
		System.out.println("Comentarios do professor: ");
		System.out.println(comentprof);
		System.out.println("Comentarios do aluno: ");

	}
	//como so id e numero nao precisam ser 
	//alterados, melhor deixar so esses privados
	/*
	public void set_acertou(int acertou){
		this.acertou = acertou;
	}
	public void set_conteudo(String conteudo){
		this.conteudo = conteudo;
	}
	public void set_comentario(String comentario){
		this.comentario = comentario;
	}
	public void set_comentprof(String comentprof){
		this.comentprof = comentprof;
	}
	public void set_resposta(String resposta){
		this.resposta = resposta;
	}
	public void set_gabarito(String gabarito){
		this.gabarito = gabarito;
	}

	public void set_id(String id){
		this.id = id;
	}
	public void set_numero(double numero){
		this.numero = numero;
	}


	public void set_enunciado(String enunciado){
		this.enunciado = enunciado;
	}
	public void set_detalhes(String detalhes){
		this.detalhes = detalhes;
	}
	public void set_valor(double valor){
		this.valor = valor;
	}
	public void set_peso(double peso){
		this.peso = peso;
	}


	public String get_id(){
		return this.id;
	}
	public double get_numero(){
		return this.numero;
	}
	public String get_enunciado(){
		return this.enunciado;
	}
	public String get_detalhes(){
		return this.detalhes;
	}
	public double get_valor(){
		return this.valor;
	}
	public double get_peso(){
		return this.peso;
	}
	public int get_acertou(){
		return this.acertou;
	}
	public String get_conteudo(){
		return this.conteudo;
	}
	public String get_comentario(){
		return this.comentario;
	}
	public String get_comentprof(){
		return this.comentprof
	}
	public String get_resposta(){
		return this.resposta;
	}
	public String get_gabarito(){
		return this.gabarito;
	}
	*/


}
