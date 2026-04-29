package kotlinx.coroutines.internal;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.C35639c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.internal.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37040e {

    /* renamed from: a */
    @Nullable
    public static final Method f137194a;

    /* renamed from: c */
    public static final boolean m152455c(@NotNull Executor executor) {
        Method method;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor == null || (method = f137194a) == null) {
                return false;
            }
            method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static {
        Method method;
        try {
            method = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", Boolean.TYPE);
        } catch (Throwable unused) {
            method = null;
        }
        f137194a = method;
    }

    @NotNull
    /* renamed from: b */
    public static final <E> Set<E> m152454b(int i11) {
        return Collections.newSetFromMap(new IdentityHashMap(i11));
    }

    /* renamed from: d */
    public static final <T> T m152456d(@NotNull ReentrantLock reentrantLock, @NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
        reentrantLock.lock();
        try {
            return interfaceC39199a.invoke();
        } finally {
            C35639c0.m144233d(1);
            reentrantLock.unlock();
            C35639c0.m144232c(1);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m152453a() {
    }
}
