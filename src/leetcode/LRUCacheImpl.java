package leetcode;

import java.util.HashMap;
import java.util.Map;

public class LRUCacheImpl {
    static void main() {
        LRUCache cache = new LRUCache(2);
        cache.put(2, 3);
        cache.put(3, 4);
        System.out.println(-1 == (cache.get(1)));
        System.out.println("----");
        System.out.println(4 == cache.get(3));
        System.out.println("----");
        cache.put(4, 5);
        System.out.println(-1 == cache.get(2));
        System.out.println("----");
        System.out.println(5 == cache.get(4));
        System.out.println("----");
    }
}


class  LRUCacheNode{
    int key,  value;
    LRUCacheNode next, prev;

    LRUCacheNode(int key, int value){
        this.key = key;
        this.value = value;
    }
}

class LRUCache{
    LRUCacheNode head;
    LRUCacheNode tail;
    int capacity;

    Map<Integer, LRUCacheNode> nodeMap = new HashMap<>();

    LRUCache(int limit){
        this.capacity = limit;

        head = new LRUCacheNode(-1, -1);
        tail = new LRUCacheNode(-1, -1);

        head.next = tail;
        tail.prev = head;
    }

    void put(int key, int value){
        LRUCacheNode newNode = new LRUCacheNode(key, value);
        if(nodeMap.containsKey(key)){
            //deleteNode
            deleteLastNode(nodeMap.get(key));
            //addNode
            addNewNode(newNode);
            nodeMap.remove(key);
        }
        if(capacity == nodeMap.size()){
            //deleteLastNode
            nodeMap.remove(tail.prev.key);
            deleteLastNode(tail.prev);
        }

        addNewNode(newNode);
        nodeMap.put(key, newNode);

    }

    int get(int key){
        if (!nodeMap.containsKey(key)){
            return -1;
        }
        LRUCacheNode node = nodeMap.get(key);
        //delete node
        deleteLastNode(node);
        //add Node
        LRUCacheNode newNode = new LRUCacheNode(node.value, key);
        addNewNode(newNode);
        nodeMap.put(key, newNode);
        return node.value;
    }

    void addNewNode(LRUCacheNode newNode) {
        LRUCacheNode oldNext = head.next;
        head.next = newNode;
        oldNext.prev = newNode;

        newNode.next = oldNext;
        newNode.prev = head;
    }

    void deleteLastNode(LRUCacheNode lastNode) {
        LRUCacheNode oldPrev = lastNode.prev;
        LRUCacheNode oldNext = lastNode.next;

        oldPrev.next = oldNext;
        oldNext.prev = oldPrev;

    }
}