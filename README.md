# Doggo - Projeto pronto (Overlay pet pixel art)

**O que tem aqui:** um projeto Android mínimo com um overlay "Doggo" (pixel art) que aparece automaticamente ao abrir o app **se** a permissão de "Desenhar sobre outros apps" estiver concedida.

**Arquivos incluídos:**
- `AndroidManifest.xml`
- `src/main/java/com/example/doggo/MainActivity.kt`
- `src/main/java/com/example/doggo/OverlayService.kt`
- `res/layout/activity_main.xml`
- `res/layout/overlay_pet.xml`
- `res/drawable/doggo_frame_1.png`, `doggo_frame_2.png`, `doggo_frame_3.png`
- `res/drawable/ic_pet.png`, `res/drawable/ic_close.png`

## Instruções rápidas (sem Android Studio)

### Método A — Usar um compilador online (recomendado)
1. Vá a um serviço online que permita colar/zipar um projeto Android (ex.: [Appetize? no; use sites como: https://www.onlinegdb.com/ may not build APKs], ou use um repositório no GitHub + GitHub Actions que faça build). Uma alternativa fácil é usar **Replit** com template Android (ou serviços que ofereçam build de APK).

2. Faça upload/cole todos os arquivos nessa estrutura: os arquivos `AndroidManifest.xml` na raiz do módulo `app/src/main/`, os arquivos Kotlin em `app/src/main/java/com/example/doggo/` e os recursos em `app/src/main/res/`.

3. Execute o build (gerar `apk`). Depois transfira e instale no seu celular (ativar instalação de fontes desconhecidas se necessário).

### Método B — Build com `aapt`/`apksigner` (avançado)
Se preferir compilar localmente sem Android Studio, você precisará do Android SDK (build-tools) e seguir passos para empacotar resources e compilar. Isso é mais técnico — recomendo usar um serviço online se quer evitar o Android Studio.

## Permissão importante
O app pede a permissão `SYSTEM_ALERT_WINDOW`. Você precisa ativá-la manualmente em **Configurações → Apps → Permitir sobrepor outros apps** quando solicitado. O app abrirá a tela de permissão na primeira execução.

## Observações de segurança e UX
- O Doggo **não** coleta dados. Ofereça ao usuário um botão de fechar (já disponível no overlay).
- Se pretende publicar na Play Store, descreva honestamente o comportamento do overlay.

---

Pronto! Dentro do ZIP estão os arquivos e as imagens pixel art. Se quiser, posso também gerar o `.apk` para você (fornecendo instruções passo a passo para usar um serviço gratuito), ou adaptar o comportamento (ex.: diferentes modos: tímido, perseguidor, dorminhoco).