package com.meizu.p348i0;

import com.meizu.p362p0.C29005c;
import com.meizu.p362p0.C29007e;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.i0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28955c implements InterfaceC28953a {

    /* renamed from: a */
    private final String f108917a = C28955c.class.getSimpleName();

    /* renamed from: b */
    private final HashMap<String, Object> f108918b = new HashMap<>();

    @Override // com.meizu.p348i0.InterfaceC28953a
    /* renamed from: a */
    public long mo115805a() {
        return C29007e.m116090a(toString());
    }

    /* renamed from: a */
    public void m115810a(String str, Object obj) {
        if (obj != null) {
            this.f108918b.put(str, obj);
            return;
        }
        C29005c.m116086c(this.f108917a, "The keys value is empty, returning without adding key: " + str, new Object[0]);
    }

    @Override // com.meizu.p348i0.InterfaceC28953a
    /* renamed from: b */
    public Map mo115807b() {
        return this.f108918b;
    }

    public String toString() {
        return C29007e.m116094a((Map) this.f108918b).toString();
    }

    @Override // com.meizu.p348i0.InterfaceC28953a
    /* renamed from: a */
    public void mo115806a(String str, String str2) {
        if (str2 != null && !str2.isEmpty()) {
            this.f108918b.put(str, str2);
            return;
        }
        C29005c.m116086c(this.f108917a, "The keys value is empty, returning without adding key: " + str, new Object[0]);
    }

    /* renamed from: a */
    public void m115811a(Map<String, Object> map) {
        if (map == null) {
            C29005c.m116086c(this.f108917a, "Map passed in is null, returning without adding map.", new Object[0]);
        } else {
            this.f108918b.putAll(map);
        }
    }
}
