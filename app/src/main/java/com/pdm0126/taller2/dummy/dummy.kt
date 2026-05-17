package com.pdm0126.taller2.dummy

import com.pdm0126.taller2.model.Dish
import com.pdm0126.taller2.model.Restaurant

val dummyRestaurants = listOf(
    Restaurant(
        id = 1,
        name = "La Esquina de la Pupusa",
        description = "Pupusas tradicionales hechas al instante en comal de barro con ingredientes locales.",
        imageUrl = "https://images.unsplash.com/photo-1599974579688-8dbdd335c77f?q=80&w=800&auto=format&fit=crop",
        categories = listOf("Salvadoreña", "Típica", "Cena"),
        menu = listOf(
            Dish(101, "Pupusa Revuelta", "Frijol, queso y chicharrón.", "https://elsalvadorinfo.net/wp-content/uploads/2016/11/Pupusas-El-Salvador.jpg"),
            Dish(102, "Pupusa de Queso con Loroco", "Queso fundido mezclado con loroco fresco.", "https://i0.wp.com/www.silocomo.com/wp-content/uploads/2019/07/pupusas-salvadoreñas.jpg"),
            Dish(103, "Yuca Frita", "Porción de yuca frita acompañada de curtido, salsa y chicharrón.", "https://recetassalvadorenas.com/wp-content/uploads/2014/11/yuca-con-chicharron.jpg")
        )
    ),
    Restaurant(
        id = 2,
        name = "Dragon Wok",
        description = "Auténtica comida callejera asiática con especialidad en salteados al wok.",
        imageUrl = "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?q=80&w=800&auto=format&fit=crop",
        categories = listOf("Asiática", "Almuerzo", "Fusión"),
        menu = listOf(
            Dish(201, "Pollo Agridulce", "Trozos de pollo empanizado bañados en salsa agridulce con piña.", "https://images.unsplash.com/photo-1525755662778-989d0524087e?q=80&w=400&auto=format&fit=crop"),
            Dish(202, "Chow Mein de Res", "Fideos salteados con vegetales, salsa de soya y tiras de res.", "https://images.unsplash.com/photo-1585032226651-759b368d7246?q=80&w=400&auto=format&fit=crop"),
            Dish(203, "Rollitos de Primavera", "Orden de 3 rollitos fritos rellenos de vegetales mixtos.", "https://images.unsplash.com/photo-1544458385-d7293b2285b0?q=80&w=400&auto=format&fit=crop")
        )
    ),
    Restaurant(
        id = 3,
        name = "Burger Forge",
        description = "Hamburguesas artesanales estilo smash con ingredientes premium.",
        imageUrl = "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=800&auto=format&fit=crop",
        categories = listOf("Comida Rápida", "Americana", "Almuerzo"),
        menu = listOf(
            Dish(301, "Classic Smash", "Doble carne smash, queso cheddar, cebolla caramelizada y salsa especial.", "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?q=80&w=400&auto=format&fit=crop"),
            Dish(302, "Bacon BBQ", "Carne de res, tocino crujiente, aros de cebolla y salsa BBQ.", "https://images.unsplash.com/photo-1594212699903-ec8a3eca50f5?q=80&w=400&auto=format&fit=crop"),
            Dish(303, "Papas Trufadas", "Papas fritas con aceite de trufa blanca y queso parmesano rallado.", "https://images.unsplash.com/photo-1573010334382-02942853d149?q=80&w=400&auto=format&fit=crop")
        )
    ),
    Restaurant(
        id = 4,
        name = "Taquería El Chilango",
        description = "Tacos auténticos con tortillas hechas a mano y carnes marinadas al estilo mexicano.",
        imageUrl = "https://images.unsplash.com/photo-1504674900247-0877df9cc836?q=80&w=800&auto=format&fit=crop",
        categories = listOf("Mexicana", "Cena", "Antojitos"),
        menu = listOf(
            Dish(401, "Tacos al Pastor", "Orden de 3 tacos con carne de cerdo marinada, piña, cilantro y cebolla.", "https://images.unsplash.com/photo-1552332386-f8dd00dc2f85?q=80&w=400&auto=format&fit=crop"),
            Dish(402, "Gringa de Asada", "Tortilla de harina grande con queso fundido y carne asada.", "https://images.unsplash.com/photo-1551504734-5ee1c4a1479b?q=80&w=400&auto=format&fit=crop"),
            Dish(403, "Nachos Supremos", "Totopos bañados en queso, frijoles refritos, pico de gallo y jalapeños.", "https://images.unsplash.com/photo-1513456852971-30c0b8199d4d?q=80&w=400&auto=format&fit=crop")
        )
    ),
    Restaurant(
        id = 5,
        name = "Trattoria del Sol",
        description = "Cocina italiana clásica, pizzas en horno de leña y pastas frescas preparadas diariamente.",
        imageUrl = "https://images.unsplash.com/photo-1551183053-bf91a1d81141?q=80&w=800&auto=format&fit=crop",
        categories = listOf("Italiana", "Almuerzo", "Gourmet"),
        menu = listOf(
            Dish(501, "Pizza Margherita", "Salsa de tomate San Marzano, mozzarella fresca y albahaca.", "https://images.unsplash.com/photo-1574071318508-1cdbad80ad38?q=80&w=400&auto=format&fit=crop"),
            Dish(502, "Pasta Carbonara", "Spaghetti con guanciale auténtico, yema de huevo y queso pecorino.", "https://images.unsplash.com/photo-1612874742237-6526221588e3?q=80&w=400&auto=format&fit=crop"),
            Dish(503, "Tiramisú Clásico", "Postre italiano a base de café, bizcocho y queso mascarpone.", "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?q=80&w=400&auto=format&fit=crop")
        )
    ),
    Restaurant(
        id = 6,
        name = "Sopas de Mamá",
        description = "Caldos y sopas tradicionales para recargar energías, como los prepararía tu abuela.",
        imageUrl = "https://images.unsplash.com/photo-1547592166-23ac45744acd?q=80&w=800&auto=format&fit=crop",
        categories = listOf("Salvadoreña", "Típica", "Almuerzo"),
        menu = listOf(
            Dish(601, "Sopa de Gallina India", "Sopa con vegetales, acompañada de cuarto de gallina asada y arroz.", "https://images.unsplash.com/photo-1608500218900-2e11c7789edb?q=80&w=400&auto=format&fit=crop"),
            Dish(602, "Sopa de Pata", "Sopa tradicional con nervio, pata, tripa, plátano, yuca y elote.", "https://images.unsplash.com/photo-1512058560366-cd24270083cd?q=80&w=400&auto=format&fit=crop"),
            Dish(603, "Panes con Pollo", "Pan francés relleno de pollo guisado, escabeche, huevo duro y rábanos.", "https://images.unsplash.com/photo-1563379091339-03b21bc4a4f8?q=80&w=400&auto=format&fit=crop")
        )
    ),
    Restaurant(
        id = 7,
        name = "Café El Grano",
        description = "El mejor café de especialidad cultivado en altura, ideal para estudiar o relajarse.",
        imageUrl = "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?q=80&w=800&auto=format&fit=crop",
        categories = listOf("Cafetería", "Postres", "Desayuno"),
        menu = listOf(
            Dish(701, "Espresso Doble", "Extracción intensa de 60ml de nuestro grano de especialidad.", "https://images.unsplash.com/photo-1510591509098-f4fdc6d0ff04?q=80&w=400&auto=format&fit=crop"),
            Dish(702, "Frappé de Caramelo", "Bebida fría mezclada con hielo, café, leche y jarabe de caramelo.", "https://images.unsplash.com/photo-1572442388796-11668a67e53d?q=80&w=400&auto=format&fit=crop"),
            Dish(703, "Muffin de Arándanos", "Panecillo dulce horneado hoy mismo con arándanos frescos.", "https://images.unsplash.com/photo-1558961363-fa8fdf82db35?q=80&w=400&auto=format&fit=crop")
        )
    ),
    Restaurant(
        id = 8,
        name = "Cantina La Lucha",
        description = "Cantina contemporánea con comida mexicana reconfortante y ambiente festivo.",
        imageUrl = "https://images.unsplash.com/photo-1514362545857-3bc16c4c7d1b?q=80&w=800&auto=format&fit=crop",
        categories = listOf("Mexicana", "Almuerzo", "Cena"),
        menu = listOf(
            Dish(801, "Burrito Campechano", "Burrito gigante relleno de asada, chorizo, arroz, frijoles y aguacate.", "https://images.unsplash.com/photo-1584034300355-f120241ac24e?q=80&w=400&auto=format&fit=crop"),
            Dish(802, "Chilaquiles Verdes", "Totopos bañados en salsa verde picante con crema, queso y huevo estrellado.", "https://images.unsplash.com/photo-1533777857889-4be7c70b33f7?q=80&w=400&auto=format&fit=crop"),
            Dish(803, "Quesadilla Gigante", "Tortilla de harina de 30cm doblada por la mitad, repleta de queso Oaxaca.", "https://images.unsplash.com/photo-1593560708920-61dd98c46a4e?q=80&w=400&auto=format&fit=crop")
        )
    ),
    Restaurant(
        id = 9,
        name = "Sushi Héroe",
        description = "Cortes frescos de pescado y rollos creativos preparados al instante.",
        imageUrl = "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?q=80&w=800&auto=format&fit=crop",
        categories = listOf("Asiática", "Cena", "Fusión"),
        menu = listOf(
            Dish(901, "California Roll", "Rollo clásico con cangrejo, aguacate, pepino y ajonjolí tostado.", "https://images.unsplash.com/photo-1559466273-d95e72debaf8?q=80&w=400&auto=format&fit=crop"),
            Dish(902, "Nigiri de Salmón", "2 piezas de arroz de sushi cubiertas con cortes frescos de salmón.", "https://images.unsplash.com/photo-1617196034183-421b4917c92d?q=80&w=400&auto=format&fit=crop"),
            Dish(903, "Ramen Tonkotsu", "Fideos servidos en caldo espeso de cerdo con chashu, huevo marinado y nori.", "https://images.unsplash.com/photo-1557872240-50d2bb80c975?q=80&w=400&auto=format&fit=crop")
        )
    ),
    Restaurant(
        id = 10,
        name = "Pizzería Napoli",
        description = "El sabor de Nápoles en tu mesa. Pizzas de masa delgada y bordes aireados.",
        imageUrl = "https://images.unsplash.com/photo-1513104890138-7c749659a591?q=80&w=800&auto=format&fit=crop",
        categories = listOf("Italiana", "Comida Rápida", "Cena"),
        menu = listOf(
            Dish(1001, "Pizza Pepperoni", "Queso mozzarella abundante y rodajas de pepperoni curado.", "https://images.unsplash.com/photo-1628840042765-356cda07504e?q=80&w=400&auto=format&fit=crop"),
            Dish(1002, "Calzone de Carnes", "Masa de pizza doblada y rellena de ricotta, mozzarella, salchicha y jamón.", "https://images.unsplash.com/photo-1627308595229-7830a5c91f9f?q=80&w=400&auto=format&fit=crop"),
            Dish(1003, "Lasagna de Carne", "Capas de pasta, salsa boloñesa, bechamel y queso parmesano horneado.", "https://images.unsplash.com/photo-1551183053-bf91a1d81141?q=80&w=400&auto=format&fit=crop")
        )
    )
)
