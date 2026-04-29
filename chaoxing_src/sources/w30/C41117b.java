package w30;

import androidx.annotation.NonNull;
import io.noties.markwon.InterfaceC34313m;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w30.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41117b implements InterfaceC34313m.c<Node> {
    @Override // io.noties.markwon.InterfaceC34313m.c
    /* renamed from: a */
    public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull Node node) {
        interfaceC34313m.mo137770c(node);
        int length = interfaceC34313m.length();
        interfaceC34313m.visitChildren(node);
        interfaceC34313m.mo137772e(node, length);
        interfaceC34313m.mo137778k(node);
    }
}
