package com.noricatpoke.models;

import com.noricatpoke.enumerations.*;

import java.util.List;

public class SignatureBowl extends PokeBowl {

    private final String name;

    // constructor: start with a medium bowl and load the recipe's toppings
    private SignatureBowl(String name, BowlBase base, Protein protein,
                          Sauce sauce, List<Topping> presetToppings) {
        // call PokeBowl (parent) constructor
        super(
                BowlSize.MEDIUM,
                base,
                protein,
                false,
                sauce,
                PreparationType.BOWL);
        this.name = name;

        for (Topping topping : presetToppings) {
            addTopping(topping);
        }
    }

    // each signature recipe creates a fresh bowl so customer edits stay with THAT order
    public static SignatureBowl calico() {
        return new SignatureBowl("The Calico", BowlBase.SUSHI_RICE,
                Protein.SALMON, Sauce.PONZU,
                List.of(Topping.AVOCADO, Topping.CORN, Topping.EDAMAME));
    }

    public static SignatureBowl spicyTabby() {
        return new SignatureBowl("Spicy Tabby", BowlBase.SUSHI_RICE,
                Protein.AHI_TUNA, Sauce.SPICY_MAYO,
                List.of(Topping.SPICY_CRAB_SALAD, Topping.CUCUMBER, Topping.JALAPENO));
    }

    public static SignatureBowl tuxedo() {
        return new SignatureBowl("The Tuxedo", BowlBase.SUSHI_RICE,
                Protein.SHRIMP, Sauce.UNAGI,
                List.of(Topping.SEAWEED_SALAD, Topping.CUCUMBER, Topping.FURIKAKE));
    }

    public static SignatureBowl misoKitten() {
        return new SignatureBowl("Miso Kitten", BowlBase.BROWN_RICE,
                Protein.TOFU, Sauce.MISO_DRESSING,
                List.of(Topping.EDAMAME, Topping.CUCUMBER, Topping.FURIKAKE));
    }

    public static SignatureBowl gingerCat() {
        return new SignatureBowl("The Ginger Cat", BowlBase.BROWN_RICE,
                Protein.TERIYAKI_CHICKEN, Sauce.CILANTRO_AIOLI,
                List.of(Topping.AVOCADO, Topping.PICKLED_GINGER, Topping.FRIED_GARLIC));
    }

    // add the recipe name to the bowl details shown at checkout and on the receipt
    @Override
    public String getDescription() {
        return name + " | " + super.getDescription();
    }
}
