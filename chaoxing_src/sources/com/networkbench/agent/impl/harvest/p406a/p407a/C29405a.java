package com.networkbench.agent.impl.harvest.p406a.p407a;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.PrivacyDataType;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.DeviceInformation;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.p400f.C29330b;
import com.networkbench.agent.impl.session.SpanFormat;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonObject;
import com.umeng.analytics.pro.C30777bt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.a.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29405a extends HarvestableObject implements SpanFormat {

    /* renamed from: a */
    private String f111074a;

    /* renamed from: b */
    private int f111075b;

    /* renamed from: c */
    private String f111076c;

    /* renamed from: d */
    private float f111077d;

    /* renamed from: e */
    private float f111078e;

    /* renamed from: f */
    private String f111079f;

    /* renamed from: g */
    private String f111080g;

    /* renamed from: h */
    private int f111081h;

    /* renamed from: i */
    private String f111082i;

    /* renamed from: j */
    private String f111083j;

    /* renamed from: k */
    private String f111084k;

    /* renamed from: l */
    private String f111085l;

    /* renamed from: m */
    private String f111086m;

    /* renamed from: n */
    private String f111087n;

    /* renamed from: o */
    private String f111088o;

    /* renamed from: p */
    private String f111089p;

    /* renamed from: q */
    private String f111090q;

    /* renamed from: r */
    private String f111091r;

    /* renamed from: s */
    private String f111092s;

    public C29405a() {
    }

    /* renamed from: a */
    public String m118348a() {
        return this.f111074a;
    }

    /* renamed from: b */
    public int m118353b() {
        return this.f111075b;
    }

    /* renamed from: c */
    public String m118357c() {
        return this.f111076c;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public boolean checkData() {
        return false;
    }

    /* renamed from: d */
    public float m118359d() {
        return this.f111077d;
    }

    /* renamed from: e */
    public float m118361e() {
        return this.f111078e;
    }

    /* renamed from: f */
    public String m118363f() {
        return this.f111079f;
    }

    /* renamed from: g */
    public String m118365g() {
        return this.f111080g;
    }

    /* renamed from: h */
    public int m118367h() {
        return this.f111081h;
    }

    /* renamed from: i */
    public String m118369i() {
        return this.f111082i;
    }

    public C29405a(String str, int i11, String str2, float f11, float f12, String str3, String str4, int i12, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.f111074a = str;
        this.f111075b = i11;
        this.f111076c = str2;
        this.f111077d = f11;
        this.f111078e = f12;
        this.f111079f = str3;
        this.f111080g = str4;
        this.f111081h = i12;
        this.f111082i = str5;
        this.f111083j = str6;
        this.f111084k = str7;
        this.f111085l = str8;
        this.f111086m = str9;
        this.f111087n = str10;
        this.f111088o = str11;
        this.f111089p = str12;
    }

    /* renamed from: a */
    public void m118352a(String str) {
        this.f111074a = str;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("carrier", this.f111074a);
        jsonObject.addProperty("connect_type", Integer.valueOf(this.f111075b));
        jsonObject.addProperty(C30777bt.f117943T, this.f111076c);
        jsonObject.addProperty("latitude", Float.valueOf(this.f111077d));
        jsonObject.addProperty("longitude", Float.valueOf(this.f111078e));
        jsonObject.addProperty("user_id", this.f111079f);
        jsonObject.addProperty("device_id", this.f111080g);
        jsonObject.addProperty(C30777bt.f117985ai, Integer.valueOf(this.f111081h));
        jsonObject.addProperty("device_text", this.f111082i);
        jsonObject.addProperty("manufacturer", this.f111083j);
        jsonObject.addProperty("manufacturer_model", this.f111084k);
        jsonObject.addProperty("os_name", this.f111085l);
        jsonObject.addProperty("os_version", this.f111086m);
        jsonObject.addProperty("agent_version", this.f111087n);
        jsonObject.addProperty("app_version", this.f111088o);
        jsonObject.addProperty("channel_name", this.f111089p);
        jsonObject.addProperty("cpu_model", this.f111091r);
        jsonObject.addProperty("cpu_arch", this.f111090q);
        jsonObject.addProperty("process_name", this.f111092s);
        return jsonObject;
    }

    /* renamed from: b */
    public void m118356b(String str) {
        this.f111076c = str;
    }

    /* renamed from: c */
    public void m118358c(String str) {
        this.f111079f = str;
    }

    /* renamed from: d */
    public void m118360d(String str) {
        this.f111080g = str;
    }

    /* renamed from: e */
    public void m118362e(String str) {
        this.f111082i = str;
    }

    /* renamed from: f */
    public void m118364f(String str) {
        this.f111083j = str;
    }

    /* renamed from: g */
    public void m118366g(String str) {
        this.f111084k = str;
    }

    /* renamed from: h */
    public void m118368h(String str) {
        this.f111085l = str;
    }

    /* renamed from: i */
    public void m118370i(String str) {
        this.f111086m = str;
    }

    /* renamed from: j */
    public String m118371j() {
        return this.f111083j;
    }

    /* renamed from: k */
    public String m118372k() {
        return this.f111084k;
    }

    /* renamed from: l */
    public String m118373l() {
        return this.f111085l;
    }

    /* renamed from: m */
    public String m118374m() {
        return this.f111086m;
    }

    /* renamed from: n */
    public String m118375n() {
        return this.f111087n;
    }

    /* renamed from: a */
    public void m118350a(int i11) {
        this.f111075b = i11;
    }

    /* renamed from: b */
    public void m118354b(float f11) {
        this.f111078e = f11;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public String formatInfo() {
        return "common" + asJsonObject().toString() + "\n";
    }

    /* renamed from: a */
    public void m118349a(float f11) {
        this.f111077d = f11;
    }

    /* renamed from: b */
    public void m118355b(int i11) {
        this.f111081h = i11;
    }

    /* renamed from: a */
    public void m118351a(C29705p c29705p, DeviceInformation deviceInformation) {
        if (c29705p == null) {
            return;
        }
        this.f111074a = c29705p.m119897aw();
        this.f111075b = c29705p.m119898ax();
        this.f111076c = c29705p.m119896av();
        this.f111077d = (float) c29705p.m119967r().m119985a();
        this.f111078e = (float) c29705p.m119967r().m119987b();
        this.f111079f = c29705p.m119974u();
        this.f111080g = c29705p.m119843U();
        this.f111081h = 0;
        this.f111082i = "";
        this.f111083j = deviceInformation.getManufacturer();
        this.f111084k = deviceInformation.getModel();
        this.f111085l = deviceInformation.getOsName();
        this.f111086m = deviceInformation.getOsVersion();
        this.f111087n = deviceInformation.getAgentVersion();
        this.f111088o = C29330b.m118055a(PrivacyDataType.PrivacyDataAppVersion);
        this.f111089p = NBSAgent.getApplicationInformation().getChannelId();
        this.f111090q = deviceInformation.getCpuArch();
        this.f111091r = deviceInformation.getCpuModel();
        this.f111092s = ConfigurationName.processName;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public void reset() {
    }
}
