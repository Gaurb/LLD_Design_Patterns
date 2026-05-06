package CreationalPattern.abstractFactoryDesignPattern.Simple.context;

public class EconomicExterior implements CarExterior{

    @Override
    public void addComponents() {
        System.out.println("Economic Car:[Exterior] Adding Components...");
    }
}
