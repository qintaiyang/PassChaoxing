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
import p232i0.C6004h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3193x0 {

    /* renamed from: a */
    public boolean f5600a = false;

    /* renamed from: b */
    public final Set<b> f5601b = new ArraySet();

    /* renamed from: c */
    public final Map<String, C6004h> f5602c = new HashMap();

    /* renamed from: d */
    public final Comparator<Pair<String, Float>> f5603d = new a();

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
        void m6350a(float f10);
    }

    /* renamed from: a */
    public void m6342a(b bVar) {
        this.f5601b.add(bVar);
    }

    /* renamed from: b */
    public void m6343b() {
        this.f5602c.clear();
    }

    /* renamed from: c */
    public List<Pair<String, Float>> m6344c() {
        if (!this.f5600a) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(this.f5602c.size());
        for (Map.Entry<String, C6004h> entry : this.f5602c.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), Float.valueOf(entry.getValue().m20225b())));
        }
        Collections.sort(arrayList, this.f5603d);
        return arrayList;
    }

    /* renamed from: d */
    public void m6345d() {
        if (this.f5600a) {
            List<Pair<String, Float>> listM6344c = m6344c();
            Log.d(C3140e.f5257b, "Render times:");
            for (int i9 = 0; i9 < listM6344c.size(); i9++) {
                Pair<String, Float> pair = listM6344c.get(i9);
                Log.d(C3140e.f5257b, String.format("\t\t%30s:%.2f", pair.first, pair.second));
            }
        }
    }

    /* renamed from: e */
    public void m6346e(String str, float f10) {
        if (this.f5600a) {
            C6004h c6004h = this.f5602c.get(str);
            if (c6004h == null) {
                c6004h = new C6004h();
                this.f5602c.put(str, c6004h);
            }
            c6004h.m20224a(f10);
            if (str.equals("__container")) {
                Iterator<b> it = this.f5601b.iterator();
                while (it.hasNext()) {
                    it.next().m6350a(f10);
                }
            }
        }
    }

    /* renamed from: f */
    public void m6347f(b bVar) {
        this.f5601b.remove(bVar);
    }

    /* renamed from: g */
    public void m6348g(boolean z9) {
        this.f5600a = z9;
    }
}
