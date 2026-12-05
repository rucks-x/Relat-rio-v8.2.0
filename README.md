# Relatório de Serviço (Android) — versão 8.0 (contas e assinatura)

## Gerar o APK
1. Crie um repositório no GitHub e envie TODOS estes arquivos (inclusive a pasta oculta `.github`).
2. **Configure o Firebase** (veja `LEIA-ME-FIREBASE.md` no pacote do backend) e coloque os dois arquivos de configuração no repositório:
   - `app/google-services.json` (baixado do console do Firebase — notificações)
   - `app/src/main/assets/firebase-config.js` (modelo em `firebase-config.exemplo.js`)
   Esses dois arquivos são configuração pública do app (não são senhas), podem ficar no repositório. Alternativa: guardá-los em *Settings > Secrets > Actions* como `GOOGLE_SERVICES_JSON_B64` e `FIREBASE_CONFIG_JS_B64` (conteúdo em base64).
   **Sem esses arquivos o app funciona como antes, sem login** (modo local).
3. Aba **Actions** > **Build APK** > aguarde ficar verde (ou **Run workflow**).
4. Baixe o artefato **RelatorioServico-APK**, extraia e instale o `app-debug.apk`.

Android 10 ou mais novo.

## Importante
- Logado, os relatórios ficam também na nuvem (por usuário). Reinstalar o app e entrar de novo recupera tudo.
- O arquivo `app/debug.keystore` mantém a mesma assinatura em todas as versões: guarde-o no repositório para atualizar o app sem desinstalar.
- Nunca coloque a chave do Asaas no app nem neste repositório: ela fica só no servidor (Firebase Secret Manager).
