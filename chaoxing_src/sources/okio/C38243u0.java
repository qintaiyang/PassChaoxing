package okio;

import java.io.Closeable;
import kotlin.C36585s;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class C38243u0 {
    @InterfaceC38925j(name = "blackhole")
    @NotNull
    /* renamed from: a */
    public static final InterfaceC38192e1 m157837a() {
        return new C38220k();
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC38226m m157838b(@NotNull InterfaceC38192e1 interfaceC38192e1) {
        C35645f0.m144276p(interfaceC38192e1, "<this>");
        return new C38180a1(interfaceC38192e1);
    }

    @NotNull
    /* renamed from: c */
    public static final BufferedSource m157839c(@NotNull InterfaceC38198g1 interfaceC38198g1) {
        C35645f0.m144276p(interfaceC38198g1, "<this>");
        return new C38183b1(interfaceC38198g1);
    }

    /* renamed from: d */
    public static final <T extends Closeable, R> R m157840d(T t11, @NotNull InterfaceC39210l<? super T, ? extends R> block) throws Throwable {
        R rInvoke;
        C35645f0.m144276p(block, "block");
        Throwable th2 = null;
        try {
            rInvoke = block.invoke(t11);
            C35639c0.m144233d(1);
            if (t11 != null) {
                try {
                    t11.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
            C35639c0.m144232c(1);
        } catch (Throwable th4) {
            C35639c0.m144233d(1);
            if (t11 != null) {
                try {
                    t11.close();
                } catch (Throwable th5) {
                    C36585s.m149258a(th4, th5);
                }
            }
            C35639c0.m144232c(1);
            th2 = th4;
            rInvoke = null;
        }
        if (th2 != null) {
            throw th2;
        }
        C35645f0.m144273m(rInvoke);
        return rInvoke;
    }
}
