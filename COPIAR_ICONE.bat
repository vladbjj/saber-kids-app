@echo off
chcp 65001 > nul
echo ====================================================
echo  Copiando o ícone enviado para a pasta do app...
echo ====================================================

if not exist "store" mkdir "store"

copy /Y "C:\Users\chuta\.gemini\antigravity\brain\efd0da69-8e4e-4d6c-aef0-1cd8abe9ecaf\.user_uploaded\media_1795745926942_ef321074.jpg" "store\icone.jpg"

if exist "store\icone.jpg" (
    echo.
    echo [SUCESSO] Ícone copiado com sucesso para: store\icone.jpg
    echo Ao subir para o GitHub, o GitHub Actions irá gerar automaticamente
    echo a versão 512x512 PNG e todos os tamanhos de ícones do Android!
) else (
    echo.
    echo [AVISO] Não foi possível encontrar a imagem no caminho temporário.
    echo Basta salvar sua imagem manualmente como "store\icone.jpg".
)

echo.
pause
