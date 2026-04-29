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
import p024c0.C2636b;
import p024c0.C2637c;
import p024c0.C2641g;
import p232i0.C6002f;
import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3152k {

    /* renamed from: c */
    public Map<String, List<Layer>> f5288c;

    /* renamed from: d */
    public Map<String, C3165o0> f5289d;

    /* renamed from: e */
    public Map<String, C2636b> f5290e;

    /* renamed from: f */
    public List<C2641g> f5291f;

    /* renamed from: g */
    public SparseArrayCompat<C2637c> f5292g;

    /* renamed from: h */
    public LongSparseArray<Layer> f5293h;

    /* renamed from: i */
    public List<Layer> f5294i;

    /* renamed from: j */
    public Rect f5295j;

    /* renamed from: k */
    public float f5296k;

    /* renamed from: l */
    public float f5297l;

    /* renamed from: m */
    public float f5298m;

    /* renamed from: n */
    public boolean f5299n;

    /* renamed from: a */
    public final C3193x0 f5286a = new C3193x0();

    /* renamed from: b */
    public final HashSet<String> f5287b = new HashSet<>();

    /* renamed from: o */
    public int f5300o = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    /* renamed from: com.airbnb.lottie.k$b */
    public static class b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.airbnb.lottie.k$b$a */
        public static final class a implements InterfaceC3167p0<C3152k>, InterfaceC3134b {

            /* renamed from: a */
            public final InterfaceC3191w0 f5301a;

            /* renamed from: b */
            public boolean f5302b;

            @Override // com.airbnb.lottie.InterfaceC3134b
            public void cancel() {
                this.f5302b = true;
            }

            public a(InterfaceC3191w0 interfaceC3191w0) {
                this.f5302b = false;
                this.f5301a = interfaceC3191w0;
            }

            @Override // com.airbnb.lottie.InterfaceC3167p0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(C3152k c3152k) {
                if (this.f5302b) {
                    return;
                }
                this.f5301a.m6298a(c3152k);
            }
        }

        @Nullable
        @WorkerThread
        @Deprecated
        /* renamed from: d */
        public static C3152k m6108d(InputStream inputStream) {
            return C3192x.m6336u(inputStream, null).m6287b();
        }

        @Nullable
        @WorkerThread
        @Deprecated
        /* renamed from: h */
        public static C3152k m6112h(Resources resources, JSONObject jSONObject) {
            return C3192x.m6300B(jSONObject, null).m6287b();
        }

        @Nullable
        @WorkerThread
        @Deprecated
        /* renamed from: i */
        public static C3152k m6113i(JsonReader jsonReader) {
            return C3192x.m6339x(jsonReader, null).m6287b();
        }

        @Nullable
        @WorkerThread
        @Deprecated
        /* renamed from: j */
        public static C3152k m6114j(String str) {
            return C3192x.m6299A(str, null).m6287b();
        }

        @Deprecated
        /* renamed from: a */
        public static InterfaceC3134b m6105a(Context context, String str, InterfaceC3191w0 interfaceC3191w0) {
            a aVar = new a(interfaceC3191w0);
            C3192x.m6330o(context, str).m6291d(aVar);
            return aVar;
        }

        @Deprecated
        /* renamed from: c */
        public static InterfaceC3134b m6107c(InputStream inputStream, InterfaceC3191w0 interfaceC3191w0) {
            a aVar = new a(interfaceC3191w0);
            C3192x.m6335t(inputStream, null).m6291d(aVar);
            return aVar;
        }

        @Nullable
        @WorkerThread
        @Deprecated
        /* renamed from: e */
        public static C3152k m6109e(InputStream inputStream, boolean z9) {
            if (z9) {
                C6002f.m20199e("Lottie now auto-closes input stream!");
            }
            return C3192x.m6336u(inputStream, null).m6287b();
        }

        @Deprecated
        /* renamed from: f */
        public static InterfaceC3134b m6110f(JsonReader jsonReader, InterfaceC3191w0 interfaceC3191w0) {
            a aVar = new a(interfaceC3191w0);
            C3192x.m6338w(jsonReader, null).m6291d(aVar);
            return aVar;
        }

        @Deprecated
        /* renamed from: g */
        public static InterfaceC3134b m6111g(String str, InterfaceC3191w0 interfaceC3191w0) {
            a aVar = new a(interfaceC3191w0);
            C3192x.m6341z(str, null).m6291d(aVar);
            return aVar;
        }

        @Deprecated
        /* renamed from: k */
        public static InterfaceC3134b m6115k(Context context, @RawRes int i9, InterfaceC3191w0 interfaceC3191w0) {
            a aVar = new a(interfaceC3191w0);
            C3192x.m6301C(context, i9).m6291d(aVar);
            return aVar;
        }

        @Nullable
        @WorkerThread
        @Deprecated
        /* renamed from: b */
        public static C3152k m6106b(Context context, String str) {
            return C3192x.m6332q(context, str).m6287b();
        }
    }

    /* renamed from: b */
    public Rect m6080b() {
        return this.f5295j;
    }

    /* renamed from: c */
    public SparseArrayCompat<C2637c> m6081c() {
        return this.f5292g;
    }

    /* renamed from: e */
    public float m6083e() {
        return this.f5297l - this.f5296k;
    }

    /* renamed from: f */
    public float m6084f() {
        return this.f5297l;
    }

    /* renamed from: g */
    public Map<String, C2636b> m6085g() {
        return this.f5290e;
    }

    /* renamed from: h */
    public float m6086h(float f10) {
        return C6005i.m20236k(this.f5296k, this.f5297l, f10);
    }

    /* renamed from: i */
    public float m6087i() {
        return this.f5298m;
    }

    /* renamed from: j */
    public Map<String, C3165o0> m6088j() {
        return this.f5289d;
    }

    /* renamed from: k */
    public List<Layer> m6089k() {
        return this.f5294i;
    }

    @Nullable
    /* renamed from: l */
    public C2641g m6090l(String str) {
        int size = this.f5291f.size();
        for (int i9 = 0; i9 < size; i9++) {
            C2641g c2641g = this.f5291f.get(i9);
            if (c2641g.m2058d(str)) {
                return c2641g;
            }
        }
        return null;
    }

    /* renamed from: m */
    public List<C2641g> m6091m() {
        return this.f5291f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: n */
    public int m6092n() {
        return this.f5300o;
    }

    /* renamed from: o */
    public C3193x0 m6093o() {
        return this.f5286a;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: p */
    public List<Layer> m6094p(String str) {
        return this.f5288c.get(str);
    }

    /* renamed from: q */
    public float m6095q(float f10) {
        float f11 = this.f5296k;
        return (f10 - f11) / (this.f5297l - f11);
    }

    /* renamed from: r */
    public float m6096r() {
        return this.f5296k;
    }

    /* renamed from: s */
    public ArrayList<String> m6097s() {
        HashSet<String> hashSet = this.f5287b;
        return new ArrayList<>(Arrays.asList((String[]) hashSet.toArray(new String[hashSet.size()])));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: t */
    public boolean m6098t() {
        return this.f5299n;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<Layer> it = this.f5294i.iterator();
        while (it.hasNext()) {
            sb.append(it.next().m6190y("\t"));
        }
        return sb.toString();
    }

    /* renamed from: u */
    public boolean m6099u() {
        return !this.f5289d.isEmpty();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: v */
    public void m6100v(int i9) {
        this.f5300o += i9;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: w */
    public void m6101w(Rect rect, float f10, float f11, float f12, List<Layer> list, LongSparseArray<Layer> longSparseArray, Map<String, List<Layer>> map, Map<String, C3165o0> map2, SparseArrayCompat<C2637c> sparseArrayCompat, Map<String, C2636b> map3, List<C2641g> list2) {
        this.f5295j = rect;
        this.f5296k = f10;
        this.f5297l = f11;
        this.f5298m = f12;
        this.f5294i = list;
        this.f5293h = longSparseArray;
        this.f5288c = map;
        this.f5289d = map2;
        this.f5292g = sparseArrayCompat;
        this.f5290e = map3;
        this.f5291f = list2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: x */
    public Layer m6102x(long j9) {
        return this.f5293h.get(j9);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: y */
    public void m6103y(boolean z9) {
        this.f5299n = z9;
    }

    /* renamed from: z */
    public void m6104z(boolean z9) {
        this.f5286a.m6348g(z9);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public void m6079a(String str) {
        C6002f.m20199e(str);
        this.f5287b.add(str);
    }

    /* renamed from: d */
    public float m6082d() {
        return (long) ((m6083e() / this.f5298m) * 1000.0f);
    }
}
