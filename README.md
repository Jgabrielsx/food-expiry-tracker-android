# food-expiry-tracker-android
Aplicativo Android nativo em Java para controle de validade de alimentos e redução de desperdício.

# 🥫 Vence Aí

Aplicativo Android para controlar a validade dos alimentos em casa e evitar desperdício. Escaneie o código de barras do produto, informe a data de validade e receba um aviso antes que ele vença.

## 🎯 O problema

Muita comida vai para o lixo porque esquecemos a validade de itens que ficam no fundo da geladeira ou do armário. O Vence Aí centraliza essas datas e avisa na hora certa.

## ✨ Funcionalidades

- [ ] Cadastro de produtos (nome, código de barras e validade)
- [ ] Lista ordenada por data de vencimento
- [ ] Indicador de cores (ok, perto de vencer, vencido)
- [ ] Edição e exclusão de produtos
- [ ] Leitura de código de barras pela câmera
- [ ] Busca automática do nome do produto pela API Open Food Facts
- [ ] Notificações de aviso antes do vencimento

## 🛠️ Tecnologias

- Java
- Android Studio
- Room (banco de dados local)
- Retrofit (consumo de API REST)
- ML Kit + CameraX (leitura de código de barras)
- WorkManager (notificações agendadas)
- API Open Food Facts

## 📱 Screenshots

| Lista de produtos | Cadastro | Scanner |
|---|---|---|
| (print) | (print) | (print) |

## 🚀 Como executar

1. Clone o repositório:
   git clone https://github.com/seu-usuario/vence-ai.git
2. Abra o projeto no Android Studio
3. Aguarde a sincronização do Gradle
4. Execute em um emulador ou em um celular com depuração USB ativada

Requisitos: Android Studio atualizado e dispositivo/emulador com Android 8.0 (API 26) ou superior.

## 🧠 Aprendizados

Projeto desenvolvido individualmente para praticar desenvolvimento Android: persistência local com Room, consumo de APIs, uso de câmera, notificações em segundo plano e versionamento com Git.

## 🔮 Próximos passos

- Compartilhar a lista com outras pessoas da casa
- Categorias de produtos (geladeira, despensa, congelador)
- Sugestão de receitas para itens perto de vencer

## 👤 Autor

João Gabriel Sousa e Silva  
Estudante de Análise e Desenvolvimento de Sistemas, Unifor
