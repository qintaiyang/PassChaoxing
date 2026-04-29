package com.chaoxing.facedetection.widget;

import androidx.collection.ArrayMap;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.facedetection.widget.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6922h {

    /* renamed from: a */
    public final ArrayMap<AspectRatio, SortedSet<C6921g>> f21799a = new ArrayMap<>();

    /* renamed from: a */
    public boolean m25574a(C6921g c6921g) {
        for (AspectRatio aspectRatio : this.f21799a.keySet()) {
            if (aspectRatio.matches(c6921g)) {
                SortedSet<C6921g> sortedSet = this.f21799a.get(aspectRatio);
                if (sortedSet.contains(c6921g)) {
                    return false;
                }
                sortedSet.add(c6921g);
                return true;
            }
        }
        TreeSet treeSet = new TreeSet();
        treeSet.add(c6921g);
        this.f21799a.put(AspectRatio.m25479of(c6921g.m25573c(), c6921g.m25572b()), treeSet);
        return true;
    }

    /* renamed from: b */
    public void m25575b() {
        this.f21799a.clear();
    }

    /* renamed from: c */
    public boolean m25576c() {
        return this.f21799a.isEmpty();
    }

    /* renamed from: d */
    public Set<AspectRatio> m25577d() {
        return this.f21799a.keySet();
    }

    /* renamed from: e */
    public void m25578e(AspectRatio aspectRatio) {
        this.f21799a.remove(aspectRatio);
    }

    /* renamed from: f */
    public SortedSet<C6921g> m25579f(AspectRatio aspectRatio) {
        return this.f21799a.get(aspectRatio);
    }
}
