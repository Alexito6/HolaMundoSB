package aplicacion.controller;

import aplicacion.repository.model.Libro;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping("/libros")
public class LibroController {
    private List<Libro> misLibros = new ArrayList<>();
    public LibroController() {
        // Datos iniciales para probar
        misLibros.add(new Libro(1L, "El Quijote", "Cervantes"));
        misLibros.add(new Libro(2L, "1984", "George Orwell"));
    }
    // 1. READ: Devolver 200 OK (por defecto)
    @GetMapping
    public ResponseEntity<List<Libro>> listarTodo() {
        return ResponseEntity.ok(misLibros);
    }
    // 2. CREATE: Devolver 201 Created
    @PostMapping
    public ResponseEntity<Libro> guardar(@RequestBody Libro nuevoLibro) {
        misLibros.add(nuevoLibro);
        return new ResponseEntity<>(nuevoLibro, HttpStatus.CREATED);
    }
    // 3. UPDATE: Devolver 200 OK o 404 Not Found
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(@PathVariable Long id, @RequestBody Libro
            libroActualizado) {
        for (Libro l : misLibros) {
            if (l.getId().equals(id)) {
                l.setTitulo(libroActualizado.getTitulo());
                l.setAutor(libroActualizado.getAutor());
                return ResponseEntity.ok(l);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    // 4. DELETE: Devolver 204 No Content (estándar para borrado exitoso)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = misLibros.removeIf(l -> l.getId().equals(id));
        return eliminado ? ResponseEntity.noContent().build() :
                ResponseEntity.notFound().build();
    }
}
