package kotlin.p721io;

import j50.InterfaceC35063f;
import java.io.Closeable;
import kotlin.C36585s;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "CloseableKt")
/* renamed from: kotlin.io.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35493b {
    @InterfaceC35332b1(version = "1.1")
    @InterfaceC36762y0
    /* renamed from: a */
    public static final void m143717a(@Nullable Closeable closeable, @Nullable Throwable th2) {
        if (closeable != null) {
            if (th2 == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th3) {
                C36585s.m149258a(th2, th3);
            }
        }
    }

    @InterfaceC35063f
    /* renamed from: b */
    public static final <T extends Closeable, R> R m143718b(T t11, InterfaceC39210l<? super T, ? extends R> block) {
        C35645f0.m144276p(block, "block");
        try {
            R rInvoke = block.invoke(t11);
            C35639c0.m144233d(1);
            m143717a(t11, null);
            C35639c0.m144232c(1);
            return rInvoke;
        } finally {
        }
    }
}
