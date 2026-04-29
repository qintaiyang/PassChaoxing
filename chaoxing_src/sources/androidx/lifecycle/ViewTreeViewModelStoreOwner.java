package androidx.lifecycle;

import android.view.View;
import androidx.lifecycle.viewmodel.C1734R;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "ViewTreeViewModelStoreOwner")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ViewTreeViewModelStoreOwner {
    @InterfaceC38925j(name = C40592d.f148095f)
    @Nullable
    public static final ViewModelStoreOwner get(@NotNull View view) {
        C35645f0.m144276p(view, "<this>");
        return (ViewModelStoreOwner) SequencesKt___SequencesKt.m149436i1(SequencesKt___SequencesKt.m149373S1(SequencesKt__SequencesKt.m149293t(view, new InterfaceC39210l<View, View>() { // from class: androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$1
            @Override // q50.InterfaceC39210l
            @Nullable
            public final View invoke(@NotNull View view2) {
                C35645f0.m144276p(view2, "view");
                Object parent = view2.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new InterfaceC39210l<View, ViewModelStoreOwner>() { // from class: androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2
            @Override // q50.InterfaceC39210l
            @Nullable
            public final ViewModelStoreOwner invoke(@NotNull View view2) {
                C35645f0.m144276p(view2, "view");
                Object tag = view2.getTag(C1734R.id.view_tree_view_model_store_owner);
                if (tag instanceof ViewModelStoreOwner) {
                    return (ViewModelStoreOwner) tag;
                }
                return null;
            }
        }));
    }

    @InterfaceC38925j(name = C40592d.f148097h)
    public static final void set(@NotNull View view, @Nullable ViewModelStoreOwner viewModelStoreOwner) {
        C35645f0.m144276p(view, "<this>");
        view.setTag(C1734R.id.view_tree_view_model_store_owner, viewModelStoreOwner);
    }
}
