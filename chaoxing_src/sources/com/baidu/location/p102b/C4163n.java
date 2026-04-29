package com.baidu.location.p102b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.activity.C0069s;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p192e2.C5792a;

/* renamed from: com.baidu.location.b.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4163n {

    /* renamed from: j */
    private static long f9245j = 12000;

    /* renamed from: a */
    public e f9246a;

    /* renamed from: b */
    private Context f9247b;

    /* renamed from: c */
    private WebView f9248c;

    /* renamed from: d */
    private LocationClient f9249d;

    /* renamed from: e */
    private a f9250e;

    /* renamed from: f */
    private List<b> f9251f;

    /* renamed from: g */
    private boolean f9252g;

    /* renamed from: h */
    private long f9253h;

    /* renamed from: i */
    private BDLocation f9254i;

    /* renamed from: k */
    private f f9255k;

    /* renamed from: l */
    private boolean f9256l;

    @NBSInstrumented
    /* renamed from: com.baidu.location.b.n$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        private String m9776a(BDLocation bDLocation) throws JSONException {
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
                    jSONObject.put("speed", bDLocation.getSpeed() / 3.6f);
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
        private void m9777a(String str) {
            if (C4163n.this.f9256l) {
                C4163n.this.f9250e.removeCallbacks(C4163n.this.f9255k);
                C4163n.this.f9256l = false;
            }
            if (C4163n.this.f9251f == null || C4163n.this.f9251f.size() <= 0) {
                return;
            }
            Iterator it = C4163n.this.f9251f.iterator();
            while (it.hasNext()) {
                try {
                    b bVar = (b) it.next();
                    if (bVar.m9779b() != null) {
                        String str2 = "javascript:" + bVar.m9779b() + "('" + str + "')";
                        WebView webView = C4163n.this.f9248c;
                        if (C0069s.m32a(webView)) {
                            NBSWebLoadInstrument.loadUrl(webView, str2);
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
        public void handleMessage(Message message) throws JSONException {
            NBSRunnableInstrumentation.preRunMethod(this);
            String string = 0;
            string = 0;
            switch (message.what) {
                case 1:
                    b bVar = (b) message.obj;
                    if (C4163n.this.f9251f != null) {
                        C4163n.this.f9251f.add(bVar);
                    }
                    if (C4163n.this.f9249d != null) {
                        if (C4163n.this.f9249d.requestLocation() != 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - C4163n.this.f9253h;
                            if (C4163n.this.f9254i != null && jCurrentTimeMillis <= 10000) {
                                Message messageObtainMessage = C4163n.this.f9250e.obtainMessage(2);
                                messageObtainMessage.obj = C4163n.this.f9254i;
                                messageObtainMessage.sendToTarget();
                                break;
                            } else {
                                if (C4163n.this.f9256l) {
                                    C4163n.this.f9250e.removeCallbacks(C4163n.this.f9255k);
                                    C4163n.this.f9256l = false;
                                }
                                if (C4163n.this.f9255k == null) {
                                    C4163n c4163n = C4163n.this;
                                    c4163n.f9255k = new f();
                                }
                                C4163n.this.f9250e.postDelayed(C4163n.this.f9255k, C4163n.f9245j);
                                C4163n.this.f9256l = true;
                                break;
                            }
                        }
                    }
                    break;
                case 2:
                    m9777a(m9776a((BDLocation) message.obj));
                    break;
                case 3:
                    if (C4163n.this.f9251f == null) {
                        C4163n.this.f9251f = new ArrayList();
                    } else {
                        C4163n.this.f9251f.clear();
                    }
                    C4163n.this.f9249d.registerLocationListener(C4163n.this.f9246a);
                    break;
                case 4:
                    if (C4163n.this.f9251f != null) {
                        C4163n.this.f9251f.clear();
                        C4163n.this.f9251f = null;
                    }
                    C4163n.this.f9249d.unRegisterLocationListener(C4163n.this.f9246a);
                    C4163n.this.f9253h = 0L;
                    C4163n.this.f9254i = null;
                    if (C4163n.this.f9255k != null && C4163n.this.f9256l) {
                        C4163n.this.f9250e.removeCallbacks(C4163n.this.f9255k);
                    }
                    C4163n.this.f9256l = false;
                    C4163n.this.f9248c.removeJavascriptInterface("BaiduLocAssistant");
                    break;
                case 5:
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("errorcode", 0);
                        string = jSONObject.toString();
                    } catch (Exception unused) {
                    }
                    if (string != 0) {
                        m9777a(string);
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
        private String f9259b;

        /* renamed from: c */
        private String f9260c;

        /* renamed from: d */
        private long f9261d;

        public b(String str) throws JSONException {
            this.f9259b = null;
            this.f9260c = null;
            this.f9261d = 0L;
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("action")) {
                    this.f9259b = jSONObject.getString("action");
                }
                if (jSONObject.has("callback")) {
                    this.f9260c = jSONObject.getString("callback");
                }
                if (jSONObject.has(C5792a.f18130Q)) {
                    long j9 = jSONObject.getLong(C5792a.f18130Q);
                    if (j9 >= 1000) {
                        long unused = C4163n.f9245j = j9;
                    }
                }
                this.f9261d = System.currentTimeMillis();
            } catch (Exception unused2) {
                this.f9259b = null;
                this.f9260c = null;
            }
        }

        /* renamed from: a */
        public String m9778a() {
            return this.f9259b;
        }

        /* renamed from: b */
        public String m9779b() {
            return this.f9260c;
        }
    }

    /* renamed from: com.baidu.location.b.n$c */
    public static final class c {

        /* renamed from: a */
        private static final C4163n f9262a = new C4163n();
    }

    /* renamed from: com.baidu.location.b.n$d */
    public class d {
        private d() {
        }

        @JavascriptInterface
        public void sendMessage(String str) {
            if (str == null || !C4163n.this.f9252g) {
                return;
            }
            b bVar = C4163n.this.new b(str);
            if (bVar.m9778a() == null || !bVar.m9778a().equals("requestLoc") || C4163n.this.f9250e == null) {
                return;
            }
            Message messageObtainMessage = C4163n.this.f9250e.obtainMessage(1);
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
            if (!C4163n.this.f9252g || bDLocation == null) {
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
                C4163n.this.f9253h = System.currentTimeMillis();
                C4163n.this.f9254i = new BDLocation(bDLocation2);
                messageObtainMessage = C4163n.this.f9250e.obtainMessage(2);
                messageObtainMessage.obj = bDLocation2;
            } else {
                messageObtainMessage = C4163n.this.f9250e.obtainMessage(5);
            }
            messageObtainMessage.sendToTarget();
        }
    }

    private C4163n() {
        this.f9247b = null;
        this.f9249d = null;
        this.f9246a = new e();
        this.f9250e = null;
        this.f9251f = null;
        this.f9252g = false;
        this.f9253h = 0L;
        this.f9254i = null;
        this.f9255k = null;
        this.f9256l = false;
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
            C4163n.this.f9256l = false;
            C4163n.this.f9250e.obtainMessage(6).sendToTarget();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public void m9775b() {
        if (this.f9252g) {
            this.f9250e.obtainMessage(4).sendToTarget();
            this.f9252g = false;
        }
    }

    /* renamed from: a */
    public static C4163n m9760a() {
        return c.f9262a;
    }

    /* renamed from: a */
    public void m9774a(Context context, WebView webView, LocationClient locationClient) {
        if (this.f9252g) {
            return;
        }
        this.f9247b = context;
        this.f9248c = webView;
        this.f9249d = locationClient;
        a aVar = new a(Looper.getMainLooper());
        this.f9250e = aVar;
        aVar.obtainMessage(3).sendToTarget();
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        this.f9248c.removeJavascriptInterface("searchBoxJavaBridge_");
        this.f9248c.removeJavascriptInterface("accessibility");
        this.f9248c.removeJavascriptInterface("accessibilityTraversal");
        m9762a(this.f9248c);
        this.f9252g = true;
    }

    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    /* renamed from: a */
    private void m9762a(WebView webView) {
        webView.addJavascriptInterface(new d(), "BaiduLocAssistant");
    }
}
