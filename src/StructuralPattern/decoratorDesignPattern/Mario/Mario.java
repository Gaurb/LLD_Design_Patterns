package StructuralPattern.decoratorDesignPattern.Mario;

public class Mario implements ICharacter {


    @Override
    public void getAbilities() {
        System.out.println("Base abilities: Jump, Run");
    }
}
