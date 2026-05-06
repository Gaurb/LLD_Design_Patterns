package BehavioralPattern.strategyDesignPattern.talk;

public class NoTalk implements Talkable{
    @Override
    public void talk() {
        System.out.println("I don't talk.");
    }
}
