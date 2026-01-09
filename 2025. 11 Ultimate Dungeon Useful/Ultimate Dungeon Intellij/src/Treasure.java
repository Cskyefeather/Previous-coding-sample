public class Treasure extends Piece {
    int value;

    public Treasure()
    {
        super('\u20AC');
        this.value = (int)((Math.random()*1000 + 100));
        this.value -= this.value%100;
    }

    public String toString(){
        return super.toString() ;
    }
}
