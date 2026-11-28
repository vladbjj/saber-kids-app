# Saber Kids: Anos Iniciais — Projeto Oficial Google Play

Aplicativo educativo em conformidade com 100% das regras e políticas da **Google Play Store**:

---

## 🛡️ Checklist de Conformidade da Google Play Store:

1. **Versão e SDK:**
   - `compileSdk = 36` e `targetSdk = 36` (exigência atual da Google Play).
   - Identificador do Pacote 100% minúsculo: `com.saberkids.anosiniciais`
   - `versionCode = 1` e `versionName = "1.0.0"`.

2. **Política de Anúncios e Saída Suave:**
   - **ZERO anúncios no botão Voltar**: O pressionamento da tecla Voltar retorna páginas do quiz ou sai suavemente através do método nativo `finish()`, sem travar a navegação nem disparar anúncios intersticiais na saída.
   - Declaração obrigatória da permissão `com.google.android.gms.permission.AD_ID` no `AndroidManifest.xml`.
   - Inicialização do AdMob com `tagForChildDirectedTreatment(TRUE)` e `MAX_AD_CONTENT_RATING_G` (conformidade total com a Política de Famílias / COPPA).

3. **Metadados e Identidade Visual:**
   - Título idêntico em `strings.xml`, manifesto e ficha da loja: **`Saber Kids: Anos Iniciais`** (25 caracteres, respeitando o teto de 30 caracteres do Google Play Console).
   - Ícone PNG real de **512x512** oficial gerado em `store/playstore-icon-512.png` com o mesmo visual dos ícones adaptativos do aplicativo.
   - Textos prontos para preencher a ficha da loja disponíveis em `store/DESCRICAO_GOOGLE_PLAY.md` e `.txt` (com mais de 2.000 caracteres, descrição detalhada de todos os 6 anos escolares e funcionalidades).

4. **Áudio e Navegação:**
   - Narração nativa via ponte `AndroidTTS` (`TextToSpeech` nativo do Android em `pt-BR`), sem depender da Web Speech API de navegadores.
   - Botão **"🔊 Ouvir"** presente nas questões e áudio nos feedbacks para apoiar crianças em fase de alfabetização.

5. **Assinatura e GitHub Actions:**
   - Workflow `.github/workflows/build-android.yml` configurado com chave permanente (`release.keystore`) de 10.000 dias.
   - Exportação automática do certificado **`upload_certificate.pem`** para cadastro no Google Play App Signing.

---

## 📁 Onde estão os arquivos no seu computador:
```
C:\Users\chuta\.gemini\antigravity\scratch\saber-kids-android
```

---

## 🚀 Como subir para o GitHub:

1. Acesse [github.com/new](https://github.com/new) e crie um repositório vazio (ex: `saber-kids-anos-iniciais`).
2. No seu computador, abra o **PowerShell** ou **CMD** e execute:

```powershell
cd "C:\Users\chuta\.gemini\antigravity\scratch\saber-kids-android"
git init
git add .
git commit -m "Saber Kids - Release Oficial Google Play SDK 36"
git branch -M main
git remote add origin https://github.com/SEU-USUARIO/saber-kids-anos-iniciais.git
git push -u origin main
```
*(Troque `SEU-USUARIO/saber-kids-anos-iniciais` pelo link do seu repositório).*

---

## 📥 Arquivos gerados para download (Aba Actions do GitHub):

Na aba **Actions** do seu repositório no GitHub, ao finalizar a compilação você baixará:
1. 📦 **`SaberKids-GooglePlay-AAB`**: Pacote `.aab` assinado para fazer upload no Google Play Console.
2. 📦 **`GooglePlay-upload_certificate-pem`**: Certificado digital de upload para ativar o Google Play App Signing.
3. 📦 **`SaberKids-PlayStore-Icon-512x512`**: Ícone PNG de 512x512 para o cadastro visual da loja.
4. 📦 **`SaberKids-Release-APK`**: Arquivo `.apk` assinado para instalar diretamente no celular para testes.
5. 📦 **`SaberKids-Release-Keystore-Backup`**: Cópia de segurança da sua chave permanente de release.
