package p676j7;

import java.util.List;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j7.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC35083b<T extends Node> {
    /* renamed from: a */
    public abstract void mo139146a(T t11, List<Node> list);

    /* renamed from: b */
    public static void m139148b(Node node, List<Node> list) {
        for (Node firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            list.add(firstChild);
        }
    }
}
