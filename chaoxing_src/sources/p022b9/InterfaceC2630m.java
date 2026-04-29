package p022b9;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: b9.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2630m {

    /* renamed from: d0 */
    public static final HashMap<InterfaceC2630m, MediatorLiveData<a>> f2033d0 = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    /* renamed from: b9.m$a */
    public static class a {

        /* renamed from: a */
        public final Rect f2034a = new Rect();
    }

    @Nullable
    /* renamed from: L0 */
    LiveData<a> m2018L0();

    /* renamed from: Z1 */
    void m2019Z1(@NonNull View view);
}
