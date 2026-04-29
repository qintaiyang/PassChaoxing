package p016b9;

import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import java.util.HashMap;
import p016b9.InterfaceC2603m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b9.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C2602l {
    @Nullable
    /* renamed from: a */
    public static LiveData m1949a(InterfaceC2603m interfaceC2603m) {
        return InterfaceC2603m.f2001d0.get(interfaceC2603m);
    }

    /* renamed from: b */
    public static void m1950b(final InterfaceC2603m _this, @NonNull View view) {
        HashMap<InterfaceC2603m, MediatorLiveData<InterfaceC2603m.a>> map = InterfaceC2603m.f2001d0;
        if (map.containsKey(_this)) {
            return;
        }
        map.put(_this, new MediatorLiveData<>());
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: b9.k
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                return C2602l.m1951c(_this, view2, windowInsets);
            }
        });
    }

    /* renamed from: c */
    public static /* synthetic */ WindowInsets m1951c(InterfaceC2603m interfaceC2603m, View view, WindowInsets windowInsets) {
        InterfaceC2603m.a aVar = new InterfaceC2603m.a();
        aVar.f2002a.left = windowInsets.getSystemWindowInsetLeft();
        aVar.f2002a.top = windowInsets.getSystemWindowInsetTop();
        aVar.f2002a.right = windowInsets.getSystemWindowInsetRight();
        aVar.f2002a.bottom = windowInsets.getSystemWindowInsetBottom();
        MediatorLiveData<InterfaceC2603m.a> mediatorLiveData = InterfaceC2603m.f2001d0.get(interfaceC2603m);
        if (mediatorLiveData != null) {
            mediatorLiveData.setValue(aVar);
        }
        return windowInsets;
    }
}
