package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.C5414j;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.request.C5576h;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p005a4.InterfaceC0070f;
import p040b4.C2867e;
import p058c4.C3114l;
import p058c4.C3116n;
import p1144z3.AbstractC41852e;
import p732l3.InterfaceC37310a;
import p758m3.InterfaceC37612b;
import p758m3.InterfaceC37618h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.gif.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5545a {

    /* renamed from: a */
    public final InterfaceC37310a f16331a;

    /* renamed from: b */
    public final Handler f16332b;

    /* renamed from: c */
    public final List<b> f16333c;

    /* renamed from: d */
    public final ComponentCallbacks2C5415k f16334d;

    /* renamed from: e */
    public final InterfaceC5447e f16335e;

    /* renamed from: f */
    public boolean f16336f;

    /* renamed from: g */
    public boolean f16337g;

    /* renamed from: h */
    public boolean f16338h;

    /* renamed from: i */
    public C5414j<Bitmap> f16339i;

    /* renamed from: j */
    public a f16340j;

    /* renamed from: k */
    public boolean f16341k;

    /* renamed from: l */
    public a f16342l;

    /* renamed from: m */
    public Bitmap f16343m;

    /* renamed from: n */
    public InterfaceC37618h<Bitmap> f16344n;

    /* renamed from: o */
    public a f16345o;

    /* renamed from: p */
    @Nullable
    public d f16346p;

    /* renamed from: q */
    public int f16347q;

    /* renamed from: r */
    public int f16348r;

    /* renamed from: s */
    public int f16349s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.gif.a$a */
    public static class a extends AbstractC41852e<Bitmap> {

        /* renamed from: d */
        public final Handler f16350d;

        /* renamed from: e */
        public final int f16351e;

        /* renamed from: f */
        public final long f16352f;

        /* renamed from: g */
        public Bitmap f16353g;

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: f */
        public void mo17499f(@Nullable Drawable drawable) {
            this.f16353g = null;
        }

        /* renamed from: a */
        public Bitmap m18133a() {
            return this.f16353g;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Bitmap bitmap, @Nullable InterfaceC0070f<? super Bitmap> interfaceC0070f) {
            this.f16353g = bitmap;
            this.f16350d.sendMessageAtTime(this.f16350d.obtainMessage(1, this), this.f16352f);
        }

        public a(Handler handler, int i11, long j11) {
            this.f16350d = handler;
            this.f16351e = i11;
            this.f16352f = j11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.gif.a$b */
    public interface b {
        /* renamed from: a */
        void mo18090a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.gif.a$c */
    public class c implements Handler.Callback {

        /* renamed from: b */
        public static final int f16354b = 1;

        /* renamed from: c */
        public static final int f16355c = 2;

        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == 1) {
                C5545a.this.m18124o((a) message.obj);
                return true;
            }
            if (i11 != 2) {
                return false;
            }
            C5545a.this.f16334d.m17597y((a) message.obj);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.gif.a$d */
    public interface d {
        /* renamed from: a */
        void m18135a();
    }

    public C5545a(ComponentCallbacks2C5403c componentCallbacks2C5403c, InterfaceC37310a interfaceC37310a, int i11, int i12, InterfaceC37618h<Bitmap> interfaceC37618h, Bitmap bitmap) {
        this(componentCallbacks2C5403c.m17376h(), ComponentCallbacks2C5403c.m17354E(componentCallbacks2C5403c.m17378j()), interfaceC37310a, null, m18111k(ComponentCallbacks2C5403c.m17354E(componentCallbacks2C5403c.m17378j()), i11, i12), interfaceC37618h, bitmap);
    }

    /* renamed from: u */
    public final void m18130u() {
        this.f16336f = false;
    }

    /* renamed from: g */
    public static InterfaceC37612b m18110g() {
        return new C2867e(Double.valueOf(Math.random()));
    }

    /* renamed from: a */
    public void m18112a() {
        this.f16333c.clear();
        m18125p();
        m18130u();
        a aVar = this.f16340j;
        if (aVar != null) {
            this.f16334d.m17597y(aVar);
            this.f16340j = null;
        }
        a aVar2 = this.f16342l;
        if (aVar2 != null) {
            this.f16334d.m17597y(aVar2);
            this.f16342l = null;
        }
        a aVar3 = this.f16345o;
        if (aVar3 != null) {
            this.f16334d.m17597y(aVar3);
            this.f16345o = null;
        }
        this.f16331a.clear();
        this.f16341k = true;
    }

    /* renamed from: b */
    public ByteBuffer m18113b() {
        return this.f16331a.getData().asReadOnlyBuffer();
    }

    /* renamed from: c */
    public Bitmap m18114c() {
        a aVar = this.f16340j;
        return aVar != null ? aVar.m18133a() : this.f16343m;
    }

    /* renamed from: d */
    public int m18115d() {
        a aVar = this.f16340j;
        if (aVar != null) {
            return aVar.f16351e;
        }
        return -1;
    }

    /* renamed from: e */
    public Bitmap m18116e() {
        return this.f16343m;
    }

    /* renamed from: f */
    public int m18117f() {
        return this.f16331a.mo153519i();
    }

    /* renamed from: h */
    public InterfaceC37618h<Bitmap> m18118h() {
        return this.f16344n;
    }

    /* renamed from: i */
    public int m18119i() {
        return this.f16349s;
    }

    /* renamed from: j */
    public int m18120j() {
        return this.f16331a.mo153521k();
    }

    /* renamed from: l */
    public int m18121l() {
        return this.f16331a.mo153518h() + this.f16347q;
    }

    /* renamed from: m */
    public int m18122m() {
        return this.f16348r;
    }

    /* renamed from: n */
    public final void m18123n() {
        if (!this.f16336f || this.f16337g) {
            return;
        }
        if (this.f16338h) {
            C3114l.m5079a(this.f16345o == null, "Pending target must be null when starting from the first frame");
            this.f16331a.mo153515e();
            this.f16338h = false;
        }
        a aVar = this.f16345o;
        if (aVar != null) {
            this.f16345o = null;
            m18124o(aVar);
            return;
        }
        this.f16337g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + this.f16331a.mo153523m();
        this.f16331a.advance();
        this.f16342l = new a(this.f16332b, this.f16331a.mo153516f(), jUptimeMillis);
        this.f16339i.mo17535b(C5576h.m18375p1(m18110g())).mo17508j(this.f16331a).m17544j1(this.f16342l);
    }

    @VisibleForTesting
    /* renamed from: o */
    public void m18124o(a aVar) {
        d dVar = this.f16346p;
        if (dVar != null) {
            dVar.m18135a();
        }
        this.f16337g = false;
        if (this.f16341k) {
            this.f16332b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f16336f) {
            if (this.f16338h) {
                this.f16332b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f16345o = aVar;
                return;
            }
        }
        if (aVar.m18133a() != null) {
            m18125p();
            a aVar2 = this.f16340j;
            this.f16340j = aVar;
            for (int size = this.f16333c.size() - 1; size >= 0; size--) {
                this.f16333c.get(size).mo18090a();
            }
            if (aVar2 != null) {
                this.f16332b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        m18123n();
    }

    /* renamed from: p */
    public final void m18125p() {
        Bitmap bitmap = this.f16343m;
        if (bitmap != null) {
            this.f16335e.mo17715d(bitmap);
            this.f16343m = null;
        }
    }

    /* renamed from: r */
    public void m18127r() {
        C3114l.m5079a(!this.f16336f, "Can't restart a running animation");
        this.f16338h = true;
        a aVar = this.f16345o;
        if (aVar != null) {
            this.f16334d.m17597y(aVar);
            this.f16345o = null;
        }
    }

    @VisibleForTesting
    /* renamed from: s */
    public void m18128s(@Nullable d dVar) {
        this.f16346p = dVar;
    }

    /* renamed from: t */
    public final void m18129t() {
        if (this.f16336f) {
            return;
        }
        this.f16336f = true;
        this.f16341k = false;
        m18123n();
    }

    /* renamed from: v */
    public void m18131v(b bVar) {
        if (this.f16341k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f16333c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f16333c.isEmpty();
        this.f16333c.add(bVar);
        if (zIsEmpty) {
            m18129t();
        }
    }

    /* renamed from: w */
    public void m18132w(b bVar) {
        this.f16333c.remove(bVar);
        if (this.f16333c.isEmpty()) {
            m18130u();
        }
    }

    /* renamed from: k */
    public static C5414j<Bitmap> m18111k(ComponentCallbacks2C5415k componentCallbacks2C5415k, int i11, int i12) {
        return componentCallbacks2C5415k.mo17592t().mo17535b(C5576h.m18358Y0(AbstractC5467h.f16002b).mo18292R0(true).mo18272H0(true).mo18334w0(i11, i12));
    }

    /* renamed from: q */
    public void m18126q(InterfaceC37618h<Bitmap> interfaceC37618h, Bitmap bitmap) {
        this.f16344n = (InterfaceC37618h) C3114l.m5082d(interfaceC37618h);
        this.f16343m = (Bitmap) C3114l.m5082d(bitmap);
        this.f16339i = this.f16339i.mo17535b(new C5576h().mo18284N0(interfaceC37618h));
        this.f16347q = C3116n.m5091h(bitmap);
        this.f16348r = bitmap.getWidth();
        this.f16349s = bitmap.getHeight();
    }

    public C5545a(InterfaceC5447e interfaceC5447e, ComponentCallbacks2C5415k componentCallbacks2C5415k, InterfaceC37310a interfaceC37310a, Handler handler, C5414j<Bitmap> c5414j, InterfaceC37618h<Bitmap> interfaceC37618h, Bitmap bitmap) {
        this.f16333c = new ArrayList();
        this.f16334d = componentCallbacks2C5415k;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f16335e = interfaceC5447e;
        this.f16332b = handler;
        this.f16339i = c5414j;
        this.f16331a = interfaceC37310a;
        m18126q(interfaceC37618h, bitmap);
    }
}
