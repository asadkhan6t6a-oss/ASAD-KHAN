package com.example.data.model

object CatalogData {

    val categories = listOf(
        Category("all", "All Items", "الكل", "grid_view", "Discover Curated Luxury", 24),
        Category("fragrance", "Fragrances & Oud", "عطور وعود", "local_florist", "Signature Arabian Sillage", 6),
        Category("women", "Women's Fashion", "أزياء نسائية", "checkroom", "Haute Couture & Abayas", 5),
        Category("men", "Men's Luxury", "أزياء رجالية", "man", "Kandoras & Tailored Style", 5),
        Category("beauty", "Beauty & Glow", "جمال وعناية", "spa", "Gold Infused & Botanicals", 4),
        Category("home_bakhoor", "Home & Bakhoor", "ديكور وبخور", "fireplace", "Mabkharas & Pure Oud", 4),
        Category("jewelry", "Watches & Jewelry", "ساعات ومجوهرات", "watch", "Gold Souk & Fine Horology", 3)
    )

    val promoCodes = listOf(
        PromoCode("HABEEBY20", 20, 200.0, "20% OFF on orders over AED 200"),
        PromoCode("DUBAIEXPRESS", 15, 150.0, "15% OFF + Free Express Shipping"),
        PromoCode("EIDLUXE", 25, 400.0, "25% VIP Discount on Luxury Scents")
    )

    val defaultAddresses = listOf(
        Address(
            id = "addr_1",
            label = "Home",
            fullName = "Sheikha Al-Maktoum",
            phone = "+971 50 123 4567",
            street = "Al Wasl Road, Villa 42",
            buildingOrVilla = "Villa 42",
            area = "Jumeirah 2",
            emirate = "Dubai",
            isDefault = true
        ),
        Address(
            id = "addr_2",
            label = "Office",
            fullName = "Asad Khan",
            phone = "+971 52 987 6543",
            street = "Sheikh Zayed Road, Floor 34",
            buildingOrVilla = "Emirates Towers",
            area = "DIFC",
            emirate = "Dubai",
            isDefault = false
        ),
        Address(
            id = "addr_3",
            label = "Abu Dhabi Villa",
            fullName = "Fatima Al-Nahyan",
            phone = "+971 55 456 7890",
            street = "Corniche Beach Road",
            buildingOrVilla = "Al Bateen Villa 18",
            area = "Al Bateen",
            emirate = "Abu Dhabi",
            isDefault = false
        )
    )

    val products = listOf(
        // Fragrances
        Product(
            id = "hab_frag_01",
            title = "Royal Amber & Taif Rose Extrait de Parfum",
            titleAr = "عطر الورد الطائفي والعنبر الملكي",
            brand = "Habeeby Private Blend",
            category = "fragrance",
            subcategory = "Extrait de Parfum",
            priceAed = 480.0,
            originalPriceAed = 600.0,
            rating = 4.9f,
            reviewCount = 284,
            isBestseller = true,
            isSale = true,
            discountPercent = 20,
            description = "An opulent tribute to Arabian high perfumery. Infused with hand-picked Taif rose petals, centuries-aged amber resin, and velvety royal Madagascar vanilla.",
            fragranceNotes = FragranceNotes(
                top = "Taif Rose, Sparkling Pink Pepper, Saffron",
                heart = "Golden Amber, Bulgarian Damask Rose, Turkish Delight",
                base = "Aged Oud Wood, Madagascar Bourbon Vanilla, White Musk"
            ),
            sizes = listOf("50 ml", "100 ml", "200 ml"),
            deliveryEstimate = "Same-day in Dubai (within 3 hrs) • 24 hrs UAE",
            imageType = "perfume_royal"
        ),
        Product(
            id = "hab_frag_02",
            title = "Imperial Cambodian Oud Dehn Oil (Aged 12 Years)",
            titleAr = "دهن عود كمبودي معتق 12 سنة",
            brand = "Al-Mawaddah Reserve",
            category = "fragrance",
            subcategory = "Pure Oud Dehn",
            priceAed = 750.0,
            originalPriceAed = 920.0,
            rating = 5.0f,
            reviewCount = 142,
            isBestseller = true,
            isSale = true,
            discountPercent = 18,
            description = "100% pure, unadulterated aged Cambodian Agarwood oil. Earthy, honeyed sweet balsamic undertones that project with royal sillage for over 24 hours.",
            fragranceNotes = FragranceNotes(
                top = "Smoky Agarwood Resin, Honey Drops",
                heart = "Dark Sweet Balsam, Dried Fruit, Cinnamon Bark",
                base = "Deep Ancient Wood, Royal Leather, Civet Amber"
            ),
            sizes = listOf("Quarter Tola (3ml)", "Half Tola (6ml)", "1 Tola (12ml)"),
            deliveryEstimate = "Express Dubai Delivery • Insured Signature",
            imageType = "perfume_oud"
        ),
        Product(
            id = "hab_frag_03",
            title = "Dubai Midnight Saffron & Smoked Leather EDP",
            titleAr = "عطر زعفران منتصف الليل والجلد المدخن",
            brand = "Habeeby Signature",
            category = "fragrance",
            subcategory = "Eau de Parfum",
            priceAed = 390.0,
            rating = 4.8f,
            reviewCount = 98,
            isNew = true,
            description = "Captures the electric dusk of Downtown Dubai. Crisp Italian bergamot merges seamlessly into royal Iranian red saffron, dark Tuscan leather, and smoky incense.",
            fragranceNotes = FragranceNotes(
                top = "Royal Red Saffron, Italian Bergamot, Cardamom",
                heart = "Tuscan Black Leather, Midnight Jasmine, Olibanum",
                base = "Cedarwood, Patchouli, Smoked Vetiver"
            ),
            sizes = listOf("75 ml", "100 ml"),
            deliveryEstimate = "Same-day in Dubai • 1 day UAE",
            imageType = "perfume_saffron"
        ),
        Product(
            id = "hab_frag_04",
            title = "White Musk & Velvet Orchid Eau de Parfum",
            titleAr = "مسك أبيض وأوركيد مخملي",
            brand = "L'Atelier d'Orient",
            category = "fragrance",
            subcategory = "Eau de Parfum",
            priceAed = 320.0,
            originalPriceAed = 400.0,
            rating = 4.7f,
            reviewCount = 175,
            isSale = true,
            discountPercent = 20,
            description = "Soft, pristine, ethereal. A silky veil of celestial white musk enveloped in blooming black orchid petals and sweet powdery almond blossom.",
            fragranceNotes = FragranceNotes(
                top = "White Lotus, Crisp Pear, Almond Flower",
                heart = "Velvet Black Orchid, Heliotrope, Peony",
                base = "Pure Silk Musk, Sandalwood, Tonka Bean"
            ),
            sizes = listOf("50 ml", "100 ml"),
            deliveryEstimate = "Same-day Dubai • 1-2 days UAE",
            imageType = "perfume_musk"
        ),
        Product(
            id = "hab_frag_05",
            title = "Golden Bergamot & Smoked Cedar",
            titleAr = "برغموت ذهبي وأرز مدخن",
            brand = "Emirate Perfumes",
            category = "fragrance",
            subcategory = "Eau de Parfum",
            priceAed = 290.0,
            rating = 4.6f,
            reviewCount = 64,
            description = "A refreshing, sun-drenched Arabian citrus opening followed by deep aromatic Atlas cedarwood and warm coastal ambergris.",
            fragranceNotes = FragranceNotes(
                top = "Sunlit Calabrian Bergamot, Green Mandarin",
                heart = "Smoked Atlas Cedar, Nutmeg, Clary Sage",
                base = "Coastal Ambergris, Guaiac Wood, Vetiver"
            ),
            sizes = listOf("100 ml"),
            deliveryEstimate = "Same-day Dubai • 1-2 days UAE",
            imageType = "perfume_citrus"
        ),

        // Women's Fashion & Abayas
        Product(
            id = "hab_wom_01",
            title = "Royal Velvet Embroidered Silk Abaya - Midnight Emerald",
            titleAr = "عباية حرير مطرزة مخملية - زمردي ملكي",
            brand = "Maison Habeeby Couture",
            category = "women",
            subcategory = "Luxury Abayas",
            priceAed = 650.0,
            originalPriceAed = 850.0,
            rating = 4.9f,
            reviewCount = 89,
            isBestseller = true,
            isSale = true,
            discountPercent = 23,
            description = "Handcrafted in Dubai from pure Japanese washed silk crepe and accented with intricate golden metallic thread embroidery along the sleeves and hemline. Includes matching silk sheila.",
            sizes = listOf("52 (Petite)", "54 (Regular)", "56 (Tall)", "58 (Long)"),
            colors = listOf("Emerald Green", "Midnight Onyx", "Champagne Gold"),
            deliveryEstimate = "Tailored in UAE • Express 24h delivery",
            imageType = "fashion_abaya"
        ),
        Product(
            id = "hab_wom_02",
            title = "Pleated Organza Kaftan with Crystal Trim",
            titleAr = "قفطان أورجانزا بليسيه مع حبات الكريستال",
            brand = "Noor Couture Dubai",
            category = "women",
            subcategory = "Kaftans & Gowns",
            priceAed = 540.0,
            rating = 4.8f,
            reviewCount = 52,
            isNew = true,
            description = "A flowing architectural silhouette made of cascading shimmering organza, adorned with hand-set Swarovski crystal collar detailing. Perfect for celebrations and Eid gatherings.",
            sizes = listOf("Free Size (36-44 EU)", "Plus Size (46-50 EU)"),
            colors = listOf("Blush Rose", "Ivory Cream", "Midnight Blue"),
            deliveryEstimate = "Same-day in Dubai • 1 day UAE",
            imageType = "fashion_kaftan"
        ),
        Product(
            id = "hab_wom_03",
            title = "Metallic Champagne Silk Evening Gown",
            titleAr = "فستان سهرة حرير ميتاليك شامبانيا",
            brand = "Dubai Atelier",
            category = "women",
            subcategory = "Evening Wear",
            priceAed = 890.0,
            originalPriceAed = 1150.0,
            rating = 5.0f,
            reviewCount = 38,
            isSale = true,
            discountPercent = 22,
            description = "Dramatic liquid silk draped evening gown with an asymmetrical shoulder cape and subtle gold shimmer finish. Designed for Dubai gala evenings and red-carpet moments.",
            sizes = listOf("XS (34)", "S (36)", "M (38)", "L (40)", "XL (42)"),
            deliveryEstimate = "Free VIP Courier Delivery with garment bag",
            imageType = "fashion_gown"
        ),
        Product(
            id = "hab_wom_04",
            title = "French Lace Crepe Abaya - Noir Edition",
            titleAr = "عباية كريب بدانتيل فرنسي - الإصدار الأسود",
            brand = "Habeeby Luxe",
            category = "women",
            subcategory = "Luxury Abayas",
            priceAed = 490.0,
            rating = 4.7f,
            reviewCount = 76,
            description = "Lightweight breathable Nada crepe combined with authentic Chantilly lace sleeves. Effortless elegance for both daytime meetings and evening dinners.",
            sizes = listOf("52", "54", "56", "58", "60"),
            deliveryEstimate = "Same-day Dubai • 1-2 days UAE",
            imageType = "fashion_noir_abaya"
        ),

        // Men's Luxury
        Product(
            id = "hab_men_01",
            title = "Bespoke Italian Wool Kandora - Pure Sand",
            titleAr = "كندورة صوف إيطالي فاخرة - رملي نقي",
            brand = "Habeeby Homme",
            category = "men",
            subcategory = "Traditional Wear",
            priceAed = 420.0,
            rating = 4.9f,
            reviewCount = 112,
            isBestseller = true,
            description = "Tailored in Dubai from ultra-fine Super 130s Italian breathable tropical wool. Flawless drape, handcrafted tarboosha tassel, and custom mother-of-pearl buttons.",
            sizes = listOf("54 / M", "56 / L", "58 / XL", "60 / XXL"),
            colors = listOf("Desert Sand", "Alabaster White", "Charcoal Grey"),
            deliveryEstimate = "Next-day tailored delivery in UAE",
            imageType = "men_kandora"
        ),
        Product(
            id = "hab_men_02",
            title = "Hand-Stitched Arabic Camel Leather Sandals",
            titleAr = "نعال شرقي جلد جمل مخيط يدوياً",
            brand = "Royal Heritage Dubai",
            category = "men",
            subcategory = "Footwear",
            priceAed = 380.0,
            originalPriceAed = 480.0,
            rating = 4.8f,
            reviewCount = 94,
            isSale = true,
            discountPercent = 20,
            description = "Authentic Emirati traditional sandals hand-crafted from genuine vegetable-tanned camel leather with ergonomic memory foam footbed and gold buckle accents.",
            sizes = listOf("EU 40", "EU 41", "EU 42", "EU 43", "EU 44", "EU 45"),
            deliveryEstimate = "Same-day Dubai • 1-2 days UAE",
            imageType = "men_sandals"
        ),
        Product(
            id = "hab_men_03",
            title = "Classic Velvet Smoking Jacket - Onyx & Gold",
            titleAr = "جاكيت مخمل كلاسيكي - أسود وذهبي",
            brand = "Al-Qasr Tailors",
            category = "men",
            subcategory = "Formal Wear",
            priceAed = 790.0,
            rating = 4.9f,
            reviewCount = 45,
            isNew = true,
            description = "Premium midnight black cotton velvet blazer featuring quilted satin shawl lapels, gold silk interior lining, and braided frog button closures.",
            sizes = listOf("38R", "40R", "42R", "44R", "46R"),
            deliveryEstimate = "VIP Delivery in signature suit cover",
            imageType = "men_jacket"
        ),
        Product(
            id = "hab_men_04",
            title = "Ghazal Solid 18K Gold Plated Cufflinks",
            titleAr = "أزرار أكمام مطلية بذهب عيار 18 بتصميم الغزال",
            brand = "Habeeby Jewels",
            category = "men",
            subcategory = "Accessories",
            priceAed = 260.0,
            rating = 4.7f,
            reviewCount = 68,
            description = "Elegant Arabian gazelle motif carved in solid brass and triple-dipped in 18K yellow gold with natural onyx stone inlay.",
            sizes = listOf("Standard Fit"),
            deliveryEstimate = "Same-day Dubai • 1 day UAE",
            imageType = "men_cufflinks"
        ),

        // Beauty & Glow
        Product(
            id = "hab_beauty_01",
            title = "24K Pure Gold Infused Youth Elixir Serum",
            titleAr = "سيروم إكسير الشباب المركز مع رقائق الذهب عيار 24",
            brand = "Habeeby Derma Luxe",
            category = "beauty",
            subcategory = "Skincare",
            priceAed = 310.0,
            originalPriceAed = 390.0,
            rating = 4.9f,
            reviewCount = 310,
            isBestseller = true,
            isSale = true,
            discountPercent = 20,
            description = "Formulated with 99.9% real 24-karat gold flakes, botanical hyaluronic acid, organic prickly pear seed oil, and Damascus rose water for immediate luminous glass-skin glow.",
            sizes = listOf("30 ml", "50 ml"),
            deliveryEstimate = "Same-day in Dubai • 1-2 days UAE",
            imageType = "beauty_serum"
        ),
        Product(
            id = "hab_beauty_02",
            title = "Damascus Rose Hydrating Glow Mist (200ml)",
            titleAr = "ماء الورد الدمشقي المركز للترطيب والإشراق",
            brand = "Arabian Botanicals",
            category = "beauty",
            subcategory = "Skincare",
            priceAed = 140.0,
            rating = 4.8f,
            reviewCount = 182,
            description = "100% organic steam-distilled rosewater directly from Taif and Syrian organic mountain farms. Refreshes makeup and quenches desert skin with natural antioxidants.",
            sizes = listOf("200 ml"),
            deliveryEstimate = "Same-day in Dubai • 1 day UAE",
            imageType = "beauty_mist"
        ),
        Product(
            id = "hab_beauty_03",
            title = "Royal Honey & Gold Lip Plumping Gloss Trio",
            titleAr = "مجموعة ملمع الشفاه بالعسل الملكي والذهب",
            brand = "Habeeby Beauty",
            category = "beauty",
            subcategory = "Cosmetics",
            priceAed = 185.0,
            rating = 4.7f,
            reviewCount = 120,
            isNew = true,
            description = "Enriched with Yemen Sidr honey, peptide collagen booster, and micro-shimmer gold dust for non-sticky ultra-cushioned voluptuous lips.",
            sizes = listOf("Set of 3 (Shimmer Gold, Nude Saffron, Rosy Oud)"),
            deliveryEstimate = "Same-day Dubai",
            imageType = "beauty_lip"
        ),

        // Home & Bakhoor
        Product(
            id = "hab_home_01",
            title = "Heritage Carved Brass Electric Mabkhara Burner",
            titleAr = "مبخرة كهربائية تراثية من النحاس المنقوش",
            brand = "Al-Dhiyafa Collection",
            category = "home_bakhoor",
            subcategory = "Incense Burners",
            priceAed = 220.0,
            rating = 4.9f,
            reviewCount = 164,
            isBestseller = true,
            description = "Smokeless ceramic-core adjustable temperature burner for authentic oud wood chips and frankincense. Intricate Arabesque openwork casting in brushed antique brass.",
            sizes = listOf("Standard (18cm Height)"),
            deliveryEstimate = "Same-day Dubai • 1 day UAE",
            imageType = "home_mabkhara"
        ),
        Product(
            id = "hab_home_02",
            title = "Royal Sultan Agarwood Bakhoor Chips 100g",
            titleAr = "بخور رقائق العود الملكي الفاخر 100 جرام",
            brand = "Habeeby Heritage",
            category = "home_bakhoor",
            subcategory = "Pure Bakhoor",
            priceAed = 190.0,
            originalPriceAed = 240.0,
            rating = 5.0f,
            reviewCount = 215,
            isSale = true,
            discountPercent = 21,
            description = "High grade natural agarwood chips soaked in Taif rose oil, amber essential oils, and musk. Slowly releases an enchanting fragrance that lasts for days in your home.",
            sizes = listOf("100g Jar", "250g Jar"),
            deliveryEstimate = "Same-day in Dubai • 1-2 days UAE",
            imageType = "home_bakhoor_chips"
        ),

        // Watches & High Jewelry
        Product(
            id = "hab_jewel_01",
            title = "The Burj Chronograph Gold & Emerald Watch",
            titleAr = "ساعة البرج كرونوغراف ذهب وزمرد",
            brand = "Habeeby Horology",
            category = "jewelry",
            subcategory = "Luxury Timepieces",
            priceAed = 1450.0,
            originalPriceAed = 1900.0,
            rating = 4.9f,
            reviewCount = 88,
            isBestseller = true,
            isSale = true,
            discountPercent = 24,
            description = "Swiss automatic movement with sunburst emerald green dial, Roman & Eastern Arabic numerals, and 18K gold-PVD stainless steel case. Water-resistant 100m.",
            sizes = listOf("41mm Dial"),
            deliveryEstimate = "VIP Insured White-Glove Hand Delivery",
            imageType = "jewel_watch"
        ),
        Product(
            id = "hab_jewel_02",
            title = "Pavé Diamond Palm Leaf Pendant Necklace (18K Gold)",
            titleAr = "قلادة سعف النخيل المرصعة بالألماس ذهب عيار 18",
            brand = "Gold Souk Fine Jewels",
            category = "jewelry",
            subcategory = "Fine Jewelry",
            priceAed = 1850.0,
            rating = 5.0f,
            reviewCount = 41,
            description = "An iconic tribute to the UAE national date palm symbol. Crafted in solid 18K yellow gold set with 0.35 carats of VS clarity brilliant-cut diamonds.",
            sizes = listOf("45cm Chain (Adjustable to 40cm)"),
            deliveryEstimate = "Secure Insured Delivery with Authenticity Certificate",
            imageType = "jewel_necklace"
        )
    )

    val sampleReviews = listOf(
        ProductReview("rev_1", "Hind Al-Falasi", "Dubai, Downtown", 5.0f, "Yesterday", "The Taif Rose note is absolutely divine! Habeeby delivery was under 3 hours to Downtown. Signature box and free samples included!", true),
        ProductReview("rev_2", "Tariq Mansoor", "Abu Dhabi, Al Bateen", 5.0f, "3 days ago", "Authentic Cambodian oud, true 12 year aged quality. Sillage lasted through the next morning. Very pleased.", true),
        ProductReview("rev_3", "Layla K.", "Sharjah", 4.8f, "1 week ago", "The fabric of the silk abaya is top tier Japanese crepe. Fits like a glove. Will be ordering the emerald version next!", true)
    )
}
