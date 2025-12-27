# Scala Trait Composition

A Scala 3 project demonstrating trait-based composition, mixins, and polymorphism,
designed to showcase idiomatic Scala type modeling and runtime behavior composition.

## Overview

This repository focuses on modeling **capabilities** rather than rigid inheritance
hierarchies, using Scala traits and mixins.

## Covered Concepts

- Trait composition with `with`
- Multiple behavior reuse via traits
- Runtime mixins (`new Class with Trait`)
- Polymorphism through a common base trait
- Pattern matching on capabilities
- Capability-based design over inheritance

## Design Approach

Instead of deep inheritance trees, behavior is expressed through small, reusable traits
(e.g. swimming or climbing abilities) and composed dynamically at runtime.

This approach demonstrates idiomatic Scala design and clean separation of concerns.

## Tech Stack

- Scala 3
- sbt

## Run

```bash
sbt run
```