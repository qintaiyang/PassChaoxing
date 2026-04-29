package kotlin.reflect.jvm.internal.impl.types.checker;

import com.chaoxing.android.cxcamera.CameraViewActivity;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36460r implements InterfaceC36462t {
    /* renamed from: b */
    public static /* synthetic */ void m148873b(int i11) {
        Object[] objArr = new Object[3];
        switch (i11) {
            case 1:
            case 4:
                objArr[0] = "b";
                break;
            case 2:
            case 7:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = "a";
                break;
            case 5:
            case 10:
                objArr[0] = "subtype";
                break;
            case 6:
            case 11:
                objArr[0] = "supertype";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 9:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i11) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "assertSubtype";
                break;
            case 8:
            case 9:
                objArr[2] = CameraViewActivity.f18956J;
                break;
            case 10:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36462t
    /* renamed from: a */
    public boolean mo148874a(@NotNull InterfaceC36526z0 interfaceC36526z0, @NotNull InterfaceC36526z0 interfaceC36526z02) {
        if (interfaceC36526z0 == null) {
            m148873b(3);
        }
        if (interfaceC36526z02 == null) {
            m148873b(4);
        }
        return interfaceC36526z0.equals(interfaceC36526z02);
    }
}
