package com.baidu.mshield.p148x6.p152e;

import android.content.Context;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p153f.C4599f;
import com.baidu.mshield.p148x6.p153f.p154m.AbstractC4606a;
import com.baidu.mshield.p148x6.p153f.p154m.C4608c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4593h {

    /* renamed from: a */
    public static C4593h f12777a;

    /* renamed from: b */
    public static volatile boolean f12778b;

    /* renamed from: c */
    public static volatile boolean f12779c;

    /* renamed from: d */
    public static int f12780d;

    /* renamed from: e */
    public Context f12781e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.e.h$a */
    public class a extends AbstractC4606a {

        /* renamed from: b */
        public final /* synthetic */ int f12782b;

        public a(int i9) {
            this.f12782b = i9;
        }

        @Override // com.baidu.mshield.p148x6.p153f.p154m.AbstractC4606a
        /* renamed from: a */
        public void mo12646a() {
            new C4588c(C4593h.this.f12781e, this.f12782b).m12625b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.e.h$b */
    public class b extends AbstractC4606a {
        public b() {
        }

        @Override // com.baidu.mshield.p148x6.p153f.p154m.AbstractC4606a
        /* renamed from: a */
        public void mo12646a() {
            new C4589d(C4593h.this.f12781e).m12626a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.e.h$c */
    public class c extends AbstractC4606a {

        /* renamed from: b */
        public final /* synthetic */ int f12785b;

        public c(int i9) {
            this.f12785b = i9;
        }

        @Override // com.baidu.mshield.p148x6.p153f.p154m.AbstractC4606a
        /* renamed from: a */
        public void mo12646a() {
            new C4590e(C4593h.this.f12781e, this.f12785b).m12628a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.e.h$d */
    public class d extends AbstractC4606a {

        /* renamed from: b */
        public final /* synthetic */ int f12787b;

        /* renamed from: c */
        public final /* synthetic */ int f12788c;

        public d(int i9, int i10) {
            this.f12787b = i9;
            this.f12788c = i10;
        }

        @Override // com.baidu.mshield.p148x6.p153f.p154m.AbstractC4606a
        /* renamed from: a */
        public void mo12646a() {
            new C4590e(C4593h.this.f12781e, this.f12787b, this.f12788c).m12628a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.e.h$e */
    public class e extends AbstractC4606a {
        public e() {
        }

        @Override // com.baidu.mshield.p148x6.p153f.p154m.AbstractC4606a
        /* renamed from: a */
        public void mo12646a() {
            new C4587b(C4593h.this.f12781e).m12623a();
        }
    }

    /* renamed from: a */
    public static synchronized C4593h m12640a(Context context) {
        try {
            if (f12777a == null) {
                f12777a = new C4593h(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f12777a;
    }

    public C4593h(Context context) {
        this.f12781e = context;
    }

    /* renamed from: b */
    public void m12645b() {
        try {
            C4608c.m12715b().m12717a(new b());
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: a */
    public void m12644a(int i9, boolean z9) {
        try {
            if (f12779c) {
                return;
            }
            f12779c = true;
            C4580b c4580b = new C4580b(this.f12781e);
            if (!z9 && C4599f.m12687c().equals(c4580b.m12509c())) {
                f12779c = false;
            } else {
                C4608c.m12715b().m12717a(new a(i9));
            }
        } catch (Throwable th) {
            f12779c = false;
            C4599f.m12685b(th);
        }
    }

    /* renamed from: a */
    public void m12642a(int i9) {
        try {
            C4608c.m12715b().m12717a(new c(i9));
            m12644a(5, false);
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: a */
    public void m12643a(int i9, int i10) {
        try {
            C4608c.m12715b().m12717a(new d(i9, i10));
            m12644a(5, false);
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: a */
    public void m12641a() {
        try {
            C4608c.m12715b().m12717a(new e());
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }
}
