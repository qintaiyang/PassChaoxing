package androidx.activity;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.RequiresApi;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlinx.coroutines.flow.C36953g;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class PipHintTrackerKt {
    @RequiresApi(26)
    @Nullable
    public static final Object trackPipAnimationHintView(@NotNull final Activity activity, @NotNull View view, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objCollect = C36953g.m152211s(new PipHintTrackerKt$trackPipAnimationHintView$flow$1(view, null)).collect(new InterfaceC36952f() { // from class: androidx.activity.PipHintTrackerKt.trackPipAnimationHintView.2
            @Override // kotlinx.coroutines.flow.InterfaceC36952f
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC35446e interfaceC35446e2) {
                return emit((Rect) obj, (InterfaceC35446e<? super C35487h2>) interfaceC35446e2);
            }

            @Nullable
            public final Object emit(@NotNull Rect rect, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e2) {
                Api26Impl.INSTANCE.setPipParamsSourceRectHint(activity, rect);
                return C35487h2.f133515a;
            }
        }, interfaceC35446e);
        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect trackPipAnimationHintView$positionInWindow(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }
}
