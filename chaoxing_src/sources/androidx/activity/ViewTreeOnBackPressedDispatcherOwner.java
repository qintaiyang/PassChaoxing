package androidx.activity;

import android.view.View;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "ViewTreeOnBackPressedDispatcherOwner")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ViewTreeOnBackPressedDispatcherOwner {
    @InterfaceC38925j(name = C40592d.f148095f)
    @Nullable
    public static final OnBackPressedDispatcherOwner get(@NotNull View view) {
        C35645f0.m144276p(view, "<this>");
        return (OnBackPressedDispatcherOwner) SequencesKt___SequencesKt.m149436i1(SequencesKt___SequencesKt.m149373S1(SequencesKt__SequencesKt.m149293t(view, new InterfaceC39210l<View, View>() { // from class: androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$1
            @Override // q50.InterfaceC39210l
            @Nullable
            public final View invoke(@NotNull View it) {
                C35645f0.m144276p(it, "it");
                Object parent = it.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new InterfaceC39210l<View, OnBackPressedDispatcherOwner>() { // from class: androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2
            @Override // q50.InterfaceC39210l
            @Nullable
            public final OnBackPressedDispatcherOwner invoke(@NotNull View it) {
                C35645f0.m144276p(it, "it");
                Object tag = it.getTag(C0234R.id.view_tree_on_back_pressed_dispatcher_owner);
                if (tag instanceof OnBackPressedDispatcherOwner) {
                    return (OnBackPressedDispatcherOwner) tag;
                }
                return null;
            }
        }));
    }

    @InterfaceC38925j(name = C40592d.f148097h)
    public static final void set(@NotNull View view, @NotNull OnBackPressedDispatcherOwner onBackPressedDispatcherOwner) {
        C35645f0.m144276p(view, "<this>");
        C35645f0.m144276p(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(C0234R.id.view_tree_on_back_pressed_dispatcher_owner, onBackPressedDispatcherOwner);
    }
}
