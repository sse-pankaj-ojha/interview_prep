package java8;

import java.util.HashMap;
import java.util.Map;

public class LRUCacheImpl {
    class LRUNode{
        int key, value;
        LRUNode prev;
        LRUNode next;

        LRUNode(int key, int value){
            this.key = key;
            this.value = value;
            prev = next  = null;
        }
    }

    LRUNode head = new LRUNode(-1,-1);
    LRUNode tail = new LRUNode(-1,-1);

    Map<Integer, LRUNode> map = new HashMap<>();
    int limit;

    void addLRUNode(LRUNode newNode) {
        LRUNode oldNode = head.next;

        head.next = newNode;
        oldNode.prev = newNode;

        newNode.next = oldNode;
        newNode.prev = head;
    }

    void deleteNode(LRUNode oldNode) {
        LRUNode oldNext = oldNode.next;
        LRUNode oldPrev = oldNode.prev;

        oldPrev.next = oldNext;
        oldNext.prev = oldPrev;

    }


    LRUCacheImpl(int capacity){
        this.limit = capacity;
        head.next = tail;
        tail.prev = head;
    }

    void put(int key, int value){
        if(map.containsKey(key)){
            LRUNode oldNode = map.get(key);
            deleteNode(oldNode);
            map.remove(key);
        }

        if(map.size() == limit){
            //delete LRU data
            map.remove(tail.prev.key);
            deleteNode(tail.prev);
        }
        LRUNode newNode  = new LRUNode(key, value);
        addLRUNode(newNode);
        map.put(key, newNode);
    }

    int get(int key){
        int result;

        if(map.containsKey(key)){
            result = map.get(key).value;
        } else {
            return -1;
        }

        LRUNode res = map.get(key);
        map.remove(key);
        deleteNode(res);

        addLRUNode(res);
        map.put(key, res);

        return result;

    }


    static void main() {
        LRUCacheImpl lruCache = new LRUCacheImpl(2);
        lruCache.put(1,1);
        lruCache.put(1,2);

        int res = lruCache.get(1);
        System.out.println(res);

        lruCache.put(2,2);
        res = lruCache.get(1);
        System.out.println(res);

        lruCache.put(3,3);
        res = lruCache.get(1);
        System.out.println(res);
        res = lruCache.get(2);
        System.out.println(res);
        res = lruCache.get(3);
        System.out.println(res);




    }
}
