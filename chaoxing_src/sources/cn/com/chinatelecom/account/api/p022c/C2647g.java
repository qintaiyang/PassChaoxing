package cn.com.chinatelecom.account.api.p022c;

import android.net.Network;
import java.util.Map;

/* renamed from: cn.com.chinatelecom.account.api.c.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2647g {

    /* renamed from: a */
    public Network f2166a;

    /* renamed from: b */
    public int f2167b;

    /* renamed from: c */
    public String f2168c;

    /* renamed from: d */
    public String f2169d;

    /* renamed from: e */
    public boolean f2170e;

    /* renamed from: f */
    public boolean f2171f;

    /* renamed from: g */
    public String f2172g;

    /* renamed from: h */
    public String f2173h;

    /* renamed from: i */
    public Map<String, String> f2174i;

    /* renamed from: j */
    private int f2175j;

    /* renamed from: k */
    private int f2176k;

    /* renamed from: cn.com.chinatelecom.account.api.c.g$a */
    public static class a {

        /* renamed from: a */
        private int f2177a;

        /* renamed from: b */
        private int f2178b;

        /* renamed from: c */
        private Network f2179c;

        /* renamed from: d */
        private int f2180d;

        /* renamed from: e */
        private String f2181e;

        /* renamed from: f */
        private String f2182f;

        /* renamed from: g */
        private boolean f2183g;

        /* renamed from: h */
        private boolean f2184h;

        /* renamed from: i */
        private String f2185i;

        /* renamed from: j */
        private String f2186j;

        /* renamed from: k */
        private Map<String, String> f2187k;

        /* renamed from: a */
        public a m2162a(int i2) {
            this.f2177a = i2;
            return this;
        }

        /* renamed from: b */
        public a m2168b(int i2) {
            this.f2178b = i2;
            return this;
        }

        /* renamed from: a */
        public a m2163a(Network network) {
            this.f2179c = network;
            return this;
        }

        /* renamed from: b */
        public a m2169b(String str) {
            this.f2182f = str;
            return this;
        }

        /* renamed from: a */
        public a m2164a(String str) {
            this.f2181e = str;
            return this;
        }

        /* renamed from: a */
        public a m2165a(boolean z) {
            this.f2183g = z;
            return this;
        }

        /* renamed from: a */
        public a m2166a(boolean z, String str, String str2) {
            this.f2184h = z;
            this.f2185i = str;
            this.f2186j = str2;
            return this;
        }

        /* renamed from: a */
        public C2647g m2167a() {
            return new C2647g(this);
        }
    }

    /* renamed from: a */
    public int m2149a() {
        int i2 = this.f2175j;
        if (i2 > 0) {
            return i2;
        }
        return 3000;
    }

    /* renamed from: b */
    public int m2150b() {
        int i2 = this.f2176k;
        if (i2 > 0) {
            return i2;
        }
        return 3000;
    }

    public C2647g(a aVar) {
        this.f2175j = aVar.f2177a;
        this.f2176k = aVar.f2178b;
        this.f2166a = aVar.f2179c;
        this.f2167b = aVar.f2180d;
        this.f2168c = aVar.f2181e;
        this.f2169d = aVar.f2182f;
        this.f2170e = aVar.f2183g;
        this.f2171f = aVar.f2184h;
        this.f2172g = aVar.f2185i;
        this.f2173h = aVar.f2186j;
        this.f2174i = aVar.f2187k;
    }
}
