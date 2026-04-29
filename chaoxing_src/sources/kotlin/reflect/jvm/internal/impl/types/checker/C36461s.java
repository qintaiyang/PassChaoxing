package kotlin.reflect.jvm.internal.impl.types.checker;

import com.chaoxing.android.cxcamera.CameraViewActivity;
import com.rongkecloud.chat.p437db.table.ChatRequests;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36461s {

    /* renamed from: a */
    public static final /* synthetic */ boolean f136079a = false;

    /* renamed from: a */
    public static /* synthetic */ void m148875a(int i11) {
        String str = (i11 == 7 || i11 == 10) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 7 || i11 == 10) ? 2 : 3];
        switch (i11) {
            case 1:
            case 3:
            case 18:
            case 20:
                objArr[0] = "supertype";
                break;
            case 2:
            case 17:
            case 19:
            default:
                objArr[0] = "subtype";
                break;
            case 4:
                objArr[0] = "typeCheckingProcedureCallbacks";
                break;
            case 5:
            case 8:
            case 23:
                objArr[0] = ChatRequests.PARAMETER;
                break;
            case 6:
            case 9:
                objArr[0] = "argument";
                break;
            case 7:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
                break;
            case 11:
                objArr[0] = "type1";
                break;
            case 12:
                objArr[0] = "type2";
                break;
            case 13:
                objArr[0] = "typeParameter";
                break;
            case 14:
                objArr[0] = "typeArgument";
                break;
            case 15:
                objArr[0] = "typeParameterVariance";
                break;
            case 16:
                objArr[0] = "typeArgumentVariance";
                break;
            case 21:
                objArr[0] = "subtypeArgumentProjection";
                break;
            case 22:
                objArr[0] = "supertypeArgumentProjection";
                break;
        }
        if (i11 == 7) {
            objArr[1] = "getOutType";
        } else if (i11 != 10) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
        } else {
            objArr[1] = "getInType";
        }
        switch (i11) {
            case 5:
            case 6:
                objArr[2] = "getOutType";
                break;
            case 7:
            case 10:
                break;
            case 8:
            case 9:
                objArr[2] = "getInType";
                break;
            case 11:
            case 12:
                objArr[2] = "equalTypes";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "getEffectiveProjectionKind";
                break;
            case 17:
            case 18:
                objArr[2] = "isSubtypeOf";
                break;
            case 19:
            case 20:
                objArr[2] = "checkSubtypeForTheSameConstructor";
                break;
            case 21:
            case 22:
            case 23:
                objArr[2] = CameraViewActivity.f18956J;
                break;
            default:
                objArr[2] = "findCorrespondingSupertype";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 7 && i11 != 10) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Nullable
    /* renamed from: b */
    public static AbstractC36466d0 m148876b(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull AbstractC36466d0 abstractC36466d02) {
        if (abstractC36466d0 == null) {
            m148875a(0);
        }
        if (abstractC36466d02 == null) {
            m148875a(1);
        }
        return m148877c(abstractC36466d0, abstractC36466d02, new C36460r());
    }

    @Nullable
    /* renamed from: c */
    public static AbstractC36466d0 m148877c(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull AbstractC36466d0 abstractC36466d02, @NotNull InterfaceC36462t interfaceC36462t) {
        if (abstractC36466d0 == null) {
            m148875a(2);
        }
        if (abstractC36466d02 == null) {
            m148875a(3);
        }
        if (interfaceC36462t == null) {
            m148875a(4);
        }
        return C36464v.m148883d(abstractC36466d0, abstractC36466d02, interfaceC36462t);
    }
}
