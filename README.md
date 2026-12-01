<p align="center">
  <img src="https://raw.githubusercontent.com/Strong-Eye/strong-eye/main/public/assets/icon/logo.png" alt="Logo do Strong Eye" width="320">
</p>

<h1 align="center">Strong Eye — Gerador de Relatórios em PDF</h1>

<p align="center">
  Função AWS Lambda que gera o relatório de previsões de um radar em PDF.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white" alt="Java 21">
  <img src="https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/AWS-Lambda%20%7C%20API%20Gateway-FF9900?logo=amazonaws&logoColor=white" alt="AWS Lambda">
  <img src="https://img.shields.io/badge/PDF-OpenHTMLtoPDF-red" alt="OpenHTMLtoPDF">
</p>

<p align="center">
  <b>Projeto do 2º semestre do Bacharelado em Ciência da Computação — SPTech</b>
</p>

---

## 📖 Sobre

Este repositório contém o **gerador de relatórios em PDF** do **Strong Eye**, sistema de monitoramento contínuo do hardware de radares eletrônicos (CPU, RAM, Disco e Rede).

Dada uma empresa e um radar, a função busca as previsões de utilização dos componentes, preenche um modelo HTML e converte o resultado em PDF, que é devolvido como download por uma API HTTP.

O projeto é dividido em repositórios separados:

| Repositório | Descrição |
| --- | --- |
| [**strong-eye**](https://github.com/Strong-Eye/strong-eye) | Aplicação web: API Node.js, banco de dados e dashboards |
| [**java-integration-service**](https://github.com/Strong-Eye/java-integration-service) | Serviço Java que lê as leituras no S3, gera alertas, envia e-mails e abre chamados no Jira |
| [**python-scripts**](https://github.com/Strong-Eye/python-scripts) | Coletor e pipeline de dados na AWS (inclui a API de previsões consumida aqui) |
| **pdf-generator** (este) | Gerador de relatórios em PDF |

## 🧱 Como funciona

```
 Cliente (HTTP GET com empresaId e radarId)
        │
        ▼
 API Gateway ──► Lambda (LambdaHandler)
                    │
                    ├─ 1. busca as previsões da empresa na API de dados (/empresas/{id}/previsao)
                    ├─ 2. escolhe o radar pelo id_radar
                    ├─ 3. preenche o modelo HTML (templates/relatorio.html)
                    └─ 4. converte o HTML em PDF (OpenHTMLtoPDF)
                    │
                    ▼
        PDF devolvido como anexo (relatorio.pdf)
```

O relatório traz:

- **Identificação do equipamento:** modelo e UUID do radar.
- **Tabela de previsões:** para cada componente (**CPU, RAM e Disco**), o gatilho de alerta, a data prevista, o valor previsto e se ele **estourou** o limite (`SIM`/`NÃO`, destacado em vermelho ou verde).
- **Legenda** e **rodapé** com a data de geração (fuso `America/Sao_Paulo`).

## 📁 Estrutura do repositório

```
pdf-generator/
├── pom.xml
└── src/main/
    ├── java/school/sptech/
    │   ├── LambdaHandler.java          # Ponto de entrada da Lambda (API Gateway)
    │   ├── Main.java
    │   ├── model/                      # Radar, Component e Prediction (mapeiam o JSON de previsão)
    │   ├── service/
    │   │   ├── RadarApiService.java    # Consulta a API de previsões
    │   │   └── ReportService.java
    │   └── util/
    │       ├── ReportHTMLGenerator.java  # Preenche o modelo HTML
    │       └── PdfGenerator.java         # HTML → PDF
    └── resources/templates/
        └── relatorio.html              # Modelo do relatório
```

## 🛠️ Tecnologias

- **Java 21** e **Maven** (JAR único com o Shade Plugin)
- **AWS Lambda** (`aws-lambda-java-core` e `aws-lambda-java-events`) com **API Gateway**
- **OpenHTMLtoPDF** (PDFBox) para gerar o PDF a partir de HTML e CSS
- **Gson** para ler o JSON da API de previsões

## ⚙️ Como executar

### Pré-requisitos

- **Java 21** e **Maven**
- Uma API de previsões no formato gerado pelo pipeline do repositório [python-scripts](https://github.com/Strong-Eye/python-scripts)

### Gerar o JAR

```bash
mvn clean package
```

O JAR com todas as dependências é gerado em `target/pdf-generator-1.0-SNAPSHOT.jar`.

### Publicar na AWS

1. Crie uma função **Lambda** com o runtime **Java 21** e envie o JAR gerado.
2. Configure o **handler**:
   ```
   school.sptech.LambdaHandler::handleRequest
   ```
3. Crie uma rota no **API Gateway** (integração proxy com a Lambda) que tenha os parâmetros de caminho `{empresaId}` e `{radarId}`.
4. Habilite o tratamento de **conteúdo binário** (`application/pdf`) no API Gateway, para o PDF ser entregue sem corromper.

### Uso

Ao chamar a rota com os identificadores, o PDF é baixado:

```
GET /.../{empresaId}/.../{radarId}
```

| Status | Significado |
| --- | --- |
| `200` | PDF gerado (`Content-Type: application/pdf`, arquivo `relatorio.pdf`) |
| `500` | Falha ao gerar o relatório, com o corpo `{"erro": "Erro ao gerar relatório."}` (detalhes nos logs da Lambda) |

## 🧩 Personalização do relatório

O visual do PDF vem de `src/main/resources/templates/relatorio.html`, um HTML com CSS comum. Os trechos dinâmicos são marcados com os seguintes campos:

| Marcador | Conteúdo |
| --- | --- |
| `{{MODELO}}` | Modelo do radar |
| `{{UUID}}` | UUID do radar |
| `{{PREVISOES}}` | Linhas da tabela de previsões |
| `{{DATA_GERACAO}}` | Data de geração do relatório |

Para mudar cores, fontes ou textos, edite o modelo e gere o JAR novamente. O OpenHTMLtoPDF exige HTML bem formado (todas as tags fechadas).

## 👥 Equipe

- Guilherme Polizello
- Jhenifer Tavares
- Matheus Rosa
- Matheus Gonçalves
- Nicholas Visentini
- Rafaela Fukuda

---

<p align="center">Projeto do 2º semestre do Bacharelado em Ciência da Computação — <b>SPTech (São Paulo Tech School)</b>.</p>
