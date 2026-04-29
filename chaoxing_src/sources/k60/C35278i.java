package k60;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k60.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35278i {
    /* renamed from: a */
    public static final boolean m140423a(@NotNull AbstractC35270a version) {
        C35645f0.m144276p(version, "version");
        return (version.m140373a() == 1 && version.m140374b() >= 4) || version.m140373a() > 1;
    }

    /* renamed from: b */
    public static final boolean m140424b(@NotNull AbstractC35270a version) {
        C35645f0.m144276p(version, "version");
        return m140423a(version);
    }
}
