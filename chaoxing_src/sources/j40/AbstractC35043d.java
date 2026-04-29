package j40;

import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.ext.latex.C34207e;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import org.commonmark.node.Node;
import org.commonmark.node.Visitor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j40.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC35043d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j40.d$a */
    public class a implements InvocationHandler {

        /* renamed from: a */
        public final /* synthetic */ b f132530a;

        /* renamed from: b */
        public final /* synthetic */ StringBuilder f132531b;

        /* renamed from: c */
        public final /* synthetic */ c f132532c;

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Node node = (Node) objArr[0];
            this.f132530a.m139080a(this.f132531b);
            this.f132531b.append(this.f132532c.process(node));
            if (node.getFirstChild() == null) {
                this.f132531b.append("\n");
                return null;
            }
            this.f132531b.append(" [\n");
            this.f132530a.m139082c();
            AbstractC35043d.m139079d((Visitor) obj, node);
            this.f132530a.m139081b();
            this.f132530a.m139080a(this.f132531b);
            this.f132531b.append("]\n");
            return null;
        }

        public a(b bVar, StringBuilder sb2, c cVar) {
            this.f132530a = bVar;
            this.f132531b = sb2;
            this.f132532c = cVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j40.d$b */
    public static class b {

        /* renamed from: a */
        public int f132533a;

        public b() {
        }

        /* renamed from: a */
        public void m139080a(@NonNull StringBuilder sb2) {
            for (int i11 = 0; i11 < this.f132533a; i11++) {
                sb2.append(C34207e.f129636e);
                sb2.append(C34207e.f129636e);
            }
        }

        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: b */
        public void m139081b() {
            this.f132533a--;
        }

        /* renamed from: c */
        public void m139082c() {
            this.f132533a++;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j40.d$c */
    public interface c {
        @NonNull
        String process(@NonNull Node node);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j40.d$d */
    public static class d implements c {
        public d() {
        }

        public /* synthetic */ d(a aVar) {
            this();
        }

        @Override // j40.AbstractC35043d.c
        @NonNull
        public String process(@NonNull Node node) {
            return node.toString();
        }
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static String m139077b(@NonNull Node node) {
        return m139078c(node, null);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static String m139078c(@NonNull Node node, @Nullable c cVar) {
        a aVar = null;
        if (cVar == null) {
            cVar = new d(aVar);
        }
        b bVar = new b(aVar);
        StringBuilder sb2 = new StringBuilder();
        node.accept((Visitor) Proxy.newProxyInstance(Visitor.class.getClassLoader(), new Class[]{Visitor.class}, new a(bVar, sb2, cVar)));
        return sb2.toString();
    }

    /* renamed from: d */
    public static void m139079d(@NonNull Visitor visitor, @NonNull Node node) {
        Node firstChild = node.getFirstChild();
        while (firstChild != null) {
            Node next = firstChild.getNext();
            firstChild.accept(visitor);
            firstChild = next;
        }
    }
}
