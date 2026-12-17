package week4;

class seetharamaiah{
    int asset(){
        return 10000;

    }
}
class gayathri extends seetharamaiah{
    int asset(){
        return 20000;
    }
}

public class AssetEx {
    public static void main(String[] args) {
        seetharamaiah obj=new seetharamaiah();
        System.out.println(obj.asset());

        gayathri obj1=new gayathri();
        System.out.println(obj1.asset());
    }
}
