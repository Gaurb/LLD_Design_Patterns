package StructuralPattern.decoratorDesignPattern.Mario.decorator;

import StructuralPattern.decoratorDesignPattern.Mario.ICharacter;

public class CharacterWithFly implements CharacterDecorator{
    ICharacter character;

    public CharacterWithFly(ICharacter character) {
        this.character = character;
    }

    @Override
    public void getAbilities() {
        character.getAbilities();
        System.out.println("Added ability: Fly");
    }
}
