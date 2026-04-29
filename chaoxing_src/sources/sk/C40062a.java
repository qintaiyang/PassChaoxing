package sk;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.office.apiresponse.BluetoothListResponse;
import com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse;
import com.chaoxing.study.account.C24067f;
import de.C32518b;
import de.C32535s;
import p817ok.InterfaceC38155b;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40062a {

    /* renamed from: a */
    public static volatile C40062a f146011a;

    /* renamed from: c */
    public static C40062a m162809c() {
        if (f146011a == null) {
            synchronized (C40062a.class) {
                try {
                    if (f146011a == null) {
                        f146011a = new C40062a();
                    }
                } finally {
                }
            }
        }
        return f146011a;
    }

    /* renamed from: a */
    public LiveData<C32518b<WiFiBaseResponse>> m162810a(int deptId, String uid, String idListStr, String dateTime, String enc) {
        return ((InterfaceC38155b) C32535s.m132429a().m135177l(C24067f.f90655b).m135180o(C24067f.f90655b).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157084J(deptId, uid, idListStr, dateTime, "officeApp", enc);
    }

    /* renamed from: b */
    public LiveData<C32518b<BluetoothListResponse>> m162811b(String uid, String dateTime, String enc) {
        return ((InterfaceC38155b) C32535s.m132429a().m135177l(C24067f.f90655b).m135180o(C24067f.f90655b).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157086L(C39002a2.m159036a(), uid, dateTime, "officeApp", enc);
    }

    /* renamed from: d */
    public LiveData<C32518b<WiFiBaseResponse>> m162812d(int deptId, String uid, String bluetoothJson, String dateTime, String enc) {
        return ((InterfaceC38155b) C32535s.m132429a().m135177l(C24067f.f90655b).m135180o(C24067f.f90655b).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157090P(deptId, uid, bluetoothJson, dateTime, "officeApp", enc);
    }
}
