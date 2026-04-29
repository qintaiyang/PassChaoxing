package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36384v {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.v$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135944a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f135945b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f135946c;

        static {
            int[] iArr = new int[ProtoBuf.MemberKind.values().length];
            try {
                iArr[ProtoBuf.MemberKind.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoBuf.MemberKind.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoBuf.MemberKind.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProtoBuf.MemberKind.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f135944a = iArr;
            int[] iArr2 = new int[CallableMemberDescriptor.Kind.values().length];
            try {
                iArr2[CallableMemberDescriptor.Kind.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CallableMemberDescriptor.Kind.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CallableMemberDescriptor.Kind.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CallableMemberDescriptor.Kind.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f135945b = iArr2;
            int[] iArr3 = new int[ProtoBuf.Visibility.values().length];
            try {
                iArr3[ProtoBuf.Visibility.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[ProtoBuf.Visibility.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[ProtoBuf.Visibility.PRIVATE_TO_THIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[ProtoBuf.Visibility.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[ProtoBuf.Visibility.PUBLIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[ProtoBuf.Visibility.LOCAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f135946c = iArr3;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC35954s m148543a(@NotNull C36383u c36383u, @Nullable ProtoBuf.Visibility visibility) {
        C35645f0.m144276p(c36383u, "<this>");
        switch (visibility == null ? -1 : a.f135946c[visibility.ordinal()]) {
            case 1:
                AbstractC35954s INTERNAL = C35925r.f134478d;
                C35645f0.m144275o(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                AbstractC35954s PRIVATE = C35925r.f134475a;
                C35645f0.m144275o(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                AbstractC35954s PRIVATE_TO_THIS = C35925r.f134476b;
                C35645f0.m144275o(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                AbstractC35954s PROTECTED = C35925r.f134477c;
                C35645f0.m144275o(PROTECTED, "PROTECTED");
                return PROTECTED;
            case 5:
                AbstractC35954s PUBLIC = C35925r.f134479e;
                C35645f0.m144275o(PUBLIC, "PUBLIC");
                return PUBLIC;
            case 6:
                AbstractC35954s LOCAL = C35925r.f134480f;
                C35645f0.m144275o(LOCAL, "LOCAL");
                return LOCAL;
            default:
                AbstractC35954s PRIVATE2 = C35925r.f134475a;
                C35645f0.m144275o(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final CallableMemberDescriptor.Kind m148544b(@NotNull C36383u c36383u, @Nullable ProtoBuf.MemberKind memberKind) {
        C35645f0.m144276p(c36383u, "<this>");
        int i11 = memberKind == null ? -1 : a.f135944a[memberKind.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? CallableMemberDescriptor.Kind.DECLARATION : CallableMemberDescriptor.Kind.SYNTHESIZED : CallableMemberDescriptor.Kind.DELEGATION : CallableMemberDescriptor.Kind.FAKE_OVERRIDE : CallableMemberDescriptor.Kind.DECLARATION;
    }
}
