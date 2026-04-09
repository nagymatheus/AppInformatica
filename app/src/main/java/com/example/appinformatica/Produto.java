package com.example.appinformatica;

import android.os.Parcel;
import android.os.Parcelable;

public class Produto implements Parcelable {
    private String nome;
    private double preco;
    private int imagemResId;

    public Produto(String nome, double preco, int imagemResId) {
        this.nome = nome;
        this.preco = preco;
        this.imagemResId = imagemResId;
    }

    protected Produto(Parcel in) {
        nome = in.readString();
        preco = in.readDouble();
        imagemResId = in.readInt();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(nome);
        dest.writeDouble(preco);
        dest.writeInt(imagemResId);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Produto> CREATOR = new Creator<Produto>() {
        @Override
        public Produto createFromParcel(Parcel in) {
            return new Produto(in);
        }

        @Override
        public Produto[] newArray(int size) {
            return new Produto[size];
        }
    };

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getImagemResId() {
        return imagemResId;
    }
}