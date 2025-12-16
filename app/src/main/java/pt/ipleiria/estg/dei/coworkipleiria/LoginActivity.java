package pt.ipleiria.estg.dei.coworkipleiria;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONException;
import org.json.JSONObject;

public class LoginActivity extends AppCompatActivity {
    public static final String TODOS_OS_CAMPOS = "Prenncha todos os campos";
    public static final String BEM_SUCEDIDO = "Login bem sucedido!";
    public static final String CREDENCIAIS_INVÁLIDAS = "Credenciais inválidas";
    public static final String RESPOSTA_VERIFIQUE = "Erro na Resposta! Verifique!";
    public static final String CONEXÃO_VERIFIQUE = "Erro de Conexão! Verifique!";
    private EditText etUsername, etPassword;
    private Button btnLogin;
    private TextView tvError;

    @Override
    protected void onPostCreate(@Nullable Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);//fiz no Generate (Override....), chamei lá
        setContentView(R.layout.activity_login); //aqui eu chamo o layout que criei

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvError = findViewById(R.id.tvError);

        //agora, dar ação ao raio do botão através de um listener, quando clicar.
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                tvError.setText(TODOS_OS_CAMPOS);
                tvError.setVisibility(View.VISIBLE);
                return;
            }

            String url = ApiManager.getInstance(this).getBaseUrl() + "/login";
            JSONObject jsonBody = new JSONObject();
            try {
                jsonBody.put("username", username);
                jsonBody.put("password", password);
            } catch (Exception e) {
                e.printStackTrace();
            }
            JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, jsonBody,
                    response -> {
                        try {
                            if (response.getBoolean("success")) {
                                String token = response.getString("token");

                                ApiManager.authToken = token;
                                ApiManager.username = username;

                                Toast.makeText(LoginActivity.this, BEM_SUCEDIDO, Toast.LENGTH_SHORT).show();

                                startActivity(new Intent(LoginActivity.this, DashboardActivity.class));
                                finish();
                            } else {
                                tvError.setText(CREDENCIAIS_INVÁLIDAS);
                                tvError.setVisibility(View.VISIBLE);
                            }
                        } catch (Exception e) {
                            tvError.setText(RESPOSTA_VERIFIQUE);
                            tvError.setVisibility(View.VISIBLE);
                        }
                    },
                    error -> {
                        tvError.setText(CONEXÃO_VERIFIQUE);
                        tvError.setVisibility(View.VISIBLE);
                    });
            ApiManager.getInstance(this).addToRequestQueue(request);

        });


    }
}
