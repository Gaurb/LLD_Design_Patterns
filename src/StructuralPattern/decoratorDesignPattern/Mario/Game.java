package StructuralPattern.decoratorDesignPattern.Mario;

import StructuralPattern.decoratorDesignPattern.Mario.decorator.CharacterWithFly;
import StructuralPattern.decoratorDesignPattern.Mario.decorator.CharacterWithGun;
import StructuralPattern.decoratorDesignPattern.Mario.decorator.CharacterWithHeight;

public class Game {
    public static void main(String[] args) {
        ICharacter mario = new Mario();
        System.out.println("Mario's abilities:");
        mario.getAbilities();

        System.out.println("\nMario with height ability:");
        ICharacter marioWithHeight = new CharacterWithHeight(new CharacterWithFly(new Mario()));
        marioWithHeight.getAbilities();

        System.out.println("\nMario with fly and gun ability:");
        ICharacter marioWithFlyAndGun = new CharacterWithFly(new CharacterWithGun(mario));
        marioWithFlyAndGun.getAbilities();
    }
}
