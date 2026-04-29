package com.meizu.p356m0;

import com.meizu.p348i0.C28955c;
import com.meizu.p348i0.InterfaceC28953a;
import com.meizu.p350j0.C28959c;
import com.meizu.p362p0.C29005c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.m0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28982c implements InterfaceC28983d {

    /* renamed from: a */
    private final int f109065a;

    /* renamed from: b */
    private final AtomicLong f109066b = new AtomicLong(0);

    /* renamed from: c */
    private final Map<Long, byte[]> f109067c = new ConcurrentHashMap();

    /* renamed from: d */
    private final List<Long> f109068d = new CopyOnWriteArrayList();

    @Override // com.meizu.p356m0.InterfaceC28983d
    /* renamed from: a */
    public C28959c mo116005a() {
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList();
        int iMo116010b = (int) mo116010b();
        int i11 = this.f109065a;
        if (iMo116010b > i11) {
            iMo116010b = i11;
        }
        for (int i12 = 0; i12 < iMo116010b; i12++) {
            Long l11 = this.f109068d.get(i12);
            if (l11 != null) {
                C28955c c28955c = new C28955c();
                c28955c.m115811a(C28980a.m116003a(this.f109067c.get(l11)));
                C29005c.m116086c("MemoryStore", " current key " + l11 + " payload " + c28955c, new Object[0]);
                linkedList.add(l11);
                arrayList.add(c28955c);
            }
        }
        return new C28959c(arrayList, linkedList);
    }

    @Override // com.meizu.p356m0.InterfaceC28983d
    /* renamed from: b */
    public long mo116010b() {
        return this.f109068d.size();
    }

    @Override // com.meizu.p356m0.InterfaceC28983d
    public boolean isOpen() {
        return true;
    }

    @Override // com.meizu.p356m0.InterfaceC28983d
    /* renamed from: a */
    public void mo116008a(InterfaceC28953a interfaceC28953a) throws IOException {
        m116015b(interfaceC28953a);
    }

    /* renamed from: b */
    public long m116015b(InterfaceC28953a interfaceC28953a) throws IOException {
        byte[] bArrM116004a = C28980a.m116004a((Map<String, String>) interfaceC28953a.mo115807b());
        long andIncrement = this.f109066b.getAndIncrement();
        this.f109068d.add(Long.valueOf(andIncrement));
        this.f109067c.put(Long.valueOf(andIncrement), bArrM116004a);
        return andIncrement;
    }

    public C28982c(int i11) {
        this.f109065a = i11;
    }

    @Override // com.meizu.p356m0.InterfaceC28983d
    /* renamed from: a */
    public boolean mo116009a(long j11) {
        return this.f109068d.remove(Long.valueOf(j11)) && this.f109067c.remove(Long.valueOf(j11)) != null;
    }
}
