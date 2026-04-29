package com.bumptech.glide.load.resource.gif;

import a4.f;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.C4888j;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.ComponentCallbacks2C4889k;
import com.bumptech.glide.load.engine.AbstractC4941h;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.bumptech.glide.request.C5050h;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p017b4.C2599e;
import p028c4.C2669l;
import p028c4.C2671n;
import p265l3.InterfaceC6122a;
import p275m3.InterfaceC6223b;
import p275m3.InterfaceC6229h;
import p411z3.AbstractC7891e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.gif.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5019a {

    /* renamed from: a */
    public final InterfaceC6122a f14604a;

    /* renamed from: b */
    public final Handler f14605b;

    /* renamed from: c */
    public final List<b> f14606c;

    /* renamed from: d */
    public final ComponentCallbacks2C4889k f14607d;

    /* renamed from: e */
    public final InterfaceC4921e f14608e;

    /* renamed from: f */
    public boolean f14609f;

    /* renamed from: g */
    public boolean f14610g;

    /* renamed from: h */
    public boolean f14611h;

    /* renamed from: i */
    public C4888j<Bitmap> f14612i;

    /* renamed from: j */
    public a f14613j;

    /* renamed from: k */
    public boolean f14614k;

    /* renamed from: l */
    public a f14615l;

    /* renamed from: m */
    public Bitmap f14616m;

    /* renamed from: n */
    public InterfaceC6229h<Bitmap> f14617n;

    /* renamed from: o */
    public a f14618o;

    /* renamed from: p */
    @Nullable
    public d f14619p;

    /* renamed from: q */
    public int f14620q;

    /* renamed from: r */
    public int f14621r;

    /* renamed from: s */
    public int f14622s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.gif.a$a */
    public static class a extends AbstractC7891e<Bitmap> {

        /* renamed from: d */
        public final Handler f14623d;

        /* renamed from: e */
        public final int f14624e;

        /* renamed from: f */
        public final long f14625f;

        /* renamed from: g */
        public Bitmap f14626g;

        @Override // p411z3.InterfaceC7902p
        /* renamed from: f */
        public void mo14229f(@Nullable Drawable drawable) {
            this.f14626g = null;
        }

        /* renamed from: a */
        public Bitmap m14863a() {
            return this.f14626g;
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo2181b(@NonNull Bitmap bitmap, @Nullable f<? super Bitmap> fVar) {
            this.f14626g = bitmap;
            this.f14623d.sendMessageAtTime(this.f14623d.obtainMessage(1, this), this.f14625f);
        }

        public a(Handler handler, int i9, long j9) {
            this.f14623d = handler;
            this.f14624e = i9;
            this.f14625f = j9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.gif.a$b */
    public interface b {
        /* renamed from: a */
        void mo14820a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.gif.a$c */
    public class c implements Handler.Callback {

        /* renamed from: b */
        public static final int f14627b = 1;

        /* renamed from: c */
        public static final int f14628c = 2;

        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i9 = message.what;
            if (i9 == 1) {
                C5019a.this.m14854o((a) message.obj);
                return true;
            }
            if (i9 != 2) {
                return false;
            }
            C5019a.this.f14607d.m14327y((a) message.obj);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.gif.a$d */
    public interface d {
        /* renamed from: a */
        void m14865a();
    }

    public C5019a(ComponentCallbacks2C4877c componentCallbacks2C4877c, InterfaceC6122a interfaceC6122a, int i9, int i10, InterfaceC6229h<Bitmap> interfaceC6229h, Bitmap bitmap) {
        this(componentCallbacks2C4877c.m14106h(), ComponentCallbacks2C4877c.m14084E(componentCallbacks2C4877c.m14108j()), interfaceC6122a, null, m14841k(ComponentCallbacks2C4877c.m14084E(componentCallbacks2C4877c.m14108j()), i9, i10), interfaceC6229h, bitmap);
    }

    /* renamed from: u */
    public final void m14860u() {
        this.f14609f = false;
    }

    /* renamed from: g */
    public static InterfaceC6223b m14840g() {
        return new C2599e(Double.valueOf(Math.random()));
    }

    /* renamed from: a */
    public void m14842a() {
        this.f14606c.clear();
        m14855p();
        m14860u();
        a aVar = this.f14613j;
        if (aVar != null) {
            this.f14607d.m14327y(aVar);
            this.f14613j = null;
        }
        a aVar2 = this.f14615l;
        if (aVar2 != null) {
            this.f14607d.m14327y(aVar2);
            this.f14615l = null;
        }
        a aVar3 = this.f14618o;
        if (aVar3 != null) {
            this.f14607d.m14327y(aVar3);
            this.f14618o = null;
        }
        this.f14604a.clear();
        this.f14614k = true;
    }

    /* renamed from: b */
    public ByteBuffer m14843b() {
        return this.f14604a.getData().asReadOnlyBuffer();
    }

    /* renamed from: c */
    public Bitmap m14844c() {
        a aVar = this.f14613j;
        return aVar != null ? aVar.m14863a() : this.f14616m;
    }

    /* renamed from: d */
    public int m14845d() {
        a aVar = this.f14613j;
        if (aVar != null) {
            return aVar.f14624e;
        }
        return -1;
    }

    /* renamed from: e */
    public Bitmap m14846e() {
        return this.f14616m;
    }

    /* renamed from: f */
    public int m14847f() {
        return this.f14604a.mo20550i();
    }

    /* renamed from: h */
    public InterfaceC6229h<Bitmap> m14848h() {
        return this.f14617n;
    }

    /* renamed from: i */
    public int m14849i() {
        return this.f14622s;
    }

    /* renamed from: j */
    public int m14850j() {
        return this.f14604a.mo20552k();
    }

    /* renamed from: l */
    public int m14851l() {
        return this.f14604a.mo20549h() + this.f14620q;
    }

    /* renamed from: m */
    public int m14852m() {
        return this.f14621r;
    }

    /* renamed from: n */
    public final void m14853n() {
        if (!this.f14609f || this.f14610g) {
            return;
        }
        if (this.f14611h) {
            C2669l.m2148a(this.f14618o == null, "Pending target must be null when starting from the first frame");
            this.f14604a.mo20546e();
            this.f14611h = false;
        }
        a aVar = this.f14618o;
        if (aVar != null) {
            this.f14618o = null;
            m14854o(aVar);
            return;
        }
        this.f14610g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + this.f14604a.mo20554m();
        this.f14604a.advance();
        this.f14615l = new a(this.f14605b, this.f14604a.mo20547f(), jUptimeMillis);
        this.f14612i.mo14265b(C5050h.m15105p1(m14840g())).mo14238j(this.f14604a).m14274j1(this.f14615l);
    }

    @VisibleForTesting
    /* renamed from: o */
    public void m14854o(a aVar) {
        d dVar = this.f14619p;
        if (dVar != null) {
            dVar.m14865a();
        }
        this.f14610g = false;
        if (this.f14614k) {
            this.f14605b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f14609f) {
            if (this.f14611h) {
                this.f14605b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f14618o = aVar;
                return;
            }
        }
        if (aVar.m14863a() != null) {
            m14855p();
            a aVar2 = this.f14613j;
            this.f14613j = aVar;
            for (int size = this.f14606c.size() - 1; size >= 0; size--) {
                this.f14606c.get(size).mo14820a();
            }
            if (aVar2 != null) {
                this.f14605b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        m14853n();
    }

    /* renamed from: p */
    public final void m14855p() {
        Bitmap bitmap = this.f14616m;
        if (bitmap != null) {
            this.f14608e.mo14445d(bitmap);
            this.f14616m = null;
        }
    }

    /* renamed from: r */
    public void m14857r() {
        C2669l.m2148a(!this.f14609f, "Can't restart a running animation");
        this.f14611h = true;
        a aVar = this.f14618o;
        if (aVar != null) {
            this.f14607d.m14327y(aVar);
            this.f14618o = null;
        }
    }

    @VisibleForTesting
    /* renamed from: s */
    public void m14858s(@Nullable d dVar) {
        this.f14619p = dVar;
    }

    /* renamed from: t */
    public final void m14859t() {
        if (this.f14609f) {
            return;
        }
        this.f14609f = true;
        this.f14614k = false;
        m14853n();
    }

    /* renamed from: v */
    public void m14861v(b bVar) {
        if (this.f14614k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f14606c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f14606c.isEmpty();
        this.f14606c.add(bVar);
        if (zIsEmpty) {
            m14859t();
        }
    }

    /* renamed from: w */
    public void m14862w(b bVar) {
        this.f14606c.remove(bVar);
        if (this.f14606c.isEmpty()) {
            m14860u();
        }
    }

    /* renamed from: k */
    public static C4888j<Bitmap> m14841k(ComponentCallbacks2C4889k componentCallbacks2C4889k, int i9, int i10) {
        return componentCallbacks2C4889k.m14322t().mo14265b(C5050h.m15088Y0(AbstractC4941h.f14275b).m15022R0(true).m15002H0(true).m15064w0(i9, i10));
    }

    /* renamed from: q */
    public void m14856q(InterfaceC6229h<Bitmap> interfaceC6229h, Bitmap bitmap) {
        this.f14617n = (InterfaceC6229h) C2669l.m2151d(interfaceC6229h);
        this.f14616m = (Bitmap) C2669l.m2151d(bitmap);
        this.f14612i = this.f14612i.mo14265b(new C5050h().m15014N0(interfaceC6229h));
        this.f14620q = C2671n.m2160h(bitmap);
        this.f14621r = bitmap.getWidth();
        this.f14622s = bitmap.getHeight();
    }

    public C5019a(InterfaceC4921e interfaceC4921e, ComponentCallbacks2C4889k componentCallbacks2C4889k, InterfaceC6122a interfaceC6122a, Handler handler, C4888j<Bitmap> c4888j, InterfaceC6229h<Bitmap> interfaceC6229h, Bitmap bitmap) {
        this.f14606c = new ArrayList();
        this.f14607d = componentCallbacks2C4889k;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f14608e = interfaceC4921e;
        this.f14605b = handler;
        this.f14612i = c4888j;
        this.f14604a = interfaceC6122a;
        m14856q(interfaceC6229h, bitmap);
    }
}
