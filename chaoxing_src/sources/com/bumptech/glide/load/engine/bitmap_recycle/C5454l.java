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
public class C5454l implements InterfaceC5447e {

    /* renamed from: k */
    public static final String f15908k = "LruBitmapPool";

    /* renamed from: l */
    public static final Bitmap.Config f15909l = Bitmap.Config.ARGB_8888;

    /* renamed from: a */
    public final InterfaceC5455m f15910a;

    /* renamed from: b */
    public final Set<Bitmap.Config> f15911b;

    /* renamed from: c */
    public final long f15912c;

    /* renamed from: d */
    public final a f15913d;

    /* renamed from: e */
    public long f15914e;

    /* renamed from: f */
    public long f15915f;

    /* renamed from: g */
    public int f15916g;

    /* renamed from: h */
    public int f15917h;

    /* renamed from: i */
    public int f15918i;

    /* renamed from: j */
    public int f15919j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.l$a */
    public interface a {
        /* renamed from: a */
        void mo17764a(Bitmap bitmap);

        /* renamed from: b */
        void mo17765b(Bitmap bitmap);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.l$c */
    public static class c implements a {

        /* renamed from: a */
        public final Set<Bitmap> f15920a = Collections.synchronizedSet(new HashSet());

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.C5454l.a
        /* renamed from: a */
        public void mo17764a(Bitmap bitmap) {
            if (!this.f15920a.contains(bitmap)) {
                this.f15920a.add(bitmap);
                return;
            }
            throw new IllegalStateException("Can't add already added bitmap: " + bitmap + " [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "]");
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.C5454l.a
        /* renamed from: b */
        public void mo17765b(Bitmap bitmap) {
            if (!this.f15920a.contains(bitmap)) {
                throw new IllegalStateException("Cannot remove bitmap not in tracker");
            }
            this.f15920a.remove(bitmap);
        }
    }

    public C5454l(long j11, InterfaceC5455m interfaceC5455m, Set<Bitmap.Config> set) {
        this.f15912c = j11;
        this.f15914e = j11;
        this.f15910a = interfaceC5455m;
        this.f15911b = set;
        this.f15913d = new b();
    }

    @TargetApi(19)
    /* renamed from: s */
    public static void m17753s(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    /* renamed from: u */
    public static void m17754u(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m17753s(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo17712a(int i11) {
        if (Log.isLoggable(f15908k, 3)) {
            Log.d(f15908k, "trimMemory, level=" + i11);
        }
        if (i11 >= 40 || (Build.VERSION.SDK_INT >= 23 && i11 >= 20)) {
            mo17713b();
        } else if (i11 >= 20 || i11 == 15) {
            m17763v(mo17716e() / 2);
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    /* renamed from: b */
    public void mo17713b() {
        if (Log.isLoggable(f15908k, 3)) {
            Log.d(f15908k, "clearMemory");
        }
        m17763v(0L);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    /* renamed from: c */
    public synchronized void mo17714c(float f11) {
        this.f15914e = Math.round(this.f15912c * f11);
        m17757l();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    /* renamed from: d */
    public synchronized void mo17715d(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f15910a.mo17701b(bitmap) <= this.f15914e && this.f15911b.contains(bitmap.getConfig())) {
                int iMo17701b = this.f15910a.mo17701b(bitmap);
                this.f15910a.mo17703d(bitmap);
                this.f15913d.mo17764a(bitmap);
                this.f15918i++;
                this.f15915f += iMo17701b;
                if (Log.isLoggable(f15908k, 2)) {
                    Log.v(f15908k, "Put bitmap in pool=" + this.f15910a.mo17702c(bitmap));
                }
                m17755j();
                m17757l();
                return;
            }
            if (Log.isLoggable(f15908k, 2)) {
                Log.v(f15908k, "Reject bitmap from pool, bitmap: " + this.f15910a.mo17702c(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f15911b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Nullable
    /* renamed from: q */
    public final synchronized Bitmap m17760q(int i11, int i12, @Nullable Bitmap.Config config) {
        Bitmap bitmapMo17704f;
        try {
            m17749h(config);
            bitmapMo17704f = this.f15910a.mo17704f(i11, i12, config != null ? config : f15909l);
            if (bitmapMo17704f == null) {
                if (Log.isLoggable(f15908k, 3)) {
                    Log.d(f15908k, "Missing bitmap=" + this.f15910a.mo17700a(i11, i12, config));
                }
                this.f15917h++;
            } else {
                this.f15916g++;
                this.f15915f -= this.f15910a.mo17701b(bitmapMo17704f);
                this.f15913d.mo17765b(bitmapMo17704f);
                m17754u(bitmapMo17704f);
            }
            if (Log.isLoggable(f15908k, 2)) {
                Log.v(f15908k, "Get bitmap=" + this.f15910a.mo17700a(i11, i12, config));
            }
            m17755j();
        } catch (Throwable th2) {
            throw th2;
        }
        return bitmapMo17704f;
    }

    /* renamed from: v */
    public final synchronized void m17763v(long j11) {
        while (this.f15915f > j11) {
            try {
                Bitmap bitmapRemoveLast = this.f15910a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable(f15908k, 5)) {
                        Log.w(f15908k, "Size mismatch, resetting");
                        m17756k();
                    }
                    this.f15915f = 0L;
                    return;
                }
                this.f15913d.mo17765b(bitmapRemoveLast);
                this.f15915f -= this.f15910a.mo17701b(bitmapRemoveLast);
                this.f15919j++;
                if (Log.isLoggable(f15908k, 3)) {
                    Log.d(f15908k, "Evicting bitmap=" + this.f15910a.mo17702c(bitmapRemoveLast));
                }
                m17755j();
                bitmapRemoveLast.recycle();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @TargetApi(26)
    /* renamed from: h */
    public static void m17749h(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    @NonNull
    /* renamed from: i */
    public static Bitmap m17750i(int i11, int i12, @Nullable Bitmap.Config config) {
        if (config == null) {
            config = f15909l;
        }
        return Bitmap.createBitmap(i11, i12, config);
    }

    @TargetApi(26)
    /* renamed from: o */
    public static Set<Bitmap.Config> m17751o() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i11 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i11 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: p */
    public static InterfaceC5455m m17752p() {
        return new C5458p();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    /* renamed from: e */
    public long mo17716e() {
        return this.f15914e;
    }

    /* renamed from: j */
    public final void m17755j() {
        if (Log.isLoggable(f15908k, 2)) {
            m17756k();
        }
    }

    /* renamed from: k */
    public final void m17756k() {
        Log.v(f15908k, "Hits=" + this.f15916g + ", misses=" + this.f15917h + ", puts=" + this.f15918i + ", evictions=" + this.f15919j + ", currentSize=" + this.f15915f + ", maxSize=" + this.f15914e + "\nStrategy=" + this.f15910a);
    }

    /* renamed from: l */
    public final void m17757l() {
        m17763v(this.f15914e);
    }

    /* renamed from: m */
    public long m17758m() {
        return this.f15919j;
    }

    /* renamed from: n */
    public long m17759n() {
        return this.f15915f;
    }

    /* renamed from: r */
    public long m17761r() {
        return this.f15916g;
    }

    /* renamed from: t */
    public long m17762t() {
        return this.f15917h;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    @NonNull
    /* renamed from: f */
    public Bitmap mo17717f(int i11, int i12, Bitmap.Config config) {
        Bitmap bitmapM17760q = m17760q(i11, i12, config);
        if (bitmapM17760q != null) {
            bitmapM17760q.eraseColor(0);
            return bitmapM17760q;
        }
        return m17750i(i11, i12, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e
    @NonNull
    /* renamed from: g */
    public Bitmap mo17718g(int i11, int i12, Bitmap.Config config) {
        Bitmap bitmapM17760q = m17760q(i11, i12, config);
        if (bitmapM17760q == null) {
            return m17750i(i11, i12, config);
        }
        return bitmapM17760q;
    }

    public C5454l(long j11) {
        this(j11, m17752p(), m17751o());
    }

    public C5454l(long j11, Set<Bitmap.Config> set) {
        this(j11, m17752p(), set);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.l$b */
    public static final class b implements a {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.C5454l.a
        /* renamed from: a */
        public void mo17764a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.C5454l.a
        /* renamed from: b */
        public void mo17765b(Bitmap bitmap) {
        }
    }
}
