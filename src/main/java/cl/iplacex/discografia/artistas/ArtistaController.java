
package cl.iplacex.discografia.artistas;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ArtistaController {

    @Autowired
    private IArtistaRepository repositorio;

    @PostMapping(
        value = "/artista",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Object> HandleInsertArtistaRequest(
            @RequestBody Artista artista) {

        Artista guardado = repositorio.insert(artista);
        return new ResponseEntity<>(guardado, HttpStatus.CREATED);
    }

    @GetMapping(
        value = "/artistas",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<List<Artista>> HandleGetAristasRequest() {

        return new ResponseEntity<>(
            repositorio.findAll(), HttpStatus.OK
        );
    }

    @GetMapping(
        value = "/artista/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Object> HandleGetArtistaRequest(
            @PathVariable String id) {

        var resultado = repositorio.findById(id);

        if (resultado.isPresent()) {
            return new ResponseEntity<>(
                resultado.get(), HttpStatus.OK
            );
        }

        return new ResponseEntity<>(
            Map.of("error", "Artista no encontrado"),
            HttpStatus.NOT_FOUND
        );
    }

    @PutMapping(
        value = "/artista/{id}",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Object> HandleUpdateArtistaRequest(
            @PathVariable String id,
            @RequestBody Artista artista) {

        if (!repositorio.existsById(id)) {
            return new ResponseEntity<>(
                Map.of("error", "Artista no encontrado"),
                HttpStatus.NOT_FOUND
            );
        }

        artista._id = id;
        Artista actualizado = repositorio.save(artista);

        return new ResponseEntity<>(
            actualizado, HttpStatus.OK
        );
    }

    @DeleteMapping(
        value = "/artista/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Object> HandleDeleteArtistaRequest(
            @PathVariable String id) {

        if (!repositorio.existsById(id)) {
            return new ResponseEntity<>(
                Map.of("error", "Artista no encontrado"),
                HttpStatus.NOT_FOUND
            );
        }

        repositorio.deleteById(id);

        return new ResponseEntity<>(
            Map.of("mensaje", "Artista eliminado"),
            HttpStatus.OK
        );
    }
}
