package a70;

import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36681m;
import kotlin.text.InterfaceC36683n;
import kotlin.text.InterfaceC36685o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "RegexExtensionsJDK8Kt")
/* renamed from: a70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C0105a {
    @InterfaceC35332b1(version = "1.2")
    @Nullable
    /* renamed from: a */
    public static final C36681m m499a(@NotNull InterfaceC36683n interfaceC36683n, @NotNull String name) {
        C35645f0.m144276p(interfaceC36683n, "<this>");
        C35645f0.m144276p(name, "name");
        InterfaceC36685o interfaceC36685o = interfaceC36683n instanceof InterfaceC36685o ? (InterfaceC36685o) interfaceC36683n : null;
        if (interfaceC36685o != null) {
            return interfaceC36685o.get(name);
        }
        throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
    }
}
