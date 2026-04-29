package com.meizu.p358n0;

import android.content.Context;
import com.meizu.cloud.pushsdk.PushManager;
import com.meizu.p348i0.C28954b;
import com.meizu.p348i0.C28955c;
import com.meizu.p350j0.AbstractC28957a;
import com.meizu.p354l0.C28971b;
import com.meizu.p362p0.C29005c;
import com.meizu.p362p0.EnumC29004b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.n0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC28990a {

    /* renamed from: n */
    private static final String f109072n = "a";

    /* renamed from: b */
    protected AbstractC28957a f109074b;

    /* renamed from: c */
    protected C28992c f109075c;

    /* renamed from: d */
    protected C28991b f109076d;

    /* renamed from: e */
    protected final String f109077e;

    /* renamed from: f */
    protected final String f109078f;

    /* renamed from: g */
    protected final boolean f109079g;

    /* renamed from: h */
    protected final EnumC29004b f109080h;

    /* renamed from: i */
    protected final boolean f109081i;

    /* renamed from: j */
    protected final long f109082j;

    /* renamed from: k */
    protected final int f109083k;

    /* renamed from: l */
    protected final TimeUnit f109084l;

    /* renamed from: a */
    protected final String f109073a = PushManager.TAG;

    /* renamed from: m */
    protected final AtomicBoolean f109085m = new AtomicBoolean(true);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.n0.a$a */
    public static class a {

        /* renamed from: a */
        protected final AbstractC28957a f109086a;

        /* renamed from: b */
        protected final String f109087b;

        /* renamed from: c */
        protected final String f109088c;

        /* renamed from: d */
        protected final Context f109089d;

        /* renamed from: e */
        protected C28992c f109090e = null;

        /* renamed from: f */
        protected boolean f109091f = false;

        /* renamed from: g */
        protected EnumC29004b f109092g = EnumC29004b.OFF;

        /* renamed from: h */
        protected boolean f109093h = false;

        /* renamed from: i */
        protected long f109094i = 600;

        /* renamed from: j */
        protected long f109095j = 300;

        /* renamed from: k */
        protected long f109096k = 15;

        /* renamed from: l */
        protected int f109097l = 10;

        /* renamed from: m */
        protected TimeUnit f109098m = TimeUnit.SECONDS;

        /* renamed from: a */
        public a m116036a(int i11) {
            this.f109097l = i11;
            return this;
        }

        /* renamed from: a */
        public a m116037a(C28992c c28992c) {
            this.f109090e = c28992c;
            return this;
        }

        public a(AbstractC28957a abstractC28957a, String str, String str2, Context context, Class<? extends AbstractC28990a> cls) {
            this.f109086a = abstractC28957a;
            this.f109087b = str;
            this.f109088c = str2;
            this.f109089d = context;
        }

        /* renamed from: a */
        public a m116038a(EnumC29004b enumC29004b) {
            this.f109092g = enumC29004b;
            return this;
        }

        /* renamed from: a */
        public a m116039a(Boolean bool) {
            this.f109091f = bool.booleanValue();
            return this;
        }
    }

    /* renamed from: a */
    private C28954b m116030a(List<C28954b> list) {
        if (this.f109081i) {
            list.add(this.f109076d.m116045b());
        }
        C28992c c28992c = this.f109075c;
        if (c28992c != null) {
            if (!c28992c.m116054b().isEmpty()) {
                list.add(new C28954b("geolocation", this.f109075c.m116054b()));
            }
            if (!this.f109075c.m116056c().isEmpty()) {
                list.add(new C28954b("mobileinfo", this.f109075c.m116056c()));
            }
        }
        LinkedList linkedList = new LinkedList();
        Iterator<C28954b> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().mo115807b());
        }
        return new C28954b("push_extra_info", linkedList);
    }

    /* renamed from: a */
    public AbstractC28957a m116032a() {
        return this.f109074b;
    }

    /* renamed from: b */
    public void m116035b() {
        if (this.f109085m.get()) {
            m116032a().mo115828b();
        }
    }

    public AbstractC28990a(a aVar) {
        this.f109074b = aVar.f109086a;
        this.f109078f = aVar.f109088c;
        this.f109079g = aVar.f109091f;
        this.f109077e = aVar.f109087b;
        this.f109075c = aVar.f109090e;
        this.f109080h = aVar.f109092g;
        boolean z11 = aVar.f109093h;
        this.f109081i = z11;
        this.f109082j = aVar.f109096k;
        int i11 = aVar.f109097l;
        this.f109083k = i11 < 2 ? 2 : i11;
        this.f109084l = aVar.f109098m;
        if (z11) {
            this.f109076d = new C28991b(aVar.f109094i, aVar.f109095j, aVar.f109098m, aVar.f109089d);
        }
        C29005c.m116083a(aVar.f109092g);
        C29005c.m116086c(f109072n, "Tracker created successfully.", new Object[0]);
    }

    /* renamed from: a */
    private void m116031a(C28955c c28955c, List<C28954b> list, boolean z11) {
        if (this.f109075c != null) {
            c28955c.m115811a(new HashMap(this.f109075c.m116052a()));
            c28955c.m115810a("et", m116030a(list).mo115807b());
        }
        C29005c.m116086c(f109072n, "Adding new payload to event storage: %s", c28955c);
        this.f109074b.mo115826a(c28955c, z11);
    }

    /* renamed from: a */
    public void mo116033a(C28971b c28971b, boolean z11) {
        if (this.f109085m.get()) {
            m116031a(c28971b.m115899e(), c28971b.m115891b(), z11);
        }
    }

    /* renamed from: a */
    public void m116034a(C28992c c28992c) {
        this.f109075c = c28992c;
    }
}
