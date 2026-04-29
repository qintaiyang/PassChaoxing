package com.bumptech.glide.load.engine.bitmap_recycle;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4928l implements InterfaceC4921e {

    /* renamed from: k */
    public static final String f14181k = "LruBitmapPool";

    /* renamed from: l */
    public static final Bitmap.Config f14182l = Bitmap.Config.ARGB_8888;

    /* renamed from: a */
    public final InterfaceC4929m f14183a;

    /* renamed from: b */
    public final Set<Bitmap.Config> f14184b;

    /* renamed from: c */
    public final long f14185c;

    /* renamed from: d */
    public final a f14186d;

    /* renamed from: e */
    public long f14187e;

    /* renamed from: f */
    public long f14188f;

    /* renamed from: g */
    public int f14189g;

    /* renamed from: h */
    public int f14190h;

    /* renamed from: i */
    public int f14191i;

    /* renamed from: j */
    public int f14192j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.l$a */
    public interface a {
        /* renamed from: a */
        void mo14494a(Bitmap bitmap);

        /* renamed from: b */
        void mo14495b(Bitmap bitmap);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.l$c */
    public static class c implements a {

        /* renamed from: a */
        public final Set<Bitmap> f14193a = Collections.synchronizedSet(new HashSet());

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.C4928l.a
        /* renamed from: a */
        public void mo14494a(Bitmap bitmap) {
            if (!this.f14193a.contains(bitmap)) {
                this.f14193a.add(bitmap);
                return;
            }
            throw new IllegalStateException("Can't add already added bitmap: " + bitmap + " [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "]");
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.C4928l.a
        /* renamed from: b */
        public void mo14495b(Bitmap bitmap) {
            if (!this.f14193a.contains(bitmap)) {
                throw new IllegalStateException("Cannot remove bitmap not in tracker");
            }
            this.f14193a.remove(bitmap);
        }
    }

    public C4928l(long j9, InterfaceC4929m interfaceC4929m, Set<Bitmap.Config> set) {
        this.f14185c = j9;
        this.f14187e = j9;
        this.f14183a = interfaceC4929m;
        this.f14184b = set;
        this.f14186d = new b();
    }

    @TargetApi(19)
    /* renamed from: s */
    public static void m14483s(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    /* renamed from: u */
    public static void m14484u(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m14483s(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo14442a(int i9) {
        if (Log.isLoggable(f14181k, 3)) {
            Log.d(f14181k, "trimMemory, level=" + i9);
        }
        if (i9 >= 40 || (Build.VERSION.SDK_INT >= 23 && i9 >= 20)) {
            mo14443b();
        } else if (i9 >= 20 || i9 == 15) {
            m14493v(mo14446e() / 2);
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    /* renamed from: b */
    public void mo14443b() {
        if (Log.isLoggable(f14181k, 3)) {
            Log.d(f14181k, "clearMemory");
        }
        m14493v(0L);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    /* renamed from: c */
    public synchronized void mo14444c(float f10) {
        this.f14187e = Math.round(this.f14185c * f10);
        m14487l();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    /* renamed from: d */
    public synchronized void mo14445d(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f14183a.mo14431b(bitmap) <= this.f14187e && this.f14184b.contains(bitmap.getConfig())) {
                int iMo14431b = this.f14183a.mo14431b(bitmap);
                this.f14183a.mo14433d(bitmap);
                this.f14186d.mo14494a(bitmap);
                this.f14191i++;
                this.f14188f += iMo14431b;
                if (Log.isLoggable(f14181k, 2)) {
                    Log.v(f14181k, "Put bitmap in pool=" + this.f14183a.mo14432c(bitmap));
                }
                m14485j();
                m14487l();
                return;
            }
            if (Log.isLoggable(f14181k, 2)) {
                Log.v(f14181k, "Reject bitmap from pool, bitmap: " + this.f14183a.mo14432c(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f14184b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    /* renamed from: q */
    public final synchronized Bitmap m14490q(int i9, int i10, @Nullable Bitmap.Config config) {
        Bitmap bitmapMo14434f;
        try {
            m14479h(config);
            bitmapMo14434f = this.f14183a.mo14434f(i9, i10, config != null ? config : f14182l);
            if (bitmapMo14434f == null) {
                if (Log.isLoggable(f14181k, 3)) {
                    Log.d(f14181k, "Missing bitmap=" + this.f14183a.mo14430a(i9, i10, config));
                }
                this.f14190h++;
            } else {
                this.f14189g++;
                this.f14188f -= this.f14183a.mo14431b(bitmapMo14434f);
                this.f14186d.mo14495b(bitmapMo14434f);
                m14484u(bitmapMo14434f);
            }
            if (Log.isLoggable(f14181k, 2)) {
                Log.v(f14181k, "Get bitmap=" + this.f14183a.mo14430a(i9, i10, config));
            }
            m14485j();
        } catch (Throwable th) {
            throw th;
        }
        return bitmapMo14434f;
    }

    /* renamed from: v */
    public final synchronized void m14493v(long j9) {
        while (this.f14188f > j9) {
            try {
                Bitmap bitmapRemoveLast = this.f14183a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable(f14181k, 5)) {
                        Log.w(f14181k, "Size mismatch, resetting");
                        m14486k();
                    }
                    this.f14188f = 0L;
                    return;
                }
                this.f14186d.mo14495b(bitmapRemoveLast);
                this.f14188f -= this.f14183a.mo14431b(bitmapRemoveLast);
                this.f14192j++;
                if (Log.isLoggable(f14181k, 3)) {
                    Log.d(f14181k, "Evicting bitmap=" + this.f14183a.mo14432c(bitmapRemoveLast));
                }
                m14485j();
                bitmapRemoveLast.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @TargetApi(26)
    /* renamed from: h */
    public static void m14479h(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    @NonNull
    /* renamed from: i */
    public static Bitmap m14480i(int i9, int i10, @Nullable Bitmap.Config config) {
        if (config == null) {
            config = f14182l;
        }
        return Bitmap.createBitmap(i9, i10, config);
    }

    @TargetApi(26)
    /* renamed from: o */
    public static Set<Bitmap.Config> m14481o() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i9 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i9 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: p */
    public static InterfaceC4929m m14482p() {
        return new C4932p();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    /* renamed from: e */
    public long mo14446e() {
        return this.f14187e;
    }

    /* renamed from: j */
    public final void m14485j() {
        if (Log.isLoggable(f14181k, 2)) {
            m14486k();
        }
    }

    /* renamed from: k */
    public final void m14486k() {
        Log.v(f14181k, "Hits=" + this.f14189g + ", misses=" + this.f14190h + ", puts=" + this.f14191i + ", evictions=" + this.f14192j + ", currentSize=" + this.f14188f + ", maxSize=" + this.f14187e + "\nStrategy=" + this.f14183a);
    }

    /* renamed from: l */
    public final void m14487l() {
        m14493v(this.f14187e);
    }

    /* renamed from: m */
    public long m14488m() {
        return this.f14192j;
    }

    /* renamed from: n */
    public long m14489n() {
        return this.f14188f;
    }

    /* renamed from: r */
    public long m14491r() {
        return this.f14189g;
    }

    /* renamed from: t */
    public long m14492t() {
        return this.f14190h;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    @NonNull
    /* renamed from: f */
    public Bitmap mo14447f(int i9, int i10, Bitmap.Config config) {
        Bitmap bitmapM14490q = m14490q(i9, i10, config);
        if (bitmapM14490q != null) {
            bitmapM14490q.eraseColor(0);
            return bitmapM14490q;
        }
        return m14480i(i9, i10, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e
    @NonNull
    /* renamed from: g */
    public Bitmap mo14448g(int i9, int i10, Bitmap.Config config) {
        Bitmap bitmapM14490q = m14490q(i9, i10, config);
        if (bitmapM14490q == null) {
            return m14480i(i9, i10, config);
        }
        return bitmapM14490q;
    }

    public C4928l(long j9) {
        this(j9, m14482p(), m14481o());
    }

    public C4928l(long j9, Set<Bitmap.Config> set) {
        this(j9, m14482p(), set);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.l$b */
    public static final class b implements a {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.C4928l.a
        /* renamed from: a */
        public void mo14494a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.C4928l.a
        /* renamed from: b */
        public void mo14495b(Bitmap bitmap) {
        }
    }
}
