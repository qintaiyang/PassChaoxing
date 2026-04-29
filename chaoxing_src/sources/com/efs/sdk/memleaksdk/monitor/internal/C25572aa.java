package com.efs.sdk.memleaksdk.monitor.internal;

import com.vivo.push.PushClientConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25572aa {

    /* renamed from: a */
    public c f97359a = new c();

    /* renamed from: b */
    public List<b> f97360b = new ArrayList();

    /* renamed from: c */
    public List<a> f97361c = new ArrayList();

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.aa$a */
    public static class a {

        /* renamed from: a */
        public String f97362a;

        /* renamed from: b */
        public String f97363b;

        /* renamed from: c */
        public String f97364c;

        /* renamed from: a */
        public JSONObject m104448a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(PushClientConstants.TAG_CLASS_NAME, this.f97362a);
                jSONObject.put("instanceCount", this.f97363b);
                jSONObject.put("leakInstanceCount", this.f97364c);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.aa$b */
    public static class b {

        /* renamed from: a */
        public Integer f97365a;

        /* renamed from: b */
        public String f97366b;

        /* renamed from: c */
        public String f97367c;

        /* renamed from: d */
        public String f97368d;

        /* renamed from: e */
        public String f97369e;

        /* renamed from: f */
        public String f97370f;

        /* renamed from: g */
        public List<a> f97371g = new ArrayList();

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.aa$b$a */
        public static class a {

            /* renamed from: a */
            public String f97372a;
        }

        /* renamed from: a */
        public JSONObject m104449a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("instanceCount", this.f97365a);
                jSONObject.put("leakReason", this.f97366b);
                jSONObject.put("retainedSize", this.f97370f);
                jSONObject.put("gcRoot", this.f97367c);
                jSONObject.put(PushClientConstants.TAG_CLASS_NAME, this.f97368d);
                jSONObject.put("signature", this.f97369e);
                JSONArray jSONArray = new JSONArray();
                for (int size = this.f97371g.size() - 1; size > -1; size--) {
                    jSONArray.put(this.f97371g.get(size).f97372a);
                }
                jSONObject.put("referenceChain", jSONArray);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.aa$c */
    public static class c {

        /* renamed from: a */
        public String f97373a;

        /* renamed from: b */
        public String f97374b;

        /* renamed from: c */
        public List<String> f97375c = new ArrayList();

        /* renamed from: d */
        public List<String> f97376d = new ArrayList();

        /* renamed from: e */
        public String f97377e;

        /* renamed from: f */
        public String f97378f;

        /* renamed from: g */
        public String f97379g;

        /* renamed from: h */
        public String f97380h;

        /* renamed from: i */
        public String f97381i;

        /* renamed from: j */
        public String f97382j;

        /* renamed from: k */
        public String f97383k;

        /* renamed from: l */
        public String f97384l;

        /* renamed from: m */
        public String f97385m;

        /* renamed from: n */
        public String f97386n;

        /* renamed from: o */
        public String f97387o;

        /* renamed from: p */
        public String f97388p;

        /* renamed from: a */
        public JSONObject m104450a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("threadCount", this.f97373a);
                jSONObject.put("fdCount", this.f97374b);
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = this.f97375c.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("threadList", jSONArray);
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it2 = this.f97376d.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next());
                }
                jSONObject.put("fdList", jSONArray2);
                jSONObject.put("sdkInt", this.f97377e);
                jSONObject.put("manufacture", this.f97378f);
                jSONObject.put("buildModel", this.f97379g);
                jSONObject.put("appVersion", this.f97380h);
                jSONObject.put("currentPage", this.f97381i);
                jSONObject.put("usageSeconds", this.f97382j);
                jSONObject.put("nowTime", this.f97383k);
                jSONObject.put("dumpReason", this.f97384l);
                jSONObject.put("analysisReason", this.f97385m);
                jSONObject.put("sdkVersion", this.f97386n);
                jSONObject.put("filterInstanceTime", this.f97387o);
                jSONObject.put("findGCPathTime", this.f97388p);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: a */
    public boolean m104446a() {
        return !this.f97360b.isEmpty();
    }

    /* renamed from: b */
    public JSONObject m104447b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("runningInfo", this.f97359a.m104450a());
            JSONArray jSONArray = new JSONArray();
            Iterator<b> it = this.f97360b.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m104449a());
            }
            jSONObject.put("gcPaths", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator<a> it2 = this.f97361c.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next().m104448a());
            }
            jSONObject.put("classInfos", jSONArray2);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
