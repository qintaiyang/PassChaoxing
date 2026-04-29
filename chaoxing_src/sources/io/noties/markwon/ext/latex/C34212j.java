package io.noties.markwon.ext.latex;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Spanned;
import android.util.Log;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import g40.C33248l;
import io.noties.markwon.AbstractC34190a;
import io.noties.markwon.InterfaceC34296i;
import io.noties.markwon.InterfaceC34313m;
import io.noties.markwon.ext.latex.AbstractC34213k;
import io.noties.markwon.ext.latex.C34207e;
import io.noties.markwon.ext.latex.C34208f;
import io.noties.markwon.image.AbstractC34298b;
import io.noties.markwon.image.AbstractC34302f;
import io.noties.markwon.image.AbstractC34305i;
import io.noties.markwon.image.C34297a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.commonmark.node.Text;
import org.commonmark.parser.Parser;
import ru.noties.jlatexmath.C39617a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.ext.latex.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34212j extends AbstractC34190a {

    /* renamed from: a */
    @VisibleForTesting
    public final e f129646a;

    /* renamed from: b */
    public final h f129647b;

    /* renamed from: c */
    public final C34204b f129648c;

    /* renamed from: d */
    public final AbstractC34305i f129649d = new g(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.latex.j$a */
    public class a implements InterfaceC34313m.c<C34206d> {
        public a() {
        }

        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull C34206d c34206d) {
            if (!c34206d.m137508a()) {
                interfaceC34313m.visit(new Text(c34206d.m137509b()));
                return;
            }
            interfaceC34313m.mo137770c(c34206d);
            String strM137526x = C34212j.m137526x(c34206d.m137509b());
            int length = interfaceC34313m.length();
            interfaceC34313m.builder().m137414f(strM137526x);
            interfaceC34313m.mo137768a(length, new C34203a(interfaceC34313m.mo137774g().m137609h(), new C34214l(strM137526x, C34212j.this.f129647b, C34212j.this.f129648c, null, true), C34212j.this.f129646a.f129658a.mo137564e()));
            interfaceC34313m.mo137778k(c34206d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.latex.j$b */
    public class b implements InterfaceC34313m.c<C34211i> {
        public b() {
        }

        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull C34211i c34211i) {
            String strM137514a = c34211i.m137514a();
            boolean zStartsWith = strM137514a.startsWith("\\n");
            boolean zEndsWith = strM137514a.endsWith("\\n");
            if (zStartsWith) {
                interfaceC34313m.mo137775h();
            }
            String strM137526x = C34212j.m137526x(strM137514a);
            int length = interfaceC34313m.length();
            interfaceC34313m.builder().m137414f(strM137526x);
            if (zEndsWith) {
                interfaceC34313m.mo137775h();
            }
            interfaceC34313m.mo137768a(length, new C34205c(interfaceC34313m.mo137774g().m137609h(), new C34214l(strM137526x, C34212j.this.f129647b, C34212j.this.f129649d, null, false), C34212j.this.f129646a.f129658a.mo137568m()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.latex.j$c */
    public static class c {

        /* renamed from: a */
        public final AbstractC34213k.b f129652a;

        /* renamed from: b */
        public boolean f129653b = true;

        /* renamed from: c */
        public boolean f129654c;

        /* renamed from: d */
        public boolean f129655d;

        /* renamed from: e */
        public f f129656e;

        /* renamed from: f */
        public ExecutorService f129657f;

        @NonNull
        /* renamed from: g */
        public c m137537g(boolean z11) {
            this.f129653b = z11;
            return this;
        }

        @NonNull
        /* renamed from: h */
        public c m137538h(boolean z11) {
            this.f129654c = z11;
            return this;
        }

        @NonNull
        /* renamed from: i */
        public e m137539i() {
            return new e(this);
        }

        @NonNull
        /* renamed from: j */
        public c m137540j(@Nullable f fVar) {
            this.f129656e = fVar;
            return this;
        }

        @NonNull
        /* renamed from: k */
        public c m137541k(@NonNull ExecutorService executorService) {
            this.f129657f = executorService;
            return this;
        }

        @NonNull
        /* renamed from: l */
        public c m137542l(boolean z11) {
            this.f129655d = z11;
            return this;
        }

        @NonNull
        /* renamed from: m */
        public AbstractC34213k.b m137543m() {
            return this.f129652a;
        }

        public c(@NonNull AbstractC34213k.b bVar) {
            this.f129652a = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.latex.j$d */
    public interface d {
        /* renamed from: a */
        void mo135028a(@NonNull c cVar);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.latex.j$f */
    public interface f {
        @Nullable
        /* renamed from: a */
        Drawable m137544a(@NonNull String str, @NonNull Throwable th2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.latex.j$g */
    public static class g extends AbstractC34305i {
        public g() {
        }

        public /* synthetic */ g(a aVar) {
            this();
        }

        @Override // io.noties.markwon.image.AbstractC34305i
        @NonNull
        /* renamed from: a */
        public Rect mo137507a(@NonNull C34297a c34297a) {
            Rect bounds = c34297a.m137725g().getBounds();
            int iM137724f = c34297a.m137724f();
            int iWidth = bounds.width();
            if (iWidth > iM137724f) {
                return new Rect(0, 0, iM137724f, (int) ((iM137724f / (iWidth / bounds.height())) + 0.5f));
            }
            return bounds;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.latex.j$h */
    public static class h extends AbstractC34298b {

        /* renamed from: a */
        public final e f129664a;

        /* renamed from: b */
        public final Handler f129665b = new Handler(Looper.getMainLooper());

        /* renamed from: c */
        public final Map<C34297a, Future<?>> f129666c = new HashMap(3);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.noties.markwon.ext.latex.j$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ C34297a val$drawable;

            public a(C34297a c34297a) {
                this.val$drawable = c34297a;
            }

            private void execute() {
                C34214l c34214l = (C34214l) this.val$drawable;
                h.this.m137555l(this.val$drawable, c34214l.m137600r() ? h.this.m137553j(c34214l) : h.this.m137554k(c34214l));
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    execute();
                } catch (Throwable th2) {
                    f fVar = h.this.f129664a.f129662e;
                    if (fVar == null) {
                        Log.e("JLatexMathPlugin", "Error displaying latex: `" + this.val$drawable.m137720b() + "`", th2);
                    } else {
                        Drawable drawableM137544a = fVar.m137544a(this.val$drawable.m137720b(), th2);
                        if (drawableM137544a != null) {
                            AbstractC34302f.m137742b(drawableM137544a);
                            h.this.m137555l(this.val$drawable, drawableM137544a);
                        }
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.noties.markwon.ext.latex.j$h$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ C34297a val$drawable;
            final /* synthetic */ Drawable val$result;

            public b(C34297a c34297a, Drawable drawable) {
                this.val$drawable = c34297a;
                this.val$result = drawable;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (h.this.f129666c.remove(this.val$drawable) != null && this.val$drawable.m137730l()) {
                    this.val$drawable.m137734q(this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // io.noties.markwon.image.AbstractC34298b
        @Nullable
        /* renamed from: d */
        public Drawable mo137552d(@NonNull C34297a c34297a) {
            return null;
        }

        @Override // io.noties.markwon.image.AbstractC34298b
        /* renamed from: a */
        public void mo137550a(@NonNull C34297a c34297a) {
            Future<?> futureRemove = this.f129666c.remove(c34297a);
            if (futureRemove != null) {
                futureRemove.cancel(true);
            }
            this.f129665b.removeCallbacksAndMessages(c34297a);
        }

        @Override // io.noties.markwon.image.AbstractC34298b
        /* renamed from: b */
        public void mo137551b(@NonNull C34297a c34297a) {
            if (this.f129666c.get(c34297a) == null) {
                this.f129666c.put(c34297a, this.f129664a.f129663f.submit(new a(c34297a)));
            }
        }

        /* renamed from: l */
        public final void m137555l(@NonNull C34297a c34297a, @NonNull Drawable drawable) {
            this.f129665b.postAtTime(new b(c34297a, drawable), c34297a, SystemClock.uptimeMillis());
        }

        public h(@NonNull e eVar) {
            this.f129664a = eVar;
        }

        @NonNull
        /* renamed from: j */
        public final C39617a m137553j(@NonNull C34214l c34214l) {
            String strM137720b = c34214l.m137720b();
            AbstractC34213k abstractC34213k = this.f129664a.f129658a;
            AbstractC34213k.a aVarMo137560a = abstractC34213k.mo137560a();
            AbstractC34213k.d dVarMo137563d = abstractC34213k.mo137563d();
            int iMo137564e = abstractC34213k.mo137564e();
            C39617a.b bVarM160833g = C39617a.m160825a(strM137720b).m160841o(abstractC34213k.mo137565f()).m160833g(abstractC34213k.mo137562c());
            if (aVarMo137560a != null) {
                bVarM160833g.m160835i(aVarMo137560a.m137570a());
            }
            if (dVarMo137563d != null) {
                bVarM160833g.m160840n(dVarMo137563d.f129695a, dVarMo137563d.f129696b, dVarMo137563d.f129697c, dVarMo137563d.f129698d);
            }
            if (iMo137564e != 0) {
                bVarM160833g.m160837k(iMo137564e);
            }
            return bVarM160833g.m160836j();
        }

        @NonNull
        /* renamed from: k */
        public final C39617a m137554k(@NonNull C34214l c34214l) {
            String strM137720b = c34214l.m137720b();
            AbstractC34213k abstractC34213k = this.f129664a.f129658a;
            AbstractC34213k.a aVarMo137566k = abstractC34213k.mo137566k();
            AbstractC34213k.d dVarMo137567l = abstractC34213k.mo137567l();
            int iMo137568m = abstractC34213k.mo137568m();
            C39617a.b bVarM160841o = C39617a.m160825a(strM137720b).m160841o(abstractC34213k.mo137569n());
            if (aVarMo137566k != null) {
                bVarM160841o.m160835i(aVarMo137566k.m137570a());
            }
            if (dVarMo137567l != null) {
                bVarM160841o.m160840n(dVarMo137567l.f129695a, dVarMo137567l.f129696b, dVarMo137567l.f129697c, dVarMo137567l.f129698d);
            }
            if (iMo137568m != 0) {
                bVarM160841o.m160837k(iMo137568m);
            }
            return bVarM160841o.m160836j();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: io.noties.markwon.ext.latex.j$e */
    public static class e {

        /* renamed from: a */
        public final AbstractC34213k f129658a;

        /* renamed from: b */
        public final boolean f129659b;

        /* renamed from: c */
        public final boolean f129660c;

        /* renamed from: d */
        public final boolean f129661d;

        /* renamed from: e */
        public final f f129662e;

        /* renamed from: f */
        public final ExecutorService f129663f;

        public e(@NonNull c cVar) {
            this.f129658a = cVar.f129652a.m137591u();
            this.f129659b = cVar.f129653b;
            this.f129660c = cVar.f129654c;
            this.f129661d = cVar.f129655d;
            this.f129662e = cVar.f129656e;
            ExecutorService executorService = cVar.f129657f;
            this.f129663f = executorService == null ? Executors.newCachedThreadPool() : executorService;
        }
    }

    @NonNull
    /* renamed from: q */
    public static c m137519q(@Px float f11) {
        return new c(AbstractC34213k.m137556g(f11));
    }

    @NonNull
    /* renamed from: r */
    public static c m137520r(@Px float f11, @Px float f12) {
        return new c(AbstractC34213k.m137557h(f11, f12));
    }

    @NonNull
    /* renamed from: s */
    public static C34212j m137521s(float f11) {
        return new C34212j(m137519q(f11).m137539i());
    }

    @NonNull
    /* renamed from: t */
    public static C34212j m137522t(@Px float f11, @Px float f12) {
        return new C34212j(m137520r(f11, f12).m137539i());
    }

    @NonNull
    /* renamed from: w */
    public static C34212j m137525w(@NonNull e eVar) {
        return new C34212j(eVar);
    }

    @NonNull
    /* renamed from: x */
    public static String m137526x(@NonNull String str) {
        return str.replaceAll("\\\\n", " ").trim();
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: a */
    public void mo135771a(@NonNull InterfaceC34296i.b bVar) {
        if (this.f129646a.f129661d) {
            ((C33248l) bVar.mo137716a(C33248l.class)).m134978p().mo134969d(new C34210h()).mo134969d(new C34209g());
        }
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: f */
    public void mo134977f(@NonNull Parser.Builder builder) {
        e eVar = this.f129646a;
        if (eVar.f129659b) {
            if (eVar.f129660c) {
                builder.customBlockParserFactory(new C34208f.a());
            } else {
                builder.customBlockParserFactory(new C34207e.a());
            }
        }
    }

    /* renamed from: o */
    public final void m137527o(@NonNull InterfaceC34313m.b bVar) {
        if (this.f129646a.f129659b) {
            bVar.mo137780a(C34206d.class, new a());
        }
    }

    /* renamed from: p */
    public final void m137528p(@NonNull InterfaceC34313m.b bVar) {
        if (this.f129646a.f129661d) {
            bVar.mo137780a(C34211i.class, new b());
        }
    }

    public C34212j(@NonNull e eVar) {
        this.f129646a = eVar;
        this.f129647b = new h(eVar);
        this.f129648c = new C34204b(eVar.f129658a.mo137561b());
    }

    @NonNull
    /* renamed from: u */
    public static C34212j m137523u(@Px float f11, @Px float f12, @NonNull d dVar) {
        c cVarM137520r = m137520r(f11, f12);
        dVar.mo135028a(cVarM137520r);
        return new C34212j(cVarM137520r.m137539i());
    }

    @NonNull
    /* renamed from: v */
    public static C34212j m137524v(@Px float f11, @NonNull d dVar) {
        c cVarM137519q = m137519q(f11);
        dVar.mo135028a(cVarM137519q);
        return new C34212j(cVarM137519q.m137539i());
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: d */
    public void mo288d(@NonNull InterfaceC34313m.b bVar) {
        m137527o(bVar);
        m137528p(bVar);
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: c */
    public void mo137400c(@NonNull TextView textView) {
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: k */
    public void mo135772k(@NonNull TextView textView, @NonNull Spanned spanned) {
    }
}
