package w40;

import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34821j;
import io.reactivex.AbstractC34860q;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.schedulers.C34780a;
import io.reactivex.internal.schedulers.C34784e;
import io.reactivex.internal.schedulers.C34785f;
import io.reactivex.internal.schedulers.C34790k;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadFactory;
import org.reactivestreams.Subscriber;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import q40.AbstractC39196a;
import r40.InterfaceC39428c;
import r40.InterfaceC39430e;
import r40.InterfaceC39432g;
import r40.InterfaceC39440o;
import u40.AbstractC40440a;
import v40.AbstractC40645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41128a {

    /* renamed from: a */
    @InterfaceC38910f
    public static volatile InterfaceC39432g<? super Throwable> f149360a;

    /* renamed from: b */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super Runnable, ? extends Runnable> f149361b;

    /* renamed from: c */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> f149362c;

    /* renamed from: d */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> f149363d;

    /* renamed from: e */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> f149364e;

    /* renamed from: f */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> f149365f;

    /* renamed from: g */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> f149366g;

    /* renamed from: h */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> f149367h;

    /* renamed from: i */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> f149368i;

    /* renamed from: j */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> f149369j;

    /* renamed from: k */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super AbstractC34821j, ? extends AbstractC34821j> f149370k;

    /* renamed from: l */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super AbstractC39196a, ? extends AbstractC39196a> f149371l;

    /* renamed from: m */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super AbstractC34882z, ? extends AbstractC34882z> f149372m;

    /* renamed from: n */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super AbstractC40440a, ? extends AbstractC40440a> f149373n;

    /* renamed from: o */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super AbstractC34860q, ? extends AbstractC34860q> f149374o;

    /* renamed from: p */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super AbstractC34356i0, ? extends AbstractC34356i0> f149375p;

    /* renamed from: q */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super AbstractC34329a, ? extends AbstractC34329a> f149376q;

    /* renamed from: r */
    @InterfaceC38910f
    public static volatile InterfaceC39440o<? super AbstractC40645a, ? extends AbstractC40645a> f149377r;

    /* renamed from: s */
    @InterfaceC38910f
    public static volatile InterfaceC39428c<? super AbstractC34821j, ? super Subscriber, ? extends Subscriber> f149378s;

    /* renamed from: t */
    @InterfaceC38910f
    public static volatile InterfaceC39428c<? super AbstractC34860q, ? super InterfaceC34876t, ? extends InterfaceC34876t> f149379t;

    /* renamed from: u */
    @InterfaceC38910f
    public static volatile InterfaceC39428c<? super AbstractC34882z, ? super InterfaceC34352g0, ? extends InterfaceC34352g0> f149380u;

    /* renamed from: v */
    @InterfaceC38910f
    public static volatile InterfaceC39428c<? super AbstractC34356i0, ? super InterfaceC34826l0, ? extends InterfaceC34826l0> f149381v;

    /* renamed from: w */
    @InterfaceC38910f
    public static volatile InterfaceC39428c<? super AbstractC34329a, ? super InterfaceC34337d, ? extends InterfaceC34337d> f149382w;

    /* renamed from: x */
    @InterfaceC38910f
    public static volatile InterfaceC39430e f149383x;

    /* renamed from: y */
    public static volatile boolean f149384y;

    /* renamed from: z */
    public static volatile boolean f149385z;

    /* renamed from: J0 */
    public static void m166335J0() {
        f149384y = false;
    }

    /* renamed from: N */
    public static void m166339N() {
        f149384y = true;
    }

    /* renamed from: i0 */
    public static void m166369i0() {
        m166373k0(null);
        m166329G0(null);
        m166371j0(null);
        m166377m0(null);
        m166385q0(null);
        m166379n0(null);
        m166331H0(null);
        m166383p0(null);
        m166387r0(null);
        m166381o0(null);
        m166399x0(null);
        m166401y0(null);
        m166319B0(null);
        m166321C0(null);
        m166325E0(null);
        m166327F0(null);
        m166391t0(null);
        m166393u0(null);
        m166395v0(null);
        m166397w0(null);
        m166403z0(null);
        m166317A0(null);
        m166323D0(null);
        m166375l0(false);
        m166389s0(null);
    }

    @InterfaceC38910f
    /* renamed from: A */
    public static InterfaceC39428c<? super AbstractC34882z, ? super InterfaceC34352g0, ? extends InterfaceC34352g0> m166316A() {
        return f149380u;
    }

    /* renamed from: A0 */
    public static void m166317A0(@InterfaceC38910f InterfaceC39428c<? super AbstractC34860q, InterfaceC34876t, ? extends InterfaceC34876t> interfaceC39428c) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149379t = interfaceC39428c;
    }

    @InterfaceC38910f
    /* renamed from: B */
    public static InterfaceC39440o<? super AbstractC40645a, ? extends AbstractC40645a> m166318B() {
        return f149377r;
    }

    /* renamed from: B0 */
    public static void m166319B0(@InterfaceC38910f InterfaceC39440o<? super AbstractC34882z, ? extends AbstractC34882z> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149372m = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: C */
    public static InterfaceC39440o<? super AbstractC34356i0, ? extends AbstractC34356i0> m166320C() {
        return f149375p;
    }

    /* renamed from: C0 */
    public static void m166321C0(@InterfaceC38910f InterfaceC39428c<? super AbstractC34882z, ? super InterfaceC34352g0, ? extends InterfaceC34352g0> interfaceC39428c) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149380u = interfaceC39428c;
    }

    @InterfaceC38910f
    /* renamed from: D */
    public static InterfaceC39428c<? super AbstractC34356i0, ? super InterfaceC34826l0, ? extends InterfaceC34826l0> m166322D() {
        return f149381v;
    }

    /* renamed from: D0 */
    public static void m166323D0(@InterfaceC38910f InterfaceC39440o<? super AbstractC40645a, ? extends AbstractC40645a> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149377r = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: E */
    public static InterfaceC39440o<? super Runnable, ? extends Runnable> m166324E() {
        return f149361b;
    }

    /* renamed from: E0 */
    public static void m166325E0(@InterfaceC38910f InterfaceC39440o<? super AbstractC34356i0, ? extends AbstractC34356i0> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149375p = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: F */
    public static InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> m166326F() {
        return f149367h;
    }

    /* renamed from: F0 */
    public static void m166327F0(@InterfaceC38910f InterfaceC39428c<? super AbstractC34356i0, ? super InterfaceC34826l0, ? extends InterfaceC34826l0> interfaceC39428c) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149381v = interfaceC39428c;
    }

    @InterfaceC38909e
    /* renamed from: G */
    public static AbstractC34354h0 m166328G(@InterfaceC38909e Callable<AbstractC34354h0> callable) {
        C34394a.m138170g(callable, "Scheduler Callable can't be null");
        InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> interfaceC39440o = f149362c;
        return interfaceC39440o == null ? m166358d(callable) : m166356c(interfaceC39440o, callable);
    }

    /* renamed from: G0 */
    public static void m166329G0(@InterfaceC38910f InterfaceC39440o<? super Runnable, ? extends Runnable> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149361b = interfaceC39440o;
    }

    @InterfaceC38909e
    /* renamed from: H */
    public static AbstractC34354h0 m166330H(@InterfaceC38909e Callable<AbstractC34354h0> callable) {
        C34394a.m138170g(callable, "Scheduler Callable can't be null");
        InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> interfaceC39440o = f149364e;
        return interfaceC39440o == null ? m166358d(callable) : m166356c(interfaceC39440o, callable);
    }

    /* renamed from: H0 */
    public static void m166331H0(@InterfaceC38910f InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149367h = interfaceC39440o;
    }

    @InterfaceC38909e
    /* renamed from: I */
    public static AbstractC34354h0 m166332I(@InterfaceC38909e Callable<AbstractC34354h0> callable) {
        C34394a.m138170g(callable, "Scheduler Callable can't be null");
        InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> interfaceC39440o = f149365f;
        return interfaceC39440o == null ? m166358d(callable) : m166356c(interfaceC39440o, callable);
    }

    @InterfaceC38909e
    /* renamed from: J */
    public static AbstractC34354h0 m166334J(@InterfaceC38909e Callable<AbstractC34354h0> callable) {
        C34394a.m138170g(callable, "Scheduler Callable can't be null");
        InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> interfaceC39440o = f149363d;
        return interfaceC39440o == null ? m166358d(callable) : m166356c(interfaceC39440o, callable);
    }

    /* renamed from: K */
    public static boolean m166336K(Throwable th2) {
        return (th2 instanceof OnErrorNotImplementedException) || (th2 instanceof MissingBackpressureException) || (th2 instanceof IllegalStateException) || (th2 instanceof NullPointerException) || (th2 instanceof IllegalArgumentException) || (th2 instanceof CompositeException);
    }

    /* renamed from: L */
    public static boolean m166337L() {
        return f149385z;
    }

    /* renamed from: M */
    public static boolean m166338M() {
        return f149384y;
    }

    @InterfaceC38909e
    /* renamed from: O */
    public static AbstractC34329a m166340O(@InterfaceC38909e AbstractC34329a abstractC34329a) {
        InterfaceC39440o<? super AbstractC34329a, ? extends AbstractC34329a> interfaceC39440o = f149376q;
        return interfaceC39440o != null ? (AbstractC34329a) m166354b(interfaceC39440o, abstractC34329a) : abstractC34329a;
    }

    @InterfaceC38909e
    /* renamed from: P */
    public static <T> AbstractC34821j<T> m166341P(@InterfaceC38909e AbstractC34821j<T> abstractC34821j) {
        InterfaceC39440o<? super AbstractC34821j, ? extends AbstractC34821j> interfaceC39440o = f149370k;
        return interfaceC39440o != null ? (AbstractC34821j) m166354b(interfaceC39440o, abstractC34821j) : abstractC34821j;
    }

    @InterfaceC38909e
    /* renamed from: Q */
    public static <T> AbstractC34860q<T> m166342Q(@InterfaceC38909e AbstractC34860q<T> abstractC34860q) {
        InterfaceC39440o<? super AbstractC34860q, ? extends AbstractC34860q> interfaceC39440o = f149374o;
        return interfaceC39440o != null ? (AbstractC34860q) m166354b(interfaceC39440o, abstractC34860q) : abstractC34860q;
    }

    @InterfaceC38909e
    /* renamed from: R */
    public static <T> AbstractC34882z<T> m166343R(@InterfaceC38909e AbstractC34882z<T> abstractC34882z) {
        InterfaceC39440o<? super AbstractC34882z, ? extends AbstractC34882z> interfaceC39440o = f149372m;
        return interfaceC39440o != null ? (AbstractC34882z) m166354b(interfaceC39440o, abstractC34882z) : abstractC34882z;
    }

    @InterfaceC38909e
    /* renamed from: S */
    public static <T> AbstractC34356i0<T> m166344S(@InterfaceC38909e AbstractC34356i0<T> abstractC34356i0) {
        InterfaceC39440o<? super AbstractC34356i0, ? extends AbstractC34356i0> interfaceC39440o = f149375p;
        return interfaceC39440o != null ? (AbstractC34356i0) m166354b(interfaceC39440o, abstractC34356i0) : abstractC34356i0;
    }

    @InterfaceC38909e
    /* renamed from: T */
    public static <T> AbstractC39196a<T> m166345T(@InterfaceC38909e AbstractC39196a<T> abstractC39196a) {
        InterfaceC39440o<? super AbstractC39196a, ? extends AbstractC39196a> interfaceC39440o = f149371l;
        return interfaceC39440o != null ? (AbstractC39196a) m166354b(interfaceC39440o, abstractC39196a) : abstractC39196a;
    }

    @InterfaceC38909e
    /* renamed from: U */
    public static <T> AbstractC40440a<T> m166346U(@InterfaceC38909e AbstractC40440a<T> abstractC40440a) {
        InterfaceC39440o<? super AbstractC40440a, ? extends AbstractC40440a> interfaceC39440o = f149373n;
        return interfaceC39440o != null ? (AbstractC40440a) m166354b(interfaceC39440o, abstractC40440a) : abstractC40440a;
    }

    @InterfaceC38909e
    /* renamed from: V */
    public static <T> AbstractC40645a<T> m166347V(@InterfaceC38909e AbstractC40645a<T> abstractC40645a) {
        InterfaceC39440o<? super AbstractC40645a, ? extends AbstractC40645a> interfaceC39440o = f149377r;
        return interfaceC39440o != null ? (AbstractC40645a) m166354b(interfaceC39440o, abstractC40645a) : abstractC40645a;
    }

    /* renamed from: W */
    public static boolean m166348W() {
        InterfaceC39430e interfaceC39430e = f149383x;
        if (interfaceC39430e == null) {
            return false;
        }
        try {
            return interfaceC39430e.getAsBoolean();
        } catch (Throwable th2) {
            throw ExceptionHelper.m138447f(th2);
        }
    }

    @InterfaceC38909e
    /* renamed from: X */
    public static AbstractC34354h0 m166349X(@InterfaceC38909e AbstractC34354h0 abstractC34354h0) {
        InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> interfaceC39440o = f149366g;
        return interfaceC39440o == null ? abstractC34354h0 : (AbstractC34354h0) m166354b(interfaceC39440o, abstractC34354h0);
    }

    /* renamed from: Y */
    public static void m166350Y(@InterfaceC38909e Throwable th2) {
        InterfaceC39432g<? super Throwable> interfaceC39432g = f149360a;
        if (th2 == null) {
            th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!m166336K(th2)) {
            th2 = new UndeliverableException(th2);
        }
        if (interfaceC39432g != null) {
            try {
                interfaceC39432g.accept(th2);
                return;
            } catch (Throwable th3) {
                th3.printStackTrace();
                m166333I0(th3);
            }
        }
        th2.printStackTrace();
        m166333I0(th2);
    }

    @InterfaceC38909e
    /* renamed from: Z */
    public static AbstractC34354h0 m166351Z(@InterfaceC38909e AbstractC34354h0 abstractC34354h0) {
        InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> interfaceC39440o = f149368i;
        return interfaceC39440o == null ? abstractC34354h0 : (AbstractC34354h0) m166354b(interfaceC39440o, abstractC34354h0);
    }

    @InterfaceC38909e
    /* renamed from: a0 */
    public static AbstractC34354h0 m166353a0(@InterfaceC38909e AbstractC34354h0 abstractC34354h0) {
        InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> interfaceC39440o = f149369j;
        return interfaceC39440o == null ? abstractC34354h0 : (AbstractC34354h0) m166354b(interfaceC39440o, abstractC34354h0);
    }

    @InterfaceC38909e
    /* renamed from: b0 */
    public static Runnable m166355b0(@InterfaceC38909e Runnable runnable) {
        C34394a.m138170g(runnable, "run is null");
        InterfaceC39440o<? super Runnable, ? extends Runnable> interfaceC39440o = f149361b;
        return interfaceC39440o == null ? runnable : (Runnable) m166354b(interfaceC39440o, runnable);
    }

    @InterfaceC38909e
    /* renamed from: c0 */
    public static AbstractC34354h0 m166357c0(@InterfaceC38909e AbstractC34354h0 abstractC34354h0) {
        InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> interfaceC39440o = f149367h;
        return interfaceC39440o == null ? abstractC34354h0 : (AbstractC34354h0) m166354b(interfaceC39440o, abstractC34354h0);
    }

    @InterfaceC38909e
    /* renamed from: d0 */
    public static InterfaceC34337d m166359d0(@InterfaceC38909e AbstractC34329a abstractC34329a, @InterfaceC38909e InterfaceC34337d interfaceC34337d) {
        InterfaceC39428c<? super AbstractC34329a, ? super InterfaceC34337d, ? extends InterfaceC34337d> interfaceC39428c = f149382w;
        return interfaceC39428c != null ? (InterfaceC34337d) m166352a(interfaceC39428c, abstractC34329a, interfaceC34337d) : interfaceC34337d;
    }

    @InterfaceC38909e
    /* renamed from: e */
    public static AbstractC34354h0 m166360e(@InterfaceC38909e ThreadFactory threadFactory) {
        return new C34780a((ThreadFactory) C34394a.m138170g(threadFactory, "threadFactory is null"));
    }

    @InterfaceC38909e
    /* renamed from: e0 */
    public static <T> InterfaceC34876t<? super T> m166361e0(@InterfaceC38909e AbstractC34860q<T> abstractC34860q, @InterfaceC38909e InterfaceC34876t<? super T> interfaceC34876t) {
        InterfaceC39428c<? super AbstractC34860q, ? super InterfaceC34876t, ? extends InterfaceC34876t> interfaceC39428c = f149379t;
        return interfaceC39428c != null ? (InterfaceC34876t) m166352a(interfaceC39428c, abstractC34860q, interfaceC34876t) : interfaceC34876t;
    }

    @InterfaceC38909e
    /* renamed from: f */
    public static AbstractC34354h0 m166362f(@InterfaceC38909e ThreadFactory threadFactory) {
        return new C34784e((ThreadFactory) C34394a.m138170g(threadFactory, "threadFactory is null"));
    }

    @InterfaceC38909e
    /* renamed from: f0 */
    public static <T> InterfaceC34352g0<? super T> m166363f0(@InterfaceC38909e AbstractC34882z<T> abstractC34882z, @InterfaceC38909e InterfaceC34352g0<? super T> interfaceC34352g0) {
        InterfaceC39428c<? super AbstractC34882z, ? super InterfaceC34352g0, ? extends InterfaceC34352g0> interfaceC39428c = f149380u;
        return interfaceC39428c != null ? (InterfaceC34352g0) m166352a(interfaceC39428c, abstractC34882z, interfaceC34352g0) : interfaceC34352g0;
    }

    @InterfaceC38909e
    /* renamed from: g */
    public static AbstractC34354h0 m166364g(@InterfaceC38909e ThreadFactory threadFactory) {
        return new C34785f((ThreadFactory) C34394a.m138170g(threadFactory, "threadFactory is null"));
    }

    @InterfaceC38909e
    /* renamed from: g0 */
    public static <T> InterfaceC34826l0<? super T> m166365g0(@InterfaceC38909e AbstractC34356i0<T> abstractC34356i0, @InterfaceC38909e InterfaceC34826l0<? super T> interfaceC34826l0) {
        InterfaceC39428c<? super AbstractC34356i0, ? super InterfaceC34826l0, ? extends InterfaceC34826l0> interfaceC39428c = f149381v;
        return interfaceC39428c != null ? (InterfaceC34826l0) m166352a(interfaceC39428c, abstractC34356i0, interfaceC34826l0) : interfaceC34826l0;
    }

    @InterfaceC38909e
    /* renamed from: h */
    public static AbstractC34354h0 m166366h(@InterfaceC38909e ThreadFactory threadFactory) {
        return new C34790k((ThreadFactory) C34394a.m138170g(threadFactory, "threadFactory is null"));
    }

    @InterfaceC38909e
    /* renamed from: h0 */
    public static <T> Subscriber<? super T> m166367h0(@InterfaceC38909e AbstractC34821j<T> abstractC34821j, @InterfaceC38909e Subscriber<? super T> subscriber) {
        InterfaceC39428c<? super AbstractC34821j, ? super Subscriber, ? extends Subscriber> interfaceC39428c = f149378s;
        return interfaceC39428c != null ? (Subscriber) m166352a(interfaceC39428c, abstractC34821j, subscriber) : subscriber;
    }

    @InterfaceC38910f
    /* renamed from: i */
    public static InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> m166368i() {
        return f149366g;
    }

    @InterfaceC38910f
    /* renamed from: j */
    public static InterfaceC39432g<? super Throwable> m166370j() {
        return f149360a;
    }

    /* renamed from: j0 */
    public static void m166371j0(@InterfaceC38910f InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149366g = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: k */
    public static InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> m166372k() {
        return f149362c;
    }

    /* renamed from: k0 */
    public static void m166373k0(@InterfaceC38910f InterfaceC39432g<? super Throwable> interfaceC39432g) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149360a = interfaceC39432g;
    }

    @InterfaceC38910f
    /* renamed from: l */
    public static InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> m166374l() {
        return f149364e;
    }

    /* renamed from: l0 */
    public static void m166375l0(boolean z11) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149385z = z11;
    }

    @InterfaceC38910f
    /* renamed from: m */
    public static InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> m166376m() {
        return f149365f;
    }

    /* renamed from: m0 */
    public static void m166377m0(@InterfaceC38910f InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149362c = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: n */
    public static InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> m166378n() {
        return f149363d;
    }

    /* renamed from: n0 */
    public static void m166379n0(@InterfaceC38910f InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149364e = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: o */
    public static InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> m166380o() {
        return f149368i;
    }

    /* renamed from: o0 */
    public static void m166381o0(@InterfaceC38910f InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149365f = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: p */
    public static InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> m166382p() {
        return f149369j;
    }

    /* renamed from: p0 */
    public static void m166383p0(@InterfaceC38910f InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149363d = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: q */
    public static InterfaceC39430e m166384q() {
        return f149383x;
    }

    /* renamed from: q0 */
    public static void m166385q0(@InterfaceC38910f InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149368i = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: r */
    public static InterfaceC39440o<? super AbstractC34329a, ? extends AbstractC34329a> m166386r() {
        return f149376q;
    }

    /* renamed from: r0 */
    public static void m166387r0(@InterfaceC38910f InterfaceC39440o<? super AbstractC34354h0, ? extends AbstractC34354h0> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149369j = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: s */
    public static InterfaceC39428c<? super AbstractC34329a, ? super InterfaceC34337d, ? extends InterfaceC34337d> m166388s() {
        return f149382w;
    }

    /* renamed from: s0 */
    public static void m166389s0(@InterfaceC38910f InterfaceC39430e interfaceC39430e) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149383x = interfaceC39430e;
    }

    @InterfaceC38910f
    /* renamed from: t */
    public static InterfaceC39440o<? super AbstractC39196a, ? extends AbstractC39196a> m166390t() {
        return f149371l;
    }

    /* renamed from: t0 */
    public static void m166391t0(@InterfaceC38910f InterfaceC39440o<? super AbstractC34329a, ? extends AbstractC34329a> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149376q = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: u */
    public static InterfaceC39440o<? super AbstractC40440a, ? extends AbstractC40440a> m166392u() {
        return f149373n;
    }

    /* renamed from: u0 */
    public static void m166393u0(@InterfaceC38910f InterfaceC39428c<? super AbstractC34329a, ? super InterfaceC34337d, ? extends InterfaceC34337d> interfaceC39428c) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149382w = interfaceC39428c;
    }

    @InterfaceC38910f
    /* renamed from: v */
    public static InterfaceC39440o<? super AbstractC34821j, ? extends AbstractC34821j> m166394v() {
        return f149370k;
    }

    /* renamed from: v0 */
    public static void m166395v0(@InterfaceC38910f InterfaceC39440o<? super AbstractC39196a, ? extends AbstractC39196a> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149371l = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: w */
    public static InterfaceC39428c<? super AbstractC34821j, ? super Subscriber, ? extends Subscriber> m166396w() {
        return f149378s;
    }

    /* renamed from: w0 */
    public static void m166397w0(@InterfaceC38910f InterfaceC39440o<? super AbstractC40440a, ? extends AbstractC40440a> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149373n = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: x */
    public static InterfaceC39440o<? super AbstractC34860q, ? extends AbstractC34860q> m166398x() {
        return f149374o;
    }

    /* renamed from: x0 */
    public static void m166399x0(@InterfaceC38910f InterfaceC39440o<? super AbstractC34821j, ? extends AbstractC34821j> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149370k = interfaceC39440o;
    }

    @InterfaceC38910f
    /* renamed from: y */
    public static InterfaceC39428c<? super AbstractC34860q, ? super InterfaceC34876t, ? extends InterfaceC34876t> m166400y() {
        return f149379t;
    }

    /* renamed from: y0 */
    public static void m166401y0(@InterfaceC38910f InterfaceC39428c<? super AbstractC34821j, ? super Subscriber, ? extends Subscriber> interfaceC39428c) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149378s = interfaceC39428c;
    }

    @InterfaceC38910f
    /* renamed from: z */
    public static InterfaceC39440o<? super AbstractC34882z, ? extends AbstractC34882z> m166402z() {
        return f149372m;
    }

    /* renamed from: z0 */
    public static void m166403z0(@InterfaceC38910f InterfaceC39440o<? super AbstractC34860q, ? extends AbstractC34860q> interfaceC39440o) {
        if (f149384y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f149374o = interfaceC39440o;
    }

    public C41128a() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: I0 */
    public static void m166333I0(@InterfaceC38909e Throwable th2) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
    }

    @InterfaceC38909e
    /* renamed from: a */
    public static <T, U, R> R m166352a(@InterfaceC38909e InterfaceC39428c<T, U, R> interfaceC39428c, @InterfaceC38909e T t11, @InterfaceC38909e U u11) {
        try {
            return interfaceC39428c.apply(t11, u11);
        } catch (Throwable th2) {
            throw ExceptionHelper.m138447f(th2);
        }
    }

    @InterfaceC38909e
    /* renamed from: b */
    public static <T, R> R m166354b(@InterfaceC38909e InterfaceC39440o<T, R> interfaceC39440o, @InterfaceC38909e T t11) {
        try {
            return interfaceC39440o.apply(t11);
        } catch (Throwable th2) {
            throw ExceptionHelper.m138447f(th2);
        }
    }

    @InterfaceC38909e
    /* renamed from: c */
    public static AbstractC34354h0 m166356c(@InterfaceC38909e InterfaceC39440o<? super Callable<AbstractC34354h0>, ? extends AbstractC34354h0> interfaceC39440o, Callable<AbstractC34354h0> callable) {
        return (AbstractC34354h0) C34394a.m138170g(m166354b(interfaceC39440o, callable), "Scheduler Callable result can't be null");
    }

    @InterfaceC38909e
    /* renamed from: d */
    public static AbstractC34354h0 m166358d(@InterfaceC38909e Callable<AbstractC34354h0> callable) {
        try {
            return (AbstractC34354h0) C34394a.m138170g(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th2) {
            throw ExceptionHelper.m138447f(th2);
        }
    }
}
