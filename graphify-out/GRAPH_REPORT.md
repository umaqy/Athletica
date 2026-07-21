# Graph Report - .  (2026-07-21)

## Corpus Check
- Corpus is ~3,037 words - fits in a single context window. You may not need a graph.

## Summary
- 35 nodes · 34 edges · 11 communities (9 shown, 2 thin omitted)
- Extraction: 56% EXTRACTED · 44% INFERRED · 0% AMBIGUOUS · INFERRED: 15 edges (avg confidence: 0.9)
- Token cost: 264,775 input · 0 output

## Community Hubs (Navigation)
- Main Activity & Theming
- Launcher Icons (Low-Mid Density)
- Launcher Icons (High Density)
- Gradle Wrapper Script
- Instrumented Test
- Unit Test

## God Nodes (most connected - your core abstractions)
1. `Greeting()` - 4 edges
2. `MainActivity` - 3 edges
3. `GreetingPreview()` - 3 edges
4. `AthleticaTheme()` - 3 edges
5. `App Launcher Icon (hdpi)` - 3 edges
6. `Athletica App Icon (Round, MDPI)` - 3 edges
7. `App Icon (xhdpi)` - 3 edges
8. `App Launcher Icon (Round, xhdpi)` - 3 edges
9. `App Launcher Icon (xxhdpi)` - 3 edges
10. `App Icon (Round, xxhdpi)` - 3 edges

## Surprising Connections (you probably didn't know these)
- `App Launcher Icon (xxhdpi)` --semantically_similar_to--> `App Icon (xhdpi)`  [INFERRED] [semantically similar]
  app/src/main/res/mipmap-xxhdpi/ic_launcher.webp → app/src/main/res/mipmap-xhdpi/ic_launcher.webp
- `App Icon (Round, xxhdpi)` --semantically_similar_to--> `App Launcher Icon (Round, xhdpi)`  [INFERRED] [semantically similar]
  app/src/main/res/mipmap-xxhdpi/ic_launcher_round.webp → app/src/main/res/mipmap-xhdpi/ic_launcher_round.webp
- `Athletica App Icon (Round, HDPI)` --semantically_similar_to--> `App Launcher Icon (hdpi)`  [INFERRED] [semantically similar]
  app/src/main/res/mipmap-hdpi/ic_launcher_round.webp → app/src/main/res/mipmap-hdpi/ic_launcher.webp
- `App Launcher Icon (mdpi)` --semantically_similar_to--> `App Launcher Icon (hdpi)`  [INFERRED] [semantically similar]
  app/src/main/res/mipmap-mdpi/ic_launcher.webp → app/src/main/res/mipmap-hdpi/ic_launcher.webp
- `App Icon (xhdpi)` --semantically_similar_to--> `App Launcher Icon (hdpi)`  [INFERRED] [semantically similar]
  app/src/main/res/mipmap-xhdpi/ic_launcher.webp → app/src/main/res/mipmap-hdpi/ic_launcher.webp

## Import Cycles
- None detected.

## Communities (11 total, 2 thin omitted)

### Community 0 - "Main Activity & Theming"
Cohesion: 0.27
Nodes (7): Greeting(), GreetingPreview(), MainActivity, AthleticaTheme(), Bundle, ComponentActivity, Modifier

### Community 1 - "Launcher Icons (Low-Mid Density)"
Cohesion: 0.47
Nodes (6): App Launcher Icon (hdpi), Athletica App Icon (Round, HDPI), App Launcher Icon (mdpi), Athletica App Icon (Round, MDPI), App Icon (xhdpi), App Launcher Icon (Round, xhdpi)

### Community 2 - "Launcher Icons (High Density)"
Cohesion: 0.67
Nodes (4): App Launcher Icon (xxhdpi), App Icon (Round, xxhdpi), App Launcher Icon (xxxhdpi), App Icon (Round, xxxhdpi)

### Community 3 - "Gradle Wrapper Script"
Cohesion: 0.83
Nodes (3): gradlew script, die(), warn()

## Knowledge Gaps
- **2 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `App Icon (xhdpi)` connect `Launcher Icons (Low-Mid Density)` to `Launcher Icons (High Density)`?**
  _High betweenness centrality (0.019) - this node is a cross-community bridge._
- **Why does `App Launcher Icon (Round, xhdpi)` connect `Launcher Icons (Low-Mid Density)` to `Launcher Icons (High Density)`?**
  _High betweenness centrality (0.019) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `AthleticaTheme()` (e.g. with `GreetingPreview()` and `.onCreate()`) actually correct?**
  _`AthleticaTheme()` has 2 INFERRED edges - model-reasoned connections that need verification._