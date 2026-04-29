package n50;

import androidx.core.provider.C1286c;
import j50.InterfaceC35063f;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "AutoCloseableKt")
/* renamed from: n50.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37877a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nAutoCloseableJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoCloseableJVM.kt\nkotlin/jdk7/AutoCloseableKt$AutoCloseable$1\n*L\n1#1,49:1\n*E\n"})
    /* renamed from: n50.a$a */
    public static final class a implements AutoCloseable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39199a<C35487h2> f139905a;

        public a(InterfaceC39199a<C35487h2> interfaceC39199a) {
            this.f139905a = interfaceC39199a;
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            this.f139905a.invoke();
        }
    }

    @InterfaceC35332b1(version = "2.0")
    @InterfaceC35063f
    /* renamed from: a */
    public static final AutoCloseable m155860a(InterfaceC39199a<C35487h2> closeAction) {
        C35645f0.m144276p(closeAction, "closeAction");
        return new a(closeAction);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC36762y0
    /* renamed from: c */
    public static final void m155862c(@Nullable AutoCloseable autoCloseable, @Nullable Throwable th2) {
        if (autoCloseable != null) {
            if (th2 == null) {
                C1286c.m1759a(autoCloseable);
                return;
            }
            try {
                C1286c.m1759a(autoCloseable);
            } catch (Throwable th3) {
                C36585s.m149258a(th2, th3);
            }
        }
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: d */
    public static final <T extends AutoCloseable, R> R m155863d(T t11, InterfaceC39210l<? super T, ? extends R> block) {
        C35645f0.m144276p(block, "block");
        try {
            R rInvoke = block.invoke(t11);
            C35639c0.m144233d(1);
            m155862c(t11, null);
            C35639c0.m144232c(1);
            return rInvoke;
        } finally {
        }
    }

    @InterfaceC35332b1(version = "2.0")
    /* renamed from: b */
    public static /* synthetic */ void m155861b() {
    }
}
