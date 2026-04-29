package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35963w0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36483j extends AbstractC36432b implements InterfaceC36526z0 {

    /* renamed from: d */
    public final InterfaceC35854d f136102d;

    /* renamed from: e */
    public final List<InterfaceC35967y0> f136103e;

    /* renamed from: f */
    public final Collection<AbstractC36466d0> f136104f;

    /* renamed from: u */
    public static /* synthetic */ void m148941u(int i11) {
        String str = (i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i11 == 4) {
            objArr[1] = "getParameters";
        } else if (i11 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i11 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i11 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i11 != 4 && i11 != 5 && i11 != 6 && i11 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 5 && i11 != 6 && i11 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    /* renamed from: d */
    public boolean mo487d() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36483j(@NotNull InterfaceC35854d interfaceC35854d, @NotNull List<? extends InterfaceC35967y0> list, @NotNull Collection<AbstractC36466d0> collection, @NotNull InterfaceC36414m interfaceC36414m) {
        super(interfaceC36414m);
        if (interfaceC35854d == null) {
            m148941u(0);
        }
        if (list == null) {
            m148941u(1);
        }
        if (collection == null) {
            m148941u(2);
        }
        if (interfaceC36414m == null) {
            m148941u(3);
        }
        this.f136102d = interfaceC35854d;
        this.f136103e = Collections.unmodifiableList(new ArrayList(list));
        this.f136104f = Collections.unmodifiableCollection(collection);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    public List<InterfaceC35967y0> getParameters() {
        List<InterfaceC35967y0> list = this.f136103e;
        if (list == null) {
            m148941u(4);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    @NotNull
    /* renamed from: k */
    public Collection<AbstractC36466d0> mo488k() {
        Collection<AbstractC36466d0> collection = this.f136104f;
        if (collection == null) {
            m148941u(6);
        }
        return collection;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    @NotNull
    /* renamed from: o */
    public InterfaceC35963w0 mo489o() {
        InterfaceC35963w0.a aVar = InterfaceC35963w0.a.f134545a;
        if (aVar == null) {
            m148941u(7);
        }
        return aVar;
    }

    public String toString() {
        return C36302d.m148094m(this.f136102d).m147314b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36432b, kotlin.reflect.jvm.internal.impl.types.AbstractC36486k, kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: v */
    public InterfaceC35854d mo486c() {
        InterfaceC35854d interfaceC35854d = this.f136102d;
        if (interfaceC35854d == null) {
            m148941u(5);
        }
        return interfaceC35854d;
    }
}
