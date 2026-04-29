package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36459q {

    /* renamed from: a */
    @NotNull
    public final AbstractC36466d0 f136077a;

    /* renamed from: b */
    @Nullable
    public final C36459q f136078b;

    public C36459q(@NotNull AbstractC36466d0 type, @Nullable C36459q c36459q) {
        C35645f0.m144276p(type, "type");
        this.f136077a = type;
        this.f136078b = c36459q;
    }

    @Nullable
    /* renamed from: a */
    public final C36459q m148871a() {
        return this.f136078b;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC36466d0 m148872b() {
        return this.f136077a;
    }
}
