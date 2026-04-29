package com.airbnb.lottie;

import android.util.Log;
import androidx.collection.ArraySet;
import androidx.core.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p641i0.C33737h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3718x0 {

    /* renamed from: a */
    public boolean f7327a = false;

    /* renamed from: b */
    public final Set<b> f7328b = new ArraySet();

    /* renamed from: c */
    public final Map<String, C33737h> f7329c = new HashMap();

    /* renamed from: d */
    public final Comparator<Pair<String, Float>> f7330d = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.x0$a */
    public class a implements Comparator<Pair<String, Float>> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float fFloatValue = pair.second.floatValue();
            float fFloatValue2 = pair2.second.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.x0$b */
    public interface b {
        /* renamed from: a */
        void m9638a(float f11);
    }

    /* renamed from: a */
    public void m9630a(b bVar) {
        this.f7328b.add(bVar);
    }

    /* renamed from: b */
    public void m9631b() {
        this.f7329c.clear();
    }

    /* renamed from: c */
    public List<Pair<String, Float>> m9632c() {
        if (!this.f7327a) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(this.f7329c.size());
        for (Map.Entry<String, C33737h> entry : this.f7329c.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), Float.valueOf(entry.getValue().m136654b())));
        }
        Collections.sort(arrayList, this.f7330d);
        return arrayList;
    }

    /* renamed from: d */
    public void m9633d() {
        if (this.f7327a) {
            List<Pair<String, Float>> listM9632c = m9632c();
            Log.d(C3665e.f6984b, "Render times:");
            for (int i11 = 0; i11 < listM9632c.size(); i11++) {
                Pair<String, Float> pair = listM9632c.get(i11);
                Log.d(C3665e.f6984b, String.format("\t\t%30s:%.2f", pair.first, pair.second));
            }
        }
    }

    /* renamed from: e */
    public void m9634e(String str, float f11) {
        if (this.f7327a) {
            C33737h c33737h = this.f7329c.get(str);
            if (c33737h == null) {
                c33737h = new C33737h();
                this.f7329c.put(str, c33737h);
            }
            c33737h.m136653a(f11);
            if (str.equals("__container")) {
                Iterator<b> it = this.f7328b.iterator();
                while (it.hasNext()) {
                    it.next().m9638a(f11);
                }
            }
        }
    }

    /* renamed from: f */
    public void m9635f(b bVar) {
        this.f7328b.remove(bVar);
    }

    /* renamed from: g */
    public void m9636g(boolean z11) {
        this.f7327a = z11;
    }
}
