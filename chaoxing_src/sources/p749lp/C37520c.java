package p749lp;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import ie.C33968n;
import ie.InterfaceC33958d;
import io.reactivex.disposables.C34339a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1082xd.C41380a;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = C37520c.f138441n)
/* renamed from: lp.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37520c extends AbstractC22898a {

    /* renamed from: n */
    public static final String f138441n = "ATTEND_WIFI";

    /* renamed from: k */
    public C38876c f138442k;

    /* renamed from: l */
    public a f138443l;

    /* renamed from: m */
    public final C34339a f138444m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lp.c$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            if ("android.net.wifi.SCAN_RESULTS".equalsIgnoreCase(intent.getAction())) {
                if (C37520c.this.f84530a == null) {
                    C37520c.this.m154323K(new ArrayList());
                } else {
                    C37520c c37520c = C37520c.this;
                    c37520c.m154323K(C20077a2.m79243p(c37520c.f84530a.getApplicationContext()));
                }
            }
        }
    }

    /* renamed from: M */
    private void m154321M() {
        if (!C20077a2.m79221I(this.f84530a.getApplicationContext())) {
            m91916q("请开启WiFi网络");
            C6335d.m22919d().m23008u().mo22905d(f138441n, "请开启WiFi网络");
            return;
        }
        WifiManager wifiManager = (WifiManager) this.f84530a.getApplicationContext().getSystemService("wifi");
        if (wifiManager != null) {
            try {
                if (!wifiManager.isWifiEnabled() && Build.VERSION.SDK_INT < 29) {
                    wifiManager.setWifiEnabled(true);
                }
                if (!C20077a2.m79213A()) {
                    wifiManager.startScan();
                    return;
                }
                List<ScanResult> scanResults = wifiManager.getScanResults();
                if (scanResults.isEmpty()) {
                    return;
                }
                m154323K(scanResults);
            } catch (Exception e11) {
                m91917r(this.f84532c, "获取附近wifi异常");
                C6335d.m22919d().m23008u().mo22908e(f138441n, "获取附近wifi异常", e11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m154322N() {
        if (Build.VERSION.SDK_INT < 23) {
            m154321M();
            return;
        }
        if (!C20077a2.m79215C(this.f84530a.getApplicationContext())) {
            m91916q("手机系统的定位服务功能未开启");
            C6335d.m22919d().m23008u().mo22905d(f138441n, "手机系统的定位服务功能未开启");
        } else if (this.f138442k.m158736j("android.permission.ACCESS_FINE_LOCATION")) {
            m154321M();
        } else {
            m91916q("请开启定位权限");
            C6335d.m22919d().m23008u().mo22905d(f138441n, "请开启定位权限");
        }
    }

    /* renamed from: K */
    public void m154323K(final List<ScanResult> scanResultList) {
        C33968n.m137221b(new InterfaceC33958d() { // from class: lp.a
            @Override // ie.InterfaceC33958d
            public final void run() throws JSONException {
                C37520c.m154318H(this.f138436a, scanResultList);
            }
        });
    }

    /* renamed from: L */
    public void m154324L() {
        if (this.f84530a != null) {
            this.f138443l = new a();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.STATE_CHANGE");
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addAction(C20077a2.f73715b);
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction(C20077a2.f73715b);
            LocalBroadcastManager.getInstance(this.f84530a.getApplicationContext()).registerReceiver(this.f138443l, intentFilter2);
            Activity activity = this.f84530a;
            activity.registerReceiver(this.f138443l, intentFilter, C41380a.m167629a(activity.getApplicationContext()), null);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (this.f84530a.isFinishing()) {
            return;
        }
        C6335d.m22919d().m23008u().mo22905d(f138441n, "execute value=" + value);
        C38876c c38876c = new C38876c(m91910k());
        this.f138442k = c38876c;
        this.f138444m.mo137940c(c38876c.m158744r("android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: lp.b
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                this.f138439a.m154322N();
            }
        }));
    }

    public C37520c(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f138444m = new C34339a();
        m154324L();
    }

    /* renamed from: H */
    public static /* synthetic */ void m154318H(C37520c c37520c, List list) throws JSONException {
        c37520c.getClass();
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ScanResult scanResult = (ScanResult) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("wifiName", scanResult.SSID);
            jSONObject.put("wifiMac", scanResult.BSSID);
            jSONArray.put(jSONObject);
        }
        String strM79496m = C20143w1.m79496m(System.currentTimeMillis());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("result", jSONArray.toString());
        jSONObject2.put("time", strM79496m);
        jSONObject2.put("enc", C20077a2.m79234g(jSONArray, strM79496m));
        jSONObject2.put("success", true);
        c37520c.m91917r(c37520c.f84532c, jSONObject2.toString());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        Activity activity;
        super.destory();
        a aVar = this.f138443l;
        if (aVar != null && (activity = this.f84530a) != null) {
            activity.unregisterReceiver(aVar);
        }
    }
}
