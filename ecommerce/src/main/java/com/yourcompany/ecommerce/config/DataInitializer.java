package com.yourcompany.ecommerce.config;

import com.yourcompany.ecommerce.entity.Product;
import com.yourcompany.ecommerce.entity.Category;
import com.yourcompany.ecommerce.repository.ProductRepository;
import com.yourcompany.ecommerce.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public void run(String... args) throws Exception {
        if (categoryRepository.count() == 0 && productRepository.count() == 0) {
            System.out.println(">>> Initializing categories and products...");
            
            // Create Categories
            Category gaming = createCategory("Gaming", "Gaming products and accessories");
            Category books = createCategory("Books", "Books and literature");
            Category sports = createCategory("Sports & Outdoors", "Sports equipment and outdoor gear");
            Category fashion = createCategory("Fashion", "Clothing and fashion accessories");
            Category electronics = createCategory("Electronics", "Electronic devices and accessories");
            Category homeEssentials = createCategory("Home Essentials", "Home improvement and essentials");
            Category wirelessTech = createCategory("Wireless Tech", "Wireless technology and devices");
            Category topPicks = createCategory("Top Picks", "Top picks for Vietnam");
            Category todaysDeals = createCategory("Today's Deals", "Limited time offers and discounts");
            
            // Save all categories
            categoryRepository.saveAll(Arrays.asList(
                gaming, books, sports, fashion, electronics, homeEssentials, wirelessTech, topPicks, todaysDeals
            ));
            
            List<Product> allProducts = new ArrayList<>();
            
            // Gaming Products
            allProducts.addAll(createGamingProducts(gaming));
            
            // Books
            allProducts.addAll(createBooksProducts(books));
            
            // Sports & Outdoors
            allProducts.addAll(createSportsProducts(sports));
            
            // Fashion
            allProducts.addAll(createFashionProducts(fashion));
            
            // Electronics
            allProducts.addAll(createElectronicsProducts(electronics));
            
            // Home Essentials
            allProducts.addAll(createHomeEssentialsProducts(homeEssentials));
            
            // Wireless Tech
            allProducts.addAll(createWirelessTechProducts(wirelessTech));
            
            // Top Picks
            allProducts.addAll(createTopPicksProducts(topPicks));
            
            // Today's Deals - Special discounted products
            allProducts.addAll(createTodaysDealsProducts(todaysDeals));
            
            productRepository.saveAll(allProducts);
            System.out.println(">>> " + allProducts.size() + " products have been added across " + 
                             categoryRepository.count() + " categories.");
        }
    }
    
    private Category createCategory(String name, String description) {
        Category category = new Category();
        category.setName(name);
        category.setDescription(description);
        category.setIsActive(true);
        return category;
    }
    
    private List<Product> createGamingProducts(Category category) {
        List<Product> products = new ArrayList<>();
        
        products.add(createProduct("CyberPowerPC Gamer Xtreme VR Gaming PC", 
            "Intel Core i9-14900KF 3.2GHz, GeForce RTX 5070 12GB, 32GB DDR5, 2TB PCIe 4.0 SSD",
            "51481252", "54000000", "CyberPowerPC", 4.4, 138, category, 
            "https://m.media-amazon.com/images/I/71kCFVqW0DL._AC_UY218_.jpg"));
            
        products.add(createProduct("2025 Gaming Laptop with AMD Ryzen7", 
            "AMD Ryzen7 5000 Series (Up to 4.5GHz, 8C/16T), AMD Radeon Graphics, 16GB DDR4x2, 512GB SSD",
            "12652442", "15000000", "AMD", 4.4, 26, category,
            "https://m.media-amazon.com/images/I/71kLvD0YXUL._AC_UY218_.jpg"));
            
        products.add(createProduct("Razer DeathAdder V3 Pro Wireless Gaming Mouse",
            "63g Lightweight, Focus Pro 30K Optical Sensor, Gen-3 Optical Switches",
            "2899000", "3599000", "Razer", 4.7, 523, category,
            "https://m.media-amazon.com/images/I/51Y8X+7LBSL._AC_UY218_.jpg"));
            
        products.add(createProduct("Logitech G502 HERO High Performance Wired Gaming Mouse",
            "HERO 25K Sensor, 25,600 DPI, RGB, 11 Programmable Buttons",
            "1250000", "1599000", "Logitech", 4.8, 12453, category,
            "https://m.media-amazon.com/images/I/61mpMH5TzkL._AC_UY218_.jpg"));
            
        products.add(createProduct("ASUS ROG Strix GeForce RTX 4090",
            "24GB GDDR6X Gaming Graphics Card with DLSS 3 and Ray Tracing",
            "45999000", null, "ASUS", 4.6, 89, category,
            "https://m.media-amazon.com/images/I/81bhrzEXt6L._AC_UY218_.jpg"));
            
        products.add(createProduct("Xbox Wireless Gaming Controller 2025",
            "Carbon Black – Play on Xbox, Windows, Android, iOS, FireTV Sticks, Smart TVs",
            "1314987", "1709582", "Xbox", 4.6, 20700, category,
            "https://m.media-amazon.com/images/I/51hAbKh+DjL._AC_UY218_.jpg"));
            
        products.add(createProduct("PlayStation 5 DualSense Wireless Controller",
            "Midnight Black - Adaptive Triggers, Haptic Feedback, Built-in Microphone",
            "1599000", "1899000", "Sony", 4.8, 15234, category,
            "https://m.media-amazon.com/images/I/51JL56h1RsL._AC_UY218_.jpg"));
            
        products.add(createProduct("Nintendo Switch OLED Model",
            "7-inch OLED Screen, Enhanced Audio, 64GB Internal Storage, White",
            "8490000", "8990000", "Nintendo", 4.9, 8765, category,
            "https://m.media-amazon.com/images/I/61HvQsz36UL._AC_UY218_.jpg"));
            
        products.add(createProduct("SteelSeries Arctis 7+ Wireless Gaming Headset",
            "USB-C, 3-in-1 Connectivity, 30+ Hour Battery Life, ClearCast Microphone",
            "3899000", "4499000", "SteelSeries", 4.5, 3421, category,
            "https://m.media-amazon.com/images/I/71i04eUfjmL._AC_UY218_.jpg"));
            
        products.add(createProduct("HyperX Cloud II Gaming Headset",
            "7.1 Surround Sound, Memory Foam Ear Pads, Detachable Microphone",
            "1899000", "2299000", "HyperX", 4.7, 9876, category,
            "https://m.media-amazon.com/images/I/61aMdWY1H9L._AC_UY218_.jpg"));
            
        return products;
    }
    
    private List<Product> createBooksProducts(Category category) {
        List<Product> products = new ArrayList<>();
        
        products.add(createProduct("Atomic Habits by James Clear",
            "An Easy & Proven Way to Build Good Habits & Break Bad Ones",
            "285000", "350000", "Penguin Random House", 4.8, 87654, category,
            "https://m.media-amazon.com/images/I/61KzpshHPZL._AC_SY200_.jpg"));
            
        products.add(createProduct("The Psychology of Money by Morgan Housel",
            "Timeless lessons on wealth, greed, and happiness",
            "295000", "380000", "Harriman House", 4.7, 45321, category,
            "https://m.media-amazon.com/images/I/71C12i+HeHL._AC_SY200_.jpg"));
            
        products.add(createProduct("Thinking, Fast and Slow by Daniel Kahneman",
            "Explores the two systems that drive the way we think",
            "320000", "420000", "Farrar, Straus and Giroux", 4.6, 23456, category,
            "https://m.media-amazon.com/images/I/819+3Gnj0aL._AC_SY200_.jpg"));
            
        products.add(createProduct("Sapiens: A Brief History of Humankind",
            "From Animals into Gods: A Brief History of Humankind",
            "335000", "450000", "Harper", 4.6, 34567, category,
            "https://m.media-amazon.com/images/I/91ZVf3kNrcL._AC_SY200_.jpg"));
            
        products.add(createProduct("The Alchemist by Paulo Coelho",
            "A magical fable about following your dream",
            "245000", "310000", "HarperOne", 4.7, 56789, category,
            "https://m.media-amazon.com/images/I/814LTJ3g+VL._AC_SY200_.jpg"));
            
        products.add(createProduct("Educated: A Memoir by Tara Westover",
            "A memoir of a young woman who leaves her survivalist family",
            "295000", "385000", "Random House", 4.8, 67890, category,
            "https://m.media-amazon.com/images/I/71tbImx2YVL._AC_SY200_.jpg"));
            
        products.add(createProduct("The Midnight Library by Matt Haig",
            "Between life and death there is a library",
            "265000", "340000", "Viking", 4.5, 43210, category,
            "https://m.media-amazon.com/images/I/81CWXchKvRL._AC_SY200_.jpg"));
            
        products.add(createProduct("Project Hail Mary by Andy Weir",
            "A lone astronaut must save the earth from disaster",
            "315000", "410000", "Ballantine Books", 4.8, 54321, category,
            "https://m.media-amazon.com/images/I/71IujKyIE8L._AC_SY200_.jpg"));
            
        return products;
    }
    
    private List<Product> createSportsProducts(Category category) {
        List<Product> products = new ArrayList<>();
        
        products.add(createProduct("Yoga Mat Exercise Fitness Mat",
            "Non-Slip, Extra Thick High Density Anti-Tear Exercise Yoga Mat with Carrying Strap",
            "495000", "650000", "BalanceFrom", 4.6, 12345, category,
            "https://m.media-amazon.com/images/I/71DxWxvCwlL._AC_SY200_.jpg"));
            
        products.add(createProduct("Adjustable Dumbbells Set",
            "Fast Adjust Weight 2.5 to 12.5kg Each, Space Saving, All-in-One Home Gym Equipment",
            "1899000", "2499000", "Bowflex", 4.7, 8765, category,
            "https://m.media-amazon.com/images/I/71rF-0jsK1L._AC_SY200_.jpg"));
            
        products.add(createProduct("Resistance Bands Set",
            "5 Stackable Exercise Bands with Door Anchor, Ankle Straps, Carry Bag",
            "385000", "550000", "TRX", 4.5, 5432, category,
            "https://m.media-amazon.com/images/I/61-niRLVOcL._AC_SY200_.jpg"));
            
        products.add(createProduct("Nike Air Zoom Pegasus 40 Running Shoes",
            "Responsive cushioning in every step, breathable mesh upper",
            "2899000", "3500000", "Nike", 4.8, 23456, category,
            "https://m.media-amazon.com/images/I/614BsJVOvbL._AC_SY200_.jpg"));
            
        products.add(createProduct("Adidas Ultraboost 22 Running Shoes",
            "Energy-returning cushioning, Continental Rubber outsole",
            "3199000", "3999000", "Adidas", 4.7, 18765, category,
            "https://m.media-amazon.com/images/I/61WrjbRYC3L._AC_SY200_.jpg"));
            
        products.add(createProduct("Hydro Flask Water Bottle",
            "Stainless Steel & Vacuum Insulated, Wide Mouth with Leak Proof Flex Cap, 32 oz",
            "765000", "950000", "Hydro Flask", 4.9, 34567, category,
            "https://m.media-amazon.com/images/I/71SPhGKyMPL._AC_SY200_.jpg"));
            
        products.add(createProduct("Camping Tent 4 Person",
            "Easy Setup Waterproof Backpacking Tent with Rainfly, Lightweight for Hiking",
            "1899000", "2500000", "Coleman", 4.6, 9876, category,
            "https://m.media-amazon.com/images/I/51CtR+quteL._AC_SY200_.jpg"));
            
        products.add(createProduct("Professional Badminton Racket",
            "Carbon Fiber, Lightweight, High Tension, with Carrying Case",
            "895000", "1200000", "Yonex", 4.7, 3456, category,
            "https://m.media-amazon.com/images/I/71wm42EtoNL._AC_SY200_.jpg"));
            
        return products;
    }
    
    private List<Product> createFashionProducts(Category category) {
        List<Product> products = new ArrayList<>();
        
        products.add(createProduct("Women's High-Waisted Yoga Pants",
            "Soft Stretchy Workout Leggings with Pockets, 4-Way Stretch",
            "485000", "650000", "Lululemon", 4.6, 8765, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AMAZON_FASHION/2022/SITE_FLIPS/SPR_22/GW/DQC/DQC_APR_TBYB_W_BOTTOMS_1x._SY116_CB624172947_.jpg"));
            
        products.add(createProduct("Men's Casual Button Down Shirt",
            "100% Cotton, Long Sleeve, Regular Fit, Multiple Colors",
            "595000", "850000", "J.Crew", 4.5, 6543, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AMAZON_FASHION/2022/SITE_FLIPS/SPR_22/GW/DQC/DQC_APR_TBYB_W_TOPS_1x._SY116_CB623353881_.jpg"));
            
        products.add(createProduct("Women's Summer Floral Dress",
            "Sleeveless A-Line Midi Dress with Pockets, Perfect for Casual Occasions",
            "725000", "980000", "Calvin Klein", 4.7, 5432, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AMAZON_FASHION/2022/SITE_FLIPS/SPR_22/GW/DQC/DQC_APR_TBYB_W_DRESSES_1x._SY116_CB623353881_.jpg"));
            
        products.add(createProduct("Women's Running Sneakers",
            "Lightweight Breathable Athletic Tennis Walking Shoes",
            "895000", "1200000", "New Balance", 4.6, 4321, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AMAZON_FASHION/2022/SITE_FLIPS/SPR_22/GW/DQC/DQC_APR_TBYB_W_SHOES_1x._SY116_CB624172947_.jpg"));
            
        products.add(createProduct("Men's Classic Fit Jeans",
            "Stretch Denim, 5-Pocket Design, Regular Fit",
            "825000", "1100000", "Levi's", 4.8, 12345, category,
            "https://m.media-amazon.com/images/I/71nRiWSQ1JL._AC_UX342_.jpg"));
            
        products.add(createProduct("Women's Leather Handbag",
            "Genuine Leather Shoulder Bag with Adjustable Strap",
            "1495000", "1999000", "Michael Kors", 4.7, 3210, category,
            "https://m.media-amazon.com/images/I/81fVnRO5SCL._AC_UY218_.jpg"));
            
        products.add(createProduct("Men's Casual Sneakers",
            "Comfortable Walking Shoes, Slip-On Design",
            "795000", "1050000", "Skechers", 4.5, 6789, category,
            "https://m.media-amazon.com/images/I/71IB2x-oASL._AC_UX500_.jpg"));
            
        return products;
    }
    
    private List<Product> createElectronicsProducts(Category category) {
        List<Product> products = new ArrayList<>();
        
        products.add(createProduct("Sony WH-1000XM5 Wireless Headphones",
            "Industry Leading Noise Canceling, 30Hr Battery, Multipoint Connection",
            "7899000", "9500000", "Sony", 4.8, 15678, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AmazonExports/Events/2025/Q1DefectReduction/Fuji_Defect_Reduction_1x_Headphones._SY116_CB549022351_.jpg"));
            
        products.add(createProduct("Apple iPad Pro 12.9-inch",
            "M2 chip, 256GB, Wi-Fi, Liquid Retina XDR Display, ProMotion Technology",
            "25900000", "28900000", "Apple", 4.9, 12345, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AmazonExports/Events/2025/Q1DefectReduction/Fuji_Defect_Reduction_1x_Tablets._SY116_CB549022351_.jpg"));
            
        products.add(createProduct("Samsung Galaxy Tab S9",
            "11-inch, 128GB, Wi-Fi, S Pen Included, Dynamic AMOLED 2X Display",
            "16900000", "19900000", "Samsung", 4.7, 8765, category,
            "https://m.media-amazon.com/images/I/61Z5h1R3AEL._AC_UY218_.jpg"));
            
        products.add(createProduct("Bose SoundLink Flex Bluetooth Speaker",
            "Wireless Waterproof Speaker for Outdoor Travel, Portable, 12 Hours Battery",
            "3199000", "3999000", "Bose", 4.8, 6543, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AmazonExports/Events/2025/Q1DefectReduction/Fuji_Defect_Reduction_1x_Speakers._SY116_CB549022351_.jpg"));
            
        products.add(createProduct("Amazon Echo Dot 5th Gen",
            "Smart Speaker with Alexa, Deep Bass Sound, Bluetooth & WiFi",
            "1099000", "1499000", "Amazon", 4.7, 34567, category,
            "https://m.media-amazon.com/images/I/71S82Vq-TRL._AC_UY218_.jpg"));
            
        products.add(createProduct("Anker PowerCore 20000mAh Power Bank",
            "Ultra-High Capacity Portable Charger, Fast Charging for iPhone, Samsung",
            "895000", "1200000", "Anker", 4.6, 23456, category,
            "https://m.media-amazon.com/images/I/61iRzBJ7TqL._AC_UY218_.jpg"));
            
        products.add(createProduct("Logitech C920 HD Pro Webcam",
            "1080p Video Calling and Recording, Stereo Audio, Plug and Play",
            "1599000", "1999000", "Logitech", 4.7, 18765, category,
            "https://m.media-amazon.com/images/I/71bFvGLXiVL._AC_UY218_.jpg"));
            
        return products;
    }
    
    private List<Product> createHomeEssentialsProducts(Category category) {
        List<Product> products = new ArrayList<>();
        
        products.add(createProduct("Dyson V11 Cordless Vacuum Cleaner",
            "60 Minutes Run Time, LCD Screen, HEPA Filtration, Converts to Handheld",
            "12900000", "15900000", "Dyson", 4.7, 8765, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AmazonExports/Events/2024/BAU2024Sept/CleaningTool_1x._SY116_CB563137408_.jpg"));
            
        products.add(createProduct("Clear Storage Bins with Lids Set of 6",
            "Stackable Plastic Organizer Containers for Closet, Pantry, Kitchen",
            "785000", "1050000", "IRIS USA", 4.6, 5432, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AmazonExports/Events/2024/BAU2024Sept/HomeStorage_1x._SY116_CB563137408_.jpg"));
            
        products.add(createProduct("Wall Art Canvas Prints Set of 3",
            "Modern Abstract Artwork for Living Room, Bedroom, Office Decoration",
            "895000", "1200000", "Arteza", 4.5, 3210, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AmazonExports/Events/2024/BAU2024Sept/HomeDecor_1x._SY116_CB563137408_.jpg"));
            
        products.add(createProduct("Luxury Bedding Set Queen Size",
            "Soft Microfiber Duvet Cover Set with Pillow Shams, Hotel Quality",
            "1295000", "1750000", "Utopia Bedding", 4.7, 12345, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AmazonExports/Events/2024/BAU2024Sept/Bedding_1x._SY116_CB563137408_.jpg"));
            
        products.add(createProduct("Robot Vacuum Cleaner with Mop",
            "Self-Charging, App Control, Works with Alexa, 2000Pa Strong Suction",
            "4899000", "6500000", "Roborock", 4.6, 6789, category,
            "https://m.media-amazon.com/images/I/61cWB6N9EQL._AC_UY218_.jpg"));
            
        products.add(createProduct("Air Purifier for Home Large Room",
            "HEPA Filter, Removes 99.97% of Dust, Smoke, Pet Dander",
            "3199000", "4200000", "Levoit", 4.7, 9876, category,
            "https://m.media-amazon.com/images/I/61pXBLQfV4L._AC_UY218_.jpg"));
            
        products.add(createProduct("Kitchen Knife Set 15-Piece",
            "German Stainless Steel with Block, Professional Quality",
            "1599000", "2100000", "Wüsthof", 4.8, 5432, category,
            "https://m.media-amazon.com/images/I/71vZyRLu1NL._AC_UY218_.jpg"));
            
        return products;
    }
    
    private List<Product> createWirelessTechProducts(Category category) {
        List<Product> products = new ArrayList<>();
        
        products.add(createProduct("iPhone 15 Pro Max 256GB",
            "Titanium Design, A17 Pro Chip, Advanced Camera System",
            "29900000", "32900000", "Apple", 4.8, 23456, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AmazonExports/Events/2024/BAU2024Aug/Smartphone_1x._SY116_CB566164844_.jpg"));
            
        products.add(createProduct("Samsung Galaxy S24 Ultra 256GB",
            "AI Phone, 200MP Camera, S Pen, Long Battery Life",
            "27900000", "30900000", "Samsung", 4.7, 18765, category,
            "https://m.media-amazon.com/images/I/71O5zW3bzWL._AC_UY218_.jpg"));
            
        products.add(createProduct("Apple Watch Series 9 GPS 45mm",
            "Always-On Retina Display, Health Tracking, Water Resistant",
            "9900000", "11900000", "Apple", 4.9, 34567, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AmazonExports/Events/2024/BAU2024Aug/Watches_1x._SY116_CB566164844_.jpg"));
            
        products.add(createProduct("Samsung Galaxy Watch 6 Classic",
            "43mm, GPS, Fitness Tracking, Sleep Monitoring",
            "7900000", "9500000", "Samsung", 4.6, 12345, category,
            "https://m.media-amazon.com/images/I/71OlY0P8WfL._AC_UY218_.jpg"));
            
        products.add(createProduct("AirPods Pro 2nd Generation",
            "Active Noise Cancellation, Transparency Mode, Adaptive Audio",
            "5499000", "6500000", "Apple", 4.8, 45678, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AmazonExports/Events/2024/BAU2024Aug/Headphone_1x._SY116_CB566164844_.jpg"));
            
        products.add(createProduct("Samsung Galaxy Buds2 Pro",
            "Intelligent ANC, 360 Audio, IPX7 Water Resistant",
            "3899000", "4800000", "Samsung", 4.6, 23456, category,
            "https://m.media-amazon.com/images/I/51ECJb2dC+L._AC_UY218_.jpg"));
            
        products.add(createProduct("iPad Air 5th Gen 256GB",
            "M1 Chip, 10.9-inch Liquid Retina Display, Wi-Fi",
            "17900000", "20900000", "Apple", 4.8, 15678, category,
            "https://images-na.ssl-images-amazon.com/images/G/01/AmazonExports/Events/2024/BAU2024Aug/Tablet_1x._SY116_CB566164844_.jpg"));
            
        products.add(createProduct("Samsung Galaxy Tab A9+ 128GB",
            "11-inch Display, Quad Speakers, Long Battery Life",
            "6900000", "8500000", "Samsung", 4.5, 8765, category,
            "https://m.media-amazon.com/images/I/61C49M1YvlL._AC_UY218_.jpg"));
            
        return products;
    }
    
    private List<Product> createTopPicksProducts(Category category) {
        List<Product> products = new ArrayList<>();
        
        // Mix of popular products from various categories
        products.add(createProduct("Amazon Basics High-Speed HDMI Cable",
            "Supports 4K@60Hz, HDR, Ethernet, ARC - 6 Feet",
            "295000", "450000", "Amazon Basics", 4.7, 56789, category,
            "https://m.media-amazon.com/images/I/817WrflosJL._AC_SY200_.jpg"));
            
        products.add(createProduct("Stanley Quencher 40oz Tumbler",
            "Stainless Steel Vacuum Insulated with Lid and Straw",
            "895000", "1200000", "Stanley", 4.9, 87654, category,
            "https://m.media-amazon.com/images/I/61gHRyBb8aL._AC_SY200_.jpg"));
            
        products.add(createProduct("Instant Pot Duo 7-in-1 Pressure Cooker",
            "8 Quart, Slow Cooker, Rice Cooker, Steamer, Sauté, Yogurt Maker",
            "2199000", "2999000", "Instant Pot", 4.7, 123456, category,
            "https://m.media-amazon.com/images/I/61TcjJ4qDZL._AC_SY200_.jpg"));
            
        products.add(createProduct("Kindle Paperwhite 11th Gen",
            "6.8 Display, 16GB, Adjustable Warm Light, Waterproof",
            "3299000", "3999000", "Amazon", 4.8, 45678, category,
            "https://m.media-amazon.com/images/I/61NobSZ3Y-L._AC_SY200_.jpg"));
            
        products.add(createProduct("Fire TV Stick 4K Max",
            "Streaming Media Player with Alexa Voice Remote, Wi-Fi 6E",
            "1299000", "1699000", "Amazon", 4.6, 78901, category,
            "https://m.media-amazon.com/images/I/51N2qVDsS8L._AC_SY200_.jpg"));
            
        products.add(createProduct("Ninja Air Fryer 5.5QT",
            "Max XL, Roast, Broil, Bake, Reheat, Dehydrate, Dishwasher Safe",
            "2499000", "3200000", "Ninja", 4.8, 98765, category,
            "https://m.media-amazon.com/images/I/715rFhZpV0L._AC_SY200_.jpg"));
            
        products.add(createProduct("Blink Video Doorbell + Sync Module 2",
            "Two-Way Audio, HD Video, Motion Detection, Works with Alexa",
            "1599000", "2100000", "Amazon", 4.5, 12345, category,
            "https://m.media-amazon.com/images/I/71YeODDxURL._AC_SY200_.jpg"));
            
        products.add(createProduct("Echo Show 8 2nd Gen",
            "HD Smart Display with Alexa and 13 MP Camera",
            "2899000", "3500000", "Amazon", 4.7, 34567, category,
            "https://m.media-amazon.com/images/I/71zuudgwrOL._AC_SY200_.jpg"));
            
        return products;
    }
    
    private List<Product> createTodaysDealsProducts(Category category) {
        List<Product> products = new ArrayList<>();
        
        // Lightning Deal - iPhone 15 Pro Max (70% off)
        products.add(createProduct("iPhone 15 Pro Max 256GB - Lightning Deal", 
            "Apple iPhone 15 Pro Max with A17 Pro chip, Titanium design, 5x Telephoto camera",
            "8999000", "29999000", "Apple", 4.8, 1250, category, 
            "https://m.media-amazon.com/images/I/61VuVU94RnL._AC_UY218_.jpg"));
            
        // Prime Deal - MacBook Air M3 (60% off)
        products.add(createProduct("MacBook Air 13-inch M3 Chip - Prime Deal", 
            "Apple MacBook Air with M3 chip, 8GB RAM, 256GB SSD, Liquid Retina display",
            "19990000", "49990000", "Apple", 4.9, 890, category,
            "https://m.media-amazon.com/images/I/71TPda7cwUL._AC_UY218_.jpg"));
            
        // Flash Sale - Samsung Galaxy S24 Ultra (50% off)
        products.add(createProduct("Samsung Galaxy S24 Ultra 512GB - Flash Sale", 
            "Samsung Galaxy S24 Ultra with S Pen, 200MP camera, AI features",
            "14990000", "29990000", "Samsung", 4.7, 2100, category,
            "https://m.media-amazon.com/images/I/61VuVU94RnL._AC_UY218_.jpg"));
            
        // Limited Time - Sony WH-1000XM5 Headphones (45% off)
        products.add(createProduct("Sony WH-1000XM5 Noise Cancelling Headphones", 
            "Industry-leading noise cancellation, 30-hour battery, premium sound",
            "3299000", "5999000", "Sony", 4.8, 3200, category,
            "https://m.media-amazon.com/images/I/71o8Q5XJS5L._AC_UY218_.jpg"));
            
        // Deal of the Day - Nintendo Switch OLED (40% off)
        products.add(createProduct("Nintendo Switch OLED Model - Deal of the Day", 
            "Nintendo Switch OLED with 7-inch OLED screen, enhanced audio",
            "3599000", "5999000", "Nintendo", 4.9, 4500, category,
            "https://m.media-amazon.com/images/I/61-PblYntsL._AC_UY218_.jpg"));
            
        // Prime Exclusive - AirPods Pro 2nd Gen (35% off)
        products.add(createProduct("AirPods Pro 2nd Generation - Prime Exclusive", 
            "Apple AirPods Pro with Active Noise Cancellation, Spatial Audio",
            "3899000", "5999000", "Apple", 4.8, 2800, category,
            "https://m.media-amazon.com/images/I/61SUj2aKoEL._AC_UY218_.jpg"));
            
        // Flash Deal - iPad Air 5th Gen (30% off)
        products.add(createProduct("iPad Air 5th Generation 64GB - Flash Deal", 
            "Apple iPad Air with M1 chip, 10.9-inch Liquid Retina display",
            "8999000", "12899000", "Apple", 4.7, 1900, category,
            "https://m.media-amazon.com/images/I/61NGnpjoRDL._AC_UY218_.jpg"));
            
        // Limited Offer - PlayStation 5 Console (25% off)
        products.add(createProduct("PlayStation 5 Console - Limited Offer", 
            "Sony PlayStation 5 with DualSense controller, 4K gaming",
            "8999000", "11999000", "Sony", 4.9, 5600, category,
            "https://m.media-amazon.com/images/I/51QvBcQz8VL._AC_UY218_.jpg"));
            
        // Deal Alert - Xbox Series X (30% off)
        products.add(createProduct("Xbox Series X Console - Deal Alert", 
            "Microsoft Xbox Series X with 1TB SSD, 4K gaming, Game Pass",
            "8999000", "12899000", "Microsoft", 4.8, 3200, category,
            "https://m.media-amazon.com/images/I/51QvBcQz8VL._AC_UY218_.jpg"));
            
        // Prime Day Deal - Apple Watch Series 9 (40% off)
        products.add(createProduct("Apple Watch Series 9 GPS 45mm - Prime Day Deal", 
            "Apple Watch Series 9 with S9 chip, Always-On Retina display",
            "5999000", "9999000", "Apple", 4.8, 1800, category,
            "https://m.media-amazon.com/images/I/71YdH1Lob9L._AC_UY218_.jpg"));
            
        // Lightning Deal - Samsung 55" 4K Smart TV (55% off)
        products.add(createProduct("Samsung 55-inch 4K UHD Smart TV - Lightning Deal", 
            "Samsung Crystal UHD 4K Smart TV with Tizen OS, HDR10+",
            "8999000", "19999000", "Samsung", 4.6, 4200, category,
            "https://m.media-amazon.com/images/I/71YeODDxURL._AC_UY218_.jpg"));
            
        // Flash Sale - Dyson V15 Detect Vacuum (50% off)
        products.add(createProduct("Dyson V15 Detect Cordless Vacuum - Flash Sale", 
            "Dyson V15 Detect with laser dust detection, 60-minute runtime",
            "8999000", "17999000", "Dyson", 4.9, 2100, category,
            "https://m.media-amazon.com/images/I/71zuudgwrOL._AC_UY218_.jpg"));
            
        return products;
    }
    
    private Product createProduct(String name, String description, String priceStr, 
                                  String originalPriceStr, String brand, double rating, 
                                  int reviewCount, Category category, String imageUrl) {
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(new BigDecimal(priceStr));
        if (originalPriceStr != null) {
            product.setOriginalPrice(new BigDecimal(originalPriceStr));
        }
        product.setBrand(brand);
        product.setAverageRating(rating);
        product.setReviewCount(reviewCount);
        product.setCategory(category);
        product.setImageUrls(Arrays.asList(imageUrl));
        product.setStock(50 + (int)(Math.random() * 200));
        product.setIsActive(true);
        product.setIsFeatured(Math.random() > 0.7); // 30% chance of being featured
        return product;
    }
}