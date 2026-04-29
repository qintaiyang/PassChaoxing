package okio;

import java.util.zip.Inflater;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "-InflaterSourceExtensions")
/* renamed from: okio.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38199h {
    @NotNull
    /* renamed from: a */
    public static final C38182b0 m157294a(@NotNull InterfaceC38198g1 interfaceC38198g1, @NotNull Inflater inflater) {
        C35645f0.m144276p(interfaceC38198g1, "<this>");
        C35645f0.m144276p(inflater, "inflater");
        return new C38182b0(interfaceC38198g1, inflater);
    }

    /* renamed from: b */
    public static /* synthetic */ C38182b0 m157295b(InterfaceC38198g1 interfaceC38198g1, Inflater inflater, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            inflater = new Inflater();
        }
        C35645f0.m144276p(interfaceC38198g1, "<this>");
        C35645f0.m144276p(inflater, "inflater");
        return new C38182b0(interfaceC38198g1, inflater);
    }
}
