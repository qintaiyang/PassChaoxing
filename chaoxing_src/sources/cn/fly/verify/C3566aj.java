package cn.fly.verify;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;

/* renamed from: cn.fly.verify.aj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3566aj implements Serializable {

    /* renamed from: a */
    public a f6494a;

    /* renamed from: b */
    public a f6495b;

    /* renamed from: c */
    public a f6496c;

    /* renamed from: d */
    private Integer f6497d;

    /* renamed from: e */
    private Integer f6498e;

    /* renamed from: f */
    private Integer f6499f;

    /* renamed from: g */
    private String f6500g;

    /* renamed from: cn.fly.verify.aj$a */
    public static class a implements Serializable {

        /* renamed from: a */
        public int f6501a;

        /* renamed from: b */
        public String f6502b;

        /* renamed from: c */
        public String f6503c;

        /* renamed from: d */
        public int f6504d;

        /* renamed from: e */
        public Integer f6505e;

        /* renamed from: f */
        public String f6506f;

        /* renamed from: g */
        public String f6507g;

        /* renamed from: h */
        public int f6508h;

        /* renamed from: i */
        public int f6509i;

        /* renamed from: j */
        public int f6510j;

        /* renamed from: k */
        public int f6511k;

        /* renamed from: l */
        public int f6512l;

        /* renamed from: m */
        public ArrayList<String> f6513m;

        public a(int i11, String str, String str2, String str3, ArrayList<String> arrayList) {
            this.f6507g = "LphSZLqaUeFdyaQq";
            this.f6508h = 4000;
            this.f6509i = 4000;
            this.f6510j = 4000;
            this.f6511k = 0;
            this.f6512l = 0;
            this.f6501a = i11;
            this.f6502b = str;
            this.f6503c = str2;
            if (!TextUtils.isEmpty(str3)) {
                this.f6507g = str3;
            }
            this.f6513m = arrayList;
        }

        public a(int i11, String str, String str2, String str3, ArrayList<String> arrayList, int i12, int i13, int i14, int i15, Integer num, String str4, int i16, int i17) {
            this(i11, str, str2, str3, arrayList);
            this.f6509i = i12;
            this.f6508h = i13;
            this.f6510j = i14;
            this.f6504d = i15;
            if (num != null) {
                this.f6505e = num;
            }
            if (!TextUtils.isEmpty(str4)) {
                this.f6506f = str4;
            }
            this.f6511k = i16;
            this.f6512l = i17;
        }
    }

    /* renamed from: a */
    public a m8763a(int i11) {
        a aVar = this.f6494a;
        if (aVar != null && aVar.f6501a == i11) {
            return aVar;
        }
        a aVar2 = this.f6495b;
        if (aVar2 != null && aVar2.f6501a == i11) {
            return aVar2;
        }
        a aVar3 = this.f6496c;
        if (aVar3 == null || aVar3.f6501a != i11) {
            return null;
        }
        return aVar3;
    }

    /* renamed from: a */
    public void m8764a(Integer num) {
        this.f6497d = num;
    }

    /* renamed from: b */
    public void m8766b(Integer num) {
        this.f6498e = num;
    }

    /* renamed from: c */
    public void m8767c(Integer num) {
        this.f6499f = num;
    }

    public C3566aj(a aVar, a aVar2, a aVar3) {
        this.f6494a = aVar;
        this.f6495b = aVar2;
        this.f6496c = aVar3;
    }

    /* renamed from: a */
    public void m8765a(String str) {
        this.f6500g = str;
    }
}
