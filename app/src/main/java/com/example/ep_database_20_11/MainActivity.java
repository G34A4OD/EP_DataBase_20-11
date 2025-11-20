package com.example.ep_database_20_11;

import android.os.Bundle;
import android.os.StrictMode;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {


    ListView listView;
    ArrayList<Empresa> listaEmpresa = new ArrayList<>();
    String apiURL = "http://apijobs.somee.com/api/Empresas";
    EditText txtEmpresa, txtNombre, txtTelefono, txtContacto, txtAbreviatura,
                txtDomicilio, txtObservaciones;
    Button btnAgregar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());

        listView = findViewById(R.id.listViewEmpresas);

        txtEmpresa = findViewById(R.id.txtEmpresa);
        txtNombre = findViewById(R.id.txtNombre);
        txtTelefono = findViewById(R.id.txtTelefono);
        txtContacto = findViewById(R.id.txtContacto);
        txtAbreviatura = findViewById(R.id.txtAbreviatura);
        txtDomicilio = findViewById(R.id.txtDomicilio);
        txtObservaciones = findViewById(R.id.txtObservaciones);

        btnAgregar.setOnClickListener(v -> agregarEmpresa ());
        cargarEmpresa();
    }


    private void cargarEmpresa() {
        try {
            URL url = new URL(apiURL);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder respuesta = new StringBuilder();
            String linea;

            while ((linea = reader.readLine()) != null) {
                respuesta.append(linea);
            }

            JSONArray array = new JSONArray(respuesta.toString());
            listaEmpresa.clear();

            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);

                Empresa e = new Empresa();
                e.setIdEmpresa(obj.optInt("idProducto", 0));
                e.setIdSucursal(obj.optInt("idSucursal", 0));
                e.setNombre(obj.optString("Nombre", "Sin nombre"));
                e.setTelefonos(obj.optInt("Telefono", 0));
                e.setDomicilio(obj.optString("Domicilio", "ND"));
                e.setContacto(obj.optString("Contacto", "ND"));
                e.setObservaciones(obj.optString("Observaciones", "ND"));
                e.setAbreviatura(obj.optString("Abreviatura", "ND"));

                listaEmpresa.add(e);
            }

            EmpresaAdapter adapter = new EmpresaAdapter(this, listaEmpresa);
            listView.setAdapter(adapter);

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error al cargar: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void agregarEmpresa() {
        try {
            URL url = new URL(apiURL);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            con.setDoOutput(true);

            JSONObject nuevo = new JSONObject();
            nuevo.put("idEmpresa", 1);
            nuevo.put("producto1", txtProducto.getText().toString());
            nuevo.put("precio", Double.parseDouble(txtPrecio.getText().toString()));
            nuevo.put("unidadMedida", txtUnidad.getText().toString());
            nuevo.put("categoria", txtCategoria.getText().toString());

            con.getOutputStream().write(nuevo.toString().getBytes("UTF-8"));

            int respuesta = con.getResponseCode();
            if (respuesta == HttpURLConnection.HTTP_OK || respuesta == HttpURLConnection.HTTP_CREATED) {
                Toast.makeText(this, "Producto agregado", Toast.LENGTH_SHORT).show();

                txtProducto.setText("");
                txtPrecio.setText("");
                txtUnidad.setText("");
                txtCategoria.setText("");

                listaProductos.clear();
                cargarProductos();
            } else {
                Toast.makeText(this, "Error al agregar: " + respuesta, Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}