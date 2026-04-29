package kotlin;

import j50.C35071n;
import j50.InterfaceC35062e;
import j50.InterfaceC35063f;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36585s {
    @InterfaceC35062e
    @InterfaceC35332b1(version = "1.1")
    /* renamed from: a */
    public static void m149258a(@NotNull Throwable th2, @NotNull Throwable exception) {
        C35645f0.m144276p(th2, "<this>");
        C35645f0.m144276p(exception, "exception");
        if (th2 != exception) {
            C35071n.f132556a.mo139109a(th2, exception);
        }
    }

    @NotNull
    /* renamed from: b */
    public static final StackTraceElement[] m149259b(@NotNull Throwable th2) {
        C35645f0.m144276p(th2, "<this>");
        StackTraceElement[] stackTrace = th2.getStackTrace();
        C35645f0.m144273m(stackTrace);
        return stackTrace;
    }

    @NotNull
    /* renamed from: d */
    public static final List<Throwable> m149261d(@NotNull Throwable th2) {
        C35645f0.m144276p(th2, "<this>");
        return C35071n.f132556a.mo139112d(th2);
    }

    @InterfaceC35063f
    /* renamed from: f */
    public static final void m149263f(Throwable th2) {
        C35645f0.m144276p(th2, "<this>");
        th2.printStackTrace();
    }

    @InterfaceC35063f
    /* renamed from: g */
    public static final void m149264g(Throwable th2, PrintStream stream) {
        C35645f0.m144276p(th2, "<this>");
        C35645f0.m144276p(stream, "stream");
        th2.printStackTrace(stream);
    }

    @InterfaceC35063f
    /* renamed from: h */
    public static final void m149265h(Throwable th2, PrintWriter writer) {
        C35645f0.m144276p(th2, "<this>");
        C35645f0.m144276p(writer, "writer");
        th2.printStackTrace(writer);
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: i */
    public static String m149266i(@NotNull Throwable th2) {
        C35645f0.m144276p(th2, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    /* renamed from: c */
    public static /* synthetic */ void m149260c(Throwable th2) {
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: e */
    public static /* synthetic */ void m149262e(Throwable th2) {
    }
}
