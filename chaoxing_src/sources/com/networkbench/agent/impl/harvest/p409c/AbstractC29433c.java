package com.networkbench.agent.impl.harvest.p409c;

import com.networkbench.agent.impl.data.p394c.C29269a;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.harvest.p406a.C29420m;
import com.networkbench.com.google.gson.GsonBuilder;
import com.networkbench.com.google.gson.reflect.TypeToken;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29433c {

    /* renamed from: b */
    protected int f111178b;

    /* renamed from: c */
    protected String f111179c;

    /* renamed from: d */
    protected int f111180d;

    /* renamed from: e */
    protected String f111181e;

    /* renamed from: f */
    protected long f111182f;

    /* renamed from: g */
    protected String f111183g;

    /* renamed from: h */
    protected HarvestConfiguration f111184h;

    /* renamed from: i */
    protected C29269a f111185i;

    /* renamed from: j */
    public long f111186j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.harvest.c.c$a */
    public enum a {
        OK(200),
        UNAUTHORIZED(401),
        FORBIDDEN(403),
        ENTITY_TOO_LARGE(413),
        UNSUPPORTED_MEDIA_TYPE(415),
        INVALID_AGENT_ID(450),
        INVALID_LICENSE(460),
        INVALID_DATA_TOKEN(461),
        INVALID_DATA(462),
        INVALID_DEVICE_ID(463),
        INVALID_ENCRYPT_KEY(464),
        DECODE_FAILED(465),
        EXPIRE_CONFIGURATION(470),
        INVALID_METHOD_API(480),
        DATA_LEN_OVER(481),
        INTERNAL_SERVER_ERROR(500),
        UNKNOWN(-1),
        NETWORKUNKNOWN(1);


        /* renamed from: s */
        public int f111207s;

        /* renamed from: a */
        public int m118499a() {
            return this.f111207s;
        }

        /* renamed from: b */
        public boolean m118500b() {
            return this != OK;
        }

        a(int i11) {
            this.f111207s = i11;
        }

        /* renamed from: c */
        public boolean m118501c() {
            return !m118500b();
        }
    }

    /* renamed from: a */
    public long m118471a() {
        return this.f111186j;
    }

    /* renamed from: a */
    public abstract void mo118470a(String str) throws Exception;

    /* renamed from: b */
    public a m118476b() {
        if (m118488h()) {
            return a.OK;
        }
        for (a aVar : a.values()) {
            if (aVar.m118499a() == this.f111178b) {
                return aVar;
            }
        }
        return a.UNKNOWN;
    }

    /* renamed from: c */
    public boolean m118481c() {
        int i11;
        return !m118486f() && (i11 = this.f111178b) < 400 && i11 > 0;
    }

    /* renamed from: d */
    public boolean m118483d() {
        return this.f111178b == 200;
    }

    /* renamed from: e */
    public boolean m118485e() {
        return this.f111178b == 409;
    }

    /* renamed from: a */
    public void m118473a(long j11) {
        this.f111186j = j11;
    }

    /* renamed from: c */
    public void m118480c(String str) {
        this.f111179c = str;
    }

    /* renamed from: d */
    public void m118482d(String str) {
        this.f111183g = str;
    }

    /* renamed from: e */
    public Map<String, Object> m118484e(String str) {
        return (Map) new GsonBuilder().create().fromJson(str, new TypeToken<Map<String, Object>>() { // from class: com.networkbench.agent.impl.harvest.c.c.1
        }.getType());
    }

    /* renamed from: f */
    public boolean m118486f() {
        return "error".equals(this.f111179c) && this.f111180d > 0;
    }

    /* renamed from: i */
    public int m118489i() {
        return this.f111178b;
    }

    /* renamed from: k */
    public String m118491k() {
        return this.f111181e;
    }

    /* renamed from: l */
    public long m118492l() {
        return this.f111182f;
    }

    /* renamed from: m */
    public String m118493m() {
        return this.f111179c;
    }

    /* renamed from: n */
    public String m118494n() {
        return this.f111183g;
    }

    /* renamed from: q */
    public HarvestConfiguration m118497q() {
        return this.f111184h;
    }

    /* renamed from: r */
    public C29269a m118498r() {
        return this.f111185i;
    }

    public String toString() {
        return " {  statusCode=" + this.f111178b + ", status='" + this.f111179c + "', errorCode=" + this.f111180d + ", resultMessage='" + this.f111181e + "', responseTime=" + this.f111182f + ",\n responseBody='" + this.f111183g + "', \n configuration=" + this.f111184h + '}';
    }

    /* renamed from: a */
    public void m118472a(int i11) {
        this.f111178b = i11;
    }

    /* renamed from: g */
    public boolean m118487g() {
        if (m118476b() == a.UNKNOWN) {
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public boolean m118488h() {
        return !m118486f();
    }

    /* renamed from: j */
    public a m118490j() {
        if (m118488h()) {
            return a.OK;
        }
        for (a aVar : a.values()) {
            if (aVar.m118499a() == this.f111180d) {
                return aVar;
            }
        }
        return a.UNKNOWN;
    }

    /* renamed from: o */
    public boolean m118495o() {
        return C29420m.m118433a().f111131c;
    }

    /* renamed from: p */
    public String m118496p() {
        return C29420m.m118433a().f111132d;
    }

    /* renamed from: a */
    public void m118475a(HarvestConfiguration harvestConfiguration) {
        this.f111184h = harvestConfiguration;
    }

    /* renamed from: a */
    public void m118474a(C29269a c29269a) {
        this.f111185i = c29269a;
    }

    /* renamed from: b */
    public void m118477b(int i11) {
        this.f111180d = i11;
    }

    /* renamed from: b */
    public void m118479b(String str) {
        this.f111181e = str;
    }

    /* renamed from: b */
    public void m118478b(long j11) {
        this.f111182f = j11;
    }
}
