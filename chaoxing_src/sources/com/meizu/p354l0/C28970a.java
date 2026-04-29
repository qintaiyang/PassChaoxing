package com.meizu.p354l0;

import com.meizu.cloud.pushsdk.notification.model.NotificationStyle;
import com.meizu.p348i0.C28954b;
import com.meizu.p348i0.C28955c;
import com.meizu.p362p0.C29006d;
import com.meizu.p362p0.C29007e;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.l0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28970a {

    /* renamed from: a */
    private final List<C28954b> f108991a;

    /* renamed from: b */
    private final long f108992b;

    /* renamed from: c */
    private final String f108993c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.l0.a$a */
    public static abstract class a<T extends a<T>> {

        /* renamed from: a */
        private List<C28954b> f108994a = new LinkedList();

        /* renamed from: b */
        private long f108995b = System.currentTimeMillis();

        /* renamed from: c */
        private String f108996c = C29007e.m116092a();

        /* renamed from: a */
        public abstract T mo115896a();

        /* renamed from: a */
        public T m115897a(long j11) {
            this.f108995b = j11;
            return (T) mo115896a();
        }
    }

    /* renamed from: a */
    public C28955c m115889a(C28955c c28955c) {
        c28955c.mo115806a(NotificationStyle.EXPANDABLE_IMAGE_URL, m115890a());
        c28955c.mo115806a("ts", Long.toString(m115892c()));
        return c28955c;
    }

    /* renamed from: a */
    public String m115890a() {
        return this.f108993c;
    }

    /* renamed from: b */
    public List<C28954b> m115891b() {
        return new ArrayList(this.f108991a);
    }

    /* renamed from: c */
    public long m115892c() {
        return this.f108992b;
    }

    public C28970a(a<?> aVar) {
        C29006d.m116087a(((a) aVar).f108994a);
        C29006d.m116087a(((a) aVar).f108996c);
        C29006d.m116089a(!((a) aVar).f108996c.isEmpty(), "eventId cannot be empty");
        this.f108991a = ((a) aVar).f108994a;
        this.f108992b = ((a) aVar).f108995b;
        this.f108993c = ((a) aVar).f108996c;
    }
}
