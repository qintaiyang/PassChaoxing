package p219g7;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.Node;
import org.commonmark.node.OrderedList;
import org.commonmark.node.Paragraph;
import p229h7.AbstractC5993e;
import p229h7.C5992d;
import p239i7.C6031a;
import p239i7.C6033c;
import p239i7.C6034d;
import p239i7.InterfaceC6032b;
import p249j7.AbstractC6086b;
import p249j7.C6085a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g7.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5917f {

    /* renamed from: a */
    public final HashMap<Class<? extends Node>, AbstractC6086b<? extends Node>> f18544a = new HashMap<>();

    /* renamed from: b */
    public final HashMap<Class<? extends Node>, InterfaceC6032b<? extends Node>> f18545b = new HashMap<>();

    /* renamed from: a */
    public final List<AbstractC5993e> m19962a(@NonNull List<Node> list) {
        ArrayList arrayList = new ArrayList();
        for (Node node : list) {
            InterfaceC6032b<? extends Node> interfaceC6032b = this.f18545b.get(node.getClass());
            if (interfaceC6032b != null) {
                arrayList.addAll(interfaceC6032b.mo20334a(node));
            } else {
                arrayList.add(new C5992d(node));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public final void m19963b() {
        this.f18545b.put(TableBlock.class, new C6034d());
        this.f18545b.put(FencedCodeBlock.class, new C6031a());
        this.f18545b.put(Paragraph.class, new C6033c());
    }

    /* renamed from: c */
    public final void m19964c() {
        this.f18544a.put(OrderedList.class, new C6085a());
    }

    /* renamed from: e */
    public final List<Node> m19966e(String str) {
        ArrayList arrayList = new ArrayList();
        for (Node firstChild = C5915d.m19955f().h(str).getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            AbstractC6086b<? extends Node> abstractC6086b = this.f18544a.get(firstChild.getClass());
            if (abstractC6086b != null) {
                abstractC6086b.mo20438a(firstChild, arrayList);
            } else {
                arrayList.add(firstChild);
            }
        }
        return arrayList;
    }

    public C5917f() {
        m19964c();
        m19963b();
    }

    /* renamed from: d */
    public List<AbstractC5993e> m19965d(String str) {
        return m19962a(m19966e(str));
    }
}
