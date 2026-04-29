package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.utils.C36555e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC36432b extends AbstractTypeConstructor implements InterfaceC36526z0 {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static /* synthetic */ void m148737u(int i11) {
        String str = (i11 == 1 || i11 == 3 || i11 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 3 || i11 == 4) ? 2 : 3];
        if (i11 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i11 == 2) {
            objArr[0] = "classifier";
        } else if (i11 != 3 && i11 != 4) {
            objArr[0] = "storageManager";
        }
        if (i11 == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i11 == 3 || i11 == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i11 != 1) {
            if (i11 == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i11 != 3 && i11 != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 3 && i11 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36486k, kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: v */
    public abstract InterfaceC35854d mo486c();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC36432b(@NotNull InterfaceC36414m interfaceC36414m) {
        super(interfaceC36414m);
        if (interfaceC36414m == null) {
            m148737u(0);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36486k
    /* renamed from: g */
    public boolean mo145525g(@NotNull InterfaceC35860f interfaceC35860f) {
        if (interfaceC35860f == null) {
            m148737u(2);
        }
        return (interfaceC35860f instanceof InterfaceC35854d) && m148942e(mo486c(), interfaceC35860f);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    @Nullable
    /* renamed from: l */
    public AbstractC36466d0 mo145526l() {
        if (AbstractC35802g.m145192u0(mo486c())) {
            return null;
        }
        return mo145453s().m145224i();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    @NotNull
    /* renamed from: m */
    public Collection<AbstractC36466d0> mo148624m(boolean z11) {
        InterfaceC35911k interfaceC35911kMo468b = mo486c().mo468b();
        if (!(interfaceC35911kMo468b instanceof InterfaceC35854d)) {
            List list = Collections.EMPTY_LIST;
            if (list == null) {
                m148737u(3);
            }
            return list;
        }
        C36555e c36555e = new C36555e();
        InterfaceC35854d interfaceC35854d = (InterfaceC35854d) interfaceC35911kMo468b;
        c36555e.add(interfaceC35854d.mo145407u());
        InterfaceC35854d interfaceC35854dMo481t0 = interfaceC35854d.mo481t0();
        if (z11 && interfaceC35854dMo481t0 != null) {
            c36555e.add(interfaceC35854dMo481t0.mo145407u());
        }
        return c36555e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: s */
    public AbstractC35802g mo145453s() {
        AbstractC35802g abstractC35802gM148117j = DescriptorUtilsKt.m148117j(mo486c());
        if (abstractC35802gM148117j == null) {
            m148737u(1);
        }
        return abstractC35802gM148117j;
    }
}
