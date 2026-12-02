# Semicolon Africa — Cohort 33 Software Engineering Workspace

This repository is the central learning, engineering, documentation and portfolio environment for my **Semicolon Africa Techpreneurship Programme — Cohort 33**.

It is designed to grow throughout the programme and beyond. It accommodates programming languages, computer science fundamentals, software engineering, databases, projects, business development and professional learning records.

The architecture prioritises scalability, maintainability, discoverability and practical competence.

> **Core principle:** Understand every line of code you write, test before claiming completion, document your reasoning, and be able to explain and defend every solution independently.

---

## 1. Engineering workflow

Every assignment, exercise and project should follow these seven stages:

1. **Understand the problem** — Restate the problem, identify inputs, outputs, constraints and edge cases.
2. **Analyse requirements** — Identify functional requirements, expected behaviour and concepts being assessed.
3. **Design the solution** — Decompose the problem, develop algorithms, pseudocode, flowcharts or diagrams.
4. **Implement incrementally** — Build small components and verify each stage.
5. **Test and debug** — Test normal, boundary and invalid cases; understand the causes of errors.
6. **Document decisions** — Record assumptions, implementation choices, trade-offs and execution instructions.
7. **Defend and explain** — Explain how the solution works, why decisions were made, and its limitations and complexity.

---

## 2. Repository architecture

```text
semicolon-learning/
│
├── README.md
├── .gitignore
├── GEMINI.md
│
├── 00-control-center/
│   ├── curriculum-roadmap/
│   ├── weekly-plans/
│   ├── progress-tracker/
│   ├── competency-matrix/
│   └── decision-logs/
│
├── 01-java/
│   ├── notes/
│   ├── exercises/
│   ├── practice/
│   ├── assignments/
│   ├── projects/
│   └── revision/
│
├── 02-python/
│   ├── notes/
│   ├── exercises/
│   ├── practice/
│   ├── assignments/
│   ├── projects/
│   └── revision/
│
├── 03-javascript/
│   ├── notes/
│   ├── exercises/
│   ├── practice/
│   ├── assignments/
│   ├── projects/
│   └── revision/
│
├── 04-rust/
│   ├── exercises/
│   ├── practice/
│   ├── assignments/
│   └── projects/
│
├── 05-go/
│   ├── exercises/
│   ├── practice/
│   ├── assignments/
│   └── projects/
│
├── 06-problem-solving/
│   ├── problem-decomposition/
│   ├── computational-thinking/
│   ├── algorithms/
│   ├── pseudocode/
│   ├── flowcharts/
│   └── shared-problems/
│
├── 07-data-structures-and-algorithms/
│   ├── arrays/
│   ├── linked-lists/
│   ├── stacks/
│   ├── queues/
│   ├── trees/
│   ├── graphs/
│   ├── searching/
│   ├── sorting/
│   └── complexity-analysis/
│
├── 08-databases/
│   ├── sql/
│   ├── mysql/
│   ├── postgresql/
│   ├── mongodb/
│   ├── database-design/
│   └── assignments/
│
├── 09-software-engineering/
│   ├── requirements-analysis/
│   ├── system-design/
│   ├── uml/
│   ├── object-oriented-programming/
│   ├── design-patterns/
│   ├── software-testing/
│   ├── test-driven-development/
│   ├── debugging/
│   ├── architecture/
│   └── documentation/
│
├── 10-projects/
│   ├── 00-project-template/
│   ├── individual-projects/
│   ├── team-projects/
│   ├── design-thinking-projects/
│   └── capstone-projects/
│
├── 11-business-and-entrepreneurship/
│   ├── design-thinking/
│   ├── business-models/
│   ├── market-research/
│   ├── product-management/
│   ├── business-strategy/
│   └── pitch-decks/
│
├── 12-learning-journal/
│   ├── daily-logs/
│   ├── weekly-reflections/
│   ├── challenges-and-mistakes/
│   ├── lessons-learned/
│   ├── open-questions/
│   └── insights/
│
├── 13-assessments-and-examinations/
│   ├── quizzes/
│   ├── examinations/
│   ├── practicals/
│   ├── presentations/
│   └── technical-defence/
│
├── 14-knowledge-base/
│   ├── technical-glossary/
│   ├── reusable-snippets/
│   ├── cli-references/
│   ├── troubleshooting/
│   └── curated-resources/
│
├── 15-portfolio-and-achievements/
│   ├── project-case-studies/
│   ├── demos/
│   ├── certifications/
│   ├── cv-and-profile/
│   └── achievements/
│
├── 16-templates/
│   ├── assignment-template/
│   ├── project-template/
│   ├── research-template/
│   ├── meeting-template/
│   └── weekly-review-template/
│
├── notDettyDecember/
│   ├── README.md
│   ├── dettyJava/
│   ├── dettyPython/
│   └── dettyJavascript/
│
└── 99-archive/
    ├── completed-modules/
    ├── old-assignments/
    └── superseded-notes/
```

**Scalability rule:** The architecture is a destination, not a requirement to create every empty folder immediately. Create subject categories when actual coursework or projects need them. Rust and Go can be populated when introduced.

---

## 3. Workspace organisation principles

| Area | Organisation principle |
|---|---|
| Programming languages | Keep exercises, practice, assignments and projects separate. |
| Problem-solving | Store language-independent problems and algorithmic thinking here. |
| Data structures | Organise by data structure and algorithmic concept. |
| Databases | Separate SQL practice, database technologies and design exercises. |
| Software engineering | Store engineering methods, design, testing and architecture knowledge. |
| Projects | Give each substantial project its own documentation and source structure. |
| Learning journal | Record progress, mistakes, lessons and questions. |
| Assessments | Keep assessment preparation and technical defence material organised. |
| Knowledge base | Maintain reusable references and troubleshooting notes. |
| Archive | Retain old work without cluttering active coursework. |

---

## 4. Engineering conventions

### Assignment naming

Use lowercase kebab-case for folders and files.

Examples:

- `student-grade-calculator`
- `bank-account-system`
- `2026-12-01-java-selection-001`
- `2026-12-02-python-loops-002`

Preserve exact names required by facilitators, including `notDettyDecember`, `dettyJava`, `dettyPython` and `dettyJavascript`.

### Assignment documentation

Each substantial assignment should have a README containing:

- Problem statement
- Assignment objectives
- Programming language
- Concepts covered
- Algorithm or pseudocode
- Implementation overview
- How to run
- Test cases
- Challenges and lessons learned

Small exercises do not need excessive documentation.

### Project documentation

Use the project template for substantial projects. Include requirements, design decisions, architecture, implementation, testing and future improvements.

---

## 5. Starting an assignment

1. Identify the appropriate language directory.
2. Create an assignment folder with a meaningful name.
3. Understand the problem and document requirements.
4. Develop pseudocode or a solution outline.
5. Implement the solution incrementally.
6. Test and debug.
7. Record mistakes and lessons in the learning journal.
8. Prepare to explain the implementation independently.

## 6. Starting a project

1. Copy the project template into the appropriate project category.
2. Define the problem, users and objectives.
3. Document requirements and constraints.
4. Design the architecture.
5. Implement and test incrementally.
6. Maintain documentation as the project evolves.
7. Prepare a demonstrable result and technical explanation.

## 7. Git and repository safety

- Use meaningful commit messages.
- Keep generated files and build artefacts out of version control.
- Never commit API keys, passwords, tokens, private keys or `.env` files.
- Review `git status` before staging changes.
- Use relative links in documentation.
- Preserve original coursework during migration.
- Keep coursework, experiments and portfolio-ready projects clearly distinguishable.
- Review repository visibility before publishing.

## 8. AI-assisted learning standards

AI tools such as GitHub Copilot may support:

- Explaining programming concepts.
- Clarifying errors.
- Reviewing personally written code.
- Suggesting tests.
- Explaining documentation.
- Generating revision questions.
- Improving code readability.

AI assistance must strengthen understanding, not replace it. Follow facilitator assessment rules and ensure that submitted work represents my own understanding and permitted assistance.

See `GEMINI.md` for detailed learning assistant instructions.

---

## 9. Long-term objective

This workspace should evolve from a beginner learning environment into a professional engineering portfolio.

The desired progression is:

**Learn → Understand → Practise → Build → Test → Document → Demonstrate → Defend.**

The goal is not simply to accumulate code or complete assignments. It is to develop the ability to analyse problems, design systems, implement reliable solutions, collaborate with others and demonstrate engineering competence.