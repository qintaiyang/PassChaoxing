package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35378g0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import v60.InterfaceC40671i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nInlineClassRepresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineClassRepresentation.kt\norg/jetbrains/kotlin/descriptors/InlineClassRepresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35964x<Type extends InterfaceC40671i> extends AbstractC35969z0<Type> {

    /* renamed from: a */
    @NotNull
    public final C36206f f134546a;

    /* renamed from: b */
    @NotNull
    public final Type f134547b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35964x(@NotNull C36206f underlyingPropertyName, @NotNull Type underlyingType) {
        super(null);
        C35645f0.m144276p(underlyingPropertyName, "underlyingPropertyName");
        C35645f0.m144276p(underlyingType, "underlyingType");
        this.f134546a = underlyingPropertyName;
        this.f134547b = underlyingType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35969z0
    @NotNull
    /* renamed from: a */
    public List<Pair<C36206f, Type>> mo145432a() {
        return C35378g0.m142517l(C35632j1.m144207a(this.f134546a, this.f134547b));
    }

    @NotNull
    /* renamed from: c */
    public final C36206f m145854c() {
        return this.f134546a;
    }

    @NotNull
    /* renamed from: d */
    public final Type m145855d() {
        return this.f134547b;
    }

    @NotNull
    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f134546a + ", underlyingType=" + this.f134547b + ')';
    }
}
