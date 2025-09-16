package co.gov.dane.interpretacindireccionesdane;

import android.app.AlertDialog;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import co.gov.dane.interpretacindireccionesdane.databinding.ActivityMainBinding;
import co.gov.dane.interpretacindireccionesdane.interfaces.addressRequest;
import co.gov.dane.interpretacindireccionesdane.interfaces.addressResponse;
import co.gov.dane.interpretacindireccionesdane.normalizador.*;
import co.gov.dane.interpretacindireccionesdane.services.iaService;

import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;
    private GeneradorSugerencias generadorSugerencias = new GeneradorSugerencias();
    Normalizador norma = new Normalizador();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        appBarConfiguration = new AppBarConfiguration.Builder(navController.getGraph()).build();
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);

        AutoCompleteTextView textInputEditText = findViewById(R.id.textInputEditText);

        textInputEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String inputText = s.toString();
                Direccion salida = norma.normalizarDireccion(inputText);
                List<String> sugerencias = generadorSugerencias.generarSugerencias(salida, salida.getPosicion());
                ArrayAdapter<String> adapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_dropdown_item_1line, sugerencias);
                textInputEditText.setAdapter(adapter);
                adapter.notifyDataSetChanged();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });



        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Acción cuando el botón es presionado

                String inputText = textInputEditText.getText().toString();

                Normalizador norma = new Normalizador();
                Direccion salida = norma.normalizarDireccion(inputText);
                GeneradorSugerencias gn = new GeneradorSugerencias();
                System.out.println("Salida: " + salida.getDireccionNormalizada());

                gn.imprimirSugerencias(gn.generarSugerencias(salida, salida.getPosicion()));
                System.out.println("objeto completo :::" + salida.toString());
                // Crear y mostrar el AlertDialog
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Estadarización");
                builder.setMessage("Procesado: \n" + salida.resultado());
                builder.setPositiveButton("OK", null);
                AlertDialog dialog = builder.create();
                dialog.show();

                Toast.makeText(MainActivity.this, "Botón presionado" +inputText + salida.toString(), Toast.LENGTH_SHORT).show();



               /* Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAnchorView(R.id.fab)
                        .setAction("Action", null).show();*/
            }
        });

        binding.fabIa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String inputText = textInputEditText.getText().toString();

                iaService iaService = new iaService(MainActivity.this);

                iaService.sendPostRequest(new addressRequest(inputText), addressResponse.class, new iaService.IaCallback<addressResponse>() {
                    @Override
                    public void onSuccess(addressResponse response) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                        builder.setTitle("Estadarización");
                        builder.setMessage("Procesado: \n" + response.toString());
                        builder.setPositiveButton("OK", null);
                        AlertDialog dialog = builder.create();
                        dialog.show();
                    }

                    @Override
                    public void onError(String errorMessage) {

                    }
                });
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }
}