# 🛡️ Vigía Cauca - Sistema de Visualización Georreferenciada de Incidentes y Alertas

[![Estado del Proyecto](https://img.shields.io/badge/Estado-En%20Desarrollo-brightgreen)](https://github.com/tu-usuario/vigia-cauca)
[![Metodología](https://img.shields.io/badge/Metodolog%C3%ADa-AUP%20%2B%20Scrum-blue)](https://github.com/tu-usuario/vigia-cauca)
[![Universidad](https://img.shields.io/badge/Universidad-del%20Cauca-orange)](https://github.com/tu-usuario/vigia-cauca)

> **Plataforma web para la gestión, visualización y análisis de incidentes de seguridad en el departamento del Cauca**

---

## 📋 Tabla de Contenidos

- [Acerca del Proyecto](#-acerca-del-proyecto)
- [Objetivos](#-objetivos)
- [Equipo de Trabajo](#-equipo-de-trabajo)
- [Tecnologías](#-tecnologías)
- [Metodología](#-metodología)
- [Cronograma](#-cronograma)
- [Estructura del Proyecto](#-estructura-del-proyecto)
- [Stakeholders](#-stakeholders)
- [Documentación](#-documentación)

---

## 🎯 Acerca del Proyecto

**Vigía Cauca** es un sistema de información web desarrollado por **BitNova** para la **Secretaría de Gobierno del Cauca**, orientado a la captación, gestión y visualización de datos de seguridad en los municipios del departamento del Cauca.

### Características Principales:
- ✅ Registro de eventos de seguridad en tiempo real
- ✅ Dashboard interactivo con mapas de calor georreferenciados
- ✅ Sistema de roles diferenciados (Administrador, Operador, Visitante)
- ✅ Generación de reportes en PDF y Excel
- ✅ Trazabilidad completa de cambios
- ✅ Visualización de estadísticas e indicadores

---

## 🎯 Objetivos

### Objetivo General
Desarrollar una aplicación web responsive que gestione los incidentes de orden público que se presentan en el Cauca para apoyar la toma de decisiones.

### Objetivos Específicos
1. Implementar autenticación y autorización basada en roles
2. Desarrollar módulo CRUD de novedades georreferenciadas
3. Implementar dashboards interactivos con gráficos y filtros dinámicos
4. Crear sistema de administración de usuarios con auditoría
5. Desarrollar módulo de generación de reportes exportables

---

## 👥 Equipo de Trabajo - BitNova

| Nombre | Rol Principal | Rol Scrum | Responsabilidades Clave |
|--------|--------------|-----------|-------------------------|
| **Ana Sofía Arango Yanza** | Líder de Proyecto | Scrum Master | Gestión del backlog, facilitación de ceremonias, comunicación con cliente |
| **Cristhian Camilo Uñas Ocaña** | Secretario | Desarrollador | Documentación, arquitectura de software, registro de acuerdos |
| **Juan Esteban Chavez Collazos** | Moderador | Desarrollador | Prototipos Figma, diseño de interfaces, facilitación de sesiones |
| **Juan Diego Pérez Martínez** | Interventor del Proyecto | Desarrollador | Validación de criterios de aceptación, plan de pruebas, control de calidad |
| **Juan Esteban Martínez Marín** | Web Master | Desarrollador | Integración técnica, revisión de pull requests, configuración de ambiente |

### Cliente / Stakeholders
| Nombre | Rol | Organización |
|--------|-----|--------------|
| **Emilse Castillo** | Clienta Intermediaria / Product Owner | Secretaría de Gobernación del Cauca |
| **Henry Laniado** | Tutor / Asesor Técnico | Universidad del Cauca|

---

## 💻 Tecnologías

### Stack Tecnológico
| Capa | Tecnología | Versión |
|------|------------|---------|
| **Frontend** | React + Recharts/ApexCharts | v18+ |
| **Backend** | Node.js | v20+ |
| **Base de Datos** | PostgreSQL | v15+ |
| **Control de Versiones** | Git + GitHub | - |
| **Diseño de Interfaces** | Figma | - |
| **Gestión del Proyecto** | Trello | - |
| **Documentación** | Google Workspace | - |
| **Comunicación** | Google Meet | - |

### Herramientas de Desarrollo
- ESLint + Prettier (Calidad de código)
- Semantic Versioning (Control de versiones)
- Feature Branching (Estrategia de ramas)

---

## 📊 Metodología

### Enfoque Híbrido: AUP + Scrum

**Agile Unified Process (AUP)** proporciona la estructura de alto nivel con 4 fases:
1. **Inicio** (13/02 - 12/03) - Definición del alcance
2. **Elaboración** (13/03 - 09/04) - Arquitectura y diseño
3. **Construcción** (10/04 - 21/05) - Desarrollo funcional
4. **Transición** (22/05 - 06/06) - Despliegue y cierre

**Scrum** se ejecuta dentro de cada fase con:
- Sprints de 2 semanas
- Ceremonias ágiles (Planning, Daily, Review, Retrospective)
- Entregas incrementales verificables

### Épicas del Proyecto
- **HE-01**: Gestión de Accesos y Seguridad
- **HE-02**: Registro y Consulta de Novedades
- **HE-03**: Visualización y Dashboard
- **HE-04**: Administración y Configuración
- **HE-05**: Módulo de Reportes

---

## 📅 Cronograma

| Fase | Sprints | Fechas | Duración | Entregables Principales |
|------|---------|--------|----------|-------------------------|
| **Inicio** | 0-1 | 13/02 - 12/03 | 4 semanas | Idea aprobada, Propuesta, HU validadas |
| **Elaboración** | 2-3 | 13/03 - 09/04 | 4 semanas | C4, DER, Prototipos Figma, Plan de Pruebas |
| **Construcción** | 4-6 | 10/04 - 21/05 | 6 semanas | Módulos HE-01 a HE-05 funcionales |
| **Transición** | 7 | 22/05 - 06/06 | 2 semanas | Despliegue, manuales, presentación final |

**Fecha de Entrega Final:** 6 de junio de 2026

---

## 📁 Estructura del Proyecto

```
vigia-cauca/
│
├── backend/ # API REST en Node.js
│ ├── src/
│ │ ├── controllers/
│ │ ├── models/
│ │ ├── routes/
│ │ ├── middleware/
│ │ └── utils/
│ ├── package.json
│ └── README.md
│
├── 📂 frontend/ # Aplicación React
│ ├── src/
│ │ ├── components/
│ │ ├── pages/
│ │ ├── services/
│ │ ├── hooks/
│ │ └── utils/
│ ├── package.json
│ └── README.md
│
├── documentacion/ # Documentación del proyecto
│ ├── 📂 metodologia/
│ │ ├── 📂 Fase_Inicio/
│ │ │ ├── Sprint_0/
│ │ │ └── Sprint_1/
│ │ ├── 📂 Fase_Elaboracion/
│ │ │ ├── Sprint_2/
│ │ │ └── Sprint_3/
│ │ ├── 📂 Fase_Construccion/
│ │ │ ├── Sprint_4/
│ │ │ ├── Sprint_5/
│ │ │ └── Sprint_6/
│ │ └── Fase_Transicion/
│ │ └── Sprint_7/
│ │
│ ├── 📂 requisitos/
│ ├── 📂 diseno/
│ ├── 📂 pruebas/
│ └── manuales/
│
── 📂 database/ # Scripts de base de datos
│ ├── migrations/
│ ├── seeds/
│ └── schema.sql
│
├── 📂 deploy/ # Configuración de despliegue
│ └── docker/
│
├── .gitignore
├── LICENSE
└── README.md

```
---

## 📚 Documentación

La documentación completa del proyecto se encuentra organizada en la carpeta `documentacion/` y sigue la estructura de la metodología AUP:

### Entregables por Fase

#### Fase de Inicio
- ✅ Idea de Proyecto aprobada
- ✅ Propuesta de Desarrollo v1.0
- ✅ Historias de Usuario validadas con cliente
- ✅ Backlog preliminar en Trello

#### Fase de Elaboración (En curso)
- 🔄 Arquitectura C4 (Contexto, Contenedores, Componentes)
- 🔄 Prototipos de interfaces en Figma
- 🔄 Modelo de datos (DER)
- 🔄 Plan de pruebas

#### Fase de Construcción
- ⏳ Módulos funcionales HE-01 a HE-05
- ⏳ Código versionado
- ⏳ Pruebas de integración

#### Fase de Transición
- ⏳ Manual de instalación
- ⏳ Guías de usuario
- ⏳ Presentación final

---

## 🔗 Enlaces de Interés

- [Tablero Trello](https://trello.com/invite/698ba5f736c0643029534884)
- [Diagrama de Gantt](#) *(Agregar link)*
- [Prototipos Figma](#) *(Agregar link)*
- [Documentación en Google Drive](#) *(Agregar link)*

---

## 📞 Contacto

**Equipo BitNova** - Universidad del Cauca  
**Cliente:** Secretaría de Gobierno del Cauca  
**Año:** 2026

---

<div align="center">

**Desarrollado con ❤️ por BitNova para la Gobernación del Cauca**

[![Universidad del Cauca](https://img.shields.io/badge/Universidad-del%20Cauca-orange?style=for-the-badge&logo=university)](https://www.unicauca.edu.co)
[![BitNova](https://img.shields.io/badge/Equipo-BitNova-blue?style=for-the-badge)](#)

</div>
