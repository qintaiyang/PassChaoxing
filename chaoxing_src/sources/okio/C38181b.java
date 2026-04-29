package okio;

import java.util.zip.Deflater;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "-DeflaterSinkExtensions")
/* renamed from: okio.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38181b {
    @NotNull
    /* renamed from: a */
    public static final C38232p m157247a(@NotNull InterfaceC38192e1 interfaceC38192e1, @NotNull Deflater deflater) {
        C35645f0.m144276p(interfaceC38192e1, "<this>");
        C35645f0.m144276p(deflater, "deflater");
        return new C38232p(interfaceC38192e1, deflater);
    }

    /* renamed from: b */
    public static /* synthetic */ C38232p m157248b(InterfaceC38192e1 interfaceC38192e1, Deflater deflater, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            deflater = new Deflater();
        }
        C35645f0.m144276p(interfaceC38192e1, "<this>");
        C35645f0.m144276p(deflater, "deflater");
        return new C38232p(interfaceC38192e1, deflater);
    }
}
