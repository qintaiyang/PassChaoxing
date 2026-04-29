package p676j7;

import java.util.ArrayList;
import java.util.List;
import org.commonmark.node.Node;
import org.commonmark.node.OrderedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j7.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35082a extends AbstractC35083b<OrderedList> {
    @Override // p676j7.AbstractC35083b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo139146a(OrderedList orderedList, List<Node> list) {
        Node firstChild = orderedList.getFirstChild();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (firstChild != null) {
            if (firstChild.getFirstChild() != firstChild.getLastChild()) {
                AbstractC35083b.m139148b(firstChild, arrayList);
            } else {
                arrayList.add(firstChild);
            }
            firstChild = firstChild.getNext();
            i11++;
        }
        if (arrayList.size() > i11) {
            list.addAll(arrayList);
        } else {
            list.add(orderedList);
        }
    }
}
