package p641i0;

import android.util.Log;
import com.airbnb.lottie.C3665e;
import com.airbnb.lottie.InterfaceC3705q0;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33734e implements InterfaceC3705q0 {

    /* renamed from: a */
    public static final Set<String> f129079a = new HashSet();

    @Override // com.airbnb.lottie.InterfaceC3705q0
    /* renamed from: a */
    public void mo9571a(String str) {
        mo9572b(str, null);
    }

    @Override // com.airbnb.lottie.InterfaceC3705q0
    public void debug(String str) {
        debug(str, null);
    }

    @Override // com.airbnb.lottie.InterfaceC3705q0
    /* renamed from: b */
    public void mo9572b(String str, Throwable th2) {
        Set<String> set = f129079a;
        if (set.contains(str)) {
            return;
        }
        Log.w(C3665e.f6984b, str, th2);
        set.add(str);
    }

    @Override // com.airbnb.lottie.InterfaceC3705q0
    public void debug(String str, Throwable th2) {
        if (C3665e.f6983a) {
            Log.d(C3665e.f6984b, str, th2);
        }
    }

    @Override // com.airbnb.lottie.InterfaceC3705q0
    public void error(String str, Throwable th2) {
        if (C3665e.f6983a) {
            Log.d(C3665e.f6984b, str, th2);
        }
    }
}
