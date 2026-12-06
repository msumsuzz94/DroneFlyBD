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
            badgeEn = "2026 FLAGSHIP",
            badgeBn = "নতুন ফ্ল্যাগশিপ",
            titleEn = "DJI Mavic 4 Pro & Air 3S",
            titleBn = "ডিজেআই ম্যাভিক ৪ প্রো ও এয়ার ৩এস",
            subtitleEn = "1-Yr Official International Warranty • Up to 36-Mo EMI",
            subtitleBn = "১ বছরের অফিসিয়াল ইন্টারন্যাশনাল ওয়ারেন্টি • ৩৬ মাস ইএমআই",
            ctaEn = "Explore Pro Drones",
            ctaBn = "প্রো ড্রোন দেখুন",
            targetCategoryId = "cat_pro_drones",
            imageRes = R.drawable.img_hero_drone
        ),
        PromoBanner(
            id = "banner_mini",
            badgeEn = "UNDER 249G",
            badgeBn = "২৪৯ গ্রামের নিচে",
            titleEn = "Mini 5 Pro, Neo & Lito X1",
            titleBn = "মিনি ৫ প্রো, নিও ও লিটো এক্স১",
            subtitleEn = "4K HDR Vertical Video • 1–2 Day Delivery Across BD",
            subtitleBn = "৪কে এইচডিআর ভিডিও • ১–২ দিনে সারা দেশে ডেলিভারি",
            ctaEn = "Shop Mini Series",
            ctaBn = "মিনি সিরিজ দেখুন",
            targetCategoryId = "cat_mini_drones",
            imageRes = R.drawable.img_mini_drone
        ),
        PromoBanner(
            id = "banner_creator",
            badgeEn = "OSMO & CREATOR",
            badgeBn = "ওসমো ও ক্রিয়েটর গিয়ার",
            titleEn = "Osmo Action 6, Pocket & OM 8P",
            titleBn = "ওসমো অ্যাকশন ৬, পকেট ও ওএম ৮পি",
            subtitleEn = "Action Cameras, Handheld Gimbals & DJI Mic Kits",
            subtitleBn = "অ্যাকশন ক্যামেরা, গিম্বল ও ডিজেআই মাইক সিরিজ",
            ctaEn = "Shop Cameras",
            ctaBn = "ক্যামেরা দেখুন",
            targetCategoryId = "cat_cameras",
            imageRes = R.drawable.img_gimbal_kit
        ),
        PromoBanner(
            id = "banner_enterprise",
            badgeEn = "ENTERPRISE & AGRI BD",
            badgeBn = "এন্টারপ্রাইজ ও কৃষি",
            titleEn = "DJI Enterprise, Matrice & Agras",
            titleBn = "ডিজেআই এন্টারপ্রাইজ ও অ্যাগ্রাস সিরিজ",
            subtitleEn = "Thermal Payloads, Mapping & Smart Farming (Since 2025)",
            subtitleBn = "থার্মাল পে-লোড, ম্যাপিং ও স্মার্ট কৃষি সমাধান",
            ctaEn = "Request Enterprise Quote",
            ctaBn = "কোটেশন অনুরোধ করুন",
            targetCategoryId = "cat_enterprise",
            imageRes = R.drawable.img_enterprise_drone
        )
    )

    val categories = listOf(
        ProductCategory(
            id = "cat_mini_drones",
            titleEn = "DJI Mini, Neo & Lito",
            titleBn = "মিনি, নিও ও লিটো সিরিজ",
            subtitleEn = "Ultralight <249g & vlog drones",
            subtitleBn = "হালকা পোর্টেবল ও ভ্লগ ড্রোন",
            subcategories = listOf("Mini 5 Pro", "Mini 4 Pro", "DJI Lito X1", "DJI Neo", "Mini 4K"),
            imageRes = R.drawable.img_mini_drone
        ),
        ProductCategory(
            id = "cat_pro_drones",
            titleEn = "Mavic & Air Pro",
            titleBn = "ম্যাভিক ও এয়ার প্রো",
            subtitleEn = "Dual & triple-camera cinema drones",
            subtitleBn = "ফ্ল্যাগশিপ হ্যাসেলব্লাড ও সিনেমা ড্রোন",
            subcategories = listOf("Mavic 4 Pro", "Mavic 3 Pro", "Air 3S", "Air 3"),
            imageRes = R.drawable.img_hero_drone
        ),
        ProductCategory(
            id = "cat_cameras",
            titleEn = "Pocket & Action Cams",
            titleBn = "পকেট ও অ্যাকশন ক্যামেরা",
            subtitleEn = "Osmo Action 6 & Pocket series",
            subtitleBn = "ওসমো অ্যাকশন ৬ ও পকেট সিরিজ",
            subcategories = listOf("Osmo Action 6", "Osmo Pocket 3", "Action Mounts"),
            imageRes = R.drawable.img_gimbal_kit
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
            titleEn = "Gimbals, Mic & Parts",
            titleBn = "গিম্বল, মাইক ও পার্টস",
            subtitleEn = "Osmo Mobile 8P, Ronin, Mic & RC 2",
            subtitleBn = "ওসমো মোবাইল ৮পি, রনিন, মাইক ও ব্যাটারি",
            subcategories = listOf("Osmo Mobile 8P", "DJI Mic Series", "RS 4 Gimbal", "Batteries & RC 2"),
            imageRes = R.drawable.img_gimbal_kit
        ),
        ProductCategory(
            id = "cat_budget_gps",
            titleEn = "Beginner & GPS Drones",
            titleBn = "বাজেট ও জিপিএস ড্রোন",
            subtitleEn = "Entry-level 4K folding GPS drones",
            subtitleBn = "বিগিনার ও বাজেট-ফ্রেন্ডলি জিপিএস ড্রোন",
            subcategories = listOf("K3 Max GPS", "AGL X3 Ultra", "XT609", "A26 Pro"),
            imageRes = R.drawable.img_mini_drone
        ),
        ProductCategory(
            id = "cat_enterprise",
            titleEn = "Enterprise & Agri",
            titleBn = "এন্টারপ্রাইজ ও কৃষি",
            subtitleEn = "Matrice, Agras & Zenmuse payloads",
            subtitleBn = "ম্যাট্রিস, অ্যাগ্রাস ও জেনমিউজ পে-লোড",
            subcategories = listOf("Matrice 350 RTK", "Agras T50", "Zenmuse Payloads", "RTK Accessories"),
            imageRes = R.drawable.img_enterprise_drone,
            isEnterprise = true
        ),
        ProductCategory(
            id = "cat_preorder",
            titleEn = "Pre-Order Zone",
            titleBn = "প্রি-অর্ডার জোন",
            subtitleEn = "Reserve upcoming global launches",
            subtitleBn = "আসন্ন নতুন মডেল প্রি-বুক করুন",
            subcategories = listOf("New Releases", "Enterprise RFQ", "Custom Kits"),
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
            id = "df-mini5pro",
            slug = "dji-mini-5-pro-fly-more-rc2",
            name = "DJI Mini 5 Pro (RC 2 Fly More)",
            categoryId = "cat_mini_drones",
            subcategory = "Mini 5 Pro",
            brand = "DJI",
            seriesTag = "NEW 2026",
            priceBdt = 134500,
            originalPriceBdt = 140000,
            stockStatus = StockStatus.IN_STOCK,
            rating = 5.0,
            reviewCount = 38,
            imageRes = R.drawable.img_mini_drone,
            galleryRes = listOf(R.drawable.img_mini_drone, R.drawable.img_hero_drone),
            shortSummaryEn = "Next-generation sub-249g flagship mini drone available in RC-N3 and RC 2 Fly More Combos with official 1-year DJI international warranty.",
            shortSummaryBn = "নতুন প্রজন্মের ২৪৯ গ্রামের নিচে ফ্ল্যাগশিপ মিনি ড্রোন—আরসি-এন৩ ও আরসি ২ ফ্লাই মোর কম্বো এবং ১ বছরের অফিসিয়াল ওয়ারেন্টিসহ।",
            highlights = listOf(
                "Latest-gen sub-249g portable airframe",
                "Available with RC-N3 or RC 2 screen remote",
                "1-Year Official DJI International Warranty",
                "Est. BD price range — verify live rate"
            ),
            specs = ProductSpecs(
                camera = "Pro-Grade 4K HDR Gimbal Camera",
                flightTime = "Extended Intelligent Flight",
                maxRange = "Long-Range Digital O4 Link",
                weight = "< 249 g",
                sensor = "Advanced Obstacle Sensing",
                videoResolution = "4K HDR Vertical & Landscape",
                battery = "Intelligent Flight Battery (Combo x3)",
                controller = "DJI RC-N3 / DJI RC 2",
                warranty = "1 Year Official International Warranty"
            ),
            sections = setOf(
                HomeSectionType.NEW_ARRIVALS,
                HomeSectionType.EXCLUSIVE_OFFERS,
                HomeSectionType.DJI_DRONE_SERIES,
                HomeSectionType.CREATOR_CHOICE
            ),
            variants = listOf("RC-N3 Standard", "RC 2 Single", "RC 2 Fly More Combo")
        ),
        Product(
            id = "df-mavic4pro",
            slug = "dji-mavic-4-pro",
            name = "DJI Mavic 4 Pro (Flagship)",
            categoryId = "cat_pro_drones",
            subcategory = "Mavic 4 Pro",
            brand = "DJI",
            seriesTag = "NEW FLAGSHIP",
            priceBdt = 248000,
            originalPriceBdt = 265000,
            stockStatus = StockStatus.IN_STOCK,
            rating = 5.0,
            reviewCount = 24,
            imageRes = R.drawable.img_hero_drone,
            galleryRes = listOf(R.drawable.img_hero_drone, R.drawable.img_mini_drone),
            shortSummaryEn = "Flagship folding cinema drone built for commercial filmmakers, broadcast crews, and aerial professionals in Bangladesh.",
            shortSummaryBn = "প্রফেশনাল ফিল্মমেকার ও কমার্শিয়াল এয়ারিয়াল ফটোগ্রাফির জন্য ডিজেআই-এর সর্বাধুনিক ফ্ল্যাগশিপ ড্রোন।",
            highlights = listOf(
                "Multi-camera flagship aerial imaging",
                "1-Year Official DJI International Warranty",
                "Up to 36 months credit card EMI eligible",
                "Est. BD price range — verify live rate"
            ),
            specs = ProductSpecs(
                camera = "Flagship Multi-Camera Array",
                flightTime = "Extended Pro Flight Cycle",
                maxRange = "Long-Range HD Transmission",
                weight = "Folding Pro Airframe",
                sensor = "Omnidirectional Vision Safety",
                videoResolution = "Cinema HDR • 10-bit Log",
                battery = "High-Capacity Intelligent Battery",
                controller = "DJI RC 2 / RC Pro Series",
                warranty = "1 Year Official International Warranty"
            ),
            sections = setOf(
                HomeSectionType.NEW_ARRIVALS,
                HomeSectionType.EXCLUSIVE_OFFERS,
                HomeSectionType.DJI_DRONE_SERIES
            ),
            variants = listOf("Standard Combo", "Fly More Combo", "Creator Pro Combo")
        ),
        Product(
            id = "df-lito-x1",
            slug = "dji-lito-x1-4k",
            name = "DJI Lito X1 (4K 3-Axis)",
            categoryId = "cat_mini_drones",
            subcategory = "DJI Lito X1",
            brand = "DJI",
            seriesTag = "TRAVEL PICK",
            priceBdt = 38500,
            originalPriceBdt = 42000,
            stockStatus = StockStatus.IN_STOCK,
            rating = 4.8,
            reviewCount = 29,
            imageRes = R.drawable.img_mini_drone,
            galleryRes = listOf(R.drawable.img_mini_drone),
            shortSummaryEn = "Compact entry-to-mid range travel drone featuring crisp 4K video and 3-axis mechanical gimbal stabilization.",
            shortSummaryBn = "৪কে ক্যামেরা ও ৩-অ্যাক্সিস গিম্বল স্টেবিলাইজেশনসহ সহজলভ্য ট্রাভেল ও ভ্লগিং ড্রোন।",
            highlights = listOf(
                "4K video with 3-axis gimbal stability",
                "Beginner-friendly compact folding design",
                "1–2 day delivery anywhere in Bangladesh",
                "Est. BD price range — verify live rate"
            ),
            specs = ProductSpecs(
                camera = "4K Stabilized CMOS",
                flightTime = "Travel Flight Battery",
                maxRange = "Digital HD Live Feed",
                weight = "Compact Travel Frame",
                sensor = "GPS + Downward Optical Flow",
                videoResolution = "4K Stabilized Video",
                battery = "Intelligent Lithium Pack",
                controller = "Compact Dedicated Remote",
                warranty = "Official Store & DJI Support"
            ),
            sections = setOf(
                HomeSectionType.NEW_ARRIVALS,
                HomeSectionType.BEST_SELLING,
                HomeSectionType.DJI_DRONE_SERIES
            ),
            variants = listOf("Standard Kit", "Fly More Combo")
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
        ),
        Product(
            id = "df-action6",
            slug = "dji-osmo-action-6",
            name = "DJI Osmo Action 6",
            categoryId = "cat_cameras",
            subcategory = "Osmo Action 6",
            brand = "DJI",
            seriesTag = "ACTION CAM",
            priceBdt = 46500,
            originalPriceBdt = 49500,
            stockStatus = StockStatus.IN_STOCK,
            rating = 4.9,
            reviewCount = 22,
            imageRes = R.drawable.img_gimbal_kit,
            galleryRes = listOf(R.drawable.img_gimbal_kit),
            shortSummaryEn = "Rugged waterproof action camera designed for motovlogging, travel, underwater shooting, and high-motion stabilization.",
            shortSummaryBn = "মোটোভ্লগিং, ট্রাভেল ও আন্ডারওয়াটার শুটিংয়ের জন্য শক্তপোক্ত ওয়াটারপ্রুফ অ্যাকশন ক্যামেরা।",
            highlights = listOf(
                "RockSteady & HorizonSteady stabilization",
                "Waterproof body & dual OLED screens",
                "Direct wireless DJI Mic connectivity",
                "1-Year Official Warranty support"
            ),
            specs = ProductSpecs(
                camera = "Low-Light Wide Action Sensor",
                flightTime = "Extended Cold-Resistant Battery",
                maxRange = "Wi-Fi / Bluetooth Live Preview",
                weight = "Pocket-Sized Rugged Body",
                sensor = "360° HorizonSteady EIS",
                videoResolution = "4K High-Frame-Rate HDR",
                battery = "Extreme Battery Plus",
                controller = "Dual Touchscreen + Mimo App",
                warranty = "1 Year Official Support"
            ),
            sections = setOf(
                HomeSectionType.POCKET_ACTION_CAMERAS,
                HomeSectionType.NEW_ARRIVALS,
                HomeSectionType.CREATOR_CHOICE
            ),
            variants = listOf("Standard Combo", "Adventure Combo (3 Bat)")
        ),
        Product(
            id = "df-pocket3",
            slug = "dji-osmo-pocket-3-creator",
            name = "DJI Osmo Pocket 3 Creator",
            categoryId = "cat_cameras",
            subcategory = "Osmo Pocket 3",
            brand = "DJI",
            seriesTag = "POCKET SERIES",
            priceBdt = 68500,
            originalPriceBdt = 72000,
            stockStatus = StockStatus.IN_STOCK,
            rating = 4.9,
            reviewCount = 47,
            imageRes = R.drawable.img_gimbal_kit,
            galleryRes = listOf(R.drawable.img_gimbal_kit),
            shortSummaryEn = "1-inch CMOS pocket gimbal camera with rotatable 2-inch OLED touchscreen for effortless vertical and horizontal 4K vlogs.",
            shortSummaryBn = "১-ইঞ্চি সেন্সর ও রোটেটেবল ওএলইডি স্ক্রিনসহ পকেট-সাইজ ৪কে গিম্বল ভ্লগিং ক্যামেরা।",
            highlights = listOf(
                "1-inch CMOS 4K/120fps sensor",
                "3-axis mechanical gimbal stabilization",
                "Rotatable 2\" OLED horizontal/vertical",
                "Creator Combo includes DJI Mic transmitter"
            ),
            specs = ProductSpecs(
                camera = "1\" CMOS • f/2.0 Lens",
                flightTime = "Up to 166 mins runtime",
                maxRange = "DJI Mimo Wireless Control",
                weight = "179 g",
                sensor = "3-Axis Mechanical Gimbal",
                videoResolution = "4K/120fps • 10-bit D-Log M",
                battery = "1300 mAh Fast-Charge",
                controller = "2\" Rotating OLED + Joystick",
                warranty = "1 Year Official Support"
            ),
            sections = setOf(
                HomeSectionType.POCKET_ACTION_CAMERAS,
                HomeSectionType.BEST_SELLING,
                HomeSectionType.CREATOR_CHOICE
            ),
            variants = listOf("Standard Combo", "Creator Combo")
        ),
        Product(
            id = "df-om8p",
            slug = "dji-osmo-mobile-8p",
            name = "DJI Osmo Mobile 8P Gimbal",
            categoryId = "cat_accessories",
            subcategory = "Osmo Mobile 8P",
            brand = "DJI",
            seriesTag = "GIMBAL",
            priceBdt = 16900,
            originalPriceBdt = 18500,
            stockStatus = StockStatus.IN_STOCK,
            rating = 4.8,
            reviewCount = 35,
            imageRes = R.drawable.img_gimbal_kit,
            galleryRes = listOf(R.drawable.img_gimbal_kit),
            shortSummaryEn = "Next-gen foldable magnetic smartphone stabilizer built for smooth reels, active subject tracking, and handheld storytelling.",
            shortSummaryBn = "স্মার্টফোনে মসৃণ রিলস, ভ্লগ ও অ্যাক্টিভ ট্র্যাকিংয়ের জন্য নতুন প্রজন্মের ফোল্ডেবল গিম্বল।",
            highlights = listOf(
                "Quick-release magnetic phone clamp",
                "3-axis stabilization & subject tracking",
                "Compact foldable pocket-ready design",
                "Official store warranty support"
            ),
            specs = ProductSpecs(
                camera = "Fits iOS & Android Phones",
                flightTime = "All-Day Gimbal Runtime",
                maxRange = "Bluetooth Wireless Control",
                weight = "Lightweight Foldable Body",
                sensor = "3-Axis Precision Motors",
                videoResolution = "Portrait & Landscape Quick Switch",
                battery = "Rechargeable USB-C Li-ion",
                controller = "Joystick + Side Dial + App",
                warranty = "1 Year Official Support"
            ),
            sections = setOf(
                HomeSectionType.DJI_ACCESSORIES,
                HomeSectionType.NEW_ARRIVALS,
                HomeSectionType.EXCLUSIVE_OFFERS
            ),
            variants = listOf("Standard Kit", "With Fill Light Clamp")
        ),
        Product(
            id = "df-k3max",
            slug = "k3-max-gps-drone",
            name = "K3 Max GPS Drone (4K)",
            categoryId = "cat_budget_gps",
            subcategory = "K3 Max GPS",
            brand = "Consumer GPS",
            seriesTag = "BUDGET GPS",
            priceBdt = 22000,
            originalPriceBdt = 24500,
            stockStatus = StockStatus.IN_STOCK,
            rating = 4.5,
            reviewCount = 31,
            imageRes = R.drawable.img_mini_drone,
            galleryRes = listOf(R.drawable.img_mini_drone),
            shortSummaryEn = "Beginner-friendly folding GPS camera drone with brushless motors, return-to-home safety, and dual battery combo option.",
            shortSummaryBn = "বিগিনারদের জন্য ব্রাশলেস মোটর, রিটার্ন-টু-হোম ও ফোল্ডেবল ডিজাইনের বাজেট জিপিএস ক্যামেরা ড্রোন।",
            highlights = listOf(
                "GPS Auto Return-to-Home (RTH)",
                "Brushless motors for wind stability",
                "Foldable design with carrying bag",
                "Servicing warranty support from store"
            ),
            specs = ProductSpecs(
                camera = "Dual Camera Module",
                flightTime = "18–22 mins (per battery)",
                maxRange = "Entry GPS Range",
                weight = "Lightweight Folding",
                sensor = "Obstacle Sensor + Optical Flow",
                videoResolution = "HD / 4K Interpolated",
                battery = "Modular Rechargeable Pack",
                controller = "Dedicated RC + Phone App",
                warranty = "Store Servicing Warranty"
            ),
            sections = setOf(
                HomeSectionType.BUDGET_GPS_DRONES,
                HomeSectionType.BEST_SELLING
            ),
            emiEligible = false,
            variants = listOf("Single Battery", "Dual Battery Combo")
        ),
        Product(
            id = "df-aglx3",
            slug = "agl-x3-ultra-gps-drone",
            name = "AGL X3 Ultra GPS Drone",
            categoryId = "cat_budget_gps",
            subcategory = "AGL X3 Ultra",
            brand = "Consumer GPS",
            seriesTag = "STARTER GPS",
            priceBdt = 15900,
            originalPriceBdt = 17500,
            stockStatus = StockStatus.IN_STOCK,
            rating = 4.4,
            reviewCount = 18,
            imageRes = R.drawable.img_mini_drone,
            galleryRes = listOf(R.drawable.img_mini_drone),
            shortSummaryEn = "Affordable starter GPS drone built for practicing outdoor flight, hover stability, and basic aerial framing.",
            shortSummaryBn = "নতুন পাইলটদের ফ্লাইট প্র্যাকটিস ও সাশ্রয়ী মূল্যে এয়ারিয়াল ভিডিওর জন্য জিপিএস ড্রোন।",
            highlights = listOf(
                "One-key takeoff, landing & RTH",
                "Ideal beginner practice platform",
                "Fast 1–2 day BD courier delivery",
                "In-store setup & orientation support"
            ),
            specs = ProductSpecs(
                camera = "Adjustable Front Camera",
                flightTime = "16–20 mins (per battery)",
                maxRange = "Starter Outdoor Range",
                weight = "Compact Foldable Frame",
                sensor = "GPS + Optical Flow Hold",
                videoResolution = "Full HD / Wi-Fi FPV",
                battery = "Modular LiPo Battery",
                controller = "2.4GHz Wireless Controller",
                warranty = "Store Servicing Warranty"
            ),
            sections = setOf(
                HomeSectionType.BUDGET_GPS_DRONES
            ),
            emiEligible = false,
            variants = listOf("Single Battery", "Dual Battery Combo")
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
            titleEn = "Mini 5 Pro vs Mini 4 Pro vs Air 3S: Which Fits You?",
            titleBn = "মিনি ৫ প্রো বনাম মিনি ৪ প্রো বনাম এয়ার ৩এস: কোনটি কিনবেন?",
            summaryEn = "Compare sub-249g portability against next-gen Mini 5 Pro features and Air 3S dual-camera 1-inch CMOS night performance.",
            summaryBn = "সহজ বহনযোগ্যতা, নতুন মিনি ৫ প্রো আপগ্রেড এবং এয়ার ৩এস ডুয়েল-ক্যামেরা পারফরম্যান্স তুলনা করুন।",
            fullBodyEn = "Choose the DJI Mini 4 Pro or Mini 5 Pro if travel portability under 249g and vertical social media reels are your priority. Upgrade to the DJI Air 3S when coastal wind stability, 70mm telephoto compression, and 1-inch low-light dynamic range matter most.",
            dateLabel = "Updated 2026",
            readTime = "5 min read",
            imageRes = R.drawable.img_mini_drone
        ),
        NewsArticle(
            id = "news_rc_vs_rc2",
            tag = "GEAR GUIDE",
            titleEn = "DJI RC vs DJI RC 2: Key Upgrades & Compatibility",
            titleBn = "ডিজেআই আরসি বনাম আরসি ২: পার্থক্য ও কোন ড্রোনে কোনটি চলে",
            summaryEn = "Compare O3+ vs O4 transmission, dual external foldable antennas, faster processor, and supported DJI drones before picking a combo.",
            summaryBn = "ও৩+ ও ও৪ ট্রান্সমিশন, এক্সটার্নাল অ্যান্টেনা, প্রসেসর এবং সাপোর্টেড ড্রোন সম্পর্কে জানুন।",
            fullBodyEn = "The DJI RC 2 introduces O4 video transmission with a 2T4R antenna system (two built-in + two foldable external antennas), upgraded storage, and a noticeably faster UI processor compared to the original DJI RC (O3+). Check compatibility before buying: RC 2 pairs with O4 drones such as Mini 4 Pro, Mini 5 Pro, Air 3, Air 3S, and Neo.",
            dateLabel = "Technical Guide",
            readTime = "4 min read",
            imageRes = R.drawable.img_gimbal_kit
        ),
        NewsArticle(
            id = "news_flight_records",
            tag = "WARRANTY TUTORIAL",
            titleEn = "How to Export Flight Records (DJI Fly & DJI GO 4)",
            titleBn = "ডিজেআই ফ্লাইট রেকর্ড এক্সপোর্ট করার নিয়ম (ওয়ারেন্টি ও সাপোর্ট)",
            summaryEn = "Step-by-step instructions to sync and export official flight logs needed for DJI international warranty evaluation and diagnostics.",
            summaryBn = "অফিসিয়াল ওয়ারেন্টি ও টেকনিক্যাল সাপোর্টের জন্য DJI Fly এবং DJI GO 4 থেকে ফ্লাইট লগ এক্সপোর্ট করুন।",
            fullBodyEn = "When requesting an official DJI warranty analysis, Drone Fly BD technicians may ask for your synchronized flight records. Open DJI Fly → Profile → More → Flight Data Center and ensure Auto-Sync is turned on over Wi-Fi. For Android manual export, locate your flight records folder inside Android/data/dji.go.v5/files/FlightRecord via a computer, and contact hotline 09617356923 before sending any unit for RMA.",
            dateLabel = "Support Tutorial",
            readTime = "3 min read",
            imageRes = R.drawable.img_hero_drone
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
