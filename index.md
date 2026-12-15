---
title: Mis apuntes
---

# Mis apuntes

{% assign paginas = site.pages | where_exp: "p", "p.path contains '.md'" | where_exp: "p", "p.path != 'index.md'" | sort: "path" %}
{% assign grupos = paginas | group_by: "dir" %}

{% for g in grupos %}
## {{ g.name }}

{% for p in g.items %}
- [{{ p.name | remove: ".md" }}]({{ p.url | relative_url }})
{% endfor %}

{% endfor %}