package com.networkbench.agent.impl.webview;

import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29716a extends AbstractC29720b {

    /* renamed from: d */
    private int f112369d;

    /* renamed from: e */
    private int f112370e;

    /* renamed from: f */
    private int f112371f;

    /* renamed from: g */
    private long f112372g;

    /* renamed from: h */
    private long f112373h;

    /* renamed from: i */
    private String f112374i;

    /* renamed from: j */
    private Long f112375j;

    /* renamed from: k */
    private HttpLibType f112376k = HttpLibType.WebviewAJAX;

    /* renamed from: a */
    public HttpLibType m120102a() {
        return this.f112376k;
    }

    /* renamed from: b */
    public void m120109b(int i11) {
        this.f112370e = i11;
    }

    /* renamed from: c */
    public void m120112c(int i11) {
        this.f112371f = i11;
    }

    /* renamed from: a */
    public void m120105a(HttpLibType httpLibType) {
        this.f112376k = httpLibType;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive("ajax need not ot turn json"));
        return jsonArray;
    }

    /* renamed from: b */
    public void m120110b(long j11) {
        this.f112373h = j11;
    }

    /* renamed from: c */
    public int m120111c() {
        return this.f112369d;
    }

    /* renamed from: d */
    public int m120113d() {
        return this.f112370e;
    }

    /* renamed from: e */
    public int m120114e() {
        return this.f112371f;
    }

    /* renamed from: f */
    public long m120115f() {
        return this.f112372g;
    }

    /* renamed from: g */
    public long m120116g() {
        return this.f112373h;
    }

    /* renamed from: h */
    public String m120117h() {
        return this.f112374i;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("url:" + this.f112384a);
        sb2.append(" time:" + this.f112375j);
        sb2.append(" statusCode:" + this.f112370e);
        sb2.append(" errorCode:" + this.f112371f);
        sb2.append(" byteSent:" + this.f112372g);
        sb2.append(" bytesRecieved:" + this.f112373h);
        sb2.append(" appData:" + this.f112374i);
        sb2.append(" requestMethod:" + this.f112386c.ordinal());
        return sb2.toString();
    }

    /* renamed from: a */
    public void m120103a(int i11) {
        this.f112369d = i11;
    }

    /* renamed from: b */
    public Long m120108b() {
        return this.f112375j;
    }

    /* renamed from: a */
    public void m120104a(long j11) {
        this.f112372g = j11;
    }

    /* renamed from: a */
    public void m120107a(String str) {
        this.f112374i = str;
    }

    /* renamed from: a */
    public void m120106a(Long l11) {
        this.f112375j = l11;
    }
}
