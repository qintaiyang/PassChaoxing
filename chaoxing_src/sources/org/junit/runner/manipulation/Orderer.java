package org.junit.runner.manipulation;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.junit.runner.Description;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class Orderer {
    private final Ordering ordering;

    public void apply(Object obj) throws InvalidOrderingException {
        if (obj instanceof Orderable) {
            ((Orderable) obj).order(this);
        }
    }

    public List<Description> order(Collection<Description> collection) throws InvalidOrderingException {
        List<Description> listOrderItems = this.ordering.orderItems(Collections.unmodifiableCollection(collection));
        if (!this.ordering.validateOrderingIsCorrect()) {
            return listOrderItems;
        }
        HashSet hashSet = new HashSet(collection);
        if (!hashSet.containsAll(listOrderItems)) {
            throw new InvalidOrderingException("Ordering added items");
        }
        HashSet hashSet2 = new HashSet(listOrderItems);
        if (hashSet2.size() != listOrderItems.size()) {
            throw new InvalidOrderingException("Ordering duplicated items");
        }
        if (hashSet2.containsAll(hashSet)) {
            return listOrderItems;
        }
        throw new InvalidOrderingException("Ordering removed items");
    }

    public Orderer(Ordering ordering) {
        this.ordering = ordering;
    }
}
