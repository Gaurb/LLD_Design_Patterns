package CreationalPattern.abstractFactoryDesignPattern.Simple.context;

public class LuxuryExterior implements CarExterior{
    @Override
    public void addComponents() {
        System.out.println("Luxury Car:[Exterior] Adding Components...");
    }
}
