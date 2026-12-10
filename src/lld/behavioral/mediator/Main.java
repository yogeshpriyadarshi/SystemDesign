package lld.behavioral.mediator;

class ChatRoom  {
    void send(User from,User to,String text) {
        to.receive(from.name+": "+text);
    }
}
class User  {
    final String name;
    final ChatRoom room;
    User(String n,ChatRoom r) {
        name=n;
        room=r;
    }
    void send(User to,String s) {
        room.send(this,to,s);
    }
    void receive(String s) {
        System.out.println(s);
    }
}
public class Main  {
    public static void main(String[] a) {
        ChatRoom r=new ChatRoom();
        new User("A",r).send(new User("B",r),"Hello");
    }
}
