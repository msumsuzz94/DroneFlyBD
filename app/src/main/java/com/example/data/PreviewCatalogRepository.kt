package com.example.data

import com.example.R
import com.example.model.HomeSectionType
import com.example.model.NewsArticle
import com.example.model.Product
import com.example.model.ProductCategory
import com.example.model.ProductSpecs
import com.example.model.PromoBanner
import com.example.model.StockStatus
import com.example.model.SupportContactInfo

/**
 * Visual UI Preview dataset structured for seamless hydration from Laravel `/api/v1` endpoints.
 * No fake backend transactions or simulated orders are executed here.
 */
object PreviewCatalogRepository {

    val supportInfo = SupportContactInfo()

    val promoBanners = listOf(
        PromoBanner(
            id = "banner_mavic",
            badgeEn = "FLAGSHIP AERIAL",
            badgeBn = "ফ্ল্যাগশিপ সিরিজ",
            titleEn = "DJI Mavic & Air Pro Series",
            titleBn = "ডিজেআই ম্যাভিক ও এয়ার প্রো সিরিজ",
            subtitleEn = "Official 1-Year Warranty • Up to 36 Months Bank EMI",
            subtitleBn = "অফিসিয়াল ১ বছরের ওয়ারেন্টি • ৩৬ মাস পর্যন্ত ব্যাংক ইএমআই",
            ctaEn = "Explore Pro Drones",
            ctaBn = "প্রো ড্রোন দেখুন",
            targetCategoryId = "cat_pro_drones",
            imageRes = R.drawable.img_hero_drone
        ),
        PromoBanner(
            id = "banner_mini",
            badgeEn = "UNDER 249G",
            badgeBn = "২৪৯ গ্রামের নিচে",
            titleEn = "Compact Creator & Travel Drones",
            titleBn = "ট্রাভেল ও কন্টেন্ট ক্রিয়েটর ড্রোন",
            subtitleEn = "True Vertical 4K HDR • Omnidirectional Obstacle Sensing",
            subtitleBn = "৪কে এইচডিআর ভিডিও • ৩৬০° অবস্ট্যাকল সেন্সিং",
            ctaEn = "Shop Mini Series",
            ctaBn = "মিনি সিরিজ দেখুন",
            targetCategoryId = "cat_mini_drones",
            imageRes = R.drawable.img_mini_drone
        ),
        PromoBanner(
            id = "banner_enterprise",
            badgeEn = "ENTERPRISE & AGRI BD",
            badgeBn = "এন্টারপ্রাইজ ও কৃষি",
            titleEn = "DJI Enterprise, Matrice & Agras",
            titleBn = "ডিজেআই এন্টারপ্রাইজ ও অ্যাগ্রাস সিরিজ",
            subtitleEn = "Thermal Inspection, LiDAR Mapping & Precision Agriculture",
            subtitleBn = "থার্মাল ইন্সপেকশন, ম্যাপিং ও স্মার্ট কৃষি সমাধান",
            ctaEn = "Request Enterprise Quote",
            ctaBn = "কোটেশন অনুরোধ করুন",
            targetCategoryId = "cat_enterprise",
            imageRes = R.drawable.img_enterprise_drone
        )
    )

    val categories = listOf(
        ProductCategory(
            id = "cat_mini_drones",
            titleEn = "DJI Mini Series",
            titleBn = "ডিজেআই মিনি সিরিজ",
            subtitleEn = "Ultralight <249g camera drones",
            subtitleBn = "হালকা ও পোর্টেবল ক্যামেরা ড্রোন",
            subcategories = listOf("Mini 4 Pro", "Mini 3", "DJI Neo", "Mini 4K"),
            imageRes = R.drawable.img_mini_drone
        ),
        ProductCategory(
            id = "cat_pro_drones",
            titleEn = "Mavic & Air Pro",
            titleBn = "ম্যাভিক ও এয়ার প্রো",
            subtitleEn = "Dual-camera & Hasselblad cinema",
            subtitleBn = "ডুয়েল-ক্যামেরা ও সিনেমাটিক ড্রোন",
            subcategories = listOf("Mavic 3 Pro", "Air 3S", "Air 3", "Cine Series"),
            imageRes = R.drawable.img_hero_drone
        ),
        ProductCategory(
            id = "cat_fpv",
            titleEn = "FPV & Avata",
            titleBn = "এফপিভি ও অ্যাভাটা",
            subtitleEn = "Immersive cinewhoop & goggles",
            subtitleBn = "ইমার্সিভ এফপিভি ফ্লাইং অভিজ্ঞতা",
            subcategories = listOf("Avata 2", "Goggles 3", "FPV Controller"),
            imageRes = R.drawable.img_hero_drone
        ),
        ProductCategory(
            id = "cat_accessories",
            titleEn = "Gimbals & Creator",
            titleBn = "গিম্বল ও অ্যাক্সেসরিজ",
            subtitleEn = "Osmo, Ronin, Mic & Batteries",
            subtitleBn = "ওসমো, রনিন, মাইক ও ব্যাটারি",
            subcategories = listOf("Osmo Mobile", "DJI Mic 2", "RS 4 Gimbal", "Batteries"),
            imageRes = R.drawable.img_gimbal_kit
        ),
        ProductCategory(
            id = "cat_enterprise",
            titleEn = "Enterprise & Agri",
            titleBn = "এন্টারপ্রাইজ ও কৃষি",
            subtitleEn = "Matrice, Agras, Dock & Payloads",
            subtitleBn = "ম্যাট্রিস, অ্যাগ্রাস ও ডক সলিউশন",
            subcategories = listOf("Matrice 350 RTK", "Agras T50", "DJI Dock 2", "Zenmuse"),
            imageRes = R.drawable.img_enterprise_drone,
            isEnterprise = true
        ),
        ProductCategory(
            id = "cat_preorder",
            titleEn = "Pre-Order Zone",
            titleBn = "প্রি-অর্ডার জোন",
            subtitleEn = "Reserve upcoming global launches",
            subtitleBn = "আসন্ন নতুন মডেল প্রি-বুক করুন",
            subcategories = listOf("New Releases", "Enterprise Orders", "Custom Kits"),
            imageRes = R.drawable.img_mini_drone
        )
    )

    val products = listOf(
        Product(
            id = "df-mini4pro",
            slug = "dji-mini-4-pro-fly-more-combo",
            name = "DJI Mini 4 Pro (RC 2 Fly More)",
            categoryId = "cat_mini_drones",
            subcategory = "Mini 4 Pro",
            brand = "DJI",
            seriesTag = "MINI SERIES",
            priceBdt = 114500,
            originalPriceBdt = 124000,
            stockStatus = StockStatus.IN_STOCK,
            rating = 4.9,
            reviewCount = 86,
            imageRes = R.drawable.img_mini_drone,
            galleryRes = listOf(R.drawable.img_mini_drone, R.drawable.img_hero_drone),
            shortSummaryEn = "Sub-249g flagship mini drone with omnidirectional obstacle avoidance, 4K/60fps HDR vertical shooting, and 20km O4 transmission.",
            shortSummaryBn = "২৪৯ গ্রামের নিচে ৩৬০° অবস্ট্যাকল সেন্সিং, ৪কে/৬০এফপিএস এইচডিআর ভিডিও এবং ২০ কিমি রেঞ্জের ফ্ল্যাগশিপ মিনি ড্রোন।",
            highlights = listOf(
                "Under 249g foldable travel frame",
                "Omnidirectional binocular vision sensing",
                "4K/60fps HDR True Vertical Shooting",
                "DJI RC 2 screen controller included"
            ),
            specs = ProductSpecs(
                camera = "48MP 1/1.3\" CMOS • f/1.7",
                flightTime = "34 mins (45 mins Plus)",
                maxRange = "20 km (O4 Video)",
                weight = "< 249 g",
                sensor = "Omnidirectional Vision",
                videoResolution = "4K/60fps HDR • 4K/100fps",
                battery = "2590 mAh Intelligent Li-ion",
                controller = "DJI RC 2 (Built-in Screen)",
                warranty = "1 Year Official DJI Support"
            ),
            sections = setOf(
                HomeSectionType.EXCLUSIVE_OFFERS,
                HomeSectionType.BEST_SELLING,
                HomeSectionType.DJI_DRONE_SERIES,
                HomeSectionType.CREATOR_CHOICE
            ),
            variants = listOf("RC-N2 Standard", "RC 2 Single", "RC 2 Fly More Combo")
        ),
        Product(
            id = "df-neo",
            slug = "dji-neo-palm-vlog-drone",
            name = "DJI Neo Motion Fly More",
            categoryId = "cat_mini_drones",
            subcategory = "DJI Neo",
            brand = "DJI",
            seriesTag = "NEW ARRIVAL",
            priceBdt = 28500,
            originalPriceBdt = 31500,
            stockStatus = StockStatus.IN_STOCK,
            rating = 4.8,
            reviewCount = 54,
            imageRes = R.drawable.img_mini_drone,
            galleryRes = listOf(R.drawable.img_mini_drone, R.drawable.img_gimbal_kit),
            shortSummaryEn = "135g palm-takeoff AI subject tracking vlog drone with full propeller guards and 4K stabilized video.",
            shortSummaryBn = "মাত্র ১৩৫ গ্রাম ওজনের পাম-টেকঅফ এআই ট্র্যাকিং ভ্লগ ড্রোন ও ৪কে স্টেবিলাইজড ক্যামেরা।",
            highlights = listOf(
                "135g ultralight with full prop guards",
                "Palm takeoff & landing without remote",
                "AI Subject Tracking & QuickShots",
                "Voice, phone, or RC control"
            ),
            specs = ProductSpecs(
                camera = "12MP 1/2\" CMOS",
                flightTime = "18 mins",
                maxRange = "10 km (with RC-N3)",
                weight = "135 g",
                sensor = "Downward Infrared & Vision",
                videoResolution = "4K/30fps RockSteady",
                battery = "1435 mAh",
                controller = "Phone App / RC-N3",
                warranty = "1 Year Official DJI Support"
            ),
            sections = setOf(
                HomeSectionType.NEW_ARRIVALS,
                HomeSectionType.BEST_SELLING,
                HomeSectionType.DJI_DRONE_SERIES,
                HomeSectionType.CREATOR_CHOICE
            ),
            variants = listOf("Standard Drone Only", "Fly More Combo (3 Batteries)")
        ),
        Product(
            id = "df-air3s",
            slug = "dji-air-3s-fly-more-rc2",
            name = "DJI Air 3S Fly More (RC 2)",
            categoryId = "cat_pro_drones",
            subcategory = "Air 3S",
            brand = "DJI",
            seriesTag = "NEW ARRIVAL",
            priceBdt = 179000,
            originalPriceBdt = 189000,
            stockStatus = StockStatus.IN_STOCK,
            rating = 4.9,
            reviewCount = 41,
            imageRes = R.drawable.img_hero_drone,
            galleryRes = listOf(R.drawable.img_hero_drone, R.drawable.img_mini_drone),
            shortSummaryEn = "1-inch CMOS primary + 70mm medium tele dual-camera drone with Nightscape LiDAR obstacle sensing.",
            shortSummaryBn = "১-ইঞ্চি মেইন সেন্সর ও ৭০মিমি টেলিফটো ডুয়েল ক্যামেরা সহ নাইটস্কেপ লিডার সেফটি ড্রোন।",
            highlights = listOf(
                "1\" CMOS 50MP wide + 48MP 3x tele",
                "Forward-facing LiDAR for night flight",
                "14 stops dynamic range 4K/60fps HDR",
                "45-minute max flight time"
            ),
            specs = ProductSpecs(
                camera = "50MP 1\" CMOS + 48MP 70mm Tele",
                flightTime = "45 mins",
                maxRange = "20 km (O4)",
                weight = "724 g",
                sensor = "Omnidirectional + Forward LiDAR",
                videoResolution = "4K/60fps HDR • 4K/120fps",
                battery = "4276 mAh Li-ion 4S",
                controller = "DJI RC 2",
                warranty = "1 Year Official DJI Support"
            ),
            sections = setOf(
                HomeSectionType.EXCLUSIVE_OFFERS,
                HomeSectionType.NEW_ARRIVALS,
                HomeSectionType.DJI_DRONE_SERIES
            )
        ),
        Product(
            id = "df-mavic3pro",
            slug = "dji-mavic-3-pro-cine",
            name = "DJI Mavic 3 Pro (Hasselblad)",
            categoryId = "cat_pro_drones",
            subcategory = "Mavic 3 Pro",
            brand = "DJI",
            seriesTag = "CINEMA FLAGSHIP",
            priceBdt = 265000,
            originalPriceBdt = 282000,
            stockStatus = StockStatus.LIMITED,
            rating = 5.0,
            reviewCount = 32,
            imageRes = R.drawable.img_hero_drone,
            galleryRes = listOf(R.drawable.img_hero_drone),
            shortSummaryEn = "Triple-camera cinema drone featuring 4/3 CMOS Hasselblad main sensor and dual telephoto lenses.",
            shortSummaryBn = "৪/৩ সিএমওএস হ্যাসেলব্লাড ট্রিপল-ক্যামেরা ফ্ল্যাগশিপ সিনেমা ড্রোন।",
            highlights = listOf(
                "4/3 CMOS Hasselblad 5.1K camera",
                "70mm + 166mm dual optical tele lenses",
                "43 mins max flight time",
                "Apple ProRes (Cine edition option)"
            ),
            specs = ProductSpecs(
                camera = "20MP 4/3 Hasselblad + Dual Tele",
                flightTime = "43 mins",
                maxRange = "15 km (O3+)",
                weight = "958 g",
                sensor = "Omnidirectional APAS 5.0",
                videoResolution = "5.1K/50fps • 4K/120fps",
                battery = "5000 mAh LiPo 4S",
                controller = "DJI RC / RC Pro",
                warranty = "1 Year Official DJI Support"
            ),
            sections = setOf(
                HomeSectionType.BEST_SELLING,
                HomeSectionType.DJI_DRONE_SERIES,
                HomeSectionType.CREATOR_CHOICE
            )
        ),
        Product(
            id = "df-avata2",
            slug = "dji-avata-2-fpv-fly-more",
            name = "DJI Avata 2 Fly More (3 Bat)",
            categoryId = "cat_fpv",
            subcategory = "Avata 2",
            brand = "DJI",
            seriesTag = "FPV",
            priceBdt = 132000,
            originalPriceBdt = 139000,
            stockStatus = StockStatus.PRE_ORDER,
            rating = 4.9,
            reviewCount = 27,
            imageRes = R.drawable.img_hero_drone,
            galleryRes = listOf(R.drawable.img_hero_drone),
            shortSummaryEn = "Adrenaline-ready FPV cinewhoop bundled with Goggles 3 and RC Motion 3 for intuitive acro flight.",
            shortSummaryBn = "ডিজেআই গগলস ৩ ও মোশন ৩ কন্ট্রোলার সহ আল্ট্রা-ওয়াইড ৪কে এফপিভি ড্রোন।",
            highlights = listOf(
                "155° ultra-wide 4K/60fps HDR",
                "Includes Goggles 3 + RC Motion 3",
                "Easy ACRO one-push flips & rolls",
                "Integrated propeller guard safety"
            ),
            specs = ProductSpecs(
                camera = "12MP 1/1.3\" CMOS 155° FOV",
                flightTime = "23 mins",
                maxRange = "13 km (O4)",
                weight = "377 g",
                sensor = "Binocular Downward & Backward",
                videoResolution = "4K/60fps • 10-bit D-Log M",
                battery = "2150 mAh",
                controller = "DJI RC Motion 3 + Goggles 3",
                warranty = "1 Year Official DJI Support"
            ),
            sections = setOf(
                HomeSectionType.PRE_ORDER_ZONE,
                HomeSectionType.DJI_DRONE_SERIES
            )
        ),
        Product(
            id = "df-osmo-mic-kit",
            slug = "dji-osmo-mobile-6-mic-2-bundle",
            name = "DJI Osmo Mobile 6 + Mic 2 Kit",
            categoryId = "cat_accessories",
            subcategory = "Osmo Mobile",
            brand = "DJI",
            seriesTag = "CREATOR KIT",
            priceBdt = 44500,
            originalPriceBdt = 49000,
            stockStatus = StockStatus.IN_STOCK,
            rating = 4.8,
            reviewCount = 63,
            imageRes = R.drawable.img_gimbal_kit,
            galleryRes = listOf(R.drawable.img_gimbal_kit),
            shortSummaryEn = "3-axis smartphone stabilizer paired with 32-bit float internal recording wireless microphone kit.",
            shortSummaryBn = "স্মার্টফোনের ৩-অ্যাক্সিস গিম্বল স্টেবিলাইজার এবং ৩২-বিট ফ্লোট ওয়্যারলেস মাইক্রোফোন সেট।",
            highlights = listOf(
                "ActiveTrack 6.0 smartphone gimbal",
                "Built-in extension rod & magnetic clamp",
                "DJI Mic 2 250m range + charging case",
                "Intelligent noise cancelling"
            ),
            specs = ProductSpecs(
                camera = "Supports Phones up to 290g",
                flightTime = "6.5 hrs Gimbal / 18 hrs Mic",
                maxRange = "250 m Audio Link",
                weight = "309 g Gimbal",
                sensor = "3-Axis Mechanical Stabilization",
                videoResolution = "32-bit Float Internal Audio",
                battery = "1000 mAh / 3250 mAh Case",
                controller = "Status Panel + Side Wheel",
                warranty = "1 Year Official Support"
            ),
            sections = setOf(
                HomeSectionType.EXCLUSIVE_OFFERS,
                HomeSectionType.DJI_ACCESSORIES,
                HomeSectionType.CREATOR_CHOICE
            ),
            variants = listOf("Combo Kit", "Gimbal Only", "Mic 2 (2TX + 1RX)")
        ),
        Product(
            id = "df-rs4-pro",
            slug = "dji-rs-4-camera-gimbal",
            name = "DJI RS 4 Combo Gimbal",
            categoryId = "cat_accessories",
            subcategory = "RS 4 Gimbal",
            brand = "DJI",
            seriesTag = "ACCESSORIES",
            priceBdt = 76000,
            originalPriceBdt = null,
            stockStatus = StockStatus.IN_STOCK,
            rating = 4.9,
            reviewCount = 19,
            imageRes = R.drawable.img_gimbal_kit,
            galleryRes = listOf(R.drawable.img_gimbal_kit),
            shortSummaryEn = "2nd-gen native vertical shooting mirrorless camera stabilizer supporting 3kg cinema payloads.",
            shortSummaryBn = "মিররলেস ও সিনেমা ক্যামেরার জন্য ৩ কেজি পে-লোড সমৃদ্ধ প্রফেশনাল গিম্বল।",
            highlights = listOf(
                "3kg (6.6 lbs) tested payload capacity",
                "Native 2nd-gen vertical shooting",
                "Teflon-coated axis arms",
                "Automated axis locks"
            ),
            specs = ProductSpecs(
                camera = "Mirrorless / DSLR up to 3 kg",
                flightTime = "12 hrs Battery Grip",
                maxRange = "Bluetooth 5.0 Shutter",
                weight = "1.06 kg",
                sensor = "4th-Gen RS Stabilization",
                videoResolution = "Supports Vertical & Horizontal",
                battery = "BG21 3000 mAh",
                controller = "1.8\" OLED Touchscreen",
                warranty = "1 Year Official Support"
            ),
            sections = setOf(
                HomeSectionType.DJI_ACCESSORIES,
                HomeSectionType.NEW_ARRIVALS
            )
        ),
        Product(
            id = "df-matrice-350",
            slug = "dji-matrice-350-rtk-enterprise",
            name = "DJI Matrice 350 RTK",
            categoryId = "cat_enterprise",
            subcategory = "Matrice 350 RTK",
            brand = "DJI Enterprise",
            seriesTag = "ENTERPRISE",
            priceBdt = 1350000,
            originalPriceBdt = null,
            stockStatus = StockStatus.PRE_ORDER,
            rating = 5.0,
            reviewCount = 11,
            imageRes = R.drawable.img_enterprise_drone,
            galleryRes = listOf(R.drawable.img_enterprise_drone),
            shortSummaryEn = "IP55 weatherproof industrial mapping & thermal inspection platform with 55-min flight and 2.7kg payload.",
            shortSummaryBn = "আইপি৫৫ রেটেড ইন্ডাস্ট্রিয়াল ম্যাপিং ও থার্মাল ইন্সপেকশন ড্রোন (৫৫ মিনিট ফ্লাইট টাইম)।",
            highlights = listOf(
                "55-minute flight time • IP55 rating",
                "Supports Zenmuse H30T / L2 LiDAR",
                "6-directional sensing & positioning",
                "TB65 hot-swappable dual battery"
            ),
            specs = ProductSpecs(
                camera = "Multi-Payload (H30T / L2 / P1)",
                flightTime = "55 mins",
                maxRange = "20 km (O3 Enterprise)",
                weight = "6.47 kg (with batteries)",
                sensor = "6-Directional Binocular + IR",
                videoResolution = "Up to 4K Thermal / 45MP",
                battery = "Dual TB65 5880 mAh",
                controller = "DJI RC Plus (7\" High-Bright)",
                warranty = "Official Enterprise Care"
            ),
            sections = setOf(
                HomeSectionType.AGRICULTURE_INDUSTRIAL,
                HomeSectionType.PRE_ORDER_ZONE
            ),
            variants = listOf("Airframe + RC Plus", "With Zenmuse H30T Thermal")
        ),
        Product(
            id = "df-agras-t50",
            slug = "dji-agras-t50-agriculture",
            name = "DJI Agras T50 Agriculture",
            categoryId = "cat_enterprise",
            subcategory = "Agras T50",
            brand = "DJI Agriculture",
            seriesTag = "AGRICULTURE",
            priceBdt = 1850000,
            originalPriceBdt = null,
            stockStatus = StockStatus.PRE_ORDER,
            rating = 4.9,
            reviewCount = 9,
            imageRes = R.drawable.img_enterprise_drone,
            galleryRes = listOf(R.drawable.img_enterprise_drone),
            shortSummaryEn = "40kg spraying / 50kg spreading precision agriculture drone engineered for large-scale farms in Bangladesh.",
            shortSummaryBn = "৪০ কেজি স্প্রে ও ৫০ কেজি সার ছিটানোর ক্ষমতাসম্পন্ন আধুনিক কৃষি ড্রোন।",
            highlights = listOf(
                "40kg liquid spray / 50kg dry spread",
                "Dual phased-array radar terrain follow",
                "Up to 21 hectares/hour coverage",
                "Corporate training & CAAB guidance"
            ),
            specs = ProductSpecs(
                camera = "FPV Ultra-HD Terrain Gimbal",
                flightTime = "Heavy-Lift Agricultural Cycle",
                maxRange = "2 km Enterprise Link",
                weight = "39.9 kg (excl. battery)",
                sensor = "Dual Phased-Array Radar",
                videoResolution = "Aerial Field Mapping",
                battery = "DB1560 30,000 mAh",
                controller = "DJI RC Plus",
                warranty = "Official Enterprise Service"
            ),
            sections = setOf(
                HomeSectionType.AGRICULTURE_INDUSTRIAL,
                HomeSectionType.PRE_ORDER_ZONE
            ),
            variants = listOf("Spray System Bundle", "Spray + Spread Pro Bundle")
        )
    )

    val newsArticles = listOf(
        NewsArticle(
            id = "news_bd_laws",
            tag = "DRONE LAWS BD",
            titleEn = "CAAB Drone Flying Rules in Bangladesh (2025/2026 Guide)",
            titleBn = "বাংলাদেশে ড্রোন ওড়ানোর সরকারি নিয়ম ও সিএএবি অনুমতি গাইড",
            summaryEn = "Understand Green, Yellow, and Red zones, registration thresholds, 200ft AGL limits, and how to apply for Civil Aviation Authority clearance.",
            summaryBn = "গ্রিন, ইয়েলো ও রেড জোন, উচ্চতার সীমা এবং সিভিল এভিয়েশন (CAAB) থেকে অনুমতির নিয়মাবলী জানুন।",
            fullBodyEn = "All Unmanned Aerial Vehicle (UAV/RPAS) flights in Bangladesh fall under Civil Aviation Authority of Bangladesh (CAAB) guidelines. Recreational micro-drones under 250g flying below safe visual limits in open non-restricted zones must still avoid airports, military installations, KPI areas, and crowded gatherings. Commercial cinematography, mapping, and agricultural flights require prior CAAB permission, operator age 18+, and strict daylight visual line-of-sight compliance.",
            dateLabel = "Updated 2026",
            readTime = "4 min read",
            imageRes = R.drawable.img_hero_drone
        ),
        NewsArticle(
            id = "news_geo_zones",
            tag = "GEO ZONES",
            titleEn = "Understanding DJI GEO Zones & Safe Unlocking",
            titleBn = "ডিজেআই জিইও (GEO) জোন এবং নিরাপদ ফ্লাইট লক আনলকিং",
            summaryEn = "Learn how Restricted, Authorization, and Warning zones work in Dhaka and across Bangladesh before takeoff.",
            summaryBn = "ঢাকাসহ সারা দেশে রেস্ট্রিক্টেড ও অথরাইজেশন জোন কীভাবে কাজ করে তা জানুন।",
            fullBodyEn = "DJI's Geospatial Environment Online (GEO) system highlights airspace advisories directly in DJI Fly. Red Restricted Zones near Hazrat Shahjalal International Airport and sensitive sites block takeoff without formal civil aviation authorization documents submitted through DJI Fly Safe.",
            dateLabel = "Safety Guide",
            readTime = "3 min read",
            imageRes = R.drawable.img_enterprise_drone
        ),
        NewsArticle(
            id = "news_buying_guide",
            tag = "BUYING GUIDE",
            titleEn = "Mini 4 Pro vs Air 3S: Which Drone Fits Your Workflow?",
            titleBn = "মিনি ৪ প্রো বনাম এয়ার ৩এস: আপনার জন্য কোন ড্রোনটি সেরা?",
            summaryEn = "Compare portability (<249g) against dual-camera 1-inch CMOS night performance and wind resistance.",
            summaryBn = "সহজ বহনযোগ্যতা বনাম ডুয়েল-ক্যামেরা নাইট পারফরম্যান্স তুলনা করুন।",
            fullBodyEn = "Choose the DJI Mini 4 Pro if travel portability under 249g and vertical social media reels are your priority. Upgrade to the DJI Air 3S when coastal wind stability, 70mm telephoto compression, and 1-inch low-light dynamic range matter most.",
            dateLabel = "Editorial Review",
            readTime = "5 min read",
            imageRes = R.drawable.img_mini_drone
        )
    )

    val bangladeshDistricts = listOf(
        "Dhaka", "Chattogram", "Sylhet", "Rajshahi", "Khulna",
        "Barishal", "Rangpur", "Mymensingh", "Cumilla", "Gazipur", "Narayanganj", "Cox's Bazar"
    )

    val emiBankSummary = listOf(
        "City Bank (AMEX)",
        "BRAC Bank",
        "Eastern Bank (EBL)",
        "Dutch-Bangla Bank (DBBL)",
        "Standard Chartered",
        "Prime Bank",
        "United Commercial Bank (UCB)",
        "Mutual Trust Bank (MTB)",
        "Bank Asia",
        "Islami Bank Bangladesh",
        "+ 22 More Partner Banks (Up to 32 Banks)"
    )
}
