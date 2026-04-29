package kotlin.reflect.jvm.internal;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.C36580t;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKTypeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KTypeImpl.kt\nkotlin/reflect/jvm/internal/KTypeImpl$arguments$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n1559#2:137\n1590#2,4:138\n*S KotlinDebug\n*F\n+ 1 KTypeImpl.kt\nkotlin/reflect/jvm/internal/KTypeImpl$arguments$2\n*L\n81#1:137\n81#1:138,4\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KTypeImpl$arguments$2 extends Lambda implements InterfaceC39199a<List<? extends C36580t>> {
    final /* synthetic */ InterfaceC39199a<Type> $computeJavaType;
    final /* synthetic */ KTypeImpl this$0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.KTypeImpl$arguments$2$a */
    public /* synthetic */ class C35767a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f133895a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f133895a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public KTypeImpl$arguments$2(KTypeImpl kTypeImpl, InterfaceC39199a<? extends Type> interfaceC39199a) {
        super(0);
        this.this$0 = kTypeImpl;
        this.$computeJavaType = interfaceC39199a;
    }

    @Override // q50.InterfaceC39199a
    public final List<? extends C36580t> invoke() {
        C36580t c36580tM149251e;
        List<InterfaceC36437c1> listMo148011H0 = this.this$0.m145055g().mo148011H0();
        if (listMo148011H0.isEmpty()) {
            return C35381h0.m142535J();
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        final KTypeImpl kTypeImpl = this.this$0;
        final InterfaceC35477f0 interfaceC35477f0M143660b = C35485h0.m143660b(lazyThreadSafetyMode, new InterfaceC39199a<List<? extends Type>>() { // from class: kotlin.reflect.jvm.internal.KTypeImpl$arguments$2$parameterizedTypeArguments$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends Type> invoke() {
                Type typeMo144288b = kTypeImpl.mo144288b();
                C35645f0.m144273m(typeMo144288b);
                return ReflectClassUtilKt.m145795d(typeMo144288b);
            }
        });
        List<InterfaceC36437c1> list = listMo148011H0;
        InterfaceC39199a<Type> interfaceC39199a = this.$computeJavaType;
        final KTypeImpl kTypeImpl2 = this.this$0;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        final int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            InterfaceC36437c1 interfaceC36437c1 = (InterfaceC36437c1) obj;
            if (interfaceC36437c1.mo148663b()) {
                c36580tM149251e = C36580t.f136299c.m149250c();
            } else {
                AbstractC36466d0 type = interfaceC36437c1.getType();
                C35645f0.m144275o(type, "typeProjection.type");
                KTypeImpl kTypeImpl3 = new KTypeImpl(type, interfaceC39199a == null ? null : new InterfaceC39199a<Type>() { // from class: kotlin.reflect.jvm.internal.KTypeImpl$arguments$2$1$type$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // q50.InterfaceC39199a
                    @NotNull
                    public final Type invoke() {
                        Type typeMo144288b = kTypeImpl2.mo144288b();
                        if (typeMo144288b instanceof Class) {
                            Class cls = (Class) typeMo144288b;
                            Class componentType = cls.isArray() ? cls.getComponentType() : Object.class;
                            C35645f0.m144275o(componentType, "{\n                      …                        }");
                            return componentType;
                        }
                        if (typeMo144288b instanceof GenericArrayType) {
                            if (i11 == 0) {
                                Type genericComponentType = ((GenericArrayType) typeMo144288b).getGenericComponentType();
                                C35645f0.m144275o(genericComponentType, "{\n                      …                        }");
                                return genericComponentType;
                            }
                            throw new KotlinReflectionInternalError("Array type has been queried for a non-0th argument: " + kTypeImpl2);
                        }
                        if (!(typeMo144288b instanceof ParameterizedType)) {
                            throw new KotlinReflectionInternalError("Non-generic type has been queried for arguments: " + kTypeImpl2);
                        }
                        Type type2 = (Type) KTypeImpl$arguments$2.invoke$lambda$0(interfaceC35477f0M143660b).get(i11);
                        if (type2 instanceof WildcardType) {
                            WildcardType wildcardType = (WildcardType) type2;
                            Type[] lowerBounds = wildcardType.getLowerBounds();
                            C35645f0.m144275o(lowerBounds, "argument.lowerBounds");
                            Type type3 = (Type) C35340a0.m142290wc(lowerBounds);
                            if (type3 == null) {
                                Type[] upperBounds = wildcardType.getUpperBounds();
                                C35645f0.m144275o(upperBounds, "argument.upperBounds");
                                type2 = (Type) C35340a0.m141590ac(upperBounds);
                            } else {
                                type2 = type3;
                            }
                        }
                        C35645f0.m144275o(type2, "{\n                      …                        }");
                        return type2;
                    }
                });
                int i13 = C35767a.f133895a[interfaceC36437c1.mo148664c().ordinal()];
                if (i13 == 1) {
                    c36580tM149251e = C36580t.f136299c.m149251e(kTypeImpl3);
                } else if (i13 == 2) {
                    c36580tM149251e = C36580t.f136299c.m149248a(kTypeImpl3);
                } else {
                    if (i13 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c36580tM149251e = C36580t.f136299c.m149249b(kTypeImpl3);
                }
            }
            arrayList.add(c36580tM149251e);
            i11 = i12;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Type> invoke$lambda$0(InterfaceC35477f0<? extends List<? extends Type>> interfaceC35477f0) {
        return (List) interfaceC35477f0.getValue();
    }
}
