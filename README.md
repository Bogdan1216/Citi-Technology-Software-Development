# Citi Technology Software Development Job Simulation

This repository documents my completion of Citi's Technology Software Development Job Simulation on Forage in September 2026. The project combines process modelling, credit-risk research, API integration, and data visualization in a banking technology context.

> This is an independent educational project completed through Forage. It is not affiliated with, endorsed by, or representative of production work performed at Citi.

## Project overview

The simulation focused on two business areas: improving a loan management workflow and supporting stock-market risk reporting. I translated business requirements into technical artifacts, evaluated a machine-learning approach for credit-risk assessment, and built a small Java-based market-data prototype.

### 1. Loan management process modelling

I created a UML state diagram that maps a loan application from submission through approval or rejection, disbursement, active repayment, overdue payments, and balance reduction.

- Defined the key states and valid transitions in the loan lifecycle
- Captured conditional paths for approval, rejection, payment status, and remaining balance
- Produced a visual artifact that can support communication between business and engineering teams

**Deliverable:** [View the UML state diagram](./state%20diagram.pdf)

### 2. Credit-risk modelling proposal

I researched how machine learning could support credit decisions and wrote a proposal covering:

- Client, loan, and macroeconomic data requirements
- Default probability and risk-category outputs
- Logistic regression as an interpretable baseline
- Gradient-boosted trees as a practical performance-focused option
- SHAP-based explanations for transparency
- Key risks, including algorithmic bias, data quality, model drift, privacy, and regulatory explainability

The recommendation balances predictive performance with the auditability expected in a regulated financial environment.

**Deliverable:** [Read the credit-risk modelling proposal](./Credit%20Risk%20Modeling%20Proposal.pdf)

### 3. Live market-data prototype

I developed a Java console application that:

- Calls the Twelve Data REST API using Java's `HttpClient`
- Retrieves the current price of the DIA ETF, a market proxy linked to the Dow Jones Industrial Average
- Adds timestamped observations to an in-memory queue
- Handles missing credentials, unsuccessful HTTP responses, and malformed response data
- Samples data every 15 seconds for a configurable number of iterations

I also created a Python script using pandas and Matplotlib to parse captured Java output and plot the price over time.

**Source files:** [App.java](./App.java) - [visualize.py](./visualize.py)

## Technologies and skills

`Java` - `REST APIs` - `HTTP Client` - `Python` - `pandas` - `Matplotlib` - `UML` - `Machine Learning Research` - `Credit Risk` - `System Design` - `Data Visualization` - `Technical Communication`

## Run the market-data prototype

### Prerequisites

- Java 11 or newer
- A free [Twelve Data](https://twelvedata.com/) API key
- Python 3 with `pandas` and `matplotlib` to run the visualization script

### Java application

Set your API key as an environment variable, then compile and run the application.

**PowerShell**

```powershell
$env:TWELVE_DATA_API_KEY = "your_api_key"
javac App.java
java App
```

The application prints timestamped DIA price observations to the console. The API key is read from the environment and is not stored in the repository.

### Python visualization

```bash
pip install pandas matplotlib
python visualize.py
```

The current visualization script contains a captured sample of the Java output so the chart can be reproduced without making another API request.

## Repository contents

| File | Description |
| --- | --- |
| `App.java` | Java client for retrieving timestamped DIA prices |
| `visualize.py` | Python script that parses sample output and plots price over time |
| `state diagram.pdf` | UML model of the loan lifecycle |
| `Credit Risk Modeling Proposal.pdf` | Research and recommendation for an ML-based credit-risk system |
| `completion_certificate.pdf` | Original Forage certificate of completion |
| `assets/completion-certificate.png` | README preview of the certificate |

## What I learned

This simulation strengthened my ability to connect technical implementation with business and regulatory needs. In particular, I practiced converting a financial workflow into a system model, evaluating ML architectures beyond accuracy alone, integrating an external API securely, and communicating technical recommendations to stakeholders.

## Certificate

[View the original certificate](./completion_certificate.pdf)

![Citi Technology Software Development Job Simulation certificate](./assets/completion-certificate.png)
