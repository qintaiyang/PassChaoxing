package e70;

import android.annotation.SuppressLint;
import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.security.ProtectionDomain;
import kotlin.C35328a1;
import kotlin.Result;
import kotlin.jvm.internal.C35645f0;
import kotlin.p721io.C35492a;
import kotlinx.coroutines.debug.internal.C36842a;
import kotlinx.coroutines.debug.internal.DebugProbesImpl;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;
import sun.misc.Signal;
import sun.misc.SignalHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"all"})
@IgnoreJRERequirement
/* renamed from: e70.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32737b {

    /* renamed from: a */
    @NotNull
    public static final C32737b f126322a = new C32737b();

    /* renamed from: b */
    public static final boolean f126323b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e70.b$a */
    public static final class a implements ClassFileTransformer {

        /* renamed from: a */
        @NotNull
        public static final a f126324a = new a();

        @Nullable
        /* renamed from: a */
        public byte[] m133138a(@Nullable ClassLoader classLoader, @NotNull String str, @Nullable Class<?> cls, @NotNull ProtectionDomain protectionDomain, @Nullable byte[] bArr) {
            if (classLoader == null || !C35645f0.m144267g(str, "kotlin/coroutines/jvm/internal/DebugProbesKt")) {
                return null;
            }
            C36842a.f136857a.m151718b(true);
            return C35492a.m143703p(classLoader.getResourceAsStream("DebugProbesKt.bin"));
        }
    }

    static {
        Object objM170506constructorimpl;
        try {
            Result.C35324a c35324a = Result.Companion;
            String property = System.getProperty("kotlinx.coroutines.debug.enable.creation.stack.trace");
            objM170506constructorimpl = Result.m170506constructorimpl(property != null ? Boolean.valueOf(Boolean.parseBoolean(property)) : null);
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        Boolean bool = (Boolean) (Result.m170512isFailureimpl(objM170506constructorimpl) ? null : objM170506constructorimpl);
        f126323b = bool != null ? bool.booleanValue() : DebugProbesImpl.f136841a.m151708u();
    }

    /* renamed from: c */
    public static final void m133135c(Signal signal) {
        DebugProbesImpl debugProbesImpl = DebugProbesImpl.f136841a;
        if (debugProbesImpl.m151670A()) {
            debugProbesImpl.m151694f(System.out);
        } else {
            System.out.println((Object) "Cannot perform coroutines dump, debug probes are disabled");
        }
    }

    @InterfaceC38930o
    /* renamed from: d */
    public static final void m133136d(@Nullable String str, @NotNull Instrumentation instrumentation) {
        C36842a.f136857a.m151718b(true);
        instrumentation.addTransformer(a.f126324a);
        DebugProbesImpl debugProbesImpl = DebugProbesImpl.f136841a;
        debugProbesImpl.m151681L(f126323b);
        debugProbesImpl.m151712y();
        f126322a.m133137b();
    }

    /* renamed from: b */
    public final void m133137b() {
        try {
            Signal.handle(new Signal("TRAP"), new SignalHandler() { // from class: e70.a
                /* renamed from: a */
                public final void m133133a(Signal signal) {
                    C32737b.m133135c(signal);
                }
            });
        } catch (Throwable unused) {
        }
    }
}
