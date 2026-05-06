package StructuralPattern.decoratorDesignPattern.Mario.decorator;

import StructuralPattern.decoratorDesignPattern.Mario.ICharacter;

public class CharacterWithGun implements CharacterDecorator{
    ICharacter character;

    public CharacterWithGun(ICharacter character) {
        this.character = character;
    }

    @Override
    public void getAbilities() {
        character.getAbilities();
        System.out.println("Added ability: Gun");
    }
}
