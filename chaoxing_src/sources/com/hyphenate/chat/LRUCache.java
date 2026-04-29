package com.hyphenate.chat;

import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class LRUCache<K, V> {
    private HashMap<K, LRUCache<K, V>.Node<K, V>> cache;
    private int currentSize;
    private LRUCache<K, V>.Node<K, V> leastRecentlyUsed;
    private int maxSize;
    private LRUCache<K, V>.Node<K, V> mostRecentlyUsed;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class Node<T, U> {
        T key;
        LRUCache<K, V>.Node<T, U> next;
        LRUCache<K, V>.Node<T, U> previous;
        U value;

        public Node(LRUCache<K, V>.Node<T, U> node, LRUCache<K, V>.Node<T, U> node2, T t11, U u11) {
            this.previous = node;
            this.next = node2;
            this.key = t11;
            this.value = u11;
        }
    }

    public void clear() {
        this.currentSize = 0;
        LRUCache<K, V>.Node<K, V> node = new Node<>(null, null, null, null);
        this.leastRecentlyUsed = node;
        this.mostRecentlyUsed = node;
        this.cache.clear();
    }

    public boolean contains(K k11) {
        return this.cache.containsKey(k11);
    }

    public V get(K k11) {
        Node node = (LRUCache<K, V>.Node<K, V>) ((LRUCache<K, V>.Node<K, V>) this.cache.get(k11));
        if (node == null) {
            return null;
        }
        T t11 = node.key;
        LRUCache<K, V>.Node<K, V> node2 = this.mostRecentlyUsed;
        T t12 = node2.key;
        if (t11 == t12) {
            return (V) node2.value;
        }
        Node node3 = (LRUCache<K, V>.Node<K, V>) node.next;
        LRUCache<K, V>.Node<T, U> node4 = node.previous;
        if (t11 == this.leastRecentlyUsed.key) {
            node3.previous = null;
            this.leastRecentlyUsed = node3;
        } else if (t11 != t12) {
            node4.next = node3;
            node3.previous = node4;
        }
        node.previous = node2;
        node2.next = node;
        this.mostRecentlyUsed = node;
        node.next = null;
        return (V) node.value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void put(K k11, V v11) {
        if (this.cache.containsKey(k11)) {
            return;
        }
        Node node = (LRUCache<K, V>.Node<K, V>) new Node(this.mostRecentlyUsed, null, k11, v11);
        this.mostRecentlyUsed.next = node;
        this.cache.put(k11, node);
        this.mostRecentlyUsed = node;
        int i11 = this.currentSize;
        if (i11 != this.maxSize) {
            this.currentSize = i11 + 1;
            return;
        }
        this.cache.remove(this.leastRecentlyUsed.key);
        LRUCache<K, V>.Node<K, V> node2 = this.leastRecentlyUsed.next;
        this.leastRecentlyUsed = node2;
        node2.previous = null;
    }

    public void remove(K k11) {
        LRUCache<K, V>.Node<K, V> node = this.cache.get(k11);
        if (node == null) {
            return;
        }
        this.cache.remove(k11);
        this.currentSize--;
        K k12 = node.key;
        LRUCache<K, V>.Node<K, V> node2 = this.mostRecentlyUsed;
        if (k12 == node2.key) {
            LRUCache<K, V>.Node<K, V> node3 = node2.previous;
            this.mostRecentlyUsed = node3;
            if (node3 != null) {
                node3.next = null;
                return;
            } else {
                this.leastRecentlyUsed = null;
                return;
            }
        }
        LRUCache<K, V>.Node<K, V> node4 = this.leastRecentlyUsed;
        if (k12 != node4.key) {
            LRUCache<K, V>.Node<K, V> node5 = node.next;
            node5.previous = node.previous;
            node.previous.next = node5;
        } else {
            LRUCache<K, V>.Node<K, V> node6 = node4.next;
            this.leastRecentlyUsed = node6;
            if (node6 != null) {
                node6.previous = null;
            } else {
                this.mostRecentlyUsed = null;
            }
        }
    }

    public LRUCache(int i11) {
        this.maxSize = i11 <= 1 ? 2 : i11;
        this.currentSize = 0;
        LRUCache<K, V>.Node<K, V> node = new Node<>(null, null, null, null);
        this.leastRecentlyUsed = node;
        this.mostRecentlyUsed = node;
        this.cache = new HashMap<>();
    }
}
