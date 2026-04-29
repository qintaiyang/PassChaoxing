package p232i0;

import android.util.Log;
import com.airbnb.lottie.C3140e;
import com.airbnb.lottie.InterfaceC3180q0;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6001e implements InterfaceC3180q0 {

    /* renamed from: a */
    public static final Set<String> f18701a = new HashSet();

    @Override // com.airbnb.lottie.InterfaceC3180q0
    /* renamed from: a */
    public void mo6283a(String str) {
        mo6284b(str, null);
    }

    @Override // com.airbnb.lottie.InterfaceC3180q0
    public void debug(String str) {
        debug(str, null);
    }

    @Override // com.airbnb.lottie.InterfaceC3180q0
    /* renamed from: b */
    public void mo6284b(String str, Throwable th) {
        Set<String> set = f18701a;
        if (set.contains(str)) {
            return;
        }
        Log.w(C3140e.f5257b, str, th);
        set.add(str);
    }

    @Override // com.airbnb.lottie.InterfaceC3180q0
    public void debug(String str, Throwable th) {
        if (C3140e.f5256a) {
            Log.d(C3140e.f5257b, str, th);
        }
    }

    @Override // com.airbnb.lottie.InterfaceC3180q0
    public void error(String str, Throwable th) {
        if (C3140e.f5256a) {
            Log.d(C3140e.f5257b, str, th);
        }
    }
}
