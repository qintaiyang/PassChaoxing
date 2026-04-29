package cn.fly.verify;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;

/* renamed from: cn.fly.verify.aj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3050aj implements Serializable {

    /* renamed from: a */
    public a f4787a;

    /* renamed from: b */
    public a f4788b;

    /* renamed from: c */
    public a f4789c;

    /* renamed from: d */
    private Integer f4790d;

    /* renamed from: e */
    private Integer f4791e;

    /* renamed from: f */
    private Integer f4792f;

    /* renamed from: g */
    private String f4793g;

    /* renamed from: cn.fly.verify.aj$a */
    public static class a implements Serializable {

        /* renamed from: a */
        public int f4794a;

        /* renamed from: b */
        public String f4795b;

        /* renamed from: c */
        public String f4796c;

        /* renamed from: d */
        public int f4797d;

        /* renamed from: e */
        public Integer f4798e;

        /* renamed from: f */
        public String f4799f;

        /* renamed from: g */
        public String f4800g;

        /* renamed from: h */
        public int f4801h;

        /* renamed from: i */
        public int f4802i;

        /* renamed from: j */
        public int f4803j;

        /* renamed from: k */
        public int f4804k;

        /* renamed from: l */
        public int f4805l;

        /* renamed from: m */
        public ArrayList<String> f4806m;

        public a(int i9, String str, String str2, String str3, ArrayList<String> arrayList) {
            this.f4800g = "LphSZLqaUeFdyaQq";
            this.f4801h = 4000;
            this.f4802i = 4000;
            this.f4803j = 4000;
            this.f4804k = 0;
            this.f4805l = 0;
            this.f4794a = i9;
            this.f4795b = str;
            this.f4796c = str2;
            if (!TextUtils.isEmpty(str3)) {
                this.f4800g = str3;
            }
            this.f4806m = arrayList;
        }

        public a(int i9, String str, String str2, String str3, ArrayList<String> arrayList, int i10, int i11, int i12, int i13, Integer num, String str4, int i14, int i15) {
            this(i9, str, str2, str3, arrayList);
            this.f4802i = i10;
            this.f4801h = i11;
            this.f4803j = i12;
            this.f4797d = i13;
            if (num != null) {
                this.f4798e = num;
            }
            if (!TextUtils.isEmpty(str4)) {
                this.f4799f = str4;
            }
            this.f4804k = i14;
            this.f4805l = i15;
        }
    }

    /* renamed from: a */
    public a m5472a(int i9) {
        a aVar = this.f4787a;
        if (aVar != null && aVar.f4794a == i9) {
            return aVar;
        }
        a aVar2 = this.f4788b;
        if (aVar2 != null && aVar2.f4794a == i9) {
            return aVar2;
        }
        a aVar3 = this.f4789c;
        if (aVar3 == null || aVar3.f4794a != i9) {
            return null;
        }
        return aVar3;
    }

    /* renamed from: a */
    public void m5473a(Integer num) {
        this.f4790d = num;
    }

    /* renamed from: b */
    public void m5475b(Integer num) {
        this.f4791e = num;
    }

    /* renamed from: c */
    public void m5476c(Integer num) {
        this.f4792f = num;
    }

    public C3050aj(a aVar, a aVar2, a aVar3) {
        this.f4787a = aVar;
        this.f4788b = aVar2;
        this.f4789c = aVar3;
    }

    /* renamed from: a */
    public void m5474a(String str) {
        this.f4793g = str;
    }
}
