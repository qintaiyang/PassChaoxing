package com.baidu.location.p135b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.activity.C0264s;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.iflytek.cloud.SpeechConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.baidu.location.b.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4689n {

    /* renamed from: j */
    private static long f10972j = 12000;

    /* renamed from: a */
    public e f10973a;

    /* renamed from: b */
    private Context f10974b;

    /* renamed from: c */
    private WebView f10975c;

    /* renamed from: d */
    private LocationClient f10976d;

    /* renamed from: e */
    private a f10977e;

    /* renamed from: f */
    private List<b> f10978f;

    /* renamed from: g */
    private boolean f10979g;

    /* renamed from: h */
    private long f10980h;

    /* renamed from: i */
    private BDLocation f10981i;

    /* renamed from: k */
    private f f10982k;

    /* renamed from: l */
    private boolean f10983l;

    @NBSInstrumented
    /* renamed from: com.baidu.location.b.n$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        private String m13057a(BDLocation bDLocation) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("latitude", bDLocation.getLatitude());
                jSONObject.put("longitude", bDLocation.getLongitude());
                jSONObject.put("radius", bDLocation.getRadius());
                jSONObject.put("errorcode", 1);
                if (bDLocation.hasAltitude()) {
                    jSONObject.put("altitude", bDLocation.getAltitude());
                }
                if (bDLocation.hasSpeed()) {
                    jSONObject.put(SpeechConstant.SPEED, bDLocation.getSpeed() / 3.6f);
                }
                if (bDLocation.getLocType() == 61) {
                    jSONObject.put("direction", bDLocation.getDirection());
                }
                if (bDLocation.getBuildingName() != null) {
                    jSONObject.put("buildingname", bDLocation.getBuildingName());
                }
                if (bDLocation.getBuildingID() != null) {
                    jSONObject.put("buildingid", bDLocation.getBuildingID());
                }
                if (bDLocation.getFloor() != null) {
                    jSONObject.put("floor", bDLocation.getFloor());
                }
                return jSONObject.toString();
            } catch (Exception unused) {
                return null;
            }
        }

        public a(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        private void m13058a(String str) {
            if (C4689n.this.f10983l) {
                C4689n.this.f10977e.removeCallbacks(C4689n.this.f10982k);
                C4689n.this.f10983l = false;
            }
            if (C4689n.this.f10978f == null || C4689n.this.f10978f.size() <= 0) {
                return;
            }
            Iterator it = C4689n.this.f10978f.iterator();
            while (it.hasNext()) {
                try {
                    b bVar = (b) it.next();
                    if (bVar.m13060b() != null) {
                        String str2 = "javascript:" + bVar.m13060b() + "('" + str + "')";
                        WebView webView = C4689n.this.f10975c;
                        if (C0264s.m968a(webView)) {
                            NBSWebLoadInstrument.loadUrl((View) webView, str2);
                        } else {
                            webView.loadUrl(str2);
                        }
                    }
                    it.remove();
                } catch (Exception unused) {
                    return;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0127  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0020 A[PHI: r4
  0x0020: PHI (r4v4 java.lang.String) = (r4v2 java.lang.String), (r4v6 java.lang.String) binds: [B:13:0x0033, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Type inference failed for: r4v9 */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            String string = 0;
            string = 0;
            switch (message.what) {
                case 1:
                    b bVar = (b) message.obj;
                    if (C4689n.this.f10978f != null) {
                        C4689n.this.f10978f.add(bVar);
                    }
                    if (C4689n.this.f10976d != null) {
                        if (C4689n.this.f10976d.requestLocation() != 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - C4689n.this.f10980h;
                            if (C4689n.this.f10981i != null && jCurrentTimeMillis <= 10000) {
                                Message messageObtainMessage = C4689n.this.f10977e.obtainMessage(2);
                                messageObtainMessage.obj = C4689n.this.f10981i;
                                messageObtainMessage.sendToTarget();
                                break;
                            } else {
                                if (C4689n.this.f10983l) {
                                    C4689n.this.f10977e.removeCallbacks(C4689n.this.f10982k);
                                    C4689n.this.f10983l = false;
                                }
                                if (C4689n.this.f10982k == null) {
                                    C4689n c4689n = C4689n.this;
                                    c4689n.f10982k = new f();
                                }
                                C4689n.this.f10977e.postDelayed(C4689n.this.f10982k, C4689n.f10972j);
                                C4689n.this.f10983l = true;
                                break;
                            }
                        }
                    }
                    break;
                case 2:
                    m13058a(m13057a((BDLocation) message.obj));
                    break;
                case 3:
                    if (C4689n.this.f10978f == null) {
                        C4689n.this.f10978f = new ArrayList();
                    } else {
                        C4689n.this.f10978f.clear();
                    }
                    C4689n.this.f10976d.registerLocationListener(C4689n.this.f10973a);
                    break;
                case 4:
                    if (C4689n.this.f10978f != null) {
                        C4689n.this.f10978f.clear();
                        C4689n.this.f10978f = null;
                    }
                    C4689n.this.f10976d.unRegisterLocationListener(C4689n.this.f10973a);
                    C4689n.this.f10980h = 0L;
                    C4689n.this.f10981i = null;
                    if (C4689n.this.f10982k != null && C4689n.this.f10983l) {
                        C4689n.this.f10977e.removeCallbacks(C4689n.this.f10982k);
                    }
                    C4689n.this.f10983l = false;
                    C4689n.this.f10975c.removeJavascriptInterface("BaiduLocAssistant");
                    break;
                case 5:
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("errorcode", 0);
                        string = jSONObject.toString();
                    } catch (Exception unused) {
                    }
                    if (string != 0) {
                        m13058a(string);
                        break;
                    }
                    break;
                case 6:
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("errorcode", 2);
                        string = jSONObject2.toString();
                    } catch (Exception unused2) {
                    }
                    if (string != 0) {
                    }
                    break;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: com.baidu.location.b.n$b */
    public class b {

        /* renamed from: b */
        private String f10986b;

        /* renamed from: c */
        private String f10987c;

        /* renamed from: d */
        private long f10988d;

        public b(String str) {
            this.f10986b = null;
            this.f10987c = null;
            this.f10988d = 0L;
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("action")) {
                    this.f10986b = jSONObject.getString("action");
                }
                if (jSONObject.has("callback")) {
                    this.f10987c = jSONObject.getString("callback");
                }
                if (jSONObject.has("timeout")) {
                    long j11 = jSONObject.getLong("timeout");
                    if (j11 >= 1000) {
                        long unused = C4689n.f10972j = j11;
                    }
                }
                this.f10988d = System.currentTimeMillis();
            } catch (Exception unused2) {
                this.f10986b = null;
                this.f10987c = null;
            }
        }

        /* renamed from: a */
        public String m13059a() {
            return this.f10986b;
        }

        /* renamed from: b */
        public String m13060b() {
            return this.f10987c;
        }
    }

    /* renamed from: com.baidu.location.b.n$c */
    public static final class c {

        /* renamed from: a */
        private static final C4689n f10989a = new C4689n();
    }

    /* renamed from: com.baidu.location.b.n$d */
    public class d {
        private d() {
        }

        @JavascriptInterface
        public void sendMessage(String str) {
            if (str == null || !C4689n.this.f10979g) {
                return;
            }
            b bVar = C4689n.this.new b(str);
            if (bVar.m13059a() == null || !bVar.m13059a().equals("requestLoc") || C4689n.this.f10977e == null) {
                return;
            }
            Message messageObtainMessage = C4689n.this.f10977e.obtainMessage(1);
            messageObtainMessage.obj = bVar;
            messageObtainMessage.sendToTarget();
        }

        @JavascriptInterface
        public void showLog(String str) {
        }
    }

    /* renamed from: com.baidu.location.b.n$e */
    public class e extends BDAbstractLocationListener {
        public e() {
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
            Message messageObtainMessage;
            String str;
            if (!C4689n.this.f10979g || bDLocation == null) {
                return;
            }
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            int locType = bDLocation2.getLocType();
            String coorType = bDLocation2.getCoorType();
            if (locType == 61 || locType == 161 || locType == 66) {
                if (coorType != null) {
                    if (coorType.equals("gcj02")) {
                        bDLocation2 = LocationClient.getBDLocationInCoorType(bDLocation2, "gcj2wgs");
                    } else {
                        if (coorType.equals("bd09")) {
                            str = BDLocation.BDLOCATION_BD09_TO_GCJ02;
                        } else if (coorType.equals("bd09ll")) {
                            str = BDLocation.BDLOCATION_BD09LL_TO_GCJ02;
                        }
                        bDLocation2 = LocationClient.getBDLocationInCoorType(LocationClient.getBDLocationInCoorType(bDLocation2, str), "gcj2wgs");
                    }
                }
                C4689n.this.f10980h = System.currentTimeMillis();
                C4689n.this.f10981i = new BDLocation(bDLocation2);
                messageObtainMessage = C4689n.this.f10977e.obtainMessage(2);
                messageObtainMessage.obj = bDLocation2;
            } else {
                messageObtainMessage = C4689n.this.f10977e.obtainMessage(5);
            }
            messageObtainMessage.sendToTarget();
        }
    }

    private C4689n() {
        this.f10974b = null;
        this.f10976d = null;
        this.f10973a = new e();
        this.f10977e = null;
        this.f10978f = null;
        this.f10979g = false;
        this.f10980h = 0L;
        this.f10981i = null;
        this.f10982k = null;
        this.f10983l = false;
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.b.n$f */
    public class f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4689n.this.f10983l = false;
            C4689n.this.f10977e.obtainMessage(6).sendToTarget();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public void m13056b() {
        if (this.f10979g) {
            this.f10977e.obtainMessage(4).sendToTarget();
            this.f10979g = false;
        }
    }

    /* renamed from: a */
    public static C4689n m13041a() {
        return c.f10989a;
    }

    /* renamed from: a */
    public void m13055a(Context context, WebView webView, LocationClient locationClient) {
        if (this.f10979g) {
            return;
        }
        this.f10974b = context;
        this.f10975c = webView;
        this.f10976d = locationClient;
        a aVar = new a(Looper.getMainLooper());
        this.f10977e = aVar;
        aVar.obtainMessage(3).sendToTarget();
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        this.f10975c.removeJavascriptInterface("searchBoxJavaBridge_");
        this.f10975c.removeJavascriptInterface("accessibility");
        this.f10975c.removeJavascriptInterface("accessibilityTraversal");
        m13043a(this.f10975c);
        this.f10979g = true;
    }

    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    /* renamed from: a */
    private void m13043a(WebView webView) {
        webView.addJavascriptInterface(new d(), "BaiduLocAssistant");
    }
}
