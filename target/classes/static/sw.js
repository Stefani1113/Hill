const CACHE = "hill-explorer-v1";
const URLS = ["/", "/movies", "/series"];

// Instala el SW y guarda las rutas principales en caché
    self.addEventListener("install", e => {
    e.waitUntil(
        caches.open(CACHE).then(cache => cache.addAll(URLS))
    );
    });

    // Intercepta peticiones: responde desde caché si está disponible
    self.addEventListener("fetch", e => {
    e.respondWith(
        caches.match(e.request).then(cached => cached || fetch(e.request))
    );
});