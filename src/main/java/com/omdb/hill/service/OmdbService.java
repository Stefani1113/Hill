package com.omdb.hill.service;

import com.omdb.hill.dto.MovieDetailDto;
import com.omdb.hill.dto.SearchResultDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

/**
 * Servicio que gestiona todas las peticiones a la API de OMDb.
 * Centraliza la lógica de conexión y manejo de errores de red.
 */
@Service
public class OmdbService {

    /** URL base de la API, leída desde application.yaml */
    @Value("${omdb.api.url}")
    private String apiUrl;

    /** API Key personal, leída desde application.yaml */
    @Value("${omdb.api.key}")
    private String apiKey;

    /** Cliente HTTP inyectado desde AppConfig */
    private final RestTemplate restTemplate;

    public OmdbService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // ─────────────────────────────────────────────
    // CONSULTA 1: Buscar SERIES que contengan "Hill"
    // ─────────────────────────────────────────────

    /**
     * Busca series en OMDb cuyo título contenga "Hill".
     * Endpoint: ?s=hill&type=series&apikey={key}
     *
     * @return SearchResultDto con la lista de series encontradas
     */
    public SearchResultDto searchHillSeries() {
        try {
            String url = apiUrl + "?s=hill&type=series&apikey={key}";
            SearchResultDto result = restTemplate.getForObject(url, SearchResultDto.class, apiKey);
            return result != null ? result : errorResult("No se recibió respuesta de la API");
        } catch (RestClientException e) {
            // Manejo de error de conexión
            return errorResult("Error de conexión con OMDb: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────
    // CONSULTA 2: Buscar PELÍCULAS que contengan "Hill"
    // ─────────────────────────────────────────────

    /**
     * Busca películas en OMDb cuyo título contenga "Hill".
     * Endpoint: ?s=hill&type=movie&apikey={key}
     *
     * @return SearchResultDto con la lista de películas encontradas
     */
    public SearchResultDto searchHillMovies() {
        try {
            String url = apiUrl + "?s=hill&type=movie&apikey={key}";
            SearchResultDto result = restTemplate.getForObject(url, SearchResultDto.class, apiKey);
            return result != null ? result : errorResult("No se recibió respuesta de la API");
        } catch (RestClientException e) {
            return errorResult("Error de conexión con OMDb: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────
    // CONSULTA 3: Detalle de una SERIE por su imdbID
    // ─────────────────────────────────────────────

    /**
     * Obtiene el detalle completo de una serie usando su ID de IMDb.
     * Endpoint: ?i={imdbID}&type=series&apikey={key}
     *
     * @param imdbID ID único de IMDb (ejemplo: tt6763664)
     * @return MovieDetailDto con todos los datos de la serie
     */
    public MovieDetailDto getSeriesDetail(String imdbID) {
        try {
            String url = apiUrl + "?i={id}&type=series&apikey={key}";
            MovieDetailDto detail = restTemplate.getForObject(url, MovieDetailDto.class, imdbID, apiKey);
            return detail != null ? detail : errorDetail("No se recibió respuesta de la API");
        } catch (RestClientException e) {
            return errorDetail("Error de conexión con OMDb: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────
    // CONSULTA 4: Detalle de una PELÍCULA por su imdbID
    // ─────────────────────────────────────────────

    /**
     * Obtiene el detalle completo de una película usando su ID de IMDb.
     * Endpoint: ?i={imdbID}&type=movie&apikey={key}
     *
     * @param imdbID ID único de IMDb (ejemplo: tt0125439)
     * @return MovieDetailDto con todos los datos de la película
     */
    public MovieDetailDto getMovieDetail(String imdbID) {
        try {
            String url = apiUrl + "?i={id}&type=movie&apikey={key}";
            MovieDetailDto detail = restTemplate.getForObject(url, MovieDetailDto.class, imdbID, apiKey);
            return detail != null ? detail : errorDetail("No se recibió respuesta de la API");
        } catch (RestClientException e) {
            return errorDetail("Error de conexión con OMDb: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────
    // Métodos auxiliares para manejo de errores
    // ─────────────────────────────────────────────

    /** Crea un SearchResultDto de error para mostrar al usuario */
    private SearchResultDto errorResult(String message) {
        SearchResultDto error = new SearchResultDto();
        error.setResponse("False");
        error.setError(message);
        return error;
    }

    /** Crea un MovieDetailDto de error para mostrar al usuario */
    private MovieDetailDto errorDetail(String message) {
        MovieDetailDto error = new MovieDetailDto();
        error.setResponse("False");
        error.setError(message);
        return error;
    }
}
