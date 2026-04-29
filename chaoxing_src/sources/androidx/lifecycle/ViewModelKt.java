package androidx.lifecycle;

import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.C36794b3;
import kotlinx.coroutines.C36829d1;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ViewModelKt {

    @NotNull
    private static final String JOB_KEY = "androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY";

    @NotNull
    public static final InterfaceC37110o0 getViewModelScope(@NotNull ViewModel viewModel) throws IOException {
        C35645f0.m144276p(viewModel, "<this>");
        InterfaceC37110o0 interfaceC37110o0 = (InterfaceC37110o0) viewModel.getTag(JOB_KEY);
        if (interfaceC37110o0 != null) {
            return interfaceC37110o0;
        }
        Object tagIfAbsent = viewModel.setTagIfAbsent(JOB_KEY, new CloseableCoroutineScope(C36794b3.m151145c(null, 1, null).plus(C36829d1.m151623e().mo151095n0())));
        C35645f0.m144275o(tagIfAbsent, "setTagIfAbsent(\n        …Main.immediate)\n        )");
        return (InterfaceC37110o0) tagIfAbsent;
    }
}
