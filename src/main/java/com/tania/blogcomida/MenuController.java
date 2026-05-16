package com.tania.blogcomida;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;
import java.util.List;

@Controller
public class MenuController {

    @GetMapping("/")
    public String inicio(Model model) {
        List<Platillo> listaComidas = new ArrayList<>();
        
        // The first 3 items translated into English
        listaComidas.add(new Platillo("Pupusas with Cheese and Loroco", "/quesoconloroco.jfif", "The ultimate Salvadoran classic, stuffed with melted cheese and traditional loroco flower buds from Ahuachapán."));
        listaComidas.add(new Platillo("Sweet Corn Tamales", "/tamales.jfif", "Sweet, warm, and freshly steamed corn cakes. Absolutely perfect when paired with a hot cup of coffee."));
        listaComidas.add(new Platillo("Traditional Salvadoran Breakfast", "/frijoles.jfif", "A hearty breakfast featuring refried beans, sweet fried plantains, sour cream, and eggs. The best way to start your day."));

        // 3 New traditional items in English
        listaComidas.add(new Platillo("Salvadoran Enchiladas", "/enchiladas.jfif", "Crispy fried corn tortillas topped with seasoned ground meat, fresh curtido (pickled cabbage), hard-boiled egg slices, and cotija cheese."));
        listaComidas.add(new Platillo("Fried Yuca with Chicharrón", "/yucafrita.jpg", "Golden, crispy fried cassava chunks served with chunks of savory fried pork (chicharrón) and traditional pickled salad."));
        listaComidas.add(new Platillo("Sweet Corn Atol (Atol de Elote)", "/atoldeelote.png", "A rich, creamy, and warm traditional sweet corn beverage, gently spiced with a touch of cinnamon."));

        // Changing the header to English too!
        model.addAttribute("saludo", "Welcome to My Salvadoran Food Blog!");
        model.addAttribute("comidas", listaComidas); 
        
        return "index";
    }
}