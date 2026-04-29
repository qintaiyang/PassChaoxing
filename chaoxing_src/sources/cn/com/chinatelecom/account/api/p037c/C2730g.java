package cn.com.chinatelecom.account.api.p037c;

import android.net.Network;
import java.util.Map;

/* renamed from: cn.com.chinatelecom.account.api.c.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2730g {

    /* renamed from: a */
    public Network f2408a;

    /* renamed from: b */
    public int f2409b;

    /* renamed from: c */
    public String f2410c;

    /* renamed from: d */
    public String f2411d;

    /* renamed from: e */
    public boolean f2412e;

    /* renamed from: f */
    public boolean f2413f;

    /* renamed from: g */
    public String f2414g;

    /* renamed from: h */
    public String f2415h;

    /* renamed from: i */
    public Map<String, String> f2416i;

    /* renamed from: j */
    private int f2417j;

    /* renamed from: k */
    private int f2418k;

    /* renamed from: cn.com.chinatelecom.account.api.c.g$a */
    public static class a {

        /* renamed from: a */
        private int f2419a;

        /* renamed from: b */
        private int f2420b;

        /* renamed from: c */
        private Network f2421c;

        /* renamed from: d */
        private int f2422d;

        /* renamed from: e */
        private String f2423e;

        /* renamed from: f */
        private String f2424f;

        /* renamed from: g */
        private boolean f2425g;

        /* renamed from: h */
        private boolean f2426h;

        /* renamed from: i */
        private String f2427i;

        /* renamed from: j */
        private String f2428j;

        /* renamed from: k */
        private Map<String, String> f2429k;

        /* renamed from: a */
        public a m2467a(int i9) {
            this.f2419a = i9;
            return this;
        }

        /* renamed from: b */
        public a m2473b(int i9) {
            this.f2420b = i9;
            return this;
        }

        /* renamed from: a */
        public a m2468a(Network network) {
            this.f2421c = network;
            return this;
        }

        /* renamed from: b */
        public a m2474b(String str) {
            this.f2424f = str;
            return this;
        }

        /* renamed from: a */
        public a m2469a(String str) {
            this.f2423e = str;
            return this;
        }

        /* renamed from: a */
        public a m2470a(boolean z9) {
            this.f2425g = z9;
            return this;
        }

        /* renamed from: a */
        public a m2471a(boolean z9, String str, String str2) {
            this.f2426h = z9;
            this.f2427i = str;
            this.f2428j = str2;
            return this;
        }

        /* renamed from: a */
        public C2730g m2472a() {
            return new C2730g(this);
        }
    }

    /* renamed from: a */
    public int m2454a() {
        int i9 = this.f2417j;
        if (i9 > 0) {
            return i9;
        }
        return 3000;
    }

    /* renamed from: b */
    public int m2455b() {
        int i9 = this.f2418k;
        if (i9 > 0) {
            return i9;
        }
        return 3000;
    }

    public C2730g(a aVar) {
        this.f2417j = aVar.f2419a;
        this.f2418k = aVar.f2420b;
        this.f2408a = aVar.f2421c;
        this.f2409b = aVar.f2422d;
        this.f2410c = aVar.f2423e;
        this.f2411d = aVar.f2424f;
        this.f2412e = aVar.f2425g;
        this.f2413f = aVar.f2426h;
        this.f2414g = aVar.f2427i;
        this.f2415h = aVar.f2428j;
        this.f2416i = aVar.f2429k;
    }
}
