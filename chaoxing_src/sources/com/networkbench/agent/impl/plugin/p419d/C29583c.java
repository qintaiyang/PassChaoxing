package com.networkbench.agent.impl.plugin.p419d;

import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.d.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29583c {

    /* renamed from: a */
    public List<b> f111686a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.d.c$a */
    public static class a {

        /* renamed from: a */
        String f111687a;

        /* renamed from: b */
        public String f111688b;

        /* renamed from: c */
        String f111689c;

        /* renamed from: d */
        String f111690d;

        /* renamed from: e */
        String f111691e;

        /* renamed from: f */
        String f111692f;

        /* renamed from: g */
        String f111693g;

        /* renamed from: h */
        String f111694h;

        /* renamed from: i */
        String f111695i;

        /* renamed from: b */
        private double m118987b() {
            String str = this.f111689c;
            if (str == null || str.equals("")) {
                this.f111689c = "0";
            }
            return Math.round((Double.valueOf(this.f111689c).doubleValue() / 100.0d) * 1000.0d) / 1000.0d;
        }

        /* renamed from: a */
        public JsonArray m118990a() {
            JsonArray jsonArray = new JsonArray();
            jsonArray.add(new JsonPrimitive(m118986a(this.f111688b)));
            jsonArray.add(new JsonPrimitive((Number) Double.valueOf(m118987b())));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(m118989c(this.f111690d))));
            jsonArray.add(new JsonPrimitive((Number) Double.valueOf(m118988b(this.f111691e))));
            jsonArray.add(new JsonPrimitive((Number) Double.valueOf(m118988b(this.f111692f))));
            jsonArray.add(new JsonPrimitive((Number) Double.valueOf(m118988b(this.f111693g))));
            jsonArray.add(new JsonPrimitive((Number) Double.valueOf(m118988b(this.f111694h))));
            jsonArray.add(new JsonPrimitive((Number) Double.valueOf(m118988b(this.f111695i))));
            return jsonArray;
        }

        /* renamed from: c */
        private int m118989c(String str) {
            if (str == null || str.equals("")) {
                str = "0";
            }
            return Integer.valueOf(str).intValue();
        }

        public String toString() {
            return "Router{host='" + this.f111687a + "', ip='" + this.f111688b + "', loss='" + this.f111689c + "', snt='" + this.f111690d + "', last='" + this.f111691e + "', avg='" + this.f111692f + "', best='" + this.f111693g + "', worst='" + this.f111694h + "', stDev='" + this.f111695i + "'}";
        }

        /* renamed from: b */
        private double m118988b(String str) {
            if (str == null || str.equals("")) {
                str = "0";
            }
            return Math.round(Double.valueOf(str).doubleValue() * 10.0d) / 10.0d;
        }

        /* renamed from: a */
        private String m118986a(String str) {
            return (str == null || str.equals("")) ? "*" : str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.d.c$b */
    public static class b {

        /* renamed from: a */
        public String f111696a;

        /* renamed from: b */
        public String f111697b;

        /* renamed from: d */
        boolean f111699d;

        /* renamed from: e */
        public String f111700e = "";

        /* renamed from: c */
        public List<a> f111698c = new ArrayList();

        public String toString() {
            return "TraceResult{ip='" + this.f111696a + "', hostName='" + this.f111697b + "', routers=" + this.f111698c + ", result=" + this.f111699d + '}';
        }
    }

    public C29583c() {
        this.f111686a = new ArrayList();
        this.f111686a = new ArrayList();
    }
}
