package com.chaoxing.aivoiceui.image.camera;

import androidx.collection.ArrayMap;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.camera.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5971h {

    /* renamed from: a */
    public final ArrayMap<AspectRatio, SortedSet<C5970g>> f17589a = new ArrayMap<>();

    /* renamed from: a */
    public boolean m20437a(C5970g c5970g) {
        for (AspectRatio aspectRatio : this.f17589a.keySet()) {
            if (aspectRatio.matches(c5970g)) {
                SortedSet<C5970g> sortedSet = this.f17589a.get(aspectRatio);
                if (sortedSet.contains(c5970g)) {
                    return false;
                }
                sortedSet.add(c5970g);
                return true;
            }
        }
        TreeSet treeSet = new TreeSet();
        treeSet.add(c5970g);
        this.f17589a.put(AspectRatio.m20333of(c5970g.m20436c(), c5970g.m20435b()), treeSet);
        return true;
    }

    /* renamed from: b */
    public void m20438b() {
        this.f17589a.clear();
    }

    /* renamed from: c */
    public boolean m20439c() {
        return this.f17589a.isEmpty();
    }

    /* renamed from: d */
    public Set<AspectRatio> m20440d() {
        return this.f17589a.keySet();
    }

    /* renamed from: e */
    public void m20441e(AspectRatio aspectRatio) {
        this.f17589a.remove(aspectRatio);
    }

    /* renamed from: f */
    public SortedSet<C5970g> m20442f(AspectRatio aspectRatio) {
        return this.f17589a.get(aspectRatio);
    }
}
