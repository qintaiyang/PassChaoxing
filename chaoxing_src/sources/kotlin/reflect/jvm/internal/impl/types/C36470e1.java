package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.e1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36470e1 extends AbstractC36467d1 {

    /* renamed from: a */
    public final Variance f136088a;

    /* renamed from: b */
    public final AbstractC36466d0 f136089b;

    public C36470e1(@NotNull Variance variance, @NotNull AbstractC36466d0 abstractC36466d0) {
        if (variance == null) {
            m148894d(0);
        }
        if (abstractC36466d0 == null) {
            m148894d(1);
        }
        this.f136088a = variance;
        this.f136089b = abstractC36466d0;
    }

    /* renamed from: d */
    public static /* synthetic */ void m148894d(int i11) {
        String str = (i11 == 4 || i11 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 4 || i11 == 5) ? 2 : 3];
        switch (i11) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i11 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i11 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i11 == 3) {
            objArr[2] = "replaceType";
        } else if (i11 != 4 && i11 != 5) {
            if (i11 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1
    /* renamed from: b */
    public boolean mo148663b() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1
    @NotNull
    /* renamed from: a */
    public InterfaceC36437c1 mo148662a(@NotNull AbstractC36448f abstractC36448f) {
        if (abstractC36448f == null) {
            m148894d(6);
        }
        return new C36470e1(this.f136088a, abstractC36448f.mo148847a(this.f136089b));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1
    @NotNull
    /* renamed from: c */
    public Variance mo148664c() {
        Variance variance = this.f136088a;
        if (variance == null) {
            m148894d(4);
        }
        return variance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1
    @NotNull
    public AbstractC36466d0 getType() {
        AbstractC36466d0 abstractC36466d0 = this.f136089b;
        if (abstractC36466d0 == null) {
            m148894d(5);
        }
        return abstractC36466d0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C36470e1(@NotNull AbstractC36466d0 abstractC36466d0) {
        this(Variance.INVARIANT, abstractC36466d0);
        if (abstractC36466d0 == null) {
            m148894d(2);
        }
    }
}
