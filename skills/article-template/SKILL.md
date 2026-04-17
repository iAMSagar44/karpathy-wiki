---
name: article-template
description: Canonical template for writing wiki articles and knowledge-base entries (wiki/articles/*.md). Use this skill to generate an article. Every article output MUST follow the exact template defined here — no exceptions, no structural deviations.
---

# Article Template Skill

## Purpose

Every article written for the wiki MUST strictly follow the canonical template below.
Do not invent alternative structures, skip sections, or reorder sections.
Fill every placeholder with real content — never leave `{{...}}` tokens in the output.

---

## Canonical Template

```markdown
# <Title>

## Overview
<High-level explanation of the topic. 2–4 sentences. Assumes a knowledgeable but non-expert reader.>

## Key ideas
- [[<concept-a>]] — <why it matters / what role it plays>
- [[<concept-b>]] — <how it relates to the topic>

## Details
<Body: thorough explanation, examples, comparisons, caveats. Use sub-headings (###) freely.>

## Sources
- <url-or-file>
```

---

## Field-by-field rules

| Field | Rule |
|---|---|
| **title** | Title-case noun phrase. Must match the `# Heading`. |
| **Overview** | Brief framing — what the thing is and why it matters. |
| **Key ideas** | Bullet list. Each item: `[[concept-slug]] — one sentence role/relation.` |
| **Details** | The meaty section. Use `###` sub-headings freely. Include examples. |
| **Sources** | Mirror the `sources:` frontmatter. One bullet per source. |

---

## Writing guidelines

- Write in clear, direct prose. Avoid filler phrases ("It is worth noting that…").
- The `## Details` section should be the longest section — expand it generously.
- `[[double-bracket links]]` are wiki-style concept links; use them in Key ideas and inline in Details where natural.
- If the user provides source material (URLs, docs, notes), extract key facts and cite them in Sources.
- If no sources are provided, note "source pending" as a placeholder in the sources field.
- Never output the raw `{{placeholder}}` tokens — always replace them with real content.

---

## Example (abbreviated)

```markdown

# Event-Driven Architecture

## Overview
Event-driven architecture structures a system around the production, routing, and consumption of events. Services never call each other directly; instead they emit events to a broker and subscribe to the events they care about.

## Key ideas
- [[event-broker]] — central hub that receives, stores, and routes events between producers and consumers
- [[producer-consumer]] — the asymmetric roles that decouple the sender of an event from its receivers
- [[eventual-consistency]] — the trade-off accepted when replacing synchronous calls with asynchronous events

## Details
### Why use EDA?
...

## Sources
- https://learn.microsoft.com/en-us/azure/architecture/guide/architecture-styles/event-driven
```