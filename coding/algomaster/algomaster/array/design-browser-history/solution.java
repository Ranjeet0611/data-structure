class DoublyLinkedList{
    public String url;
    public DoublyLinkedList back;
    public DoublyLinkedList next;
    public DoublyLinkedList(String url){
        this.url = url;
        this.back = null;
        this.next = null;
    }
}
public class BrowserHistory {
    public DoublyLinkedList head;
    public BrowserHistory(String homepage) {
        head = new DoublyLinkedList(homepage);
    }

    public void visit(String url) {
        DoublyLinkedList newNode = new DoublyLinkedList(url);
        newNode.back = head;
        head.next = newNode;
        head = newNode;
    }

    public String back(int steps) {
        for(int i=0;i<steps;i++){
            if(head.back != null) {
                head = head.back;
            }
            else {
                break;
            }
        }
        return head.url;
    }
    public String forward(int steps) {
        for(int i=0;i<steps;i++){
            if(head.next!=null){
                head = head.next;
            }
            else{
                break;
            }
        }
        return head.url;
    }
}