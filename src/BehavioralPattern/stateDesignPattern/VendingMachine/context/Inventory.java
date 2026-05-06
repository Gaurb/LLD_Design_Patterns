package BehavioralPattern.stateDesignPattern.VendingMachine.context;

public class Inventory {
    ItemShelf[] itemShelves;

    public Inventory(){
        itemShelves = new ItemShelf[10];
        fillEmptyShelves();
    }

    public Inventory(int shelfSize){
        itemShelves = new ItemShelf[shelfSize];
    }

    public ItemShelf[] getItemShelves() {
        return itemShelves;
    }

    public void setItemShelves(ItemShelf[] itemShelves) {
        this.itemShelves = itemShelves;
    }

    public void fillEmptyShelves(){
        int n = itemShelves.length;
        int startCode = 101;
        for(int i=0;i<n;i++){
            ItemShelf space = new ItemShelf();
            space.setCode(startCode);
            space.setSoldOut(true);
            itemShelves[i] = space;
            startCode++;
        }
    }

    public void addItem(Item item,int codeNumber){
        for(ItemShelf itemShelf: itemShelves){
            if(itemShelf.getCode() == codeNumber){
                if(itemShelf.isSoldOut()){
                    itemShelf.setItem(item);
                }else{
                    throw new RuntimeException("Shelf is not empty");
                }
            }
        }
    }

    public void removeItem(int codeNumber){
        for(ItemShelf itemShelf: itemShelves){
            if(itemShelf.getCode() == codeNumber){
                if(!itemShelf.isSoldOut()){
                    itemShelf.setItem(null);
                }else{
                    throw new RuntimeException("Shelf is already empty");
                }
            }
        }
    }
    public void displayInventory(){
        for(ItemShelf itemShelf: itemShelves){
            if(itemShelf.isSoldOut()){
                System.out.println("Code: "+itemShelf.getCode()+" is empty");
            }else{
                System.out.println("Code: "+itemShelf.getCode()+" has item: "+itemShelf.getItem().getType());
            }
        }
    }
}
