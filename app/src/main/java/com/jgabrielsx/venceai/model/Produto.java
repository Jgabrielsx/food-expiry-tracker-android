package com.jgabrielsx.venceai.model;

public class Produto {
    private int id;
    private String nome;
    private String codigoBarras;
    private long dataValidade;

    public Produto(String nome, String codigoBarras, long dataValidade){
        this.nome=nome;
        this.codigoBarras=codigoBarras;
        this.dataValidade=dataValidade;
    }
    public int getId (){ return id;}
    public void setId (int id){this.id = id;}

    public String getNome(){ return nome;}
    public void setNome (String nome){this.nome=nome;}

    public String getCodigoBarras(){return codigoBarras;}
    public void setCodigoBarras(String codigoBarras){this.codigoBarras=codigoBarras;}

    public long getDataValidade (){return dataValidade;}
    public void setDataValidade (long dataValidade){this.dataValidade=dataValidade;}
}
