package androidx.activity;

import androidx.annotation.MainThread;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nOnBackPressedCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackPressedCallback.kt\nandroidx/activity/OnBackPressedCallback\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1855#2,2:116\n*S KotlinDebug\n*F\n+ 1 OnBackPressedCallback.kt\nandroidx/activity/OnBackPressedCallback\n*L\n67#1:116,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class OnBackPressedCallback {

    @NotNull
    private final CopyOnWriteArrayList<Cancellable> cancellables = new CopyOnWriteArrayList<>();

    @Nullable
    private InterfaceC39199a<C35487h2> enabledChangedCallback;
    private boolean isEnabled;

    @MainThread
    public abstract void handleOnBackPressed();

    @InterfaceC38925j(name = "addCancellable")
    public final void addCancellable(@NotNull Cancellable cancellable) {
        C35645f0.m144276p(cancellable, "cancellable");
        this.cancellables.add(cancellable);
    }

    @Nullable
    public final InterfaceC39199a<C35487h2> getEnabledChangedCallback$activity_release() {
        return this.enabledChangedCallback;
    }

    @MainThread
    public void handleOnBackProgressed(@NotNull BackEventCompat backEvent) {
        C35645f0.m144276p(backEvent, "backEvent");
    }

    @MainThread
    public void handleOnBackStarted(@NotNull BackEventCompat backEvent) {
        C35645f0.m144276p(backEvent, "backEvent");
    }

    @MainThread
    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @MainThread
    public final void remove() {
        Iterator<T> it = this.cancellables.iterator();
        while (it.hasNext()) {
            ((Cancellable) it.next()).cancel();
        }
    }

    @InterfaceC38925j(name = "removeCancellable")
    public final void removeCancellable(@NotNull Cancellable cancellable) {
        C35645f0.m144276p(cancellable, "cancellable");
        this.cancellables.remove(cancellable);
    }

    @MainThread
    public final void setEnabled(boolean z11) {
        this.isEnabled = z11;
        InterfaceC39199a<C35487h2> interfaceC39199a = this.enabledChangedCallback;
        if (interfaceC39199a != null) {
            interfaceC39199a.invoke();
        }
    }

    public final void setEnabledChangedCallback$activity_release(@Nullable InterfaceC39199a<C35487h2> interfaceC39199a) {
        this.enabledChangedCallback = interfaceC39199a;
    }

    public OnBackPressedCallback(boolean z11) {
        this.isEnabled = z11;
    }

    @MainThread
    public void handleOnBackCancelled() {
    }
}
