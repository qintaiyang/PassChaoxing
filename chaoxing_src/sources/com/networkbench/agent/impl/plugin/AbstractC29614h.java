package com.networkbench.agent.impl.plugin;

import android.content.Context;
import com.networkbench.agent.impl.data.p394c.C29272d;
import com.networkbench.agent.impl.harvest.type.BaseHarvestable;
import com.networkbench.agent.impl.harvest.type.HarvestableType;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.plugin.p421f.AbstractC29599i;
import com.networkbench.agent.impl.plugin.p421f.C29595e;
import com.networkbench.agent.impl.plugin.p421f.C29598h;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29614h extends BaseHarvestable {

    /* renamed from: f */
    protected static InterfaceC29242e f111853f = C29243f.m117462a();

    /* renamed from: g */
    protected static final int f111854g = 60;

    /* renamed from: a */
    private long f111855a;

    /* renamed from: h */
    public String f111856h;

    /* renamed from: i */
    public C29272d f111857i;

    /* renamed from: j */
    public InterfaceC29565a f111858j;

    /* renamed from: k */
    public int f111859k;

    /* renamed from: l */
    public boolean f111860l;

    /* renamed from: m */
    public boolean f111861m;

    /* renamed from: n */
    protected String f111862n;

    /* renamed from: o */
    protected boolean f111863o;

    /* renamed from: p */
    public int f111864p;

    /* renamed from: q */
    protected AbstractC29599i f111865q;

    /* renamed from: a */
    public void mo118875a() {
        this.f111860l = true;
        this.f111865q.m119063a(this.f111857i.f110513a);
    }

    /* renamed from: a */
    public abstract void mo118876a(Map<String, Object> map);

    /* renamed from: b */
    public abstract boolean mo118877b();

    /* renamed from: c */
    public long m119126c() {
        return this.f111855a;
    }

    /* renamed from: d */
    public String m119127d() {
        return this.f111862n;
    }

    /* renamed from: e */
    public void m119128e() {
        C29595e c29595e = C29598h.f111762i.get(this.f111857i.f110513a);
        if (c29595e != null) {
            c29595e.f111753b = true;
        }
        this.f111855a = System.currentTimeMillis();
        mo118875a();
    }

    /* renamed from: f */
    public boolean mo118878f() {
        return this.f111858j.mo118873a();
    }

    /* renamed from: g */
    public String m119129g() throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            JSONObject jSONObject = this.f111857i.f110516d;
            if (jSONObject != null) {
                messageDigest.update(jSONObject.toString().getBytes());
            }
            String str = this.f111857i.f110515c;
            if (str != null) {
                messageDigest.update(str.getBytes());
            }
            return new String(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            f111853f.mo117460d("Unable to initialize SHA-1 hash algorithm");
            return null;
        }
    }

    public String toString() {
        return "PluginObserver{action=" + this.f111857i.toString() + "} ";
    }

    public AbstractC29614h(HarvestableType harvestableType, AbstractC29599i abstractC29599i, C29272d c29272d) {
        super(harvestableType);
        this.f111856h = "";
        this.f111859k = 60;
        this.f111863o = true;
        this.f111864p = -1;
        this.f111865q = abstractC29599i;
        this.f111857i = c29272d;
        this.f111860l = false;
        this.f111861m = false;
        this.f111858j = new C29580d();
        this.f111862n = m119129g();
        if (c29272d.m117729a()) {
            this.f111863o = false;
        }
        this.f111855a = System.currentTimeMillis();
    }

    /* renamed from: a */
    public boolean m119125a(AbstractC29599i abstractC29599i) {
        return this.f111858j.mo118874a(abstractC29599i);
    }

    /* renamed from: a */
    public String m119124a(Context context) {
        try {
            String[] strArrM118918a = new C29572c(context).m118918a();
            if (strArrM118918a != null && strArrM118918a.length > 0) {
                return strArrM118918a[0];
            }
            return "";
        } catch (Exception e11) {
            f111853f.mo117454a("error getDnsServer e:" + e11.getMessage());
            return "";
        }
    }
}
