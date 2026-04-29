package cn.com.chinatelecom.account.api.p070c;

import android.net.Network;
import java.util.Map;

/* renamed from: cn.com.chinatelecom.account.api.c.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3243g {

    /* renamed from: a */
    public Network f4109a;

    /* renamed from: b */
    public int f4110b;

    /* renamed from: c */
    public String f4111c;

    /* renamed from: d */
    public String f4112d;

    /* renamed from: e */
    public boolean f4113e;

    /* renamed from: f */
    public boolean f4114f;

    /* renamed from: g */
    public String f4115g;

    /* renamed from: h */
    public String f4116h;

    /* renamed from: i */
    public Map<String, String> f4117i;

    /* renamed from: j */
    private int f4118j;

    /* renamed from: k */
    private int f4119k;

    /* renamed from: cn.com.chinatelecom.account.api.c.g$a */
    public static class a {

        /* renamed from: a */
        private int f4120a;

        /* renamed from: b */
        private int f4121b;

        /* renamed from: c */
        private Network f4122c;

        /* renamed from: d */
        private int f4123d;

        /* renamed from: e */
        private String f4124e;

        /* renamed from: f */
        private String f4125f;

        /* renamed from: g */
        private boolean f4126g;

        /* renamed from: h */
        private boolean f4127h;

        /* renamed from: i */
        private String f4128i;

        /* renamed from: j */
        private String f4129j;

        /* renamed from: k */
        private Map<String, String> f4130k;

        /* renamed from: a */
        public a m5758a(int i11) {
            this.f4120a = i11;
            return this;
        }

        /* renamed from: b */
        public a m5764b(int i11) {
            this.f4121b = i11;
            return this;
        }

        /* renamed from: a */
        public a m5759a(Network network) {
            this.f4122c = network;
            return this;
        }

        /* renamed from: b */
        public a m5765b(String str) {
            this.f4125f = str;
            return this;
        }

        /* renamed from: a */
        public a m5760a(String str) {
            this.f4124e = str;
            return this;
        }

        /* renamed from: a */
        public a m5761a(boolean z11) {
            this.f4126g = z11;
            return this;
        }

        /* renamed from: a */
        public a m5762a(boolean z11, String str, String str2) {
            this.f4127h = z11;
            this.f4128i = str;
            this.f4129j = str2;
            return this;
        }

        /* renamed from: a */
        public C3243g m5763a() {
            return new C3243g(this);
        }
    }

    /* renamed from: a */
    public int m5745a() {
        int i11 = this.f4118j;
        if (i11 > 0) {
            return i11;
        }
        return 3000;
    }

    /* renamed from: b */
    public int m5746b() {
        int i11 = this.f4119k;
        if (i11 > 0) {
            return i11;
        }
        return 3000;
    }

    public C3243g(a aVar) {
        this.f4118j = aVar.f4120a;
        this.f4119k = aVar.f4121b;
        this.f4109a = aVar.f4122c;
        this.f4110b = aVar.f4123d;
        this.f4111c = aVar.f4124e;
        this.f4112d = aVar.f4125f;
        this.f4113e = aVar.f4126g;
        this.f4114f = aVar.f4127h;
        this.f4115g = aVar.f4128i;
        this.f4116h = aVar.f4129j;
        this.f4117i = aVar.f4130k;
    }
}
