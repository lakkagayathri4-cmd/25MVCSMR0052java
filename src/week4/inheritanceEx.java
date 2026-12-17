package week4;
class GayathriDad{

    int height(){
        return 6;
    }

}

class Gayathri extends GayathriDad{
    int height(){
        return 7;
    }

}

public class inheritanceEx {
    public static void main(String[] args) {

        Gayathri obj=new Gayathri();
        System.out.println(obj.height());
    }

}
/*
inheritance
acquiring properties & methods from 1 class to another class
total 5
single multi level
hierarchial
java doest support multiple and hybrid
 */
