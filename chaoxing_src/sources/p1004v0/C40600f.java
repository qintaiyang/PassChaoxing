package p1004v0;

import com.alibaba.fastjson.serializer.C3783y;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40600f {

    /* renamed from: a */
    public List<a> f148112a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: v0.f$a */
    public class a extends C3783y {
        public a() {
            super(new String[0]);
        }

        /* renamed from: p */
        public a m165224p(String... strArr) {
            for (String str : strArr) {
                mo141l().add(str);
            }
            return this;
        }

        /* renamed from: q */
        public a m165225q(String... strArr) {
            for (String str : strArr) {
                mo142m().add(str);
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
    public a m165218a() {
        a aVar = new a();
        this.f148112a.add(aVar);
        return aVar;
    }

    /* renamed from: b */
    public a m165219b(Class<?> cls, String... strArr) {
        a aVar = new a(cls, strArr);
        this.f148112a.add(aVar);
        return aVar;
    }

    /* renamed from: c */
    public a m165220c(String... strArr) {
        a aVar = new a(strArr);
        this.f148112a.add(aVar);
        return aVar;
    }

    /* renamed from: d */
    public List<a> m165221d() {
        return this.f148112a;
    }

    /* renamed from: e */
    public void m165222e(List<a> list) {
        this.f148112a = list;
    }

    /* renamed from: f */
    public a[] m165223f() {
        return (a[]) this.f148112a.toArray(new a[0]);
    }
}
