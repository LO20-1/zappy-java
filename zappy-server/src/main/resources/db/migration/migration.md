### Semantic Versioning
Semantic versioning follows the format `MAJOR.MINOR.PATCH`, where:

- **MAJOR** version increments indicate incompatible API changes.
- **MINOR** version increments add functionality in a backward-compatible manner.
- **PATCH** version increments indicate backward-compatible bug fixes.

### Guidelines for Versioning Database Migrations

1. **Major Version (X.0.0)**
    - **Use When:**
        - Introducing significant changes that might affect existing functionality.
        - Changes that require substantial refactoring.
        - Introducing breaking changes, such as removing columns, renaming tables, or changing column types.
    - **Example:**
        - Renaming an existing table.
        - Dropping columns or tables.

2. **Minor Version (0.X.0)**
    - **Use When:**
        - Adding new features in a backward-compatible manner.
        - Creating new tables, adding new columns, or adding new indexes.
        - Enhancing existing functionalities that do not affect the existing database schema.
    - **Example:**
        - Adding a new table (`camera`).
        - Adding a new column to an existing table.

3. **Patch Version (0.0.X)**
    - **Use When:**
        - Making backward-compatible bug fixes.
        - Fixing issues in the schema that do not involve adding new features or making significant changes.
        - Minor changes that don't affect the database structure, such as correcting typos or adjusting default values.
    - **Example:**
        - Correcting a typo in a column name.
        - Changing default values of columns without impacting existing data.

### Example Scenarios

1. **Adding a New Table (Minor)**
    - **Current Version:** `V1.0.0`
    - **New Version:** `V1.1.0`
    - **Change:** Adding a `camera` table.

2. **Adding a New Column (Minor)**
    - **Current Version:** `V1.1.0`
    - **New Version:** `V1.2.0`
    - **Change:** Adding a `last_accessed` column to the `refresh_token` table.

3. **Fixing a Typo (Patch)**
    - **Current Version:** `V1.1.0`
    - **New Version:** `V1.1.1`
    - **Change:** Fixing a typo in a column name in the `refresh_token` table.

4. **Breaking Change (Major)**
    - **Current Version:** `V1.1.0`
    - **New Version:** `V2.0.0`
    - **Change:** Renaming the `refresh_token` table to `user_token`.

By following these guidelines, you can ensure that your database versioning is consistent and reflects the scope and impact of your changes.