package com.stylecart;

import com.stylecart.models.Product;
import com.stylecart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    private Product createProduct(String name, String brand, String category, String price, String originalPrice, String size, String desc, String url) {
        Product p = new Product();
        p.setName(name);
        p.setBrand(brand);
        p.setCategory(category);
        p.setPrice(new BigDecimal(price));
        p.setOriginalPrice(new BigDecimal(originalPrice));
        p.setSize(size);
        p.setDescription(desc);
        p.setImageUrl(url);
        return p;
    }

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            List<Product> products = Arrays.asList(
                // User Uploaded Products - Men
                createProduct("Men's Black T-Shirt & Green Pants Set", "Roadster", "Men", "1299.00", "2599.00", "L", "Stylish casual outfit for men.", "images/media__1777707413627.jpg"),
                createProduct("Men's Multi-Color T-Shirt Pack", "WROGN", "Men", "1499.00", "2999.00", "M", "Pack of premium cotton t-shirts.", "images/media__1777707416268.jpg"),
                createProduct("Men's White Polo & Beige Trousers", "Puma", "Men", "1899.00", "3499.00", "32", "Classic smart-casual polo and trouser combo.", "images/media__1777707420218.jpg"),
                createProduct("Men's White T-Shirt & Beige Pants", "HRX", "Men", "1099.00", "2199.00", "34", "Relaxed fit white t-shirt and pants.", "images/media__1777707422482.jpg"),
                createProduct("Men's White Laced Tunic Kurta", "Manyavar", "Men", "899.00", "1599.00", "L", "Comfortable ethnic laced tunic kurta.", "images/media__1777707425214.jpg"),

                // Special Wishlist Test Products
                createProduct("Special Wishlist Test Item 1", "TestBrand", "Men", "99.00", "199.00", "Free Size", "A test product made for you to add to your wishlist.", "https://images.unsplash.com/photo-1523381210434-271e8be1f52b?auto=format&fit=crop&q=80&w=400"),
                createProduct("Special Wishlist Test Item 2", "TestBrand", "Women", "149.00", "299.00", "Free Size", "Another test product for wishlist testing.", "https://images.unsplash.com/photo-1515886657613-9f3515b0c78f?auto=format&fit=crop&q=80&w=400"),


                // User Uploaded Products - Women
                createProduct("Black Long Sleeve Top", "H&M", "Women", "699.00", "1299.00", "M", "Elegant black long sleeve top.", "images/media__1777706884159.jpg"),
                createProduct("Light Blue Short Sleeve Top", "Zara", "Women", "499.00", "999.00", "S", "Casual light blue top for summer.", "images/media__1777706887225.jpg"),
                createProduct("Peach Square Neck Top", "Biba", "Women", "450.00", "899.00", "M", "Trendy peach colored square neck top.", "images/media__1777706889994.jpg"),
                createProduct("Floral Maxi Dress Collection", "Global Desi", "Women", "1299.00", "2499.00", "Free Size", "Beautiful printed floral maxi dress.", "images/media__1777706903278.jpg"),
                createProduct("Purple Long Anarkali Gown", "Aurelia", "Women", "1599.00", "2999.00", "L", "Stunning purple anarkali dress for festive wear.", "images/media__1777706903302.jpg"),
                createProduct("Dark Navy Embellished Gown", "W", "Women", "2499.00", "4999.00", "XL", "Premium dark navy gown with intricate embellishments.", "images/media__1777706945143.jpg"),
                createProduct("Bohemian Floral Maxi Dress", "FabIndia", "Women", "1199.00", "2299.00", "M", "Vibrant blue and red bohemian style maxi dress.", "images/media__1777706947513.jpg"),
                createProduct("Bright Yellow Flared Gown", "Libas", "Women", "1899.00", "3599.00", "Free Size", "Beautiful yellow flared gown for functions.", "images/media__1777706950087.jpg"),
                createProduct("Yellow Long Sleeve Tunic Kurti", "Anouk", "Women", "799.00", "1499.00", "L", "Comfortable yellow tunic kurti with front buttons.", "images/media__1777707005451.jpg"),
                createProduct("Yellow Sleeveless Lace Top", "Vero Moda", "Women", "549.00", "1099.00", "S", "Stylish sleeveless top with lace detailing.", "images/media__1777707008136.jpg"),

                // Women - Original Unsplash Products
                createProduct("Women's Banarasi Silk Saree", "Saree Mall", "Women", "1999.00", "4999.00", "Free Size", "Beautiful traditional silk saree.", "images/women_banarasi_saree.jpg"),
                createProduct("Women's Black Cotton Leggings", "Go Colors", "Women", "399.00", "699.00", "M", "Comfortable stretchable leggings.", "https://images.unsplash.com/photo-1506629082955-511b1aa562c8?auto=format&fit=crop&q=80&w=400"),
                createProduct("Women's Casual Crop Top", "Levis", "Women", "499.00", "999.00", "S", "Trendy casual top for daily wear.", "https://images.unsplash.com/photo-1503342217505-b0a15ec3261c?auto=format&fit=crop&q=80&w=400"),
                createProduct("Women's Short Kurti", "Biba", "Women", "699.00", "1299.00", "L", "Stylish short kurti perfect for jeans.", "images/women_short_kurti.jpg"),
                createProduct("Women's Long Anarkali Kurti", "W", "Women", "1299.00", "2599.00", "M", "Elegant long kurti for festive wear.", "images/women_anarkali.jpg"),
                createProduct("Women's High-Waist Jeans Pant", "Kraus", "Women", "999.00", "1999.00", "30", "Classic blue high-waist denim jeans.", "https://images.unsplash.com/photo-1541099649105-f69ad21f3246?auto=format&fit=crop&q=80&w=400"),

                // Men
                createProduct("Men's Graphic T-Shirt", "Jack & Jones", "Men", "349.00", "699.00", "L", "Cool and casual graphic printed t-shirt.", "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?auto=format&fit=crop&q=80&w=400"),
                createProduct("Men's Winter Fleece Hoodie", "Puma", "Men", "1099.00", "2199.00", "XL", "Warm and comfortable fleece hoodie.", "https://images.unsplash.com/photo-1556821840-3a63f95609a7?auto=format&fit=crop&q=80&w=400"),
                createProduct("Men's Traditional Ethnic Kurta", "Manyavar", "Men", "899.00", "1599.00", "M", "Classic ethnic kurta for festive occasions.", "images/mens_blue_kurta.jpg"),
                createProduct("Men's Formal Trousers Pant", "Peter England", "Men", "899.00", "1799.00", "32", "Premium formal trousers for office wear.", "https://images.unsplash.com/photo-1624378439575-d8705ad7ae80?auto=format&fit=crop&q=80&w=400"),
                createProduct("Men's Casual Half Pant", "Roadster", "Men", "499.00", "999.00", "34", "Comfortable cotton shorts for summer.", "https://images.unsplash.com/photo-1591195853828-11db59a44f6b?auto=format&fit=crop&q=80&w=400"),

                // Girls
                createProduct("Girls Princess Frock", "Nauti Nati", "Girls", "699.00", "1299.00", "S", "Cute pink frock for parties.", "https://images.unsplash.com/photo-1518831959646-742c3a14ebf7?auto=format&fit=crop&q=80&w=400"),
                createProduct("Girls Floral Casual Top", "Max", "Girls", "299.00", "599.00", "M", "Stylish floral top for young girls.", "https://images.unsplash.com/photo-1621452773781-0f992fd1f5cb?auto=format&fit=crop&q=80&w=400"),
                createProduct("Girls Denim Top & Floral Skirt Set", "Pantaloons", "Girls", "899.00", "1599.00", "M", "Trendy denim top with a beautiful floral print skirt.", "images/girl_denim_floral.jpg"),
                createProduct("Girls Pink Ruffled Ball Gown", "Hopscotch", "Girls", "1499.00", "2999.00", "L", "Elegant pink gown with 3D floral ruffles for special occasions.", "images/girl_pink_gown.jpg"),
                createProduct("Girls Purple Tulle Party Dress", "Aarika", "Girls", "1299.00", "2499.00", "M", "Stunning purple high-low tulle dress with a matching belt.", "images/girl_purple_tulle.jpg"),
                createProduct("Girls Teal Ethnic Sharara Suit", "Biba Girls", "Girls", "1199.00", "2299.00", "L", "Traditional teal blue sharara set with intricate mirror work.", "images/girl_teal_ethnic.jpg"),
                createProduct("Girls Striped Halter Maxi Dress", "Peppermint", "Girls", "799.00", "1499.00", "S", "Casual and comfortable colorful striped summer maxi dress.", "images/girl_striped_dress.jpg"),

                // Boys
                createProduct("Boys Superhero T-Shirt", "Mothercare", "Boys", "299.00", "599.00", "S", "Comfortable cotton t-shirt for boys.", "https://images.unsplash.com/photo-1622290291468-a28f7a7dc6a8?auto=format&fit=crop&q=80&w=400"),
                createProduct("Boys Dragon Print T-Shirt & Shorts Set", "Gini & Jony", "Boys", "699.00", "1299.00", "S", "Cute white and orange t-shirt with dinosaur print and denim shorts.", "images/boy_dragon_set.jpg"),
                createProduct("Boys Checkered Shirt & Jeans", "U.S. Polo Assn. Kids", "Boys", "899.00", "1699.00", "M", "Stylish blue and white checkered shirt with dark jeans.", "images/boy_checkered_shirt.jpg"),
                createProduct("Boys Beige Kurta & Maroon Dhoti", "Manyavar Kids", "Boys", "1299.00", "2499.00", "L", "Traditional beige kurta with maroon dhoti pants for festive wear.", "images/boy_beige_dhoti.jpg"),
                createProduct("Boys Navy Blue 3-Piece Suit", "Allen Solly Junior", "Boys", "1599.00", "3199.00", "L", "Smart navy blue waistcoat, trousers, and tie with a white shirt.", "images/boy_navy_suit.jpg"),
                createProduct("Boys Teal Blue Kurta Set", "FabIndia", "Boys", "1099.00", "1999.00", "M", "Elegant teal blue ethnic kurta with white pajama.", "images/boy_teal_kurta.jpg")
            );

            productRepository.saveAll(products);
            System.out.println("Extensive specific products seeded into the database.");
        } else {
            System.out.println("Products already exist, skipping seeding.");
        }
    }
}
