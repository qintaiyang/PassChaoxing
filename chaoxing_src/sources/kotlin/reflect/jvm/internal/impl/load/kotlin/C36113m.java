package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.exifinterface.media.ExifInterface;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractC36111k;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import p60.C38944d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nmethodSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 methodSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/JvmTypeFactoryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,184:1\n1#2:185\n1282#3,2:186\n*S KotlinDebug\n*F\n+ 1 methodSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/JvmTypeFactoryImpl\n*L\n128#1:186,2\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36113m implements InterfaceC36112l<AbstractC36111k> {

    /* renamed from: a */
    @NotNull
    public static final C36113m f135039a = new C36113m();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.m$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135040a;

        static {
            int[] iArr = new int[PrimitiveType.values().length];
            try {
                iArr[PrimitiveType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrimitiveType.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrimitiveType.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PrimitiveType.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PrimitiveType.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PrimitiveType.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PrimitiveType.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PrimitiveType.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f135040a = iArr;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36112l
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC36111k mo146647c(@NotNull AbstractC36111k possiblyPrimitiveType) {
        C35645f0.m144276p(possiblyPrimitiveType, "possiblyPrimitiveType");
        if (!(possiblyPrimitiveType instanceof AbstractC36111k.d)) {
            return possiblyPrimitiveType;
        }
        AbstractC36111k.d dVar = (AbstractC36111k.d) possiblyPrimitiveType;
        if (dVar.m146644i() == null) {
            return possiblyPrimitiveType;
        }
        String strM158909f = C38944d.m158906c(dVar.m146644i().getWrapperFqName()).m158909f();
        C35645f0.m144275o(strM158909f, "byFqNameWithoutInnerClas…apperFqName).internalName");
        return mo146650f(strM158909f);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36112l
    @NotNull
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC36111k mo146645a(@NotNull String representation) {
        JvmPrimitiveType jvmPrimitiveType;
        C35645f0.m144276p(representation, "representation");
        representation.length();
        char cCharAt = representation.charAt(0);
        JvmPrimitiveType[] jvmPrimitiveTypeArrValues = JvmPrimitiveType.values();
        int length = jvmPrimitiveTypeArrValues.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                jvmPrimitiveType = null;
                break;
            }
            jvmPrimitiveType = jvmPrimitiveTypeArrValues[i11];
            if (jvmPrimitiveType.getDesc().charAt(0) == cCharAt) {
                break;
            }
            i11++;
        }
        if (jvmPrimitiveType != null) {
            return new AbstractC36111k.d(jvmPrimitiveType);
        }
        if (cCharAt == 'V') {
            return new AbstractC36111k.d(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            C35645f0.m144275o(strSubstring, "this as java.lang.String).substring(startIndex)");
            return new AbstractC36111k.a(mo146645a(strSubstring));
        }
        if (cCharAt == 'L') {
            C36680l0.m150229s3(representation, ';', false, 2, null);
        }
        String strSubstring2 = representation.substring(1, representation.length() - 1);
        C35645f0.m144275o(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        return new AbstractC36111k.c(strSubstring2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36112l
    @NotNull
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public AbstractC36111k.c mo146650f(@NotNull String internalName) {
        C35645f0.m144276p(internalName, "internalName");
        return new AbstractC36111k.c(internalName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36112l
    @NotNull
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public AbstractC36111k mo146648d(@NotNull PrimitiveType primitiveType) {
        C35645f0.m144276p(primitiveType, "primitiveType");
        switch (a.f135040a[primitiveType.ordinal()]) {
            case 1:
                return AbstractC36111k.f135027a.m146635a();
            case 2:
                return AbstractC36111k.f135027a.m146637c();
            case 3:
                return AbstractC36111k.f135027a.m146636b();
            case 4:
                return AbstractC36111k.f135027a.m146642h();
            case 5:
                return AbstractC36111k.f135027a.m146640f();
            case 6:
                return AbstractC36111k.f135027a.m146639e();
            case 7:
                return AbstractC36111k.f135027a.m146641g();
            case 8:
                return AbstractC36111k.f135027a.m146638d();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36112l
    @NotNull
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC36111k mo146646b() {
        return mo146650f("java/lang/Class");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36112l
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public String mo146649e(@NotNull AbstractC36111k type) {
        String desc;
        C35645f0.m144276p(type, "type");
        if (type instanceof AbstractC36111k.a) {
            return '[' + mo146649e(((AbstractC36111k.a) type).m146634i());
        }
        if (type instanceof AbstractC36111k.d) {
            JvmPrimitiveType jvmPrimitiveTypeM146644i = ((AbstractC36111k.d) type).m146644i();
            return (jvmPrimitiveTypeM146644i == null || (desc = jvmPrimitiveTypeM146644i.getDesc()) == null) ? ExifInterface.GPS_MEASUREMENT_INTERRUPTED : desc;
        }
        if (!(type instanceof AbstractC36111k.c)) {
            throw new NoWhenBranchMatchedException();
        }
        return 'L' + ((AbstractC36111k.c) type).m146643i() + ';';
    }
}
