package com.noricatpoke.enumerations;

public enum Topping {
    AVOCADO("avocado", true),
    MASAGO("masago", true),
    CRAB_SALAD("regular crab salad", true),
    SPICY_CRAB_SALAD("spicy crab salad", true),
    SEAWEED_SALAD("seaweed salad", true),
    CUCUMBER("cucumber", false),
    EDAMAME("edamame", false),
    GREEN_ONION("green onion", false),
    KIMCHI("kimchi", false),
    CORN("corn", false),
    JALAPENO("jalapeño", false),
    FRIED_ONION("fried onion", false),
    FRIED_GARLIC("fried garlic", false),
    FURIKAKE("furikake", false),
    PICKLED_GINGER("pickled ginger", false),
    LIME_WEDGE("lime wedge", false);

    // fields
    private final String displayName;
    private final boolean isPremium;

    // constructor
    Topping(String displayName, boolean isPremium) {
        this.displayName = displayName;
        this.isPremium = isPremium;
    }

    // getters
    public String getDisplayName() {
        return displayName;
    }
    public boolean isPremium() {
        return isPremium;
    }
    public boolean isIncludedSide() {
        return this == PICKLED_GINGER || this == LIME_WEDGE;
    }
}
