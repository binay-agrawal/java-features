/**
 * Compact source files allow a Java program to omit an explicit class
 * declaration.
 *
 * The compiler supplies an implicitly declared class, and an instance
 * {@code main} method can serve as the entry point without a {@code static}
 * modifier. The feature also provides convenient access to basic console I/O.
 *
 * Compact source files are useful for short learning exercises, one-off
 * command-line utilities, and small scripts where a separate class
 * declaration would add ceremony without clarifying the program.
 */
void main() {
    // Compact source files make the IO helper available without an import.
    IO.println("Hello from a compact source file.");
}
