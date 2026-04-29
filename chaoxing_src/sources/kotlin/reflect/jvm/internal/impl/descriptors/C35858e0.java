package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import v60.InterfaceC40671i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMultiFieldValueClassRepresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiFieldValueClassRepresentation.kt\norg/jetbrains/kotlin/descriptors/MultiFieldValueClassRepresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,24:1\n1#2:25\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35858e0<Type extends InterfaceC40671i> extends AbstractC35969z0<Type> {

    /* renamed from: a */
    @NotNull
    public final List<Pair<C36206f, Type>> f134215a;

    /* renamed from: b */
    @NotNull
    public final Map<C36206f, Type> f134216b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C35858e0(@NotNull List<? extends Pair<C36206f, ? extends Type>> underlyingPropertyNamesToTypes) {
        super(null);
        C35645f0.m144276p(underlyingPropertyNamesToTypes, "underlyingPropertyNamesToTypes");
        this.f134215a = underlyingPropertyNamesToTypes;
        Map<C36206f, Type> mapM142601B0 = C35391k1.m142601B0(mo145432a());
        if (mapM142601B0.size() != mo145432a().size()) {
            throw new IllegalArgumentException("Some properties have the same names");
        }
        this.f134216b = mapM142601B0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35969z0
    @NotNull
    /* renamed from: a */
    public List<Pair<C36206f, Type>> mo145432a() {
        return this.f134215a;
    }

    @NotNull
    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + mo145432a() + ')';
    }
}
