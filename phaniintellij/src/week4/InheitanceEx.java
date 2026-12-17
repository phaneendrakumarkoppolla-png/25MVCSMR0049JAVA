package week4;
class Dad{
    int height(){
        return 6;
    }
}
class son extends Dad{
    int height(){
        return 7;
    }
}
public class InheitanceEx {
    public static void main(String[] args) {
        son obj=new son();
        System.out.println(obj.height());

    }
}


/*
* Inheritance
* acquiring properties & methods from 1 class to another
*
* types
* single
* multiple level
* hierarchial
* java doesn't support multpile and hybrid
*
*/