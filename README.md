# Multi-Source Candidate Transformer

## Overview

This project transforms multiple candidate data sources into a canonical candidate profile. The system ingests structured recruiter data and unstructured resume data, normalizes the information, resolves conflicts, calculates confidence scores, tracks provenance, validates the final profile, and produces configurable JSON output.

### Input Sources

- recruiter.csv (structured recruiter data)
- resume.txt (unstructured resume content)

---

## Features

- Multi-source candidate ingestion
- Structured and unstructured parsing
- Data normalization
- Conflict resolution and merging
- Provenance tracking
- Confidence scoring
- Runtime-configurable output projection
- Profile validation
- JSON generation

---

## Technical Pipeline

```text
Input → Parsing → Normalization → Merge →
Confidence → Projection → Validation → JSON Output
```

## Project Structure

```text
com.eightfold.transformer
├── cli
├── confidence
├── config
├── merger
├── model
├── normalizer
├── parser
├── projection
└── validation
```

## Input Files

### recruiter.csv

Structured recruiter information.

Example:

```csv
fullName,email,phone
John Doe,john@gmail.com,9876543210
```

### resume.txt

Unstructured candidate resume.

Example:

```
John Doe

Software Engineer

Skills:
Java, Spring Boot, AWS

Experience:
Google - Software Engineer
```

### config.json

Controls output projection.

Example:

```json
{
  "includeConfidence": true,
  "includeProvenance": true
}
```

---

## Build

```bash
mvn clean install
```

---

## Run

Run:

```
Application.java
```

---

## Output

The application produces:

- Console output
- Projected JSON output
- output.json file

Example output fields:

- full_name
- emails
- phones
- skills
- overall_confidence
- provenance

---

## Design Assumptions

- One candidate profile per execution.
- CSV input is properly formatted.
- Resume is plain text.
- Resume provides semantic information.
- Recruiter data provides contact information.
- Missing values are allowed.

---

## Future Improvements

- LinkedIn profile ingestion
- GitHub profile ingestion
- REST API interface
- Database persistence
- Advanced NLP extraction
- Machine-learning confidence scoring

---

## Author

Jahnavi Jadi  
jadijahnavi2004@gmail.com