package week2.classes;
class ChatBandar{
    int panipuri=20;
    int cutlet=40;

    void panipurimaking(){
        System.out.println("10 puris for plate");
        System.out.println("price: "+panipuri);
    }
    void cutletplate(){
        System.out.println(" cutlet ");
        System.out.println("cutlet: "+cutlet);
    }
}

public class panipuriExample {
    public static void main(String[] args) {
        ChatBandar obj=new ChatBandar();
        obj.panipurimaking();
        obj.cutletplate();
    }
}
