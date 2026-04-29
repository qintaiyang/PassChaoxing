package com.networkbench.agent.impl.p396e.p398b;

import com.networkbench.C29105a;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.agent.impl.harvest.RequestMethodType;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p374a.p375a.C29107b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.C29315b;
import com.networkbench.agent.impl.p396e.EnumC29327f;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.e.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29317b extends C29315b {

    /* renamed from: o */
    private static InterfaceC29242e f110738o = C29243f.m117462a();

    /* renamed from: c */
    public HashMap<String, String> f110739c;

    /* renamed from: d */
    public HashMap<String, String> f110740d;

    /* renamed from: e */
    private String f110741e;

    /* renamed from: f */
    private String f110742f;

    /* renamed from: g */
    private int f110743g;

    /* renamed from: h */
    private String f110744h;

    /* renamed from: i */
    private String f110745i;

    /* renamed from: j */
    private Map<String, Object> f110746j;

    /* renamed from: k */
    private String f110747k;

    /* renamed from: l */
    private String f110748l;

    /* renamed from: m */
    private String f110749m;

    /* renamed from: n */
    private String f110750n;

    /* renamed from: p */
    private RequestMethodType f110751p;

    /* renamed from: q */
    private String f110752q;

    /* renamed from: r */
    private HttpLibType f110753r;

    /* renamed from: s */
    private int f110754s;

    /* renamed from: t */
    private Map f110755t;

    /* renamed from: u */
    private String f110756u;

    /* renamed from: v */
    private String f110757v;

    /* renamed from: a */
    public void m117998a(String str) {
        this.f110750n = str;
    }

    /* renamed from: b */
    public void m118000b(String str) {
        this.f110742f = str;
    }

    /* renamed from: c */
    public Map m118002c() {
        return this.f110755t;
    }

    public C29317b(NBSTransactionState nBSTransactionState, String str, Map<String, Object> map, String str2) {
        super(EnumC29327f.HttpError);
        this.f110753r = HttpLibType.URLConnection;
        this.f110739c = new HashMap<>();
        this.f110740d = new HashMap<>();
        C29107b transactionData = nBSTransactionState.getTransactionData();
        String strM116807r = transactionData.m116807r();
        String strM116784d = transactionData.m116784d();
        if (strM116807r == null) {
            return;
        }
        this.f110742f = strM116807r;
        this.f110743g = transactionData.m116808s() == 0 ? -1 : transactionData.m116808s();
        m117983a(System.currentTimeMillis());
        if (transactionData.m116762G()) {
            this.f110745i = "";
        } else {
            this.f110745i = m117996t();
        }
        this.f110744h = str;
        this.f110746j = map;
        this.f110749m = transactionData.m116811v();
        this.f110748l = strM116784d;
        this.f110747k = str2;
        this.f110751p = transactionData.m116806q();
        this.f110750n = transactionData.m116801l();
        this.f110752q = transactionData.m116799j();
        this.f110753r = transactionData.m116756A();
        this.f110754s = transactionData.m116805p();
        this.f110757v = transactionData.m116795h();
        this.f110739c = transactionData.f109766b;
        this.f110740d = transactionData.f109767c;
        this.f110756u = transactionData.m116763H();
        this.f110755t = transactionData.m116790f();
        this.f110741e = transactionData.m116764I();
    }

    /* renamed from: t */
    private String m117996t() {
        StringBuilder sb2 = new StringBuilder();
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int i11 = 0;
        for (int i12 = 0; i12 < stackTrace.length; i12++) {
            StackTraceElement stackTraceElement = stackTrace[i12];
            if (!m117995a(stackTraceElement)) {
                sb2.append(stackTraceElement.toString());
                if (i12 <= stackTrace.length - 1) {
                    sb2.append("\n");
                }
                i11++;
                if (i11 >= NBSAgent.getStackTraceLimit()) {
                    break;
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public void m117999a(Map map) {
        this.f110755t = map;
    }

    /* renamed from: b */
    public void m118001b(Map<String, Object> map) {
        this.f110746j = map;
    }

    /* renamed from: c */
    public void m118003c(String str) {
        this.f110745i = str;
    }

    /* renamed from: d */
    public String m118004d() {
        return this.f110756u;
    }

    /* renamed from: e */
    public String m118005e() {
        return this.f110757v;
    }

    /* renamed from: f */
    public int m118006f() {
        return this.f110754s;
    }

    /* renamed from: g */
    public String m118007g() {
        return this.f110749m;
    }

    /* renamed from: h */
    public RequestMethodType m118008h() {
        return this.f110751p;
    }

    /* renamed from: i */
    public String m118009i() {
        return this.f110748l;
    }

    /* renamed from: j */
    public HttpLibType m118010j() {
        return this.f110753r;
    }

    /* renamed from: k */
    public String m118011k() {
        return this.f110742f;
    }

    /* renamed from: l */
    public int m118012l() {
        return this.f110743g;
    }

    /* renamed from: m */
    public String m118013m() {
        return this.f110744h;
    }

    /* renamed from: n */
    public String m118014n() {
        return this.f110745i;
    }

    /* renamed from: o */
    public Map<String, Object> m118015o() {
        return this.f110746j;
    }

    /* renamed from: p */
    public String m118016p() {
        return this.f110747k;
    }

    /* renamed from: q */
    public String m118017q() {
        return this.f110750n;
    }

    /* renamed from: r */
    public String m118018r() {
        return this.f110752q;
    }

    /* renamed from: s */
    public String m118019s() {
        return this.f110741e;
    }

    @Override // com.networkbench.agent.impl.p396e.C29315b
    public String toString() {
        return ("HttpErrorMeasurement: url:" + this.f110742f + ", httpStatusCode:" + this.f110743g + ",responseBody:" + this.f110744h + ", stackTrace:" + this.f110745i + ",message:" + this.f110747k + ",urlParams:" + this.f110748l + ", filterParams:" + this.f110749m + ", remoteIp:" + this.f110750n + ",appPhase:" + this.f110754s + ", requestMethodType:" + this.f110751p + ", cdn_vendor_name:" + this.f110752q + ",appPhase : +" + this.f110754s).replaceAll("[\r\n]", ";");
    }

    /* renamed from: a */
    private boolean m117995a(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        if (className.startsWith(C29105a.f109743b)) {
            return true;
        }
        if (className.startsWith("dalvik.system.VMStack") && methodName.startsWith("getThreadStackTrace")) {
            return true;
        }
        return className.startsWith("java.lang.Thread") && methodName.startsWith("getStackTrace");
    }

    /* renamed from: a */
    public void m117997a(int i11) {
        this.f110743g = i11;
    }
}
