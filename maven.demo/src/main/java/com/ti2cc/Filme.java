package com.ti2cc;

public class Filme {
	private int numero;
	private String titulo;
	private String genero;
	private int ano;
	
	public Filme() {
	    this.numero = -1;        
	    this.titulo = "";          
	    this.genero = "";       
	    this.ano = 0;     
	}
	
	public Filme(int numero, String titulo, String genero, int ano) {
		this.numero = numero;
		this.titulo = titulo;
		this.genero = genero;
		this.ano = ano;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	@Override
	public String toString() {
		return "Filme [numero=" + numero + ", titulo=" + titulo + ", genero=" + genero + ", ano=" + ano + "]";
	}	
}