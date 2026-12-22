interface Character {
    int maxDamage = 100;
    int maxArmor = 100;

    void attack(Character[] targets);
    void destroy();
}
