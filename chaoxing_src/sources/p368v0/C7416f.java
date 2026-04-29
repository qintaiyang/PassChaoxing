package p368v0;

import com.alibaba.fastjson.serializer.C3258y;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7416f {

    /* renamed from: a */
    public List<a> f23082a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: v0.f$a */
    public class a extends C3258y {
        public a() {
            super(new String[0]);
        }

        /* renamed from: p */
        public a m24846p(String... strArr) {
            for (String str : strArr) {
                m6620l().add(str);
            }
            return this;
        }

        /* renamed from: q */
        public a m24847q(String... strArr) {
            for (String str : strArr) {
                m6621m().add(str);
            }
            return this;
        }

        public a(String... strArr) {
            super(strArr);
        }

        public a(Class<?> cls, String... strArr) {
            super(cls, strArr);
        }
    }

    /* renamed from: a */
    public a m24840a() {
        a aVar = new a();
        this.f23082a.add(aVar);
        return aVar;
    }

    /* renamed from: b */
    public a m24841b(Class<?> cls, String... strArr) {
        a aVar = new a(cls, strArr);
        this.f23082a.add(aVar);
        return aVar;
    }

    /* renamed from: c */
    public a m24842c(String... strArr) {
        a aVar = new a(strArr);
        this.f23082a.add(aVar);
        return aVar;
    }

    /* renamed from: d */
    public List<a> m24843d() {
        return this.f23082a;
    }

    /* renamed from: e */
    public void m24844e(List<a> list) {
        this.f23082a = list;
    }

    /* renamed from: f */
    public a[] m24845f() {
        return (a[]) this.f23082a.toArray(new a[0]);
    }
}
