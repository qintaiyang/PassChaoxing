package com.networkbench.agent.impl.harvest.p406a.p407a;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.PrivacyDataType;
import com.networkbench.agent.impl.harvest.DeviceInformation;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.p400f.C29330b;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonObject;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import p731l2.C37307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.a.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29408d extends HarvestableObject {

    /* renamed from: a */
    private String f111101a;

    /* renamed from: b */
    private int f111102b;

    /* renamed from: c */
    private double f111103c;

    /* renamed from: d */
    private double f111104d;

    /* renamed from: e */
    private String f111105e;

    /* renamed from: f */
    private String f111106f;

    /* renamed from: g */
    private String f111107g;

    /* renamed from: h */
    private String f111108h;

    /* renamed from: i */
    private String f111109i;

    /* renamed from: j */
    private String f111110j;

    /* renamed from: k */
    private String f111111k;

    /* renamed from: l */
    private String f111112l;

    /* renamed from: m */
    private String f111113m;

    /* renamed from: a */
    public String m118393a() {
        return this.f111101a;
    }

    /* renamed from: b */
    public int m118397b() {
        return this.f111102b;
    }

    /* renamed from: c */
    public double m118400c() {
        return this.f111103c;
    }

    /* renamed from: d */
    public double m118402d() {
        return this.f111104d;
    }

    /* renamed from: e */
    public String m118404e() {
        return this.f111105e;
    }

    /* renamed from: f */
    public String m118406f() {
        return this.f111106f;
    }

    /* renamed from: g */
    public String m118408g() {
        return this.f111107g;
    }

    /* renamed from: h */
    public String m118410h() {
        return this.f111108h;
    }

    /* renamed from: i */
    public String m118412i() {
        return this.f111109i;
    }

    /* renamed from: j */
    public String m118414j() {
        return this.f111110j;
    }

    /* renamed from: a */
    public void m118396a(String str) {
        this.f111101a = str;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("ca", this.f111101a);
        jsonObject.addProperty(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT, Integer.valueOf(this.f111102b));
        jsonObject.addProperty("lt", Double.valueOf(this.f111103c));
        jsonObject.addProperty("lg", Double.valueOf(this.f111104d));
        jsonObject.addProperty("uid", this.f111105e);
        jsonObject.addProperty("did", this.f111106f);
        jsonObject.addProperty("manu", this.f111107g);
        jsonObject.addProperty("mamo", this.f111108h);
        jsonObject.addProperty("os", this.f111109i);
        jsonObject.addProperty("ov", this.f111110j);
        jsonObject.addProperty("agv", this.f111111k);
        jsonObject.addProperty(C37307a.f137775t, this.f111112l);
        jsonObject.addProperty("cid", this.f111113m);
        return jsonObject;
    }

    /* renamed from: b */
    public void m118398b(double d11) {
        this.f111104d = d11;
    }

    /* renamed from: c */
    public void m118401c(String str) {
        this.f111106f = str;
    }

    /* renamed from: d */
    public void m118403d(String str) {
        this.f111107g = str;
    }

    /* renamed from: e */
    public void m118405e(String str) {
        this.f111108h = str;
    }

    /* renamed from: f */
    public void m118407f(String str) {
        this.f111109i = str;
    }

    /* renamed from: g */
    public void m118409g(String str) {
        this.f111110j = str;
    }

    /* renamed from: h */
    public void m118411h(String str) {
        this.f111111k = str;
    }

    /* renamed from: i */
    public void m118413i(String str) {
        this.f111112l = str;
    }

    /* renamed from: j */
    public void m118415j(String str) {
        this.f111113m = str;
    }

    /* renamed from: k */
    public String m118416k() {
        return this.f111111k;
    }

    /* renamed from: l */
    public String m118417l() {
        return this.f111112l;
    }

    /* renamed from: m */
    public String m118418m() {
        return this.f111113m;
    }

    /* renamed from: a */
    public void m118395a(int i11) {
        this.f111102b = i11;
    }

    /* renamed from: b */
    public void m118399b(String str) {
        this.f111105e = str;
    }

    /* renamed from: a */
    public void m118394a(double d11) {
        this.f111103c = d11;
    }

    /* renamed from: a */
    public C29408d m118392a(C29705p c29705p, DeviceInformation deviceInformation) {
        if (c29705p == null) {
            return this;
        }
        this.f111101a = c29705p.m119897aw();
        this.f111102b = c29705p.m119898ax();
        this.f111103c = (float) c29705p.m119967r().m119985a();
        this.f111104d = (float) c29705p.m119967r().m119987b();
        this.f111105e = c29705p.m119974u();
        this.f111112l = C29330b.m118055a(PrivacyDataType.PrivacyDataAppVersion);
        this.f111111k = deviceInformation.getAgentVersion();
        this.f111107g = deviceInformation.getManufacturer();
        this.f111108h = deviceInformation.getModel();
        this.f111109i = deviceInformation.getOsName();
        this.f111110j = deviceInformation.getOsVersion();
        this.f111113m = NBSAgent.getApplicationInformation().getChannelId();
        this.f111106f = c29705p.m119843U();
        return this;
    }
}
