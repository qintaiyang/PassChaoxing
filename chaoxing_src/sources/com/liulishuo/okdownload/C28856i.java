package com.liulishuo.okdownload;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import com.liulishuo.okdownload.core.dispatcher.C28833a;
import com.liulishuo.okdownload.core.dispatcher.C28834b;
import com.liulishuo.okdownload.core.download.C28841g;
import com.liulishuo.okdownload.core.file.C28847d;
import com.liulishuo.okdownload.core.file.C28850g;
import com.liulishuo.okdownload.core.file.InterfaceC28846c;
import p559ez.InterfaceC32922g;
import p559ez.InterfaceC32924i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28856i {

    /* renamed from: j */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C28856i f108652j;

    /* renamed from: a */
    public final C28834b f108653a;

    /* renamed from: b */
    public final C28833a f108654b;

    /* renamed from: c */
    public final InterfaceC32922g f108655c;

    /* renamed from: d */
    public final InterfaceC28831a.b f108656d;

    /* renamed from: e */
    public final InterfaceC28846c.a f108657e;

    /* renamed from: f */
    public final C28850g f108658f;

    /* renamed from: g */
    public final C28841g f108659g;

    /* renamed from: h */
    public final Context f108660h;

    /* renamed from: i */
    @Nullable
    public InterfaceC28852e f108661i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.i$a */
    public static class a {

        /* renamed from: a */
        public C28834b f108662a;

        /* renamed from: b */
        public C28833a f108663b;

        /* renamed from: c */
        public InterfaceC32924i f108664c;

        /* renamed from: d */
        public InterfaceC28831a.b f108665d;

        /* renamed from: e */
        public C28850g f108666e;

        /* renamed from: f */
        public C28841g f108667f;

        /* renamed from: g */
        public InterfaceC28846c.a f108668g;

        /* renamed from: h */
        public InterfaceC28852e f108669h;

        /* renamed from: i */
        public final Context f108670i;

        /* renamed from: a */
        public C28856i m115336a() {
            if (this.f108662a == null) {
                this.f108662a = new C28834b();
            }
            if (this.f108663b == null) {
                this.f108663b = new C28833a();
            }
            if (this.f108664c == null) {
                this.f108664c = C28829c.m115073g(this.f108670i);
            }
            if (this.f108665d == null) {
                this.f108665d = C28829c.m115072f();
            }
            if (this.f108668g == null) {
                this.f108668g = new C28847d.a();
            }
            if (this.f108666e == null) {
                this.f108666e = new C28850g();
            }
            if (this.f108667f == null) {
                this.f108667f = new C28841g();
            }
            C28856i c28856i = new C28856i(this.f108670i, this.f108662a, this.f108663b, this.f108664c, this.f108665d, this.f108668g, this.f108666e, this.f108667f);
            c28856i.m115335j(this.f108669h);
            C28829c.m115075i("OkDownload", "downloadStore[" + this.f108664c + "] connectionFactory[" + this.f108665d);
            return c28856i;
        }

        /* renamed from: b */
        public a m115337b(C28833a c28833a) {
            this.f108663b = c28833a;
            return this;
        }

        /* renamed from: c */
        public a m115338c(InterfaceC28831a.b bVar) {
            this.f108665d = bVar;
            return this;
        }

        /* renamed from: d */
        public a m115339d(C28834b c28834b) {
            this.f108662a = c28834b;
            return this;
        }

        /* renamed from: e */
        public a m115340e(InterfaceC32924i interfaceC32924i) {
            this.f108664c = interfaceC32924i;
            return this;
        }

        /* renamed from: f */
        public a m115341f(C28841g c28841g) {
            this.f108667f = c28841g;
            return this;
        }

        /* renamed from: g */
        public a m115342g(InterfaceC28852e interfaceC28852e) {
            this.f108669h = interfaceC28852e;
            return this;
        }

        /* renamed from: h */
        public a m115343h(InterfaceC28846c.a aVar) {
            this.f108668g = aVar;
            return this;
        }

        /* renamed from: i */
        public a m115344i(C28850g c28850g) {
            this.f108666e = c28850g;
            return this;
        }

        public a(@NonNull Context context) {
            this.f108670i = context.getApplicationContext();
        }
    }

    /* renamed from: k */
    public static void m115324k(@NonNull C28856i c28856i) {
        if (f108652j != null) {
            throw new IllegalArgumentException("OkDownload must be null.");
        }
        synchronized (C28856i.class) {
            try {
                if (f108652j != null) {
                    throw new IllegalArgumentException("OkDownload must be null.");
                }
                f108652j = c28856i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: l */
    public static C28856i m115325l() {
        if (f108652j == null) {
            synchronized (C28856i.class) {
                try {
                    if (f108652j == null) {
                        Context context = OkDownloadProvider.f108427a;
                        if (context == null) {
                            throw new IllegalStateException("context == null");
                        }
                        f108652j = new a(context).m115336a();
                    }
                } finally {
                }
            }
        }
        return f108652j;
    }

    /* renamed from: a */
    public InterfaceC32922g m115326a() {
        return this.f108655c;
    }

    /* renamed from: b */
    public C28833a m115327b() {
        return this.f108654b;
    }

    /* renamed from: c */
    public InterfaceC28831a.b m115328c() {
        return this.f108656d;
    }

    /* renamed from: d */
    public Context m115329d() {
        return this.f108660h;
    }

    /* renamed from: e */
    public C28834b m115330e() {
        return this.f108653a;
    }

    /* renamed from: f */
    public C28841g m115331f() {
        return this.f108659g;
    }

    @Nullable
    /* renamed from: g */
    public InterfaceC28852e m115332g() {
        return this.f108661i;
    }

    /* renamed from: h */
    public InterfaceC28846c.a m115333h() {
        return this.f108657e;
    }

    /* renamed from: i */
    public C28850g m115334i() {
        return this.f108658f;
    }

    /* renamed from: j */
    public void m115335j(@Nullable InterfaceC28852e interfaceC28852e) {
        this.f108661i = interfaceC28852e;
    }

    public C28856i(Context context, C28834b c28834b, C28833a c28833a, InterfaceC32924i interfaceC32924i, InterfaceC28831a.b bVar, InterfaceC28846c.a aVar, C28850g c28850g, C28841g c28841g) {
        this.f108660h = context;
        this.f108653a = c28834b;
        this.f108654b = c28833a;
        this.f108655c = interfaceC32924i;
        this.f108656d = bVar;
        this.f108657e = aVar;
        this.f108658f = c28850g;
        this.f108659g = c28841g;
        c28834b.m115128C(C28829c.m115074h(interfaceC32924i));
    }
}
