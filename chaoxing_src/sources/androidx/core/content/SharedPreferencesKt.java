package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SharedPreferencesKt {
    public static /* synthetic */ void edit$default(SharedPreferences sharedPreferences, boolean z11, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        interfaceC39210l.invoke(editorEdit);
        if (z11) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public static final void edit(@NotNull SharedPreferences sharedPreferences, boolean z11, @NotNull InterfaceC39210l<? super SharedPreferences.Editor, C35487h2> interfaceC39210l) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        interfaceC39210l.invoke(editorEdit);
        if (z11) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }
}
