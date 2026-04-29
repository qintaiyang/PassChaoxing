package p858pd;

import androidx.lifecycle.LiveData;
import com.chaoxing.libhtmleditor.bean.CreatePptActiveResponse;
import de.C32518b;
import de.C32535s;
import java.util.Map;
import p047bk.C2986a;
import p783nd.InterfaceC37904a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pd.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38979a {

    /* renamed from: a */
    public static volatile C38979a f141946a;

    /* renamed from: d */
    public static C38979a m158959d() {
        if (f141946a == null) {
            synchronized (C38979a.class) {
                try {
                    if (f141946a == null) {
                        f141946a = new C38979a();
                    }
                } finally {
                }
            }
        }
        return f141946a;
    }

    /* renamed from: a */
    public LiveData<C32518b<String>> m158960a(String str, Map<String, String> map) {
        return ((InterfaceC37904a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC37904a.class)).m155903c(str, map);
    }

    /* renamed from: b */
    public LiveData<C32518b<String>> m158961b(String str, Map<String, String> map) {
        return ((InterfaceC37904a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC37904a.class)).m155905e(str, map);
    }

    /* renamed from: c */
    public LiveData<C32518b<CreatePptActiveResponse>> m158962c(Map<String, String> map) {
        return ((InterfaceC37904a) C32535s.m132429a().m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37904a.class)).m155902b(map);
    }
}
