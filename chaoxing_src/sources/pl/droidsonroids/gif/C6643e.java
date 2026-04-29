package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.widget.MediaController;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p80.C6630a;
import p80.InterfaceC6631b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6643e extends Drawable implements Animatable, MediaController.MediaPlayerControl {

    /* renamed from: a */
    public final ScheduledThreadPoolExecutor f20034a;

    /* renamed from: b */
    public volatile boolean f20035b;

    /* renamed from: c */
    public long f20036c;

    /* renamed from: d */
    public final Rect f20037d;

    /* renamed from: e */
    public final Paint f20038e;

    /* renamed from: f */
    public final Bitmap f20039f;

    /* renamed from: g */
    public final GifInfoHandle f20040g;

    /* renamed from: h */
    public final ConcurrentLinkedQueue<InterfaceC6639a> f20041h;

    /* renamed from: i */
    public ColorStateList f20042i;

    /* renamed from: j */
    public PorterDuffColorFilter f20043j;

    /* renamed from: k */
    public PorterDuff.Mode f20044k;

    /* renamed from: l */
    public final boolean f20045l;

    /* renamed from: m */
    public final HandlerC6651m f20046m;

    /* renamed from: n */
    public final C6655q f20047n;

    /* renamed from: o */
    public final Rect f20048o;

    /* renamed from: p */
    public ScheduledFuture<?> f20049p;

    /* renamed from: q */
    public int f20050q;

    /* renamed from: r */
    public int f20051r;

    /* renamed from: s */
    public InterfaceC6631b f20052s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.e$a */
    public class a extends AbstractRunnableC6656s {
        public a(C6643e c6643e) {
            super(c6643e);
        }

        @Override // pl.droidsonroids.gif.AbstractRunnableC6656s
        public void doWork() {
            if (C6643e.this.f20040g.m21801C()) {
                C6643e.this.start();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.e$b */
    public class b extends AbstractRunnableC6656s {
        final /* synthetic */ int val$position;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C6643e c6643e, int i9) {
            super(c6643e);
            this.val$position = i9;
        }

        @Override // pl.droidsonroids.gif.AbstractRunnableC6656s
        public void doWork() {
            C6643e c6643e = C6643e.this;
            c6643e.f20040g.m21807I(this.val$position, c6643e.f20039f);
            this.mGifDrawable.f20046m.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.e$c */
    public class c extends AbstractRunnableC6656s {
        final /* synthetic */ int val$frameIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C6643e c6643e, int i9) {
            super(c6643e);
            this.val$frameIndex = i9;
        }

        @Override // pl.droidsonroids.gif.AbstractRunnableC6656s
        public void doWork() {
            C6643e c6643e = C6643e.this;
            c6643e.f20040g.m21805G(this.val$frameIndex, c6643e.f20039f);
            C6643e.this.f20046m.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    public C6643e(@NonNull Resources resources, @DrawableRes @RawRes int i9) throws Resources.NotFoundException, IOException {
        this(resources.openRawResourceFd(i9));
        float fM21955b = C6649k.m21955b(resources, i9);
        this.f20051r = (int) (this.f20040g.m21822i() * fM21955b);
        this.f20050q = (int) (this.f20040g.m21829q() * fM21955b);
    }

    /* renamed from: I */
    public final void m21882I() {
        this.f20035b = false;
        this.f20046m.removeMessages(-1);
        this.f20040g.m21799A();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        return 0;
    }

    @Override // android.graphics.drawable.Animatable, android.widget.MediaController.MediaPlayerControl
    public void start() {
        synchronized (this) {
            try {
                if (this.f20035b) {
                    return;
                }
                this.f20035b = true;
                m21883J(this.f20040g.m21802D());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        synchronized (this) {
            try {
                if (this.f20035b) {
                    this.f20035b = false;
                    m21886b();
                    this.f20040g.m21804F();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    /* renamed from: c */
    public static C6643e m21873c(@NonNull Resources resources, @DrawableRes @RawRes int i9) {
        try {
            return new C6643e(resources, i9);
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: A */
    public void m21874A(@IntRange(from = 0, m34to = 2147483647L) int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        synchronized (this.f20040g) {
            this.f20040g.m21807I(i9, this.f20039f);
        }
        this.f20046m.sendEmptyMessageAtTime(-1, 0L);
    }

    /* renamed from: B */
    public void m21875B(@IntRange(from = 0, m34to = 2147483647L) int i9) {
        if (i9 < 0) {
            throw new IndexOutOfBoundsException("Frame index is not positive");
        }
        this.f20034a.execute(new c(this, i9));
    }

    /* renamed from: C */
    public Bitmap m21876C(@IntRange(from = 0, m34to = 2147483647L) int i9) {
        Bitmap bitmapM21890g;
        if (i9 < 0) {
            throw new IndexOutOfBoundsException("Frame index is not positive");
        }
        synchronized (this.f20040g) {
            this.f20040g.m21805G(i9, this.f20039f);
            bitmapM21890g = m21890g();
        }
        this.f20046m.sendEmptyMessageAtTime(-1, 0L);
        return bitmapM21890g;
    }

    /* renamed from: D */
    public Bitmap m21877D(@IntRange(from = 0, m34to = 2147483647L) int i9) {
        Bitmap bitmapM21890g;
        if (i9 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        synchronized (this.f20040g) {
            this.f20040g.m21807I(i9, this.f20039f);
            bitmapM21890g = m21890g();
        }
        this.f20046m.sendEmptyMessageAtTime(-1, 0L);
        return bitmapM21890g;
    }

    /* renamed from: E */
    public void m21878E(@FloatRange(from = 0.0d) float f10) {
        C6630a c6630a = new C6630a(f10);
        this.f20052s = c6630a;
        c6630a.mo21771b(this.f20037d);
    }

    /* renamed from: F */
    public void m21879F(@IntRange(from = 0, m34to = 65535) int i9) {
        this.f20040g.m21808J(i9);
    }

    /* renamed from: G */
    public void m21880G(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        this.f20040g.m21810L(f10);
    }

    /* renamed from: H */
    public void m21881H(@Nullable InterfaceC6631b interfaceC6631b) {
        this.f20052s = interfaceC6631b;
        if (interfaceC6631b != null) {
            interfaceC6631b.mo21771b(this.f20037d);
        }
    }

    /* renamed from: J */
    public void m21883J(long j9) {
        if (this.f20045l) {
            this.f20036c = 0L;
            this.f20046m.sendEmptyMessageAtTime(-1, 0L);
        } else {
            m21886b();
            this.f20049p = this.f20034a.schedule(this.f20047n, Math.max(j9, 0L), TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: K */
    public final PorterDuffColorFilter m21884K(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* renamed from: a */
    public void m21885a(@NonNull InterfaceC6639a interfaceC6639a) {
        this.f20041h.add(interfaceC6639a);
    }

    /* renamed from: b */
    public final void m21886b() {
        ScheduledFuture<?> scheduledFuture = this.f20049p;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f20046m.removeMessages(-1);
    }

    /* renamed from: d */
    public long m21887d() {
        return this.f20040g.m21815b() + this.f20039f.getAllocationByteCount();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        boolean z9;
        if (this.f20043j == null || this.f20038e.getColorFilter() != null) {
            z9 = false;
        } else {
            this.f20038e.setColorFilter(this.f20043j);
            z9 = true;
        }
        InterfaceC6631b interfaceC6631b = this.f20052s;
        if (interfaceC6631b == null) {
            canvas.drawBitmap(this.f20039f, this.f20048o, this.f20037d, this.f20038e);
        } else {
            interfaceC6631b.mo21770a(canvas, this.f20038e, this.f20039f);
        }
        if (z9) {
            this.f20038e.setColorFilter(null);
        }
    }

    @Nullable
    /* renamed from: e */
    public String m21888e() {
        return this.f20040g.m21816c();
    }

    @FloatRange(from = 0.0d)
    /* renamed from: f */
    public float m21889f() {
        InterfaceC6631b interfaceC6631b = this.f20052s;
        if (interfaceC6631b instanceof C6630a) {
            return ((C6630a) interfaceC6631b).m21773d();
        }
        return 0.0f;
    }

    /* renamed from: g */
    public Bitmap m21890g() {
        Bitmap bitmap = this.f20039f;
        Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), this.f20039f.isMutable());
        bitmapCopy.setHasAlpha(this.f20039f.hasAlpha());
        return bitmapCopy;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f20038e.getAlpha();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        return 100;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f20038e.getColorFilter();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        return this.f20040g.m21819f();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        return this.f20040g.m21820g();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f20051r;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f20050q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (!this.f20040g.m21834v() || this.f20038e.getAlpha() < 255) ? -2 : -1;
    }

    /* renamed from: h */
    public int m21891h() {
        return this.f20040g.m21817d();
    }

    /* renamed from: i */
    public int m21892i() {
        int iM21818e = this.f20040g.m21818e();
        return (iM21818e == 0 || iM21818e < this.f20040g.m21823j()) ? iM21818e : iM21818e - 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return this.f20035b;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f20035b;
    }

    @NonNull
    /* renamed from: j */
    public GifError m21893j() {
        return GifError.fromCode(this.f20040g.m21825l());
    }

    /* renamed from: k */
    public int m21894k() {
        return this.f20039f.getRowBytes() * this.f20039f.getHeight();
    }

    /* renamed from: l */
    public int m21895l(@IntRange(from = 0) int i9) {
        return this.f20040g.m21821h(i9);
    }

    /* renamed from: m */
    public long m21896m() {
        return this.f20040g.m21828p();
    }

    /* renamed from: n */
    public int m21897n() {
        return this.f20040g.m21823j();
    }

    /* renamed from: o */
    public long m21898o() {
        return this.f20040g.m21824k();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f20037d.set(rect);
        InterfaceC6631b interfaceC6631b = this.f20052s;
        if (interfaceC6631b != null) {
            interfaceC6631b.mo21771b(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f20042i;
        if (colorStateList == null || (mode = this.f20044k) == null) {
            return false;
        }
        this.f20043j = m21884K(colorStateList, mode);
        return true;
    }

    /* renamed from: p */
    public int m21899p() {
        return this.f20040g.m21826n();
    }

    @NonNull
    /* renamed from: q */
    public final Paint m21900q() {
        return this.f20038e;
    }

    /* renamed from: r */
    public int m21901r(@IntRange(from = 0) int i9, @IntRange(from = 0) int i10) {
        if (i9 >= this.f20040g.m21829q()) {
            throw new IllegalArgumentException("x must be < width");
        }
        if (i10 < this.f20040g.m21822i()) {
            return this.f20039f.getPixel(i9, i10);
        }
        throw new IllegalArgumentException("y must be < height");
    }

    /* renamed from: s */
    public void m21902s(@NonNull int[] iArr) {
        this.f20039f.getPixels(iArr, 0, this.f20040g.m21829q(), 0, 0, this.f20040g.m21829q(), this.f20040g.m21822i());
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(@IntRange(from = 0, m34to = 2147483647L) int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        this.f20034a.execute(new b(this, i9));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, m34to = 255) int i9) {
        this.f20038e.setAlpha(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f20038e.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z9) {
        this.f20038e.setDither(z9);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z9) {
        this.f20038e.setFilterBitmap(z9);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f20042i = colorStateList;
        this.f20043j = m21884K(colorStateList, this.f20044k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@Nullable PorterDuff.Mode mode) {
        this.f20044k = mode;
        this.f20043j = m21884K(this.f20042i, mode);
        invalidateSelf();
    }

    @Nullable
    /* renamed from: t */
    public InterfaceC6631b m21903t() {
        return this.f20052s;
    }

    @NonNull
    public String toString() {
        return String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, error: %d", Integer.valueOf(this.f20040g.m21829q()), Integer.valueOf(this.f20040g.m21822i()), Integer.valueOf(this.f20040g.m21826n()), Integer.valueOf(this.f20040g.m21825l()));
    }

    /* renamed from: u */
    public boolean m21904u() {
        return this.f20040g.m21833u();
    }

    /* renamed from: v */
    public boolean m21905v() {
        return this.f20040g.m21835w();
    }

    /* renamed from: x */
    public boolean m21907x(InterfaceC6639a interfaceC6639a) {
        return this.f20041h.remove(interfaceC6639a);
    }

    /* renamed from: y */
    public void m21908y() {
        this.f20034a.execute(new a(this));
    }

    /* renamed from: z */
    public final void m21909z() {
        if (this.f20045l && this.f20035b) {
            long j9 = this.f20036c;
            if (j9 != Long.MIN_VALUE) {
                long jMax = Math.max(0L, j9 - SystemClock.uptimeMillis());
                this.f20036c = Long.MIN_VALUE;
                this.f20034a.remove(this.f20047n);
                this.f20049p = this.f20034a.schedule(this.f20047n, jMax, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        if (m21899p() > 1) {
            return true;
        }
        return false;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        if (m21899p() > 1) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        m21909z();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!super.isStateful()) {
            ColorStateList colorStateList = this.f20042i;
            if (colorStateList == null || !colorStateList.isStateful()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        stop();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z9, boolean z10) {
        boolean visible = super.setVisible(z9, z10);
        if (!this.f20045l) {
            if (z9) {
                if (z10) {
                    m21908y();
                }
                if (visible) {
                    start();
                    return visible;
                }
            } else if (visible) {
                stop();
            }
        }
        return visible;
    }

    /* renamed from: w */
    public void m21906w() {
        m21882I();
        this.f20039f.recycle();
    }

    public C6643e(@NonNull AssetManager assetManager, @NonNull String str) throws IOException {
        this(assetManager.openFd(str));
    }

    public C6643e(@NonNull String str) throws IOException {
        this(new GifInfoHandle(str), null, null, true);
    }

    public C6643e(@NonNull File file) throws IOException {
        this(file.getPath());
    }

    public C6643e(@NonNull InputStream inputStream) throws IOException {
        this(new GifInfoHandle(inputStream), null, null, true);
    }

    public C6643e(@NonNull AssetFileDescriptor assetFileDescriptor) throws IOException {
        this(new GifInfoHandle(assetFileDescriptor), null, null, true);
    }

    public C6643e(@NonNull FileDescriptor fileDescriptor) throws IOException {
        this(new GifInfoHandle(fileDescriptor), null, null, true);
    }

    public C6643e(@NonNull byte[] bArr) throws IOException {
        this(new GifInfoHandle(bArr), null, null, true);
    }

    public C6643e(@NonNull ByteBuffer byteBuffer) throws IOException {
        this(new GifInfoHandle(byteBuffer), null, null, true);
    }

    public C6643e(@Nullable ContentResolver contentResolver, @NonNull Uri uri) throws IOException {
        this(GifInfoHandle.m21798y(contentResolver, uri), null, null, true);
    }

    public C6643e(@NonNull AbstractC6650l abstractC6650l, @Nullable C6643e c6643e, @Nullable ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z9, @NonNull C6646h c6646h) throws IOException {
        this(abstractC6650l.m21961b(c6646h), c6643e, scheduledThreadPoolExecutor, z9);
    }

    public C6643e(GifInfoHandle gifInfoHandle, C6643e c6643e, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z9) {
        this.f20035b = true;
        this.f20036c = Long.MIN_VALUE;
        this.f20037d = new Rect();
        this.f20038e = new Paint(6);
        this.f20041h = new ConcurrentLinkedQueue<>();
        C6655q c6655q = new C6655q(this);
        this.f20047n = c6655q;
        this.f20045l = z9;
        this.f20034a = scheduledThreadPoolExecutor == null ? C6647i.m21939a() : scheduledThreadPoolExecutor;
        this.f20040g = gifInfoHandle;
        Bitmap bitmap = null;
        if (c6643e != null) {
            synchronized (c6643e.f20040g) {
                try {
                    if (!c6643e.f20040g.m21835w() && c6643e.f20040g.m21822i() >= gifInfoHandle.m21822i() && c6643e.f20040g.m21829q() >= gifInfoHandle.m21829q()) {
                        c6643e.m21882I();
                        bitmap = c6643e.f20039f;
                        bitmap.eraseColor(0);
                    }
                } finally {
                }
            }
        }
        if (bitmap == null) {
            this.f20039f = Bitmap.createBitmap(gifInfoHandle.m21829q(), gifInfoHandle.m21822i(), Bitmap.Config.ARGB_8888);
        } else {
            this.f20039f = bitmap;
        }
        this.f20039f.setHasAlpha(!gifInfoHandle.m21834v());
        this.f20048o = new Rect(0, 0, gifInfoHandle.m21829q(), gifInfoHandle.m21822i());
        this.f20046m = new HandlerC6651m(this);
        c6655q.doWork();
        this.f20050q = gifInfoHandle.m21829q();
        this.f20051r = gifInfoHandle.m21822i();
    }
}
