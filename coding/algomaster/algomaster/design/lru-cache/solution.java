class DDLNode {
    public int key;
    public int value;
    public DDLNode prev;
    public DDLNode next;
    public DDLNode(int key,int value){
        this.key = key;
        this.value = value;
        this.prev = null;
        this.next = null;
    }
}
class LRUCache {
     private Map<Integer,DDLNode> hmap;
    private int SIZE;
    private DDLNode head;
    private DDLNode tail;
    public LRUCache(int capacity) {
        this.SIZE = capacity;
        this.hmap = new HashMap<>();
        this.head = new DDLNode(-1,-1);
        this.tail = new DDLNode(-1,-1);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(hmap.containsKey(key)){
            DDLNode node = hmap.get(key);
            remove(node);
            addNextToHead(node);
            return node.value;
        }
        return -1;
    }

    public void put(int key, int value) {
        if(hmap.containsKey(key)){
            DDLNode node = hmap.get(key);
            node.value = value;
            remove(node);
            addNextToHead(node);
        }
        else{
            if(hmap.size() == SIZE){
                DDLNode node = tail.prev;
                remove(node);
            }
            DDLNode newNode = new DDLNode(key,value);
            addNextToHead(newNode);
        }
    }
    public void remove(DDLNode node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
        hmap.remove(node.key);
    }
    public void addNextToHead(DDLNode node){
        node.next = head.next;
        node.prev = head;
        head.next.prev =node;
        head.next = node;
        hmap.put(node.key,node);
    }
}