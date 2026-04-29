package kotlin.concurrent;

import j50.InterfaceC35063f;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nThread.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Thread.kt\nkotlin/concurrent/ThreadsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
@InterfaceC38925j(name = "ThreadsKt")
/* renamed from: kotlin.concurrent.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35438b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.concurrent.b$a */
    public static final class a extends Thread {
        final /* synthetic */ InterfaceC39199a<C35487h2> $block;

        public a(InterfaceC39199a<C35487h2> interfaceC39199a) {
            this.$block = interfaceC39199a;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.$block.invoke();
        }
    }

    @InterfaceC35063f
    /* renamed from: a */
    public static final <T> T m143487a(ThreadLocal<T> threadLocal, InterfaceC39199a<? extends T> interfaceC39199a) {
        C35645f0.m144276p(threadLocal, "<this>");
        C35645f0.m144276p(interfaceC39199a, "default");
        T t11 = threadLocal.get();
        if (t11 != null) {
            return t11;
        }
        T tInvoke = interfaceC39199a.invoke();
        threadLocal.set(tInvoke);
        return tInvoke;
    }

    @NotNull
    /* renamed from: b */
    public static final Thread m143488b(boolean z11, boolean z12, @Nullable ClassLoader classLoader, @Nullable String str, int i11, @NotNull InterfaceC39199a<C35487h2> block) {
        C35645f0.m144276p(block, "block");
        a aVar = new a(block);
        if (z12) {
            aVar.setDaemon(true);
        }
        if (i11 > 0) {
            aVar.setPriority(i11);
        }
        if (str != null) {
            aVar.setName(str);
        }
        if (classLoader != null) {
            aVar.setContextClassLoader(classLoader);
        }
        if (z11) {
            aVar.start();
        }
        return aVar;
    }

    /* renamed from: c */
    public static /* synthetic */ Thread m143489c(boolean z11, boolean z12, ClassLoader classLoader, String str, int i11, InterfaceC39199a interfaceC39199a, int i12, Object obj) {
        InterfaceC39199a interfaceC39199a2;
        int i13;
        if ((i12 & 1) != 0) {
            z11 = true;
        }
        if ((i12 & 2) != 0) {
            z12 = false;
        }
        if ((i12 & 4) != 0) {
            classLoader = null;
        }
        if ((i12 & 8) != 0) {
            str = null;
        }
        if ((i12 & 16) != 0) {
            interfaceC39199a2 = interfaceC39199a;
            i13 = -1;
        } else {
            interfaceC39199a2 = interfaceC39199a;
            i13 = i11;
        }
        String str2 = str;
        return m143488b(z11, z12, classLoader, str2, i13, interfaceC39199a2);
    }
}
