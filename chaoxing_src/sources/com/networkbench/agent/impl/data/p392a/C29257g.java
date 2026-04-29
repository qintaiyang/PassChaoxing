package com.networkbench.agent.impl.data.p392a;

import androidx.annotation.RequiresApi;
import com.networkbench.agent.impl.asyncaction.C29109a;
import com.networkbench.agent.impl.asyncaction.C29127q;
import com.networkbench.agent.impl.asyncaction.C29128r;
import com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a;
import com.networkbench.agent.impl.data.C29250a;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29257g extends HarvestableArray implements InterfaceC29110a {

    /* renamed from: f */
    private static final String f110406f = "NBSAgent.NBSEventAction";

    /* renamed from: a */
    public C29257g f110407a;

    /* renamed from: b */
    public C29257g f110408b;

    /* renamed from: c */
    public String f110409c;

    /* renamed from: d */
    public boolean f110410d;

    /* renamed from: e */
    public Map<String, Object> f110411e;

    /* renamed from: g */
    private String f110412g;

    /* renamed from: h */
    private int f110413h;

    /* renamed from: i */
    private String f110414i;

    /* renamed from: j */
    private long f110415j;

    /* renamed from: k */
    private long f110416k;

    /* renamed from: l */
    private long f110417l;

    /* renamed from: m */
    private long f110418m;

    /* renamed from: n */
    private long f110419n;

    /* renamed from: o */
    private int f110420o;

    /* renamed from: p */
    private C29128r f110421p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.data.a.g$a */
    public enum a {
        normal(0),
        appCrash(1),
        networkError(2),
        kartun(4),
        slowAction(8);


        /* renamed from: f */
        private final int f110428f;

        /* renamed from: a */
        public int m117590a() {
            return this.f110428f;
        }

        a(int i11) {
            this.f110428f = i11;
        }
    }

    public C29257g(long j11, String str, String str2) {
        this.f110410d = false;
        this.f110411e = new HashMap();
        this.f110415j = 0L;
        this.f110416k = 0L;
        this.f110417l = 0L;
        this.f110419n = m117583a(j11, System.currentTimeMillis());
        this.f110415j = j11;
        this.f110416k = System.currentTimeMillis();
        this.f110409c = str;
        this.f110413h = 0;
        this.f110412g = NBSBitmapBeansControl.getInstance().getSessionIdRefresh();
        this.f110414i = str2 == null ? "" : str2;
    }

    /* renamed from: c */
    private void m117577c(long j11) {
        C29705p.f112214B.mo117454a("slowUserAction threshold:" + Harvest.getInstance().getConfiguration().getSlowUserActionThreshold());
        if (j11 > Harvest.getInstance().getConfiguration().getSlowUserActionThreshold()) {
            this.f110420o |= a.slowAction.m117590a();
        }
    }

    @Override // com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a
    /* renamed from: a */
    public void mo116820a(long j11, String str) {
    }

    /* renamed from: b */
    public void m117587b(long j11) {
        this.f110419n = j11;
    }

    /* renamed from: g */
    private boolean m117579g() {
        return ((this.f110420o & a.networkError.m117590a()) == 0 && (this.f110420o & a.kartun.m117590a()) == 0 && (this.f110420o & a.slowAction.m117590a()) == 0) ? false : true;
    }

    /* renamed from: h */
    private int m117580h() {
        if (this.f110420o == a.normal.m117590a()) {
            return this.f110420o;
        }
        int i11 = this.f110420o;
        a aVar = a.networkError;
        if ((i11 & aVar.m117590a()) != 0) {
            int iM117590a = aVar.m117590a();
            this.f110420o = iM117590a;
            return iM117590a;
        }
        int i12 = this.f110420o;
        a aVar2 = a.kartun;
        if ((i12 & aVar2.m117590a()) != 0) {
            int iM117590a2 = aVar2.m117590a();
            this.f110420o = iM117590a2;
            return iM117590a2;
        }
        int i13 = this.f110420o;
        a aVar3 = a.slowAction;
        if ((i13 & aVar3.m117590a()) == 0) {
            return this.f110420o;
        }
        int iM117590a3 = aVar3.m117590a();
        this.f110420o = iM117590a3;
        return iM117590a3;
    }

    /* renamed from: a */
    public void m117585a(long j11) {
        this.f110416k = j11;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    @RequiresApi(api = 16)
    public JsonArray asJsonArray() {
        int iM116925g;
        int iM116926h;
        int iM116927i;
        C29250a c29250a;
        JsonArray jsonArray = new JsonArray();
        C29128r c29128r = this.f110421p;
        if (c29128r != null) {
            iM116925g = c29128r.m116925g();
            iM116926h = this.f110421p.m116926h();
            iM116927i = this.f110421p.m116927i();
            m117576a(iM116925g, iM116926h + iM116927i);
        } else {
            iM116925g = 0;
            iM116926h = 0;
            iM116927i = 0;
        }
        long jM117589e = m117589e();
        m117577c(jM117589e);
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110413h)));
        jsonArray.add(new JsonPrimitive(this.f110409c));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(jM117589e)));
        C29128r c29128r2 = this.f110421p;
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(c29128r2 == null ? 0L : c29128r2.m116928j())));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(m117580h())));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(iM116925g)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(iM116926h + iM116927i)));
        jsonArray.add(new JsonPrimitive(m117578f()));
        jsonArray.add(new JsonPrimitive(m117581i()));
        if (C29705p.m119822v().m119844V()) {
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(iM116926h)));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(iM116927i)));
            C29128r c29128r3 = this.f110421p;
            if (c29128r3 == null || !(c29128r3 instanceof C29109a)) {
                jsonArray.add(new JsonPrimitive(""));
            } else {
                JsonObject jsonObject = new JsonObject();
                jsonObject.add("reqs", ((C29109a) this.f110421p).m116818a());
                jsonArray.add(new JsonPrimitive(jsonObject.toString()));
            }
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("name", new JsonPrimitive(this.f110409c));
            jsonObject2.add("cust", new JsonPrimitive(C29682ag.m119584a(this.f110411e).toString()));
            jsonArray.add(new JsonPrimitive(jsonObject2.toString()));
            jsonArray.add(new JsonPrimitive(""));
            if (this.f110421p == null) {
                C29705p c29705pM119822v = C29705p.m119822v();
                String sessionId = this.f110412g;
                if (sessionId == null) {
                    sessionId = NBSBitmapBeansControl.getInstance().getSessionId();
                }
                c29250a = new C29250a(c29705pM119822v, sessionId, this.f110415j);
            } else {
                c29250a = new C29250a(C29705p.m119822v(), this.f110421p.m116932n(), this.f110416k);
            }
            jsonArray.add(new JsonPrimitive(c29250a.asJsonObject().toString()));
            String str = this.f110414i;
            jsonArray.add(new JsonPrimitive(str != null ? str : ""));
        }
        return jsonArray;
    }

    @Override // com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a
    /* renamed from: b */
    public void mo116822b() {
        if (Harvest.getInstance().getHarvestData() != null) {
            Harvest.getInstance().getHarvestData().getNbsEventActions().m117617a(this);
        }
        C29127q c29127qM116889a = C29127q.m116889a();
        if (c29127qM116889a != null) {
            c29127qM116889a.m116902b(this.f110421p);
        }
    }

    /* renamed from: d */
    public long m117588d() {
        return this.f110415j;
    }

    /* renamed from: e */
    public long m117589e() {
        if (!this.f110410d) {
            C29128r c29128r = this.f110421p;
            if (c29128r == null) {
                return 0L;
            }
            long jM116929k = c29128r.m116929k();
            long j11 = this.f110419n;
            return jM116929k < j11 ? j11 : jM116929k;
        }
        C29705p.f112214B.mo117454a("countDuration:" + this.f110417l + ", beginTimeStamp:" + this.f110415j);
        long j12 = this.f110417l - this.f110415j;
        return (j12 < 0 || j12 < this.f110419n) ? this.f110419n : j12;
    }

    @RequiresApi(api = 16)
    /* renamed from: f */
    private String m117578f() {
        if (m117582j()) {
            return C29682ag.m119587a(C29705p.m119822v().m119833K(), false);
        }
        return "";
    }

    /* renamed from: i */
    private String m117581i() {
        C29128r c29128r;
        if (!m117582j() || (c29128r = this.f110421p) == null) {
            return "";
        }
        return c29128r.asJson().toString();
    }

    /* renamed from: j */
    private boolean m117582j() {
        if (C29705p.m119822v().m119957n()) {
            return true;
        }
        return m117579g();
    }

    /* renamed from: a */
    public void m117586a(String str) {
        this.f110412g = str;
    }

    /* renamed from: a */
    public void m117584a(int i11) {
        this.f110420o = i11;
    }

    @Override // com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a
    /* renamed from: c */
    public boolean mo116823c() {
        C29128r c29128r = this.f110421p;
        if (c29128r != null) {
            return c29128r.m116928j() <= 0 || this.f110421p.m116929k() > 18000 || this.f110421p.m116928j() > 18000;
        }
        Logger.error(f110406f, "nbsSlowStartTrace == null, please check");
        return true;
    }

    /* renamed from: a */
    public long m117583a(long j11, long j12) {
        C29705p.f112214B.mo117454a("blockTime threshold:" + Harvest.getInstance().getConfiguration().getSlowUserActionThreshold());
        long j13 = j12 - j11;
        if (j13 > Harvest.getInstance().getConfiguration().getSlowUserActionThreshold()) {
            this.f110420o |= a.kartun.m117590a();
        }
        return j13;
    }

    @Override // com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a
    /* renamed from: a */
    public boolean mo116821a() {
        return System.currentTimeMillis() - this.f110416k > 7000;
    }

    /* renamed from: a */
    private void m117576a(int i11, int i12) {
        if (i11 > 0) {
            C29705p.f112214B.mo117454a("countAvailability  ActionFailureThreshold: " + Harvest.getActionFailureThreshold());
            if ((i12 * 100) / i11 >= Harvest.getActionFailureThreshold()) {
                this.f110420o |= a.networkError.m117590a();
            }
        }
    }

    public C29257g(C29128r c29128r, String str, String str2) {
        this(c29128r.m116924f(), str, str2);
        this.f110421p = c29128r;
    }

    public C29257g(long j11, long j12, String str, boolean z11) {
        this.f110410d = false;
        this.f110411e = new HashMap();
        this.f110415j = 0L;
        this.f110416k = 0L;
        this.f110417l = 0L;
        this.f110419n = m117583a(j11, j12);
        this.f110409c = str;
        this.f110413h = 0;
        this.f110410d = z11;
        this.f110415j = j11;
        this.f110416k = j12;
        this.f110412g = NBSBitmapBeansControl.getInstance().getSessionIdRefresh();
        this.f110414i = "";
    }
}
