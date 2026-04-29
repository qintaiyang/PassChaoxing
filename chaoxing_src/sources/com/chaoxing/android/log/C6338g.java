package com.chaoxing.android.log;

import android.content.Context;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.log.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6338g implements InterfaceC6344m {

    /* renamed from: i */
    public static final int f19513i = 60;

    /* renamed from: j */
    public static final long f19514j = 1073741824;

    /* renamed from: k */
    public static final long f19515k = 1073741824;

    /* renamed from: l */
    public static final ExecutorService f19516l = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    public final boolean f19517a;

    /* renamed from: b */
    public final Context f19518b;

    /* renamed from: c */
    public final boolean f19519c;

    /* renamed from: d */
    public final File f19520d;

    /* renamed from: e */
    public final String f19521e;

    /* renamed from: f */
    public final long f19522f;

    /* renamed from: g */
    public final InterfaceC6345n f19523g;

    /* renamed from: h */
    public final boolean f19524h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.log.g$b */
    public static class b {

        /* renamed from: a */
        public boolean f19525a = false;

        /* renamed from: b */
        public Context f19526b;

        /* renamed from: c */
        public boolean f19527c;

        /* renamed from: d */
        public File f19528d;

        /* renamed from: e */
        public String f19529e;

        /* renamed from: f */
        public long f19530f;

        /* renamed from: g */
        public InterfaceC6345n f19531g;

        /* renamed from: h */
        public InterfaceC6345n f19532h;

        /* renamed from: i */
        public boolean f19533i;

        /* renamed from: j */
        public boolean f19534j;

        public b() {
        }

        /* renamed from: k */
        public b m22968k() {
            this.f19534j = true;
            return this;
        }

        /* renamed from: a */
        public C6338g m22958a() {
            return new C6338g(this);
        }

        /* renamed from: c */
        public void m22960c(String str) {
            m22959b(new TextLog(str));
        }

        /* renamed from: d */
        public b m22961d(boolean z11) {
            this.f19527c = z11;
            return this;
        }

        /* renamed from: e */
        public b m22962e(File file) {
            this.f19528d = file;
            this.f19533i = false;
            return this;
        }

        /* renamed from: f */
        public b m22963f(long j11) {
            this.f19530f = j11;
            return this;
        }

        /* renamed from: g */
        public b m22964g(boolean z11) {
            this.f19533i = z11;
            return this;
        }

        /* renamed from: h */
        public b m22965h(InterfaceC6345n interfaceC6345n) {
            this.f19532h = interfaceC6345n;
            return this;
        }

        /* renamed from: i */
        public b m22966i(String str) {
            this.f19529e = str;
            this.f19533i = false;
            return this;
        }

        /* renamed from: j */
        public b m22967j(InterfaceC6345n interfaceC6345n) {
            this.f19531g = interfaceC6345n;
            return this;
        }

        public b(Context context) {
            this.f19526b = context;
        }

        /* renamed from: b */
        public void m22959b(Log log) {
            m22958a().mo22957a(log);
        }
    }

    public C6338g(b bVar) {
        this.f19517a = bVar.f19525a;
        this.f19518b = bVar.f19526b;
        this.f19519c = bVar.f19527c;
        this.f19520d = bVar.f19528d;
        this.f19521e = bVar.f19529e;
        this.f19522f = bVar.f19530f;
        this.f19523g = bVar.f19533i ? bVar.f19532h : bVar.f19531g;
        this.f19524h = bVar.f19534j;
    }

    @Override // com.chaoxing.android.log.InterfaceC6344m
    /* renamed from: a */
    public void mo22957a(final Log log) {
        InterfaceC6345n interfaceC6345n;
        if (!this.f19517a || log == null || (interfaceC6345n = this.f19523g) == null) {
            return;
        }
        if (this.f19524h) {
            interfaceC6345n.mo22969a(this, log);
        } else {
            f19516l.execute(new Runnable() { // from class: com.chaoxing.android.log.f
                @Override // java.lang.Runnable
                public final void run() {
                    C6338g c6338g = this.f19511a;
                    c6338g.f19523g.mo22969a(c6338g, log);
                }
            });
        }
    }
}
