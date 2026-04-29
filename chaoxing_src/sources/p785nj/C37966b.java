package p785nj;

import androidx.annotation.NonNull;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: nj.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37966b {

    /* renamed from: a */
    public final String f140330a;

    /* renamed from: b */
    public final Object[][] f140331b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nj.b$b */
    public static class b {

        /* renamed from: a */
        public String f140332a;

        /* renamed from: b */
        public List<Object[][]> f140333b = new ArrayList();

        /* renamed from: a */
        public b m156426a(@NonNull Object span) {
            return m156427b(span, 33);
        }

        /* renamed from: b */
        public b m156427b(@NonNull Object span, int flags) {
            this.f140333b.add(new Object[][]{new Object[]{span, Integer.valueOf(flags)}});
            return this;
        }

        /* renamed from: c */
        public C37966b m156428c() {
            return new C37966b(this);
        }

        public b(@NonNull String string) {
            this.f140332a = string;
        }
    }

    public C37966b(b builder) {
        this.f140330a = builder.f140332a;
        this.f140331b = (Object[][]) Array.newInstance((Class<?>) Object.class, builder.f140333b.size(), 2);
        for (int i11 = 0; i11 < this.f140331b.length; i11++) {
            Object[][] objArr = builder.f140333b.get(i11);
            Object[][] objArr2 = this.f140331b;
            objArr2[i11][0] = objArr[0][0];
            objArr2[i11][1] = objArr[0][1];
        }
    }

    /* renamed from: c */
    public static b m156423c(@NonNull String string) {
        return new b(string);
    }

    /* renamed from: a */
    public Object[][] m156424a() {
        return this.f140331b;
    }

    /* renamed from: b */
    public String m156425b() {
        return this.f140330a;
    }

    public C37966b(String string, Object span, int flags) {
        this.f140330a = string;
        this.f140331b = new Object[][]{new Object[]{span, Integer.valueOf(flags)}};
    }
}
