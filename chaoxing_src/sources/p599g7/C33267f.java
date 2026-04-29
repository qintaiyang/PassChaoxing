package p599g7;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.Node;
import org.commonmark.node.OrderedList;
import org.commonmark.node.Paragraph;
import p617h7.AbstractC33592e;
import p617h7.C33591d;
import p648i7.C33867a;
import p648i7.C33869c;
import p648i7.C33870d;
import p648i7.InterfaceC33868b;
import p676j7.AbstractC35083b;
import p676j7.C35082a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g7.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33267f {

    /* renamed from: a */
    public final HashMap<Class<? extends Node>, AbstractC35083b<? extends Node>> f127721a = new HashMap<>();

    /* renamed from: b */
    public final HashMap<Class<? extends Node>, InterfaceC33868b<? extends Node>> f127722b = new HashMap<>();

    /* renamed from: a */
    public final List<AbstractC33592e> m135041a(@NonNull List<Node> list) {
        ArrayList arrayList = new ArrayList();
        for (Node node : list) {
            InterfaceC33868b<? extends Node> interfaceC33868b = this.f127722b.get(node.getClass());
            if (interfaceC33868b != null) {
                arrayList.addAll(interfaceC33868b.mo136922a(node));
            } else {
                arrayList.add(new C33591d(node));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public final void m135042b() {
        this.f127722b.put(TableBlock.class, new C33870d());
        this.f127722b.put(FencedCodeBlock.class, new C33867a());
        this.f127722b.put(Paragraph.class, new C33869c());
    }

    /* renamed from: c */
    public final void m135043c() {
        this.f127721a.put(OrderedList.class, new C35082a());
    }

    /* renamed from: e */
    public final List<Node> m135045e(String str) {
        ArrayList arrayList = new ArrayList();
        for (Node firstChild = C33265d.m135034f().mo137477h(str).getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            AbstractC35083b<? extends Node> abstractC35083b = this.f127721a.get(firstChild.getClass());
            if (abstractC35083b != null) {
                abstractC35083b.mo139146a(firstChild, arrayList);
            } else {
                arrayList.add(firstChild);
            }
        }
        return arrayList;
    }

    public C33267f() {
        m135043c();
        m135042b();
    }

    /* renamed from: d */
    public List<AbstractC33592e> m135044d(String str) {
        return m135041a(m135045e(str));
    }
}
