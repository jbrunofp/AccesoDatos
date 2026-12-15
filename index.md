---
title: Mis apuntes
---

# Mis apuntes

{% assign grupos = site.pages | where_exp: "p", "p.name contains '.md'" | where_exp: "p", "p.url != '/'" | group_by: "dir" | sort: "name" %}
{% for g in grupos %}
## {{ g.name }}
{% assign items = g.items | sort: "name" %}
{% for p in items %}
- [{{ p.title | default: p.name }}]({{ p.url | relative_url }})
{% endfor %}
{% endfor %}