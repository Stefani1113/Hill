package com.omdb.hill.controller;

import com.omdb.hill.dto.MovieDetailDto;
import com.omdb.hill.dto.SearchResultDto;
import com.omdb.hill.service.OmdbService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controlador web que maneja las rutas de la aplicación.
 * Usa @Controller (no @RestController) porque retorna vistas HTML con Thymeleaf.
 */
@Controller
public class MovieController {

    /** Servicio que realiza las peticiones a OMDb */
    private final OmdbService omdbService;

    public MovieController(OmdbService omdbService) {
        this.omdbService = omdbService;
    }

    // ─────────────────────────────────────────────
    // RUTA RAÍZ: Menú principal
    // ─────────────────────────────────────────────

    /**
     * Muestra el menú principal con las 4 opciones de consulta.
     * GET /  →  templates/index.html
     */
    @GetMapping("/")
    public String index() {
        return "index";
    }

    // ─────────────────────────────────────────────
    // CONSULTA 1: Listar series con "Hill"
    // ─────────────────────────────────────────────

    /**
     * Busca y muestra todas las series que contengan "Hill" en el título.
     * GET /series  →  templates/series-list.html
     */
    @GetMapping("/series")
    public String listSeries(Model model) {
        // Llama al servicio y agrega el resultado al modelo de Thymeleaf
        SearchResultDto result = omdbService.searchHillSeries();
        model.addAttribute("result", result);
        model.addAttribute("tipo", "Series");
        return "list";
    }

    // ─────────────────────────────────────────────
    // CONSULTA 2: Listar películas con "Hill"
    // ─────────────────────────────────────────────

    /**
     * Busca y muestra todas las películas que contengan "Hill" en el título.
     * GET /movies  →  templates/list.html
     */
    @GetMapping("/movies")
    public String listMovies(Model model) {
        SearchResultDto result = omdbService.searchHillMovies();
        model.addAttribute("result", result);
        model.addAttribute("tipo", "Películas");
        return "list";
    }

    // ─────────────────────────────────────────────
    // CONSULTA 3: Detalle de una serie
    // ─────────────────────────────────────────────

    /**
     * Muestra el detalle completo de una serie seleccionada.
     * El usuario elige el imdbID desde un <select> en la vista anterior.
     * GET /series/detail?id=tt6763664  →  templates/detail.html
     *
     * @param id imdbID de la serie (viene del parámetro del formulario)
     */
    @GetMapping("/series/detail")
    public String seriesDetail(@RequestParam String id, Model model) {
        MovieDetailDto detail = omdbService.getSeriesDetail(id);
        model.addAttribute("detail", detail);
        model.addAttribute("backUrl", "/series");
        model.addAttribute("backLabel", "← Volver a series");
        return "detail";
    }

    // ─────────────────────────────────────────────
    // CONSULTA 4: Detalle de una película
    // ─────────────────────────────────────────────

    /**
     * Muestra el detalle completo de una película seleccionada.
     * GET /movies/detail?id=tt0125439  →  templates/detail.html
     *
     * @param id imdbID de la película (viene del parámetro del formulario)
     */
    @GetMapping("/movies/detail")
    public String movieDetail(@RequestParam String id, Model model) {
        MovieDetailDto detail = omdbService.getMovieDetail(id);
        model.addAttribute("detail", detail);
        model.addAttribute("backUrl", "/movies");
        model.addAttribute("backLabel", "← Volver a películas");
        return "detail";
    }
}
