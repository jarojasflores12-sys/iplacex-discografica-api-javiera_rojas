
package cl.iplacex.discografia.discos;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.iplacex.discografia.artistas.IArtistaRepository;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class DiscoController {

    @Autowired
    private IDiscoRepository repositorio;

    @Autowired
    private IArtistaRepository artistaRepositorio;

    @PostMapping(
        value = "/disco",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Object> HandlePostDiscoRequest(
            @RequestBody Disco disco) {

        if (disco.idArtista == null ||
                disco.idArtista.isBlank()) {
            return new ResponseEntity<>(
                Map.of("error", "Falta el id del artista"),
                HttpStatus.BAD_REQUEST
            );
        }

        if (!artistaRepositorio.existsById(disco.idArtista)) {
            return new ResponseEntity<>(
                Map.of("error", "Artista no encontrado"),
                HttpStatus.NOT_FOUND
            );
        }

        Disco guardado = repositorio.insert(disco);

        return new ResponseEntity<>(
            guardado, HttpStatus.CREATED
        );
    }

    @GetMapping(
        value = "/discos",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<List<Disco>> HandleGetDiscosRequest() {

        return new ResponseEntity<>(
            repositorio.findAll(), HttpStatus.OK
        );
    }

    @GetMapping(
        value = "/disco/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Object> HandleGetDiscoRequest(
            @PathVariable String id) {

        var resultado = repositorio.findById(id);

        if (resultado.isPresent()) {
            return new ResponseEntity<>(
                resultado.get(), HttpStatus.OK
            );
        }

        return new ResponseEntity<>(
            Map.of("error", "Disco no encontrado"),
            HttpStatus.NOT_FOUND
        );
    }

    @GetMapping(
        value = "/artista/{id}/discos",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<List<Disco>>
            HandleGetDiscosByArtistaRequest(
                @PathVariable String id) {

        List<Disco> discos =
            repositorio.findDiscosByIdArtista(id);

        return new ResponseEntity<>(
            discos, HttpStatus.OK
        );
    }
}
