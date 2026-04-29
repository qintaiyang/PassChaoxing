package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nconstantValues.kt\nKotlin\n*S Kotlin\n*F\n+ 1 constantValues.kt\norg/jetbrains/kotlin/resolve/constants/EnumValue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,320:1\n1#2:321\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36285i extends AbstractC36283g<Pair<? extends C36202b, ? extends C36206f>> {

    /* renamed from: b */
    @NotNull
    public final C36202b f135654b;

    /* renamed from: c */
    @NotNull
    public final C36206f f135655c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36285i(@NotNull C36202b enumClassId, @NotNull C36206f enumEntryName) {
        super(C35632j1.m144207a(enumClassId, enumEntryName));
        C35645f0.m144276p(enumClassId, "enumClassId");
        C35645f0.m144276p(enumEntryName, "enumEntryName");
        this.f135654b = enumClassId;
        this.f135655c = enumEntryName;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    /* renamed from: a */
    public AbstractC36466d0 mo148039a(@NotNull InterfaceC35855d0 module) {
        C35645f0.m144276p(module, "module");
        InterfaceC35854d interfaceC35854dM145352a = FindClassInModuleKt.m145352a(module, this.f135654b);
        AbstractC36484j0 abstractC36484j0Mo145407u = null;
        if (interfaceC35854dM145352a != null) {
            if (!C36302d.m148069A(interfaceC35854dM145352a)) {
                interfaceC35854dM145352a = null;
            }
            if (interfaceC35854dM145352a != null) {
                abstractC36484j0Mo145407u = interfaceC35854dM145352a.mo145407u();
            }
        }
        if (abstractC36484j0Mo145407u != null) {
            return abstractC36484j0Mo145407u;
        }
        ErrorTypeKind errorTypeKind = ErrorTypeKind.ERROR_ENUM_TYPE;
        String string = this.f135654b.toString();
        C35645f0.m144275o(string, "enumClassId.toString()");
        String string2 = this.f135655c.toString();
        C35645f0.m144275o(string2, "enumEntryName.toString()");
        return C40218h.m163386d(errorTypeKind, string, string2);
    }

    @NotNull
    /* renamed from: c */
    public final C36206f m148051c() {
        return this.f135655c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g
    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f135654b.m147298j());
        sb2.append('.');
        sb2.append(this.f135655c);
        return sb2.toString();
    }
}
