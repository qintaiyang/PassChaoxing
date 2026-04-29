package com.networkbench.agent.impl.crash.p389a;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.crash.C29227g;
import com.networkbench.agent.impl.crash.NBSErrorEventType;
import com.networkbench.agent.impl.data.AnomalousData;
import com.networkbench.agent.impl.data.C29250a;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.Gson;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonElement;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29218d extends HarvestableObject {

    /* renamed from: a */
    static final int f110172a = 2;

    /* renamed from: b */
    static int f110173b = 1024;

    /* renamed from: c */
    static int f110174c = 100;

    /* renamed from: d */
    public int f110175d;

    /* renamed from: e */
    private long f110176e;

    /* renamed from: f */
    private String f110177f;

    /* renamed from: g */
    private Map f110178g;

    /* renamed from: h */
    private String f110179h;

    /* renamed from: i */
    private JsonArray f110180i;

    /* renamed from: j */
    private String f110181j;

    /* renamed from: k */
    private JsonArray f110182k;

    /* renamed from: l */
    private int f110183l;

    /* renamed from: m */
    private long f110184m;

    /* renamed from: n */
    private String f110185n;

    /* renamed from: o */
    private String f110186o;

    /* renamed from: p */
    private String f110187p;

    /* renamed from: q */
    private long f110188q;

    /* renamed from: r */
    private int f110189r;

    /* renamed from: s */
    private JsonArray f110190s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.crash.a.d$a */
    public static class a {

        /* renamed from: i */
        private int f110199i;

        /* renamed from: j */
        private String f110200j;

        /* renamed from: b */
        private String f110192b = "";

        /* renamed from: c */
        private JsonArray f110193c = new JsonArray();

        /* renamed from: d */
        private String f110194d = "";

        /* renamed from: e */
        private int f110195e = 0;

        /* renamed from: g */
        private long f110197g = Thread.currentThread().getId();

        /* renamed from: h */
        private String f110198h = Thread.currentThread().getName();

        /* renamed from: a */
        int f110191a = C29682ag.m119599a().nextInt(10000);

        /* renamed from: f */
        private JsonArray f110196f = new JsonArray();

        /* renamed from: a */
        public a m117287a(Throwable th2) {
            if (th2 != null) {
                try {
                    JsonArray jsonArray = new JsonArray();
                    jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110197g)));
                    String str = this.f110198h;
                    if (str == null) {
                        str = "";
                    }
                    jsonArray.add(new JsonPrimitive(str));
                    jsonArray.add(new JsonPrimitive(C29682ag.m119595a(C29218d.f110174c, th2).toString()));
                    this.f110193c.add(jsonArray);
                } catch (Throwable unused) {
                }
            }
            return this;
        }

        /* renamed from: b */
        public a m117291b(int i11) {
            this.f110195e = i11;
            return this;
        }

        /* renamed from: c */
        private JsonObject m117281c() {
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("error", new JsonPrimitive(ConfigurationName.META_ERROR_DEFAULT_VALUE));
            return jsonObject;
        }

        /* renamed from: b */
        public a m117290b() {
            this.f110200j = C29705p.m119822v().m119912d(System.currentTimeMillis());
            C29227g.m117360a().m117370a(NBSErrorEventType.customError, this.f110200j);
            return this;
        }

        /* renamed from: b */
        public a m117292b(JsonArray jsonArray) {
            this.f110196f = jsonArray;
            return this;
        }

        /* renamed from: a */
        public a m117284a(JsonArray jsonArray) {
            this.f110193c = jsonArray;
            return this;
        }

        /* renamed from: a */
        public a m117282a(int i11) {
            this.f110199i = i11;
            return this;
        }

        /* renamed from: a */
        public a m117286a(String str, String str2) {
            if (str != null) {
                try {
                    JsonArray jsonArray = new JsonArray();
                    jsonArray.add(new JsonPrimitive((Number) 0));
                    if (str2 == null) {
                        str2 = "";
                    }
                    jsonArray.add(new JsonPrimitive(str2));
                    jsonArray.add(new JsonPrimitive(str));
                    this.f110193c.add(jsonArray);
                } catch (Throwable unused) {
                }
            }
            return this;
        }

        /* renamed from: a */
        public a m117285a(String str) {
            if (str == null) {
                return this;
            }
            int length = str.length();
            int i11 = C29218d.f110173b;
            if (length > i11) {
                this.f110192b = str.substring(0, i11);
                return this;
            }
            this.f110192b = str;
            return this;
        }

        /* renamed from: a */
        public a m117288a(Map<String, Object> map) {
            if (map != null) {
                String string = C29218d.m117276a(map).toString();
                this.f110194d = string;
                if (string.length() > ConfigurationName.MAX_METADATA_LENGTH) {
                    this.f110194d = m117281c().toString();
                }
            }
            return this;
        }

        /* renamed from: a */
        public C29218d m117289a() {
            return new C29218d(this.f110192b, this.f110193c, this.f110194d, this.f110195e, this.f110199i, this.f110191a, this.f110200j, C29705p.m119822v().m119922f(), this.f110196f);
        }

        /* renamed from: a */
        public a m117283a(AnomalousData anomalousData) {
            this.f110192b += "_" + anomalousData.type + anomalousData.getThrowable();
            this.f110197g = anomalousData.getThreadId();
            this.f110198h = anomalousData.getThreadName();
            this.f110196f = anomalousData.getImageUuid();
            m117284a(anomalousData.getAllStacktrace());
            m117288a((Map<String, Object>) null);
            m117291b(2);
            m117290b();
            return this;
        }
    }

    /* renamed from: a */
    public JsonArray m117277a() {
        return this.f110180i;
    }

    private C29218d(String str, JsonArray jsonArray, String str2, int i11, int i12, int i13, String str3, Map map, JsonArray jsonArray2) {
        this.f110182k = new JsonArray();
        this.f110189r = 2;
        this.f110190s = new JsonArray();
        this.f110177f = NBSBitmapBeansControl.getInstance().getSessionId();
        this.f110179h = str;
        this.f110180i = jsonArray;
        this.f110181j = str2;
        this.f110188q = System.currentTimeMillis();
        this.f110183l = i11;
        this.f110189r = i12;
        this.f110185n = NBSAgent.getBuildId();
        this.f110186o = C29682ag.m119587a(C29705p.m119822v().m119833K(), false);
        m117279c();
        this.f110175d = i13;
        this.f110187p = str3;
        this.f110178g = map;
        this.f110190s = jsonArray2;
        this.f110176e = System.currentTimeMillis();
    }

    /* renamed from: a */
    public static JsonElement m117276a(Map<String, Object> map) {
        return new Gson().toJsonTree(map);
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        if (this.f110184m <= 0) {
            jsonObject.add("timestamp", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119921f(TimeUnit.SECONDS.convert(this.f110188q, TimeUnit.MILLISECONDS)))));
        } else {
            jsonObject.add("timestamp", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119921f(this.f110184m))));
        }
        jsonObject.add("type", new JsonPrimitive((Number) Integer.valueOf(this.f110183l)));
        jsonObject.add("platform", new JsonPrimitive((Number) Integer.valueOf(this.f110189r)));
        jsonObject.add("msg", new JsonPrimitive(this.f110179h));
        jsonObject.add("stack", this.f110180i);
        jsonObject.add("image", this.f110190s);
        jsonObject.add(MapBundleKey.MapObjKey.OBJ_BID, new JsonPrimitive(this.f110185n));
        if (C29705p.m119822v().m119844V()) {
            jsonObject.add("obv", new JsonPrimitive(""));
        }
        jsonObject.add("meta", new JsonPrimitive(this.f110181j));
        if (C29705p.m119822v().m119844V()) {
            JsonArray jsonArray = this.f110182k;
            if (jsonArray == null) {
                jsonArray = new JsonArray();
            }
            jsonObject.add("trail", jsonArray);
            jsonObject.add("addit", new JsonPrimitive(this.f110186o));
            jsonObject.add("sruuid", new JsonPrimitive(this.f110187p));
            jsonObject.add("custom", new JsonPrimitive(new C29250a(C29705p.m119822v(), NBSBitmapBeansControl.getInstance().getSessionId(), this.f110176e).asJsonObject().toString()));
        }
        return jsonObject;
    }

    /* renamed from: b */
    public long m117278b() {
        return this.f110188q;
    }

    /* renamed from: d */
    public String m117280d() {
        return String.valueOf(this.f110175d) + String.valueOf(this.f110188q);
    }

    /* renamed from: c */
    public void m117279c() {
        this.f110182k = C29682ag.m119628c();
    }
}
