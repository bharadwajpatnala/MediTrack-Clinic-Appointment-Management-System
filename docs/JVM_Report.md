# JVM Report

## Class Loader
The class loader loads compiled `.class` bytecode into the JVM. The main stages are loading, linking (verification, preparation and resolution), and initialization. Common built-in loaders include the bootstrap, platform and application class loaders.

## Runtime Data Areas
- **Heap:** shared memory where objects and arrays are allocated; garbage collection reclaims unreachable objects.
- **Java Stacks:** each thread has a stack containing frames for method calls, local variables and partial results.
- **Method Area:** stores class-level structures such as runtime constant pools, field and method metadata, and bytecode. Its implementation is JVM-specific.
- **PC Register:** each thread has a program-counter register tracking the current JVM instruction; its value is undefined while executing a native method.

## Execution Engine
The execution engine runs bytecode. It may interpret instructions and compile frequently executed code to native machine code.

## Interpreter vs JIT Compiler
The interpreter executes bytecode instruction by instruction. The Just-In-Time (JIT) compiler identifies frequently executed code and compiles it to native machine code to improve performance. JVM implementations commonly combine both approaches.

## Write Once, Run Anywhere
Java source is compiled into platform-independent bytecode. A compatible JVM on each operating system executes that bytecode, providing portability. Native libraries and platform-specific dependencies can still affect portability.
