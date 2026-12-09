# Repository guide

This repository is a collection of small, independently runnable Java feature
examples. Keep that learning-first structure when making changes.

## Structure

- `java21/<feature>/Main.java` and its `README.md` contain one Java 21 example.
- `java25/<feature>/Main.java` and its `README.md` contain one Java 25 example.
- Each feature directory must run on its own; don't add dependencies between
  feature examples.
- Use the smallest complete example that demonstrates the feature.

## Changes

- Keep examples compatible with their directory's Java language level.
- Prefer standard-library APIs and avoid preview features unless an example is
  explicitly labeled as preview.
- Add concise comments only where they clarify the feature or a non-obvious
  behavior.
- Update the relevant feature README and the root feature index when adding or
  renaming an example.
- Include a runnable command in every feature README.
