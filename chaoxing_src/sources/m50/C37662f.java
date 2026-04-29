package m50;

import java.io.InputStream;
import java.io.OutputStream;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.p721io.encoding.Base64;
import kotlin.p721io.encoding.C35498a;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m50.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37662f {
    @InterfaceC35332b1(version = "1.8")
    @InterfaceC37660d
    @NotNull
    /* renamed from: a */
    public static final InputStream m154739a(@NotNull InputStream inputStream, @NotNull Base64 base64) {
        C35645f0.m144276p(inputStream, "<this>");
        C35645f0.m144276p(base64, "base64");
        return new C37659c(inputStream, base64);
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC37660d
    @NotNull
    /* renamed from: b */
    public static final OutputStream m154740b(@NotNull OutputStream outputStream, @NotNull Base64 base64) {
        C35645f0.m144276p(outputStream, "<this>");
        C35645f0.m144276p(base64, "base64");
        return new C35498a(outputStream, base64);
    }
}
