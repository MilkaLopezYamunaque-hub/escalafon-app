package pe.escalafon.app;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Insets;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.window.OnBackInvokedDispatcher;

public class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
                Uri u = r.getUrl();
                if ("file".equals(u.getScheme())) return false;
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, u));
                } catch (ActivityNotFoundException e) {
                    // No hay navegador instalado: el enlace no se abre, pero la app sigue.
                }
                return true;
            }
        });
        setContentView(conBarrasDelSistema(web));
        // Con targetSdk 36, Android 16 ya no llama a onBackPressed.
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(
                    OnBackInvokedDispatcher.PRIORITY_DEFAULT, this::atras);
        }
        if (savedInstanceState != null) web.restoreState(savedInstanceState);
        else web.loadUrl("file:///android_asset/index.html");
    }

    /** Desde Android 15 la app se dibuja detrás de las barras del sistema: se reserva ese espacio. */
    private View conBarrasDelSistema(WebView contenido) {
        LinearLayout caja = new LinearLayout(this);
        caja.setOrientation(LinearLayout.VERTICAL);
        caja.setBackgroundColor(getColor(R.color.paper));
        View arriba = new View(this);
        arriba.setBackgroundColor(getColor(R.color.ic_bg));
        View abajo = new View(this);
        int ancho = LinearLayout.LayoutParams.MATCH_PARENT;
        caja.addView(arriba, new LinearLayout.LayoutParams(ancho, 0));
        caja.addView(contenido, new LinearLayout.LayoutParams(ancho, 0, 1));
        caja.addView(abajo, new LinearLayout.LayoutParams(ancho, 0));
        if (Build.VERSION.SDK_INT >= 30) {
            caja.setOnApplyWindowInsetsListener((v, insets) -> {
                Insets b = insets.getInsets(WindowInsets.Type.systemBars()
                        | WindowInsets.Type.displayCutout() | WindowInsets.Type.ime());
                v.setPadding(b.left, 0, b.right, 0);
                alto(arriba, b.top);
                alto(abajo, b.bottom);
                return WindowInsets.CONSUMED;
            });
        }
        return caja;
    }

    private static void alto(View v, int px) {
        v.getLayoutParams().height = px;
        v.requestLayout();
    }

    private void atras() {
        web.evaluateJavascript("!!(window.escalafonBack && window.escalafonBack())", r -> {
            if (!"true".equals(r)) finish();
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle out) { super.onSaveInstanceState(out); web.saveState(out); }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() { atras(); }
}
