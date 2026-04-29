package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35884f extends AbstractC35874a {

    /* renamed from: g */
    public final InterfaceC35911k f134302g;

    /* renamed from: h */
    public final InterfaceC35957t0 f134303h;

    /* renamed from: i */
    public final boolean f134304i;

    /* renamed from: q0 */
    private static /* synthetic */ void m145549q0(int i11) {
        String str = (i11 == 4 || i11 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 4 || i11 == 5) ? 2 : 3];
        if (i11 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i11 == 2) {
            objArr[0] = "name";
        } else if (i11 == 3) {
            objArr[0] = "source";
        } else if (i11 == 4 || i11 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i11 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i11 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i11 != 4 && i11 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC35884f(@NotNull InterfaceC36414m interfaceC36414m, @NotNull InterfaceC35911k interfaceC35911k, @NotNull C36206f c36206f, @NotNull InterfaceC35957t0 interfaceC35957t0, boolean z11) {
        super(interfaceC36414m, c36206f);
        if (interfaceC36414m == null) {
            m145549q0(0);
        }
        if (interfaceC35911k == null) {
            m145549q0(1);
        }
        if (c36206f == null) {
            m145549q0(2);
        }
        if (interfaceC35957t0 == null) {
            m145549q0(3);
        }
        this.f134302g = interfaceC35911k;
        this.f134303h = interfaceC35957t0;
        this.f134304i = z11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35913l, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: b */
    public InterfaceC35911k mo468b() {
        InterfaceC35911k interfaceC35911k = this.f134302g;
        if (interfaceC35911k == null) {
            m145549q0(4);
        }
        return interfaceC35911k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35917n
    @NotNull
    public InterfaceC35957t0 getSource() {
        InterfaceC35957t0 interfaceC35957t0 = this.f134303h;
        if (interfaceC35957t0 == null) {
            m145549q0(5);
        }
        return interfaceC35957t0;
    }

    public boolean isExternal() {
        return this.f134304i;
    }
}
