package p045b9;

import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import java.util.HashMap;
import p045b9.InterfaceC2930m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b9.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C2929l {
    @Nullable
    /* renamed from: a */
    public static LiveData m4112a(InterfaceC2930m interfaceC2930m) {
        return InterfaceC2930m.f2961d0.get(interfaceC2930m);
    }

    /* renamed from: b */
    public static void m4113b(final InterfaceC2930m _this, @NonNull View view) {
        HashMap<InterfaceC2930m, MediatorLiveData<InterfaceC2930m.a>> map = InterfaceC2930m.f2961d0;
        if (map.containsKey(_this)) {
            return;
        }
        map.put(_this, new MediatorLiveData<>());
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: b9.k
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                return C2929l.m4114c(_this, view2, windowInsets);
            }
        });
    }

    /* renamed from: c */
    public static /* synthetic */ WindowInsets m4114c(InterfaceC2930m interfaceC2930m, View view, WindowInsets windowInsets) {
        InterfaceC2930m.a aVar = new InterfaceC2930m.a();
        aVar.f2962a.left = windowInsets.getSystemWindowInsetLeft();
        aVar.f2962a.top = windowInsets.getSystemWindowInsetTop();
        aVar.f2962a.right = windowInsets.getSystemWindowInsetRight();
        aVar.f2962a.bottom = windowInsets.getSystemWindowInsetBottom();
        MediatorLiveData<InterfaceC2930m.a> mediatorLiveData = InterfaceC2930m.f2961d0.get(interfaceC2930m);
        if (mediatorLiveData != null) {
            mediatorLiveData.setValue(aVar);
        }
        return windowInsets;
    }
}
