package com.example.algertourist.utils;

import android.content.Context;
import com.example.algertourist.models.Location;
import java.util.ArrayList;
import java.util.List;

public class DataLoader {
    
    public static List<Location> loadAlgiersLocations(Context context) {
        List<Location> locations = new ArrayList<>();
        
        // Historic Monuments
        locations.add(new Location(
            "1",
            "Martyrs' Memorial (Maqam Echahid)",
            "An iconic concrete monument commemorating those who died in the Algerian War. The monument features three abstract arches rising skyward and an eternal flame.",
            "monument",
            "algiers_images/maqam_echahid_main.jpg",
            "+213 21 74 24 28",
            "info@maqamechahid.dz",
            36.7490,
            3.0730,
            "Daily 9:00 AM - 6:00 PM"
        ));
        
        locations.add(new Location(
            "2",
            "The Casbah of Algiers",
            "A UNESCO World Heritage site, this historic citadel is a unique kind of medina, or Islamic city. It preserves very interesting traditional architecture.",
            "monument",
            "algiers_images/casbah.jpg",
            "+213 21 23 45 67",
            "casbah@unesco.org",
            36.7869,
            3.0597,
            "Daily 8:00 AM - 7:00 PM"
        ));
        
        locations.add(new Location(
            "3",
            "Grande Poste d'Alger",
            "The central post office of Algiers, built in 1910 in Neo-Moorish style. It's one of the most beautiful examples of colonial architecture in the city.",
            "monument",
            "algiers_images/grande_poste_main.jpg",
            "+213 21 73 21 45",
            "contact@poste.dz",
            36.7753,
            3.0588,
            "Monday-Friday 8:00 AM - 5:00 PM"
        ));
        
        // Museums
        locations.add(new Location(
            "4",
            "Bardo National Museum",
            "Showcases Algerian prehistory and ethnography, housed in a beautiful 18th-century Ottoman villa with traditional Islamic architecture.",
            "museum",
            "algiers_images/musee_bardo_main.jpg",
            "+213 21 74 52 87",
            "contact@bardo.dz",
            36.7589,
            3.0234,
            "Tuesday-Sunday 9:00 AM - 4:30 PM"
        ));
        
        // Parks and Gardens
        locations.add(new Location(
            "5",
            "Jardin d'Essai du Hamma",
            "A magnificent botanical garden established in 1832, featuring exotic plants from around the world and beautiful walking paths.",
            "park",
            "algiers_images/jardin_dessai_main.jpg",
            "+213 21 67 89 45",
            "info@jardinhamma.dz",
            36.7234,
            3.0678,
            "Daily 8:00 AM - 6:00 PM"
        ));
        
        // Restaurants
        locations.add(new Location(
            "6",
            "Restaurant El Bahdja",
            "Traditional Algerian cuisine in an authentic setting. Famous for couscous, tagines, and fresh seafood with a view of the bay.",
            "restaurant",
            "algiers_images/restaurant_el_bahdja_main.jpg",
            "+213 21 56 78 90",
            "reservation@elbahdja.dz",
            36.7678,
            3.0456,
            "Daily 12:00 PM - 11:00 PM"
        ));
        
        // Hotels
        locations.add(new Location(
            "7",
            "Hotel El Aurassi",
            "Luxury 5-star hotel in the heart of Algiers, offering stunning views of the Mediterranean and world-class amenities.",
            "hotel",
            "algiers_images/hotel_aurassi_main.jpg",
            "+213 21 74 82 52",
            "reservation@elaurassi.dz",
            36.7456,
            3.0523,
            "24/7"
        ));
        
        // Additional locations with actual images
        locations.add(new Location(
            "8",
            "Café des Nattes",
            "A traditional Algerian café offering authentic mint tea and local pastries in a charming historic setting.",
            "restaurant",
            "algiers_images/cafe_des_nattes_main.jpg",
            "+213 21 45 67 89",
            "info@cafedesnattes.dz",
            36.7845,
            3.0598,
            "Daily 7:00 AM - 11:00 PM"
        ));
        
        locations.add(new Location(
            "9",
            "Marché de la Lyre",
            "A vibrant traditional market where you can find local crafts, spices, and authentic Algerian products.",
            "market",
            "algiers_images/marche_de_la_lyre_main.jpg",
            "+213 21 34 56 78",
            "contact@marchedelyre.dz",
            36.7756,
            3.0612,
            "Daily 8:00 AM - 6:00 PM"
        ));
        
        locations.add(new Location(
            "10",
            "Notre Dame d'Afrique",
            "A beautiful Catholic basilica overlooking the Mediterranean Sea, built in the 19th century with stunning architecture.",
            "monument",
            "algiers_images/notre_dame_afrique_main.jpg",
            "+213 21 67 89 12",
            "info@notredameafrique.dz",
            36.7923,
            3.0456,
            "Daily 8:00 AM - 6:00 PM"
        ));
        
        locations.add(new Location(
            "11",
            "Palais des Rais",
            "A historic palace complex showcasing traditional Algerian architecture and offering insights into the country's rich history.",
            "monument",
            "algiers_images/palais_des_rais_main.jpg",
            "+213 21 78 90 12",
            "contact@palaisdesrais.dz",
            36.7867,
            3.0534,
            "Tuesday-Sunday 9:00 AM - 5:00 PM"
        ));
        
        // Set ratings for locations
        locations.get(0).setRating(4.6f);  // Martyrs' Memorial
        locations.get(0).setReviewCount(1250);
        
        locations.get(1).setRating(4.8f);  // The Casbah of Algiers
        locations.get(1).setReviewCount(2100);
        
        locations.get(2).setRating(4.3f);  // Grande Poste d'Alger
        locations.get(2).setReviewCount(890);
        
        locations.get(3).setRating(4.4f);  // Bardo National Museum
        locations.get(3).setReviewCount(420);
        
        locations.get(4).setRating(4.7f);  // Jardin d'Essai du Hamma
        locations.get(4).setReviewCount(1800);
        
        locations.get(5).setRating(4.6f);  // Restaurant El Bahdja
        locations.get(5).setReviewCount(780);
        
        locations.get(6).setRating(4.8f);  // Hotel El Aurassi
        locations.get(6).setReviewCount(1200);
        
        locations.get(7).setRating(4.3f);  // Café des Nattes
        locations.get(7).setReviewCount(450);
        
        locations.get(8).setRating(4.4f);  // Marché de la Lyre
        locations.get(8).setReviewCount(520);
        
        locations.get(9).setRating(4.7f);  // Notre Dame d'Afrique
        locations.get(9).setReviewCount(890);
        
        locations.get(10).setRating(4.5f); // Palais des Rais
        locations.get(10).setReviewCount(720);
        
        return locations;
    }
}