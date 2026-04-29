package com.networkbench.agent.impl.webview.p432b;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29723c extends HarvestableArray {

    /* renamed from: a */
    protected int f112393a;

    /* renamed from: b */
    protected String f112394b;

    /* renamed from: c */
    protected String f112395c;

    /* renamed from: d */
    protected int f112396d;

    /* renamed from: e */
    protected int f112397e;

    /* renamed from: f */
    protected String f112398f;

    /* renamed from: g */
    protected String f112399g;

    /* renamed from: h */
    protected int f112400h;

    /* renamed from: i */
    protected int f112401i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.webview.b.c$a */
    public static class a {

        /* renamed from: b */
        private String f112403b = "";

        /* renamed from: c */
        private String f112404c = "";

        /* renamed from: d */
        private int f112405d = 0;

        /* renamed from: e */
        private int f112406e = 0;

        /* renamed from: f */
        private String f112407f = "";

        /* renamed from: g */
        private String f112408g = "";

        /* renamed from: h */
        private int f112409h = 0;

        /* renamed from: i */
        private int f112410i = 0;

        /* renamed from: a */
        private int f112402a = 0;

        /* renamed from: a */
        public a m120158a(int i11) {
            this.f112402a = i11;
            return this;
        }

        /* renamed from: b */
        public a m120162b(String str) {
            if (str == null) {
                str = "";
            }
            this.f112404c = str;
            return this;
        }

        /* renamed from: c */
        public a m120163c(int i11) {
            this.f112406e = i11;
            return this;
        }

        /* renamed from: d */
        public a m120166d(String str) {
            if (str == null) {
                str = "";
            }
            this.f112408g = str;
            return this;
        }

        /* renamed from: e */
        public a m120167e(int i11) {
            this.f112410i = i11;
            return this;
        }

        /* renamed from: a */
        public a m120159a(String str) {
            if (str == null) {
                str = "";
            }
            this.f112403b = str;
            return this;
        }

        /* renamed from: c */
        public a m120164c(String str) {
            if (str == null) {
                str = "";
            }
            this.f112407f = str;
            return this;
        }

        /* renamed from: b */
        public a m120161b(int i11) {
            this.f112405d = i11;
            return this;
        }

        /* renamed from: d */
        public a m120165d(int i11) {
            this.f112409h = i11;
            return this;
        }

        /* renamed from: a */
        public C29723c m120160a() {
            return new C29723c(this);
        }
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112393a)));
        jsonArray.add(new JsonPrimitive(this.f112394b));
        jsonArray.add(new JsonPrimitive(this.f112395c));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112396d)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112397e)));
        jsonArray.add(new JsonPrimitive(this.f112398f));
        jsonArray.add(new JsonPrimitive(this.f112399g));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112400h)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112401i)));
        return jsonArray;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("errorTypeName:" + this.f112394b + ", errorMessage:" + this.f112395c + ", lineOfError:" + this.f112396d + ", columnOfError:" + this.f112397e + ", filenameOfError:" + this.f112398f + ", stack:" + this.f112399g + ", jsErrorCount:" + this.f112400h + ", isFirstJsError:" + this.f112401i + ", offsetTimeStamp:" + this.f112393a);
        return sb2.toString();
    }

    public C29723c(a aVar) {
        this.f112394b = aVar.f112403b;
        this.f112395c = aVar.f112404c;
        this.f112396d = aVar.f112405d;
        this.f112397e = aVar.f112406e;
        this.f112398f = aVar.f112407f;
        this.f112399g = aVar.f112408g;
        this.f112400h = aVar.f112409h;
        this.f112401i = aVar.f112410i;
        this.f112393a = aVar.f112402a;
    }
}
