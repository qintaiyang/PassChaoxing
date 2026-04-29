package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC36283g;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.annotations.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35843d implements InterfaceC35842c {

    /* renamed from: a */
    public final AbstractC36466d0 f134201a;

    /* renamed from: b */
    public final Map<C36206f, AbstractC36283g<?>> f134202b;

    /* renamed from: c */
    public final InterfaceC35957t0 f134203c;

    /* renamed from: b */
    public static /* synthetic */ void m145394b(int i11) {
        String str = (i11 == 3 || i11 == 4 || i11 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 3 || i11 == 4 || i11 == 5) ? 2 : 3];
        if (i11 == 1) {
            objArr[0] = "valueArguments";
        } else if (i11 == 2) {
            objArr[0] = "source";
        } else if (i11 == 3 || i11 == 4 || i11 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i11 == 3) {
            objArr[1] = "getType";
        } else if (i11 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i11 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i11 != 3 && i11 != 4 && i11 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 3 && i11 != 4 && i11 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public C35843d(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull Map<C36206f, AbstractC36283g<?>> map, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        if (abstractC36466d0 == null) {
            m145394b(0);
        }
        if (map == null) {
            m145394b(1);
        }
        if (interfaceC35957t0 == null) {
            m145394b(2);
        }
        this.f134201a = abstractC36466d0;
        this.f134202b = map;
        this.f134203c = interfaceC35957t0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    /* renamed from: a */
    public Map<C36206f, AbstractC36283g<?>> mo145388a() {
        Map<C36206f, AbstractC36283g<?>> map = this.f134202b;
        if (map == null) {
            m145394b(4);
        }
        return map;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    public InterfaceC35957t0 getSource() {
        InterfaceC35957t0 interfaceC35957t0 = this.f134203c;
        if (interfaceC35957t0 == null) {
            m145394b(5);
        }
        return interfaceC35957t0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @NotNull
    public AbstractC36466d0 getType() {
        AbstractC36466d0 abstractC36466d0 = this.f134201a;
        if (abstractC36466d0 == null) {
            m145394b(3);
        }
        return abstractC36466d0;
    }

    public String toString() {
        return DescriptorRenderer.f135539g.mo147684t(this, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c
    @Nullable
    /* renamed from: d */
    public C36203c mo145389d() {
        return InterfaceC35842c.a.m145393a(this);
    }
}
