package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35865g1 {

    /* renamed from: a */
    @NotNull
    public final String f134229a;

    /* renamed from: b */
    public final boolean f134230b;

    public AbstractC35865g1(@NotNull String name, boolean z11) {
        C35645f0.m144276p(name, "name");
        this.f134229a = name;
        this.f134230b = z11;
    }

    @Nullable
    /* renamed from: a */
    public Integer mo5290a(@NotNull AbstractC35865g1 visibility) {
        C35645f0.m144276p(visibility, "visibility");
        return C35862f1.f134217a.m145434a(this, visibility);
    }

    @NotNull
    /* renamed from: b */
    public String mo5291b() {
        return this.f134229a;
    }

    /* renamed from: c */
    public final boolean m145437c() {
        return this.f134230b;
    }

    @NotNull
    public final String toString() {
        return mo5291b();
    }

    @NotNull
    /* renamed from: d */
    public AbstractC35865g1 mo5292d() {
        return this;
    }
}
