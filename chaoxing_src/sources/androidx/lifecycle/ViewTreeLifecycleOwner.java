package androidx.lifecycle;

import android.view.View;
import androidx.lifecycle.runtime.C1733R;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "ViewTreeLifecycleOwner")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ViewTreeLifecycleOwner {
    @InterfaceC38925j(name = C40592d.f148095f)
    @Nullable
    public static final LifecycleOwner get(@NotNull View view) {
        C35645f0.m144276p(view, "<this>");
        return (LifecycleOwner) SequencesKt___SequencesKt.m149436i1(SequencesKt___SequencesKt.m149373S1(SequencesKt__SequencesKt.m149293t(view, new InterfaceC39210l<View, View>() { // from class: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$1
            @Override // q50.InterfaceC39210l
            @Nullable
            public final View invoke(@NotNull View currentView) {
                C35645f0.m144276p(currentView, "currentView");
                Object parent = currentView.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new InterfaceC39210l<View, LifecycleOwner>() { // from class: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2
            @Override // q50.InterfaceC39210l
            @Nullable
            public final LifecycleOwner invoke(@NotNull View viewParent) {
                C35645f0.m144276p(viewParent, "viewParent");
                Object tag = viewParent.getTag(C1733R.id.view_tree_lifecycle_owner);
                if (tag instanceof LifecycleOwner) {
                    return (LifecycleOwner) tag;
                }
                return null;
            }
        }));
    }

    @InterfaceC38925j(name = C40592d.f148097h)
    public static final void set(@NotNull View view, @Nullable LifecycleOwner lifecycleOwner) {
        C35645f0.m144276p(view, "<this>");
        view.setTag(C1733R.id.view_tree_lifecycle_owner, lifecycleOwner);
    }
}
