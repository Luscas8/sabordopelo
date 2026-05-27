# Sabor do Pelô - Gestão de Lanchonete

Este projeto é um aplicativo Android nativo desenvolvido para a gestão de pequenos negócios alimentícios, integrando controle de estoque, emissão de comandas eletrônicas e histórico de vendas.

## 🚀 Funcionalidades

- **Controle de Estoque**: Monitoramento de insumos e produtos em tempo real com alertas visuais para estoque baixo.
- **Comanda Eletrônica**: Seleção de itens por categoria, cálculo automático do total e baixa automatizada no estoque.
- **Histórico de Vendas**: Registro detalhado de todos os pedidos realizados, incluindo data, hora, itens consumidos e valor total.
- **Resumo do Dia**: Visualização rápida do faturamento total das vendas realizadas no dia atual.
- **Compartilhamento**: Envio de resumo de pedidos formatado diretamente para o WhatsApp ou outros aplicativos.
- **Interface Adaptável**: Design moderno utilizando Jetpack Compose, compatível com diferentes tamanhos de tela e modo borda-a-borda (edge-to-edge).

## 🛠️ Processo de Desenvolvimento (Evidências)

### Pilha Tecnológica
- **Linguagem**: Kotlin
- **UI**: Jetpack Compose (Interface declarativa)
- **Banco de Dados**: Room Database (SQLite)
- **Arquitetura**: MVVM (Model-View-ViewModel)
- **Gerenciamento de Dependências**: Gradle com Version Catalog (libs.versions.toml)

### Arquitetura de Dados
O banco de dados evoluiu de forma iterativa para garantir a integridade das informações:
1.  **Versão 1**: Cadastro simples de produtos.
2.  **Versão 2**: Implementação de pedidos e itens de pedido (Relacionamento 1:N).
3.  **Versão 3**: Adição de categorias para melhor organização e filtragem de insumos no PDV.

### Organização do Projeto
```text
app/src/main/java/com/example/sabordopelo/
├── data/               # Entidades do Room, DAOs e Configuração do Banco
├── ui/                 # Componentes Jetpack Compose, Telas e ViewModels
└── MainActivity.kt     # Fluxo de navegação e ponto de entrada
```

## 📱 Como Rodar o Projeto

1.  Clone este repositório.
2.  Abra o projeto no **Android Studio**.
3.  Certifique-se de que o plugin **KSP** e as dependências do **Room** estão sincronizadas.
4.  Conecte um dispositivo físico ou emulador (API 26 ou superior).
5.  Execute o projeto clicando em **Run 'app'**.
