package com.meizu.p367t;

import com.meizu.p371x.C29039b;
import com.meizu.p371x.InterfaceC29040c;
import java.util.ArrayList;
import java.util.List;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.t.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29020b extends AbstractC29028j {

    /* renamed from: c */
    private static final C29025g f109257c = C29025g.m116346a("application/x-www-form-urlencoded");

    /* renamed from: a */
    private final List<String> f109258a;

    /* renamed from: b */
    private final List<String> f109259b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.t.b$b */
    public static final class b {

        /* renamed from: a */
        private final List<String> f109260a = new ArrayList();

        /* renamed from: b */
        private final List<String> f109261b = new ArrayList();

        /* renamed from: a */
        public b m116276a(String str, String str2) {
            this.f109260a.add(C29024f.m116306a(str, HttpUrl.FORM_ENCODE_SET, false, false, true, true));
            this.f109261b.add(C29024f.m116306a(str2, HttpUrl.FORM_ENCODE_SET, false, false, true, true));
            return this;
        }

        /* renamed from: a */
        public C29020b m116277a() {
            return new C29020b(this.f109260a, this.f109261b);
        }

        /* renamed from: b */
        public b m116278b(String str, String str2) {
            this.f109260a.add(C29024f.m116306a(str, HttpUrl.FORM_ENCODE_SET, true, false, true, true));
            this.f109261b.add(C29024f.m116306a(str2, HttpUrl.FORM_ENCODE_SET, true, false, true, true));
            return this;
        }
    }

    private C29020b(List<String> list, List<String> list2) {
        this.f109258a = C29031m.m116404a(list);
        this.f109259b = C29031m.m116404a(list2);
    }

    @Override // com.meizu.p367t.AbstractC29028j
    /* renamed from: a */
    public long mo116273a() {
        return m116272a((InterfaceC29040c) null, true);
    }

    /* renamed from: a */
    private long m116272a(InterfaceC29040c interfaceC29040c, boolean z11) {
        C29039b c29039b = z11 ? new C29039b() : interfaceC29040c.mo116423a();
        int size = this.f109258a.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                c29039b.m116433b(38);
            }
            c29039b.mo116428a(this.f109258a.get(i11));
            c29039b.m116433b(61);
            c29039b.mo116428a(this.f109259b.get(i11));
        }
        if (!z11) {
            return 0L;
        }
        long size2 = c29039b.size();
        c29039b.m116445e();
        return size2;
    }

    @Override // com.meizu.p367t.AbstractC29028j
    /* renamed from: b */
    public C29025g mo116275b() {
        return f109257c;
    }

    @Override // com.meizu.p367t.AbstractC29028j
    /* renamed from: a */
    public void mo116274a(InterfaceC29040c interfaceC29040c) {
        m116272a(interfaceC29040c, false);
    }
}
