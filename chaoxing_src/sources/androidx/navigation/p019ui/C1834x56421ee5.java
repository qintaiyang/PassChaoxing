package androidx.navigation.p019ui;

import androidx.navigation.p019ui.AppBarConfiguration;
import kotlin.InterfaceC36764z;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35635a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.navigation.ui.AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C1834x56421ee5 implements AppBarConfiguration.OnNavigateUpListener, InterfaceC35635a0 {
    private final /* synthetic */ InterfaceC39199a function;

    public C1834x56421ee5(InterfaceC39199a function) {
        C35645f0.m144276p(function, "function");
        this.function = function;
    }

    public final boolean equals(@Nullable Object obj) {
        if ((obj instanceof AppBarConfiguration.OnNavigateUpListener) && (obj instanceof InterfaceC35635a0)) {
            return C35645f0.m144267g(getFunctionDelegate(), ((InterfaceC35635a0) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC35635a0
    @NotNull
    public final InterfaceC36764z<?> getFunctionDelegate() {
        return this.function;
    }

    @Override // androidx.navigation.ui.AppBarConfiguration.OnNavigateUpListener
    public final /* synthetic */ boolean onNavigateUp() {
        return ((Boolean) this.function.invoke()).booleanValue();
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
