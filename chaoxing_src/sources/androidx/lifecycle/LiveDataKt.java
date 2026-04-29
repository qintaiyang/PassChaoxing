package androidx.lifecycle;

import androidx.annotation.MainThread;
import kotlin.C35487h2;
import kotlin.InterfaceC35700o;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class LiveDataKt {
    @InterfaceC35700o(message = "This extension method is not required when using Kotlin 1.4. You should remove \"import androidx.lifecycle.observe\"")
    @MainThread
    @NotNull
    public static final <T> Observer<T> observe(@NotNull LiveData<T> liveData, @NotNull LifecycleOwner owner, @NotNull final InterfaceC39210l<? super T, C35487h2> onChanged) {
        C35645f0.m144276p(liveData, "<this>");
        C35645f0.m144276p(owner, "owner");
        C35645f0.m144276p(onChanged, "onChanged");
        Observer<T> observer = new Observer() { // from class: androidx.lifecycle.LiveDataKt$observe$wrappedObserver$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t11) {
                onChanged.invoke(t11);
            }
        };
        liveData.observe(owner, observer);
        return observer;
    }
}
