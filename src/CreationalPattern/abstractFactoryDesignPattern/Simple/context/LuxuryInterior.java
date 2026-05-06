package CreationalPattern.abstractFactoryDesignPattern.Simple.context;

public class LuxuryInterior implements CarInterior{
    @Override
    public void addComponents() {
        System.out.println("Luxury Car:[Interior] Adding Components...");
    }
}
