package io.noties.markwon.ext.custom.ref;

import android.content.Context;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import g40.C33248l;
import io.noties.markwon.AbstractC34190a;
import io.noties.markwon.C34193b0;
import io.noties.markwon.InterfaceC34296i;
import io.noties.markwon.InterfaceC34313m;
import io.noties.markwon.core.CoreProps;
import j40.C35041b;
import je.C35139a;
import z30.C41866a;
import z30.C41867b;
import z30.InterfaceC41868c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RefPlugin extends AbstractC34190a {

    /* renamed from: a */
    public final Context f129604a;

    /* renamed from: b */
    public final C34200c f129605b;

    /* renamed from: c */
    public int f129606c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum BgGravity {
        top,
        center,
        bottom
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.custom.ref.RefPlugin$a */
    public class C34198a implements InterfaceC34313m.c<C41867b> {
        public C34198a() {
        }

        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull C41867b c41867b) {
            String strM169298b;
            String strM169297a = c41867b.m169297a();
            C35139a c35139a = (C35139a) interfaceC34313m.mo137771d().mo137821d(CoreProps.f129599h);
            if (c35139a != null && RefPlugin.this.f129605b.f129619i != null && RefPlugin.this.f129605b.f129619i.mo135049b(strM169297a, c35139a)) {
                int length = interfaceC34313m.length();
                interfaceC34313m.builder().m137414f(c41867b.m169298b());
                interfaceC34313m.mo137768a(length, new C34202a(strM169297a, RefPlugin.this.f129605b, RefPlugin.this.f129606c));
                interfaceC34313m.mo137768a(length, new C34199b(RefPlugin.this.f129605b, strM169297a, c35139a));
                interfaceC34313m.builder().m137414f(" ");
                return;
            }
            C34193b0 c34193b0Builder = interfaceC34313m.builder();
            if (RefPlugin.this.f129605b.f129611a) {
                strM169298b = "";
            } else {
                strM169298b = c41867b.m169298b();
            }
            c34193b0Builder.m137414f(strM169298b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.custom.ref.RefPlugin$c */
    public static class C34200c {

        /* renamed from: a */
        public boolean f129611a;

        /* renamed from: b */
        public float f129612b;

        /* renamed from: c */
        public int f129613c;

        /* renamed from: d */
        public int f129614d;

        /* renamed from: e */
        public int f129615e;

        /* renamed from: f */
        public float f129616f;

        /* renamed from: g */
        public BgGravity f129617g;

        /* renamed from: h */
        public float f129618h;

        /* renamed from: i */
        public InterfaceC41868c f129619i;

        public /* synthetic */ C34200c(C34198a c34198a) {
            this();
        }

        public C34200c() {
        }

        /* renamed from: a */
        public void m137494a(int i11) {
            this.f129615e = i11;
        }

        /* renamed from: b */
        public void m137495b(BgGravity bgGravity) {
            this.f129617g = bgGravity;
        }

        /* renamed from: c */
        public void m137496c(int i11) {
            this.f129614d = i11;
        }

        /* renamed from: d */
        public void m137497d(float f11) {
            this.f129616f = f11;
        }

        /* renamed from: e */
        public void m137498e(boolean z11) {
            this.f129611a = z11;
        }

        /* renamed from: f */
        public void m137499f(InterfaceC41868c interfaceC41868c) {
            this.f129619i = interfaceC41868c;
        }

        /* renamed from: g */
        public void m137500g(float f11) {
            this.f129618h = f11;
        }

        /* renamed from: h */
        public void m137501h(int i11) {
            this.f129613c = i11;
        }

        /* renamed from: i */
        public void m137502i(float f11) {
            this.f129612b = f11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.custom.ref.RefPlugin$d */
    public interface InterfaceC34201d {
        /* renamed from: a */
        void mo135027a(C34200c c34200c);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.noties.markwon.ext.custom.ref.RefPlugin$b */
    public static class C34199b extends ClickableSpan {

        /* renamed from: a */
        public C34200c f129608a;

        /* renamed from: b */
        public String f129609b;

        /* renamed from: c */
        public C35139a f129610c;

        public C34199b(C34200c c34200c, String str, C35139a c35139a) {
            this.f129608a = c34200c;
            this.f129609b = str;
            this.f129610c = c35139a;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC41868c interfaceC41868c = this.f129608a.f129619i;
            if (interfaceC41868c != null) {
                interfaceC41868c.mo135048a(view, this.f129609b, this.f129610c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: o */
    public static RefPlugin m137491o(Context context, InterfaceC34201d interfaceC34201d) {
        return new RefPlugin(context, interfaceC34201d);
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: a */
    public void mo135771a(@NonNull InterfaceC34296i.b bVar) {
        ((C33248l) bVar.mo137716a(C33248l.class)).m134978p().mo134969d(new C41866a());
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: d */
    public void mo288d(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(C41867b.class, new C34198a());
    }

    /* renamed from: n */
    public final void m137492n() {
        C35041b c35041bM139073b = C35041b.m139073b(this.f129604a);
        this.f129605b.m137502i(c35041bM139073b.m139074c(11));
        this.f129605b.m137501h(-16737793);
        this.f129605b.m137496c(-1);
        this.f129605b.m137494a(-1772289);
        this.f129605b.m137497d(-1.0f);
        this.f129605b.m137495b(BgGravity.center);
        this.f129605b.m137500g(c35041bM139073b.m139074c(4));
        this.f129606c = c35041bM139073b.m139074c(1);
    }

    public RefPlugin(Context context, InterfaceC34201d interfaceC34201d) {
        C34200c c34200c = new C34200c(null);
        this.f129605b = c34200c;
        this.f129604a = context.getApplicationContext();
        m137492n();
        interfaceC34201d.mo135027a(c34200c);
    }
}
