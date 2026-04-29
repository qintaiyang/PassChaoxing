package com.baidu.mshield.p181x6.p185e;

import android.content.Context;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p186f.C5125f;
import com.baidu.mshield.p181x6.p186f.p187m.AbstractC5132a;
import com.baidu.mshield.p181x6.p186f.p187m.C5134c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5119h {

    /* renamed from: a */
    public static C5119h f14504a;

    /* renamed from: b */
    public static volatile boolean f14505b;

    /* renamed from: c */
    public static volatile boolean f14506c;

    /* renamed from: d */
    public static int f14507d;

    /* renamed from: e */
    public Context f14508e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.e.h$a */
    public class a extends AbstractC5132a {

        /* renamed from: b */
        public final /* synthetic */ int f14509b;

        public a(int i11) {
            this.f14509b = i11;
        }

        @Override // com.baidu.mshield.p181x6.p186f.p187m.AbstractC5132a
        /* renamed from: a */
        public void mo15927a() {
            new C5114c(C5119h.this.f14508e, this.f14509b).m15906b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.e.h$b */
    public class b extends AbstractC5132a {
        public b() {
        }

        @Override // com.baidu.mshield.p181x6.p186f.p187m.AbstractC5132a
        /* renamed from: a */
        public void mo15927a() {
            new C5115d(C5119h.this.f14508e).m15907a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.e.h$c */
    public class c extends AbstractC5132a {

        /* renamed from: b */
        public final /* synthetic */ int f14512b;

        public c(int i11) {
            this.f14512b = i11;
        }

        @Override // com.baidu.mshield.p181x6.p186f.p187m.AbstractC5132a
        /* renamed from: a */
        public void mo15927a() {
            new C5116e(C5119h.this.f14508e, this.f14512b).m15909a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.e.h$d */
    public class d extends AbstractC5132a {

        /* renamed from: b */
        public final /* synthetic */ int f14514b;

        /* renamed from: c */
        public final /* synthetic */ int f14515c;

        public d(int i11, int i12) {
            this.f14514b = i11;
            this.f14515c = i12;
        }

        @Override // com.baidu.mshield.p181x6.p186f.p187m.AbstractC5132a
        /* renamed from: a */
        public void mo15927a() {
            new C5116e(C5119h.this.f14508e, this.f14514b, this.f14515c).m15909a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.e.h$e */
    public class e extends AbstractC5132a {
        public e() {
        }

        @Override // com.baidu.mshield.p181x6.p186f.p187m.AbstractC5132a
        /* renamed from: a */
        public void mo15927a() {
            new C5113b(C5119h.this.f14508e).m15904a();
        }
    }

    /* renamed from: a */
    public static synchronized C5119h m15921a(Context context) {
        try {
            if (f14504a == null) {
                f14504a = new C5119h(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f14504a;
    }

    public C5119h(Context context) {
        this.f14508e = context;
    }

    /* renamed from: b */
    public void m15926b() {
        try {
            C5134c.m15996b().m15998a(new b());
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: a */
    public void m15925a(int i11, boolean z11) {
        try {
            if (f14506c) {
                return;
            }
            f14506c = true;
            C5106b c5106b = new C5106b(this.f14508e);
            if (!z11 && C5125f.m15968c().equals(c5106b.m15790c())) {
                f14506c = false;
            } else {
                C5134c.m15996b().m15998a(new a(i11));
            }
        } catch (Throwable th2) {
            f14506c = false;
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: a */
    public void m15923a(int i11) {
        try {
            C5134c.m15996b().m15998a(new c(i11));
            m15925a(5, false);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: a */
    public void m15924a(int i11, int i12) {
        try {
            C5134c.m15996b().m15998a(new d(i11, i12));
            m15925a(5, false);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: a */
    public void m15922a() {
        try {
            C5134c.m15996b().m15998a(new e());
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }
}
