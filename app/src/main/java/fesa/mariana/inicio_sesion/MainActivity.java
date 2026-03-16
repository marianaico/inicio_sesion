package fesa.mariana.inicio_sesion;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editTextUsuario;
    EditText editTextContrasena;
    SesionService sesionService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //enlazar controles con la vista
        editTextUsuario=findViewById(R.id.editTextUsuario);
        editTextContrasena=findViewById(R.id.editTextContrasena);
        sesionService = new SesionService();
    }
    public void iniciarSesion(View view){
        String usuario;
        String contrasena;

        usuario=editTextUsuario.getText().toString();
        contrasena=editTextContrasena.getText().toString();
        if(usuario.equals("mariana.belem12.91@gmail.com")  && contrasena.equals("123456")){
            Toast.makeText( this,"Bienvenido", Toast.LENGTH_LONG).show();
        }
    }
    public void iniciarSesion2(View view){
        String usuario;
        String contrasena;

        TokenModel tokenModel = sesionService.iniciarsesion(new InicioDeSesionModel(usuario,contrasena));
        if(tokenModel==null){
            Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_LONG).show();
        }else {
            Toast.makeText(this, "Bienvenido, te has logueado", Toast.LENGTH_LONG).show();
        }
    }
}