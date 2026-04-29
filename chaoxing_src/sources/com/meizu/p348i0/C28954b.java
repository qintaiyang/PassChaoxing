package com.meizu.p348i0;

import com.meizu.p362p0.C29005c;
import com.meizu.p362p0.C29006d;
import com.meizu.p362p0.C29007e;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.i0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28954b implements InterfaceC28953a {

    /* renamed from: a */
    private final String f108915a = C28954b.class.getSimpleName();

    /* renamed from: b */
    private final HashMap<String, Object> f108916b = new HashMap<>();

    @Override // com.meizu.p348i0.InterfaceC28953a
    /* renamed from: a */
    public long mo115805a() {
        return C29007e.m116090a(toString());
    }

    /* renamed from: a */
    public C28954b m115808a(Object obj) {
        if (obj == null) {
            return this;
        }
        this.f108916b.put(SocializeProtocolConstants.PROTOCOL_KEY_DT, obj);
        return this;
    }

    @Override // com.meizu.p348i0.InterfaceC28953a
    /* renamed from: b */
    public Map<String, Object> mo115807b() {
        return this.f108916b;
    }

    public String toString() {
        return C29007e.m116094a((Map) this.f108916b).toString();
    }

    public C28954b(String str, Object obj) {
        m115809a(str);
        m115808a(obj);
    }

    /* renamed from: a */
    public C28954b m115809a(String str) {
        C29006d.m116088a(str, "schema cannot be null");
        C29006d.m116089a(!str.isEmpty(), "schema cannot be empty.");
        this.f108916b.put("sa", str);
        return this;
    }

    @Override // com.meizu.p348i0.InterfaceC28953a
    @Deprecated
    /* renamed from: a */
    public void mo115806a(String str, String str2) {
        C29005c.m116086c(this.f108915a, "Payload: add(String, String) method called - Doing nothing.", new Object[0]);
    }
}
