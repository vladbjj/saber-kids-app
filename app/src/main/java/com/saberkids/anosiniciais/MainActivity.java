package com.saberkids.anosiniciais;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.appopen.AppOpenAd;

import java.util.Locale;

public class MainActivity extends AppCompatActivity implements TextToSpeech.OnInitListener {

    private WebView mWebView;
    private TextToSpeech mTTS;
    private boolean isTtsReady = false;

    // ID de teste oficial do Google AdMob para App Open Ads
    private static final String ADMOB_APP_OPEN_TEST_ID = "ca-app-pub-3940256099942544/9257390708";
    private AppOpenAd appOpenAd;
    private boolean isAdLoading = false;

    public class AndroidTTSBridge {
        @JavascriptInterface
        public void speak(String text) {
            if (isTtsReady && mTTS != null && text != null && !text.isEmpty()) {
                mTTS.speak(text, TextToSpeech.QUEUE_FLUSH, null, "SABER_KIDS_TTS");
            }
        }

        @JavascriptInterface
        public void stop() {
            if (isTtsReady && mTTS != null) {
                mTTS.stop();
            }
        }
    }

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Inicializar Text to Speech Nativo em Português
        mTTS = new TextToSpeech(this, this);

        // 2. Conformidade com a Política de Famílias da Google Play (Crianças / Educação)
        // Configura anúncios para classificação infantil 'G' e COPPA compliant (Child-directed)
        RequestConfiguration requestConfig = new RequestConfiguration.Builder()
                .setTagForChildDirectedTreatment(RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE)
                .setMaxAdContentRating(RequestConfiguration.MAX_AD_CONTENT_RATING_G)
                .build();
        MobileAds.setRequestConfiguration(requestConfig);

        // Inicializar SDK de anúncios oficial
        MobileAds.initialize(this, initializationStatus -> carregarAppOpenAdInicial());

        // 3. Configuração do WebView
        mWebView = new WebView(this);
        setContentView(mWebView);

        WebSettings settings = mWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);

        // Conecta a ponte de voz nativa Android TTS ao JavaScript
        mWebView.addJavascriptInterface(new AndroidTTSBridge(), "AndroidTTS");

        mWebView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return false; // Mantém a navegação estritamente dentro do WebView
            }
        });

        // Carrega o app offline direto dos assets internos
        mWebView.loadUrl("file:///android_asset/index.html");

        // 4. POLÍTICA DE NAVEGAÇÃO E ANÚNCIOS (SEM ANÚNCIOS NA SAÍDA / NO BOTÃO VOLTAR)
        // O botão Voltar volta na tela interna ou fecha o app suavemente com finish(), sem anúncios!
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (mTTS != null) {
                    mTTS.stop();
                }

                if (mWebView != null && mWebView.canGoBack()) {
                    mWebView.goBack();
                } else {
                    // Saída suave e imediata conforme exigido pelas políticas da Google Play
                    finish();
                }
            }
        });
    }

    private void carregarAppOpenAdInicial() {
        if (isAdLoading || appOpenAd != null) return;
        isAdLoading = true;

        AdRequest request = new AdRequest.Builder().build();
        AppOpenAd.load(
            this,
            ADMOB_APP_OPEN_TEST_ID,
            request,
            new AppOpenAd.AppOpenAdLoadCallback() {
                @Override
                public void onAdLoaded(AppOpenAd ad) {
                    appOpenAd = ad;
                    isAdLoading = false;
                }

                @Override
                public void onAdFailedToLoad(com.google.android.gms.ads.LoadAdError loadAdError) {
                    isAdLoading = false;
                }
            }
        );
    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            int result = mTTS.setLanguage(new Locale("pt", "BR"));
            if (result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED) {
                isTtsReady = true;
            }
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mTTS != null) {
            mTTS.stop();
        }
    }

    @Override
    protected void onDestroy() {
        if (mTTS != null) {
            mTTS.stop();
            mTTS.shutdown();
        }
        if (mWebView != null) {
            mWebView.destroy();
        }
        super.onDestroy();
    }
}
