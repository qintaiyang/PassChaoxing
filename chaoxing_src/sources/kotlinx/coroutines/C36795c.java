package kotlinx.coroutines;

import j50.InterfaceC35063f;
import java.util.concurrent.locks.LockSupport;
import kotlin.C35487h2;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36795c {

    /* renamed from: a */
    @Nullable
    public static AbstractC36790b f136711a;

    @Nullable
    /* renamed from: b */
    public static final AbstractC36790b m151149b() {
        return f136711a;
    }

    /* renamed from: f */
    public static final void m151153f(@Nullable AbstractC36790b abstractC36790b) {
        f136711a = abstractC36790b;
    }

    @InterfaceC35063f
    /* renamed from: a */
    public static final long m151148a() {
        AbstractC36790b abstractC36790bM151149b = m151149b();
        if (abstractC36790bM151149b != null) {
            return abstractC36790bM151149b.m151117a();
        }
        return System.currentTimeMillis();
    }

    @InterfaceC35063f
    /* renamed from: c */
    public static final long m151150c() {
        AbstractC36790b abstractC36790bM151149b = m151149b();
        if (abstractC36790bM151149b != null) {
            return abstractC36790bM151149b.m151118b();
        }
        return System.nanoTime();
    }

    @InterfaceC35063f
    /* renamed from: d */
    public static final void m151151d(Object obj, long j11) {
        C35487h2 c35487h2;
        AbstractC36790b abstractC36790bM151149b = m151149b();
        if (abstractC36790bM151149b != null) {
            abstractC36790bM151149b.m151119c(obj, j11);
            c35487h2 = C35487h2.f133515a;
        } else {
            c35487h2 = null;
        }
        if (c35487h2 == null) {
            LockSupport.parkNanos(obj, j11);
        }
    }

    @InterfaceC35063f
    /* renamed from: e */
    public static final void m151152e() {
        AbstractC36790b abstractC36790bM151149b = m151149b();
        if (abstractC36790bM151149b != null) {
            abstractC36790bM151149b.m151120d();
        }
    }

    @InterfaceC35063f
    /* renamed from: g */
    public static final void m151154g() {
        AbstractC36790b abstractC36790bM151149b = m151149b();
        if (abstractC36790bM151149b != null) {
            abstractC36790bM151149b.m151121e();
        }
    }

    @InterfaceC35063f
    /* renamed from: h */
    public static final void m151155h() {
        AbstractC36790b abstractC36790bM151149b = m151149b();
        if (abstractC36790bM151149b != null) {
            abstractC36790bM151149b.m151122f();
        }
    }

    @InterfaceC35063f
    /* renamed from: i */
    public static final void m151156i(Thread thread) {
        C35487h2 c35487h2;
        AbstractC36790b abstractC36790bM151149b = m151149b();
        if (abstractC36790bM151149b != null) {
            abstractC36790bM151149b.m151123g(thread);
            c35487h2 = C35487h2.f133515a;
        } else {
            c35487h2 = null;
        }
        if (c35487h2 == null) {
            LockSupport.unpark(thread);
        }
    }

    @InterfaceC35063f
    /* renamed from: j */
    public static final void m151157j() {
        AbstractC36790b abstractC36790bM151149b = m151149b();
        if (abstractC36790bM151149b != null) {
            abstractC36790bM151149b.m151124h();
        }
    }

    @InterfaceC35063f
    /* renamed from: k */
    public static final Runnable m151158k(Runnable runnable) {
        Runnable runnableM151125i;
        AbstractC36790b abstractC36790bM151149b = m151149b();
        if (abstractC36790bM151149b != null && (runnableM151125i = abstractC36790bM151149b.m151125i(runnable)) != null) {
            return runnableM151125i;
        }
        return runnable;
    }
}
