# Design Decisions

- `MedicalEntity` centralizes identity and requires a display name.
- `Person` contains common person data; `Doctor` and `Patient` inherit it.
- Enums represent doctor specialization and appointment lifecycle status.
- `DataStore<T>` provides generic in-memory storage keyed by ID.
- `IdGenerator` uses the eager Singleton pattern and `AtomicInteger`.
- `BillSummary` is immutable: final class, final fields, no setters.
- `Patient.clone()` deep-copies its nested medical record.
- Appointment booking prints a notification as a simple Observer-style demonstration.
- CSV persistence uses try-with-resources and loads only when `--loadData` is supplied.
- Java Streams are used for doctor search and average-fee calculation.
