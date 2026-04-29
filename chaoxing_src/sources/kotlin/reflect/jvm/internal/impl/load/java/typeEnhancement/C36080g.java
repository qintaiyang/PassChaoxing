package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36080g {

    /* renamed from: a */
    @Nullable
    public final C36084k f134892a;

    /* renamed from: b */
    @NotNull
    public final List<C36084k> f134893b;

    /* JADX WARN: Multi-variable type inference failed */
    public C36080g() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public C36080g(@Nullable C36084k c36084k, @NotNull List<C36084k> parametersInfo) {
        C35645f0.m144276p(parametersInfo, "parametersInfo");
        this.f134892a = c36084k;
        this.f134893b = parametersInfo;
    }

    @NotNull
    /* renamed from: a */
    public final List<C36084k> m146412a() {
        return this.f134893b;
    }

    @Nullable
    /* renamed from: b */
    public final C36084k m146413b() {
        return this.f134892a;
    }

    public /* synthetic */ C36080g(C36084k c36084k, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : c36084k, (i11 & 2) != 0 ? C35381h0.m142535J() : list);
    }
}
