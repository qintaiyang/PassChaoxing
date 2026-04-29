package okio;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36665e;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38225l1 {
    @NotNull
    /* renamed from: a */
    public static final byte[] m157701a(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        byte[] bytes = str.getBytes(C36665e.f136435b);
        C35645f0.m144275o(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @NotNull
    /* renamed from: b */
    public static final ReentrantLock m157702b() {
        return new ReentrantLock();
    }

    @NotNull
    /* renamed from: c */
    public static final String m157703c(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return new String(bArr, C36665e.f136435b);
    }

    /* renamed from: d */
    public static final <T> T m157704d(@NotNull ReentrantLock reentrantLock, @NotNull InterfaceC39199a<? extends T> action) {
        C35645f0.m144276p(reentrantLock, "<this>");
        C35645f0.m144276p(action, "action");
        reentrantLock.lock();
        try {
            return action.invoke();
        } finally {
            C35639c0.m144233d(1);
            reentrantLock.unlock();
            C35639c0.m144232c(1);
        }
    }
}
