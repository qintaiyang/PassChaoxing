package p807oa;

import androidx.annotation.NonNull;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: oa.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38123b {

    /* renamed from: a */
    public final String f140735a;

    /* renamed from: b */
    public final Object[][] f140736b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: oa.b$b */
    public static class b {

        /* renamed from: a */
        public String f140737a;

        /* renamed from: b */
        public List<Object[][]> f140738b = new ArrayList();

        /* renamed from: a */
        public b m156926a(@NonNull Object span) {
            return m156927b(span, 33);
        }

        /* renamed from: b */
        public b m156927b(@NonNull Object span, int flags) {
            this.f140738b.add(new Object[][]{new Object[]{span, Integer.valueOf(flags)}});
            return this;
        }

        /* renamed from: c */
        public C38123b m156928c() {
            return new C38123b(this);
        }

        public b(@NonNull String string) {
            this.f140737a = string;
        }
    }

    public C38123b(b builder) {
        this.f140735a = builder.f140737a;
        this.f140736b = (Object[][]) Array.newInstance((Class<?>) Object.class, builder.f140738b.size(), 2);
        for (int i11 = 0; i11 < this.f140736b.length; i11++) {
            Object[][] objArr = builder.f140738b.get(i11);
            Object[][] objArr2 = this.f140736b;
            objArr2[i11][0] = objArr[0][0];
            objArr2[i11][1] = objArr[0][1];
        }
    }

    /* renamed from: c */
    public static b m156923c(@NonNull String string) {
        return new b(string);
    }

    /* renamed from: a */
    public Object[][] m156924a() {
        return this.f140736b;
    }

    /* renamed from: b */
    public String m156925b() {
        return this.f140735a;
    }

    public C38123b(String string, Object span, int flags) {
        this.f140735a = string;
        this.f140736b = new Object[][]{new Object[]{span, Integer.valueOf(flags)}};
    }
}
