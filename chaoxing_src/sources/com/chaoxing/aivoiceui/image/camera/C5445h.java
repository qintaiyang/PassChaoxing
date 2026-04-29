package com.chaoxing.aivoiceui.image.camera;

import androidx.collection.ArrayMap;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.camera.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5445h {

    /* renamed from: a */
    public final ArrayMap<AspectRatio, SortedSet<C5444g>> f15862a = new ArrayMap<>();

    /* renamed from: a */
    public boolean m17178a(C5444g c5444g) {
        for (AspectRatio aspectRatio : this.f15862a.keySet()) {
            if (aspectRatio.matches(c5444g)) {
                SortedSet<C5444g> sortedSet = this.f15862a.get(aspectRatio);
                if (sortedSet.contains(c5444g)) {
                    return false;
                }
                sortedSet.add(c5444g);
                return true;
            }
        }
        TreeSet treeSet = new TreeSet();
        treeSet.add(c5444g);
        this.f15862a.put(AspectRatio.m17074of(c5444g.m17177c(), c5444g.m17176b()), treeSet);
        return true;
    }

    /* renamed from: b */
    public void m17179b() {
        this.f15862a.clear();
    }

    /* renamed from: c */
    public boolean m17180c() {
        return this.f15862a.isEmpty();
    }

    /* renamed from: d */
    public Set<AspectRatio> m17181d() {
        return this.f15862a.keySet();
    }

    /* renamed from: e */
    public void m17182e(AspectRatio aspectRatio) {
        this.f15862a.remove(aspectRatio);
    }

    /* renamed from: f */
    public SortedSet<C5444g> m17183f(AspectRatio aspectRatio) {
        return this.f15862a.get(aspectRatio);
    }
}
