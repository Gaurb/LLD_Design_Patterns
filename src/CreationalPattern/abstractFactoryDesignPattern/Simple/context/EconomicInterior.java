package CreationalPattern.abstractFactoryDesignPattern.Simple.context;

public class EconomicInterior implements CarInterior{

    @Override
    public void addComponents() {
        System.out.println("Economic Car:[Interior] Adding Components...");
    }
}
