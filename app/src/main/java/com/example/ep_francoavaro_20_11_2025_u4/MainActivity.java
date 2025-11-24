package com.example.ep_francoavaro_20_11_2025_u4;

import android.os.Bundle;
import android.os.StrictMode;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText edtNombreEmpresa, edtTelefonosEmpresa, edtDomicilioEmpresa, edtObservacionesEmpresa, edtContactoEmpresa, edtAbreviaturaEmpresa;
    Button btnGuardarProducto;
    ListView lvEmpresas;
    DBHelper db;
    ArrayList<Empresa> listaEmpresas;
    String apiUrl = "http://apijobs.somee.com/api/Empresas";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());

        btnGuardarProducto = findViewById(R.id.btnGuardarProducto);
        edtNombreEmpresa = findViewById(R.id.edtEmpresa);
        edtTelefonosEmpresa = findViewById(R.id.edtTelefonos);
        edtDomicilioEmpresa = findViewById(R.id.edtDomicilio);
        edtObservacionesEmpresa = findViewById(R.id.edtObservaciones);
        edtContactoEmpresa = findViewById(R.id.edtContacto);
        edtAbreviaturaEmpresa = findViewById(R.id.edtAbreviatura);
        lvEmpresas = findViewById(R.id.lvEmpresas);

        db = new DBHelper(this);
        listaEmpresas = new ArrayList<>();

        sincronizarPendientes();
        cargarEmpresas();

        btnGuardarProducto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                agregarEmpresa();
            }
        });
    }

    private void sincronizarPendientes() {
        ArrayList<Empresa> pendientes = db.obtenerPendientes();
        if(pendientes.size() > 0) {
            Toast.makeText(this, "Sincronizando " + pendientes.size() + " pendientes...", Toast.LENGTH_SHORT).show();
            for(Empresa e : pendientes) {
                if(enviarApi(e)) {
                    db.marcarComoSincronizado(e.getId(), 0);
                }
            }
        }
    }

    private void cargarEmpresas() {
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            con.setConnectTimeout(2000);

            BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder respuesta = new StringBuilder();
            String linea;
            while ((linea = reader.readLine()) != null) {
                respuesta.append(linea);
            }

            JSONArray array = new JSONArray(respuesta.toString());
            listaEmpresas.clear();

            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                Empresa e = new Empresa();
                e.setId_remoto(obj.optInt("IdEmpresa", 0));
                e.setNombre(obj.optString("Nombre", "ND"));
                e.setTelefonos(obj.optString("Telefonos", ""));
                e.setDomicilio(obj.optString("Domicilio", ""));
                e.setObservaciones(obj.optString("Observaciones", ""));
                e.setContacto(obj.optString("Contacto", ""));
                e.setAbreviatura(obj.optString("Abreviatura", ""));
                e.setEstado(1);
                listaEmpresas.add(e);
            }

            EmpresaAdapter adapter = new EmpresaAdapter(this, listaEmpresas);
            lvEmpresas.setAdapter(adapter);

        } catch (Exception e) {
            Toast.makeText(this, "Modo Offline", Toast.LENGTH_SHORT).show();
            listaEmpresas = db.obtenerEmpresas();
            EmpresaAdapter adapter = new EmpresaAdapter(this, listaEmpresas);
            lvEmpresas.setAdapter(adapter);
        }
    }

    private boolean enviarApi(Empresa nuevaEmpresa) {
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            con.setDoOutput(true);

            JSONObject json = new JSONObject();
            json.put("IdEmpresa", 0);
            json.put("Nombre", nuevaEmpresa.getNombre());
            json.put("Telefonos", nuevaEmpresa.getTelefonos());
            json.put("Domicilio", nuevaEmpresa.getDomicilio());
            json.put("Observaciones", nuevaEmpresa.getObservaciones());
            json.put("Contacto", nuevaEmpresa.getContacto());
            json.put("Abreviatura", nuevaEmpresa.getAbreviatura());

            try (OutputStream os = con.getOutputStream()) {
                byte[] input = json.toString().getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int responseCode = con.getResponseCode();
            return (responseCode == HttpURLConnection.HTTP_OK || responseCode == HttpURLConnection.HTTP_CREATED);
        } catch (Exception e) {
            return false;
        }
    }

    private void agregarEmpresa() {
        Empresa nuevaEmpresa = new Empresa();
        nuevaEmpresa.setNombre(edtNombreEmpresa.getText().toString());
        nuevaEmpresa.setTelefonos(edtTelefonosEmpresa.getText().toString());
        nuevaEmpresa.setDomicilio(edtDomicilioEmpresa.getText().toString());
        nuevaEmpresa.setObservaciones(edtObservacionesEmpresa.getText().toString());
        nuevaEmpresa.setContacto(edtContactoEmpresa.getText().toString());
        nuevaEmpresa.setAbreviatura(edtAbreviaturaEmpresa.getText().toString());

        if (enviarApi(nuevaEmpresa)) {
            Toast.makeText(this, "Guardado en Nube", Toast.LENGTH_SHORT).show();
            nuevaEmpresa.setEstado(1);
            nuevaEmpresa.setId_remoto(0);
        } else {
            Toast.makeText(this, "Guardado Local (Offline)", Toast.LENGTH_SHORT).show();
            nuevaEmpresa.setEstado(0);
        }

        db.insertarEmpresa(nuevaEmpresa);
        limpiarCampos();
        cargarEmpresas();
    }

    private void limpiarCampos() {
        edtNombreEmpresa.setText("");
        edtTelefonosEmpresa.setText("");
        edtDomicilioEmpresa.setText("");
        edtObservacionesEmpresa.setText("");
        edtContactoEmpresa.setText("");
        edtAbreviaturaEmpresa.setText("");
    }
}