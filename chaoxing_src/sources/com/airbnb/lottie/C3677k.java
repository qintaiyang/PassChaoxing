package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import p054c0.C3041b;
import p054c0.C3042c;
import p054c0.C3046g;
import p641i0.C33735f;
import p641i0.C33738i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3677k {

    /* renamed from: c */
    public Map<String, List<Layer>> f7015c;

    /* renamed from: d */
    public Map<String, C3690o0> f7016d;

    /* renamed from: e */
    public Map<String, C3041b> f7017e;

    /* renamed from: f */
    public List<C3046g> f7018f;

    /* renamed from: g */
    public SparseArrayCompat<C3042c> f7019g;

    /* renamed from: h */
    public LongSparseArray<Layer> f7020h;

    /* renamed from: i */
    public List<Layer> f7021i;

    /* renamed from: j */
    public Rect f7022j;

    /* renamed from: k */
    public float f7023k;

    /* renamed from: l */
    public float f7024l;

    /* renamed from: m */
    public float f7025m;

    /* renamed from: n */
    public boolean f7026n;

    /* renamed from: a */
    public final C3718x0 f7013a = new C3718x0();

    /* renamed from: b */
    public final HashSet<String> f7014b = new HashSet<>();

    /* renamed from: o */
    public int f7027o = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    /* renamed from: com.airbnb.lottie.k$b */
    public static class b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.airbnb.lottie.k$b$a */
        public static final class a implements InterfaceC3692p0<C3677k>, InterfaceC3659b {

            /* renamed from: a */
            public final InterfaceC3716w0 f7028a;

            /* renamed from: b */
            public boolean f7029b;

            @Override // com.airbnb.lottie.InterfaceC3659b
            public void cancel() {
                this.f7029b = true;
            }

            public a(InterfaceC3716w0 interfaceC3716w0) {
                this.f7029b = false;
                this.f7028a = interfaceC3716w0;
            }

            @Override // com.airbnb.lottie.InterfaceC3692p0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(C3677k c3677k) {
                if (this.f7029b) {
                    return;
                }
                this.f7028a.m9586a(c3677k);
            }
        }

        @Nullable
        @WorkerThread
        @Deprecated
        /* renamed from: d */
        public static C3677k m9397d(InputStream inputStream) {
            return C3717x.m9624u(inputStream, null).m9575b();
        }

        @Nullable
        @WorkerThread
        @Deprecated
        /* renamed from: h */
        public static C3677k m9401h(Resources resources, JSONObject jSONObject) {
            return C3717x.m9588B(jSONObject, null).m9575b();
        }

        @Nullable
        @WorkerThread
        @Deprecated
        /* renamed from: i */
        public static C3677k m9402i(JsonReader jsonReader) {
            return C3717x.m9627x(jsonReader, null).m9575b();
        }

        @Nullable
        @WorkerThread
        @Deprecated
        /* renamed from: j */
        public static C3677k m9403j(String str) {
            return C3717x.m9587A(str, null).m9575b();
        }

        @Deprecated
        /* renamed from: a */
        public static InterfaceC3659b m9394a(Context context, String str, InterfaceC3716w0 interfaceC3716w0) {
            a aVar = new a(interfaceC3716w0);
            C3717x.m9618o(context, str).m9579d(aVar);
            return aVar;
        }

        @Deprecated
        /* renamed from: c */
        public static InterfaceC3659b m9396c(InputStream inputStream, InterfaceC3716w0 interfaceC3716w0) {
            a aVar = new a(interfaceC3716w0);
            C3717x.m9623t(inputStream, null).m9579d(aVar);
            return aVar;
        }

        @Nullable
        @WorkerThread
        @Deprecated
        /* renamed from: e */
        public static C3677k m9398e(InputStream inputStream, boolean z11) {
            if (z11) {
                C33735f.m136628e("Lottie now auto-closes input stream!");
            }
            return C3717x.m9624u(inputStream, null).m9575b();
        }

        @Deprecated
        /* renamed from: f */
        public static InterfaceC3659b m9399f(JsonReader jsonReader, InterfaceC3716w0 interfaceC3716w0) {
            a aVar = new a(interfaceC3716w0);
            C3717x.m9626w(jsonReader, null).m9579d(aVar);
            return aVar;
        }

        @Deprecated
        /* renamed from: g */
        public static InterfaceC3659b m9400g(String str, InterfaceC3716w0 interfaceC3716w0) {
            a aVar = new a(interfaceC3716w0);
            C3717x.m9629z(str, null).m9579d(aVar);
            return aVar;
        }

        @Deprecated
        /* renamed from: k */
        public static InterfaceC3659b m9404k(Context context, @RawRes int i11, InterfaceC3716w0 interfaceC3716w0) {
            a aVar = new a(interfaceC3716w0);
            C3717x.m9589C(context, i11).m9579d(aVar);
            return aVar;
        }

        @Nullable
        @WorkerThread
        @Deprecated
        /* renamed from: b */
        public static C3677k m9395b(Context context, String str) {
            return C3717x.m9620q(context, str).m9575b();
        }
    }

    /* renamed from: b */
    public Rect m9369b() {
        return this.f7022j;
    }

    /* renamed from: c */
    public SparseArrayCompat<C3042c> m9370c() {
        return this.f7019g;
    }

    /* renamed from: e */
    public float m9372e() {
        return this.f7024l - this.f7023k;
    }

    /* renamed from: f */
    public float m9373f() {
        return this.f7024l;
    }

    /* renamed from: g */
    public Map<String, C3041b> m9374g() {
        return this.f7017e;
    }

    /* renamed from: h */
    public float m9375h(float f11) {
        return C33738i.m136665k(this.f7023k, this.f7024l, f11);
    }

    /* renamed from: i */
    public float m9376i() {
        return this.f7025m;
    }

    /* renamed from: j */
    public Map<String, C3690o0> m9377j() {
        return this.f7016d;
    }

    /* renamed from: k */
    public List<Layer> m9378k() {
        return this.f7021i;
    }

    @Nullable
    /* renamed from: l */
    public C3046g m9379l(String str) {
        int size = this.f7018f.size();
        for (int i11 = 0; i11 < size; i11++) {
            C3046g c3046g = this.f7018f.get(i11);
            if (c3046g.m4862d(str)) {
                return c3046g;
            }
        }
        return null;
    }

    /* renamed from: m */
    public List<C3046g> m9380m() {
        return this.f7018f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: n */
    public int m9381n() {
        return this.f7027o;
    }

    /* renamed from: o */
    public C3718x0 m9382o() {
        return this.f7013a;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: p */
    public List<Layer> m9383p(String str) {
        return this.f7015c.get(str);
    }

    /* renamed from: q */
    public float m9384q(float f11) {
        float f12 = this.f7023k;
        return (f11 - f12) / (this.f7024l - f12);
    }

    /* renamed from: r */
    public float m9385r() {
        return this.f7023k;
    }

    /* renamed from: s */
    public ArrayList<String> m9386s() {
        HashSet<String> hashSet = this.f7014b;
        return new ArrayList<>(Arrays.asList((String[]) hashSet.toArray(new String[hashSet.size()])));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: t */
    public boolean m9387t() {
        return this.f7026n;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<Layer> it = this.f7021i.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().m9479y("\t"));
        }
        return sb2.toString();
    }

    /* renamed from: u */
    public boolean m9388u() {
        return !this.f7016d.isEmpty();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: v */
    public void m9389v(int i11) {
        this.f7027o += i11;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: w */
    public void m9390w(Rect rect, float f11, float f12, float f13, List<Layer> list, LongSparseArray<Layer> longSparseArray, Map<String, List<Layer>> map, Map<String, C3690o0> map2, SparseArrayCompat<C3042c> sparseArrayCompat, Map<String, C3041b> map3, List<C3046g> list2) {
        this.f7022j = rect;
        this.f7023k = f11;
        this.f7024l = f12;
        this.f7025m = f13;
        this.f7021i = list;
        this.f7020h = longSparseArray;
        this.f7015c = map;
        this.f7016d = map2;
        this.f7019g = sparseArrayCompat;
        this.f7017e = map3;
        this.f7018f = list2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: x */
    public Layer m9391x(long j11) {
        return this.f7020h.get(j11);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: y */
    public void m9392y(boolean z11) {
        this.f7026n = z11;
    }

    /* renamed from: z */
    public void m9393z(boolean z11) {
        this.f7013a.m9636g(z11);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public void m9368a(String str) {
        C33735f.m136628e(str);
        this.f7014b.add(str);
    }

    /* renamed from: d */
    public float m9371d() {
        return (long) ((m9372e() / this.f7025m) * 1000.0f);
    }
}
