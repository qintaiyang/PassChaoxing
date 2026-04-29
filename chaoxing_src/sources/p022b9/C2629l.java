package p022b9;

import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import java.util.HashMap;
import p022b9.InterfaceC2630m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b9.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C2629l {
    @Nullable
    /* renamed from: a */
    public static LiveData m2015a(InterfaceC2630m interfaceC2630m) {
        return InterfaceC2630m.f2033d0.get(interfaceC2630m);
    }

    /* renamed from: b */
    public static void m2016b(final InterfaceC2630m _this, @NonNull View view) {
        HashMap<InterfaceC2630m, MediatorLiveData<InterfaceC2630m.a>> map = InterfaceC2630m.f2033d0;
        if (map.containsKey(_this)) {
            return;
        }
        map.put(_this, new MediatorLiveData<>());
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: b9.k
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                return C2629l.m2017c(_this, view2, windowInsets);
            }
        });
    }

    /* renamed from: c */
    public static /* synthetic */ WindowInsets m2017c(InterfaceC2630m interfaceC2630m, View view, WindowInsets windowInsets) {
        InterfaceC2630m.a aVar = new InterfaceC2630m.a();
        aVar.f2034a.left = windowInsets.getSystemWindowInsetLeft();
        aVar.f2034a.top = windowInsets.getSystemWindowInsetTop();
        aVar.f2034a.right = windowInsets.getSystemWindowInsetRight();
        aVar.f2034a.bottom = windowInsets.getSystemWindowInsetBottom();
        MediatorLiveData<InterfaceC2630m.a> mediatorLiveData = InterfaceC2630m.f2033d0.get(interfaceC2630m);
        if (mediatorLiveData != null) {
            mediatorLiveData.setValue(aVar);
        }
        return windowInsets;
    }
}
