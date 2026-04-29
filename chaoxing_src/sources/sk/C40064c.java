package sk;

import android.content.Context;
import android.net.wifi.ScanResult;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse;
import com.chaoxing.mobile.office.apiresponse.WiFiListBeanResponse;
import com.chaoxing.mobile.office.bean.WiFiBean;
import com.chaoxing.mobile.office.bean.WiFiListBean;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24067f;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.ResponseBody;
import p1063wv.C41243d;
import p817ok.InterfaceC38155b;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sk.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40064c {

    /* renamed from: a */
    public static final String f146013a = "c";

    /* renamed from: b */
    public static volatile C40064c f146014b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.c$a */
    public class a extends AbstractC33340c<WiFiListBeanResponse> {

        /* renamed from: a */
        public final /* synthetic */ List f146015a;

        /* renamed from: b */
        public final /* synthetic */ Context f146016b;

        public a(final List val$scanResults, final Context val$context) {
            this.f146015a = val$scanResults;
            this.f146016b = val$context;
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public WiFiListBeanResponse mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            List<ScanResult> listM79243p = this.f146015a;
            if (C22766f.m91330a(listM79243p)) {
                listM79243p = C20077a2.m79243p(this.f146016b);
            }
            return C40064c.this.m162817e(((WiFiListBeanResponse) C41243d.m166798a().m107935r(strString, WiFiListBeanResponse.class)).getData().getWifiList(), listM79243p);
        }
    }

    /* renamed from: d */
    public static C40064c m162814d() {
        if (f146014b == null) {
            synchronized (C40064c.class) {
                try {
                    if (f146014b == null) {
                        f146014b = new C40064c();
                    }
                } finally {
                }
            }
        }
        return f146014b;
    }

    /* renamed from: b */
    public final List<WiFiBean> m162815b(List<WiFiBean> wiFiBeanList, List<ScanResult> scanResults) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            if (!C22766f.m91330a(scanResults)) {
                if (!C22766f.m91330a(wiFiBeanList)) {
                    for (int i11 = 0; i11 < scanResults.size(); i11++) {
                        for (int i12 = 0; i12 < wiFiBeanList.size(); i12++) {
                            if (wiFiBeanList.get(i12).getWifiMacAddressString().equalsIgnoreCase(C20077a2.m79249v(scanResults.get(i11).BSSID))) {
                                arrayList2.add(scanResults.get(i11));
                            }
                        }
                    }
                }
                if (!C22766f.m91330a(arrayList2)) {
                    scanResults.removeAll(arrayList2);
                }
                for (int i13 = 0; i13 < scanResults.size(); i13++) {
                    ScanResult scanResult = scanResults.get(i13);
                    WiFiBean wiFiBean = new WiFiBean();
                    if (!C26117w.m106867s(scanResult.SSID)) {
                        wiFiBean.setWifiName(scanResult.SSID);
                        wiFiBean.setWifiMacAddress(scanResult.BSSID);
                        arrayList.add(wiFiBean);
                    }
                }
            }
            return arrayList;
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f146013a, (String) null, e11);
            return arrayList;
        }
    }

    /* renamed from: g */
    public MediatorLiveData<C32518b<WiFiBaseResponse>> m162819g(String dateTime, String wifiJson, String md5Str) {
        final MediatorLiveData<C32518b<WiFiBaseResponse>> mediatorLiveData = new MediatorLiveData<>();
        mediatorLiveData.addSource(((InterfaceC38155b) C32535s.m132429a().m135177l(C24067f.f90655b).m135180o(C24067f.f90655b).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157097W(dateTime, String.valueOf(C39002a2.m159036a()), "officeApp", AccountManager.m97946E().m97969F().getPuid(), wifiJson, md5Str), new Observer() { // from class: sk.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData.postValue((C32518b) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: c */
    public LiveData<C32518b<WiFiListBeanResponse>> m162816c(Context context, String dateTime, String enc, final List<ScanResult> scanResults) {
        return ((InterfaceC38155b) C32535s.m132429a().m135176k(new a(scanResults, context)).m135177l(C24067f.f90655b).m135180o(C24067f.f90655b).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157118u(C39002a2.m159036a(), dateTime, "officeApp", enc);
    }

    /* renamed from: e */
    public final WiFiListBeanResponse m162817e(List<WiFiBean> list, List<ScanResult> scanResults) {
        List<WiFiBean> listM162815b = m162815b(list, scanResults);
        WiFiListBeanResponse wiFiListBeanResponse = new WiFiListBeanResponse();
        WiFiListBean wiFiListBean = new WiFiListBean();
        wiFiListBean.setWifiList(listM162815b);
        wiFiListBeanResponse.setData(wiFiListBean);
        return wiFiListBeanResponse;
    }

    /* renamed from: f */
    public LiveData<C32518b<WiFiBaseResponse>> m162818f(String dateTime, String wifiJson, String md5Str) {
        return ((InterfaceC38155b) C32535s.m132429a().m135177l(C24067f.f90655b).m135180o(C24067f.f90655b).m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157097W(dateTime, String.valueOf(C39002a2.m159036a()), "officeApp", AccountManager.m97946E().m97969F().getPuid(), wifiJson, md5Str);
    }
}
