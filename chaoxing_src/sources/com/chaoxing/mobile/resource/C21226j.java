package com.chaoxing.mobile.resource;

import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21226j {

    /* renamed from: b */
    public static final C21226j f78027b = new C21226j();

    /* renamed from: a */
    public Set<a> f78028a = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.j$a */
    public interface a {
        void onRefresh();
    }

    /* renamed from: b */
    public static C21226j m83806b() {
        return f78027b;
    }

    /* renamed from: a */
    public void m83807a(a listener) {
        this.f78028a.add(listener);
    }

    /* renamed from: c */
    public void m83808c() {
        for (a aVar : this.f78028a) {
            if (aVar != null) {
                aVar.onRefresh();
            }
        }
    }

    /* renamed from: d */
    public void m83809d(a listener) {
        this.f78028a.remove(listener);
    }
}
