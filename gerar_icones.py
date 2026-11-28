import os
import sys

def processar_icone_customizado():
    candidatos = [
        os.path.join("store", "icone.jpg"),
        os.path.join("store", "icone.png"),
        os.path.join("store", "icone_original.jpg"),
        os.path.join("store", "icone_original.png")
    ]
    img_path = None
    for c in candidatos:
        if os.path.exists(c):
            img_path = c
            break

    if not img_path:
        print("Nenhum arquivo 'icone.jpg' encontrado em 'store/'. Usando gerador padrão.")
        return False

    try:
        from PIL import Image
    except ImportError:
        print("Pillow não está instalado. Tentando instalar via pip...")
        import subprocess
        subprocess.check_call([sys.executable, "-m", "pip", "install", "pillow"])
        from PIL import Image

    print(f"Processando imagem oficial do ícone: {img_path}")
    img = Image.open(img_path).convert("RGBA")

    # 1. Gerar PNG 512x512 da Google Play Store
    os.makedirs("store", exist_ok=True)
    caminho_512 = os.path.join("store", "playstore-icon-512.png")
    img_512 = img.resize((512, 512), Image.Resampling.LANCZOS)
    img_512.save(caminho_512, "PNG")
    print(f"Ícone 512x512 oficial da Google Play gerado: {caminho_512}")

    # 2. Gerar todos os mipmaps do aplicativo Android
    tamanhos = {
        "mipmap-mdpi": 48,
        "mipmap-hdpi": 72,
        "mipmap-xhdpi": 96,
        "mipmap-xxhdpi": 144,
        "mipmap-xxxhdpi": 192
    }
    for pasta, tam in tamanhos.items():
        dir_res = os.path.join("app", "src", "main", "res", pasta)
        os.makedirs(dir_res, exist_ok=True)
        resized = img.resize((tam, tam), Image.Resampling.LANCZOS)
        resized.save(os.path.join(dir_res, "ic_launcher.png"), "PNG")
        resized.save(os.path.join(dir_res, "ic_launcher_round.png"), "PNG")

    print("Todos os mipmaps do Android foram atualizados com a imagem enviada!")
    return True

if __name__ == "__main__":
    if not processar_icone_customizado():
        import zlib, struct, math
        # Fallback procedural caso não tenha o arquivo ainda
        print("Executando gerador alternativo de ícones...")
