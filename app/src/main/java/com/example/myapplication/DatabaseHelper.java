package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "metalurgica.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_USUARIO = "usuario";
    private static final String COL_ID_USUARIO = "id";
    private static final String COL_NOME_COMPLETO = "nome_completo";
    private static final String COL_LOGIN = "login";
    private static final String COL_SENHA = "senha";
    private static final String COL_NIVEL = "nivel";

    private static final String TABLE_PRODUTO = "produto";
    private static final String COL_ID_PRODUTO = "id";
    private static final String COL_NOME = "nome";
    private static final String COL_CATEGORIA = "categoria";
    private static final String COL_QUANTIDADE = "quantidade";
    private static final String COL_IMAGEM = "imagem_uri";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String criarUsuario = "CREATE TABLE " + TABLE_USUARIO + " (" +
                COL_ID_USUARIO + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NOME_COMPLETO + " TEXT, " +
                COL_LOGIN + " TEXT UNIQUE, " +
                COL_SENHA + " TEXT, " +
                COL_NIVEL + " INTEGER)";

        String criarProduto = "CREATE TABLE " + TABLE_PRODUTO + " (" +
                COL_ID_PRODUTO + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NOME + " TEXT, " +
                COL_CATEGORIA + " TEXT, " +
                COL_QUANTIDADE + " INTEGER, " +
                COL_IMAGEM + " TEXT)";

        db.execSQL(criarUsuario);
        db.execSQL(criarProduto);

        // Usuário padrão admin
        ContentValues cv = new ContentValues();
        cv.put(COL_NOME_COMPLETO, "Administrador");
        cv.put(COL_LOGIN, "admin");
        cv.put(COL_SENHA, "1234");
        cv.put(COL_NIVEL, 1);
        db.insert(TABLE_USUARIO, null, cv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USUARIO);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUTO);
        onCreate(db);
    }


    public boolean verificarLogin(String login, String senha) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT " + COL_NIVEL + " FROM " + TABLE_USUARIO +
                " WHERE " + COL_LOGIN + "=? AND " + COL_SENHA + "=?", new String[]{login, senha});
        if (c.moveToFirst()) {
            UsuarioAtual.nivelAcesso = c.getInt(0);
            UsuarioAtual.loginAtual = login;
            c.close();
            return true;
        }
        c.close();
        return false;
    }

    public boolean inserirUsuario(String nome, String login, String senha, int nivel) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NOME_COMPLETO, nome);
        cv.put(COL_LOGIN, login);
        cv.put(COL_SENHA, senha);
        cv.put(COL_NIVEL, nivel);
        return db.insert(TABLE_USUARIO, null, cv) != -1;
    }


    public boolean inserirProduto(String nome, String categoria, int quantidade, String imagemUri) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NOME, nome);
        cv.put(COL_CATEGORIA, categoria);
        cv.put(COL_QUANTIDADE, quantidade);
        cv.put(COL_IMAGEM, imagemUri);
        return db.insert(TABLE_PRODUTO, null, cv) != -1;
    }

    public ArrayList<Produto> getTodosProdutos() {
        ArrayList<Produto> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_PRODUTO, null);

        if (c.moveToFirst()) {
            do {
                int id = c.getInt(c.getColumnIndexOrThrow(COL_ID_PRODUTO));
                String nome = c.getString(c.getColumnIndexOrThrow(COL_NOME));
                String cat = c.getString(c.getColumnIndexOrThrow(COL_CATEGORIA));
                int qtd = c.getInt(c.getColumnIndexOrThrow(COL_QUANTIDADE));
                String img = c.getString(c.getColumnIndexOrThrow(COL_IMAGEM));

                Produto p = new Produto(nome, cat, qtd, img);
                p.setId(id);
                lista.add(p);
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    public boolean atualizarQuantidade(int idProduto, int novaQuantidade) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_QUANTIDADE, novaQuantidade);
        int rows = db.update(TABLE_PRODUTO, cv, COL_ID_PRODUTO + "=?", new String[]{String.valueOf(idProduto)});
        return rows > 0;
    }
}