package com.jgabrielsx.venceai;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.jgabrielsx.venceai.model.Produto;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class CadastroActivity extends AppCompatActivity {

    private EditText edtNomeProduto, edtCodigoBarras, edtDataValidade;
    private Button btnSalvar;
    private long dataValidadeSelecionada = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        edtNomeProduto = findViewById(R.id.edtNomeProduto);
        edtCodigoBarras = findViewById(R.id.edtCodigoBarras);
        edtDataValidade = findViewById(R.id.edtDataValidade);
        btnSalvar = findViewById(R.id.btnSalvar);

        edtDataValidade.setOnClickListener(v -> abrirCalendario());
        btnSalvar.setOnClickListener(v -> salvarProduto());
    }

    private void abrirCalendario() {
        Calendar calendario = Calendar.getInstance();

        DatePickerDialog datePicker = new DatePickerDialog(
                this,
                (view, ano, mes, dia) -> {
                    Calendar dataEscolhida = Calendar.getInstance();
                    dataEscolhida.set(ano, mes, dia, 0, 0, 0);
                    dataValidadeSelecionada = dataEscolhida.getTimeInMillis();

                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", new Locale("pt", "BR"));
                    edtDataValidade.setText(sdf.format(dataEscolhida.getTime()));
                },
                calendario.get(Calendar.YEAR),
                calendario.get(Calendar.MONTH),
                calendario.get(Calendar.DAY_OF_MONTH)
        );
        datePicker.show();
    }

    private void salvarProduto() {
        String nome = edtNomeProduto.getText().toString().trim();
        String codigo = edtCodigoBarras.getText().toString().trim();

        if (nome.isEmpty() || dataValidadeSelecionada == 0) {
            Toast.makeText(this, "Preencha o nome e a validade!", Toast.LENGTH_SHORT).show();
            return;
        }

        Produto novoProduto = new Produto(nome, codigo, dataValidadeSelecionada);

        // Em seguida vamos conectar o banco Room aqui para salvar de verdade
        Toast.makeText(this, "Produto salvo: " + novoProduto.getNome(), Toast.LENGTH_SHORT).show();
        finish();
    }
}

