package StructuralPattern.decoratorDesignPattern.Mario.decorator;

import StructuralPattern.decoratorDesignPattern.Mario.ICharacter;

public class CharacterWithHeight implements CharacterDecorator {
    ICharacter character;

    public CharacterWithHeight(ICharacter character) {
        this.character = character;
    }

    @Override
    public void getAbilities() {
        character.getAbilities();
        System.out.println("Added ability: Height");
    }
}
