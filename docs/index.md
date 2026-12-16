---
title: Inicio
---

{% assign paginas = site.pages | where_exp: "p", "p.path contains '.md'" | where_exp: "p", "p.path != 'index.md'" | sort: "path" %}
{% assign destino = paginas | last %}

<meta http-equiv="refresh" content="0; url={{ destino.url | relative_url }}">

Redirigiendo… <a href="{{ destino.url | relative_url }}">pulsa aquí</a> si no ocurre automáticamente.