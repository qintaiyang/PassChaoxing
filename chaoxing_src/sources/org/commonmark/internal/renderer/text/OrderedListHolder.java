package org.commonmark.internal.renderer.text;

import org.commonmark.node.OrderedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class OrderedListHolder extends ListHolder {
    private int counter;
    private final char delimiter;

    public int getCounter() {
        return this.counter;
    }

    public char getDelimiter() {
        return this.delimiter;
    }

    public void increaseCounter() {
        this.counter++;
    }

    public OrderedListHolder(ListHolder listHolder, OrderedList orderedList) {
        super(listHolder);
        this.delimiter = orderedList.getDelimiter();
        this.counter = orderedList.getStartNumber();
    }
}
