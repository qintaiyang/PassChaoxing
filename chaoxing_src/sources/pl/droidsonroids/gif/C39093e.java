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
import okhttp3.internal.p819ws.WebSocketProtocol;
import p80.C38960a;
import p80.InterfaceC38961b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39093e extends Drawable implements Animatable, MediaController.MediaPlayerControl {

    /* renamed from: a */
    public final ScheduledThreadPoolExecutor f142162a;

    /* renamed from: b */
    public volatile boolean f142163b;

    /* renamed from: c */
    public long f142164c;

    /* renamed from: d */
    public final Rect f142165d;

    /* renamed from: e */
    public final Paint f142166e;

    /* renamed from: f */
    public final Bitmap f142167f;

    /* renamed from: g */
    public final GifInfoHandle f142168g;

    /* renamed from: h */
    public final ConcurrentLinkedQueue<InterfaceC39089a> f142169h;

    /* renamed from: i */
    public ColorStateList f142170i;

    /* renamed from: j */
    public PorterDuffColorFilter f142171j;

    /* renamed from: k */
    public PorterDuff.Mode f142172k;

    /* renamed from: l */
    public final boolean f142173l;

    /* renamed from: m */
    public final HandlerC39101m f142174m;

    /* renamed from: n */
    public final C39105q f142175n;

    /* renamed from: o */
    public final Rect f142176o;

    /* renamed from: p */
    public ScheduledFuture<?> f142177p;

    /* renamed from: q */
    public int f142178q;

    /* renamed from: r */
    public int f142179r;

    /* renamed from: s */
    public InterfaceC38961b f142180s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.e$a */
    public class a extends AbstractRunnableC39106s {
        public a(C39093e c39093e) {
            super(c39093e);
        }

        @Override // pl.droidsonroids.gif.AbstractRunnableC39106s
        public void doWork() {
            if (C39093e.this.f142168g.m159065C()) {
                C39093e.this.start();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.e$b */
    public class b extends AbstractRunnableC39106s {
        final /* synthetic */ int val$position;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C39093e c39093e, int i11) {
            super(c39093e);
            this.val$position = i11;
        }

        @Override // pl.droidsonroids.gif.AbstractRunnableC39106s
        public void doWork() {
            C39093e c39093e = C39093e.this;
            c39093e.f142168g.m159071I(this.val$position, c39093e.f142167f);
            this.mGifDrawable.f142174m.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.e$c */
    public class c extends AbstractRunnableC39106s {
        final /* synthetic */ int val$frameIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C39093e c39093e, int i11) {
            super(c39093e);
            this.val$frameIndex = i11;
        }

        @Override // pl.droidsonroids.gif.AbstractRunnableC39106s
        public void doWork() {
            C39093e c39093e = C39093e.this;
            c39093e.f142168g.m159069G(this.val$frameIndex, c39093e.f142167f);
            C39093e.this.f142174m.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    public C39093e(@NonNull Resources resources, @DrawableRes @RawRes int i11) throws Resources.NotFoundException, IOException {
        this(resources.openRawResourceFd(i11));
        float fM159219b = C39099k.m159219b(resources, i11);
        this.f142179r = (int) (this.f142168g.m159086i() * fM159219b);
        this.f142178q = (int) (this.f142168g.m159093q() * fM159219b);
    }

    /* renamed from: I */
    public final void m159146I() {
        this.f142163b = false;
        this.f142174m.removeMessages(-1);
        this.f142168g.m159063A();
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
                if (this.f142163b) {
                    return;
                }
                this.f142163b = true;
                m159147J(this.f142168g.m159066D());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        synchronized (this) {
            try {
                if (this.f142163b) {
                    this.f142163b = false;
                    m159150b();
                    this.f142168g.m159068F();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Nullable
    /* renamed from: c */
    public static C39093e m159137c(@NonNull Resources resources, @DrawableRes @RawRes int i11) {
        try {
            return new C39093e(resources, i11);
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: A */
    public void m159138A(@IntRange(from = 0, m970to = 2147483647L) int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        synchronized (this.f142168g) {
            this.f142168g.m159071I(i11, this.f142167f);
        }
        this.f142174m.sendEmptyMessageAtTime(-1, 0L);
    }

    /* renamed from: B */
    public void m159139B(@IntRange(from = 0, m970to = 2147483647L) int i11) {
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("Frame index is not positive");
        }
        this.f142162a.execute(new c(this, i11));
    }

    /* renamed from: C */
    public Bitmap m159140C(@IntRange(from = 0, m970to = 2147483647L) int i11) {
        Bitmap bitmapM159154g;
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("Frame index is not positive");
        }
        synchronized (this.f142168g) {
            this.f142168g.m159069G(i11, this.f142167f);
            bitmapM159154g = m159154g();
        }
        this.f142174m.sendEmptyMessageAtTime(-1, 0L);
        return bitmapM159154g;
    }

    /* renamed from: D */
    public Bitmap m159141D(@IntRange(from = 0, m970to = 2147483647L) int i11) {
        Bitmap bitmapM159154g;
        if (i11 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        synchronized (this.f142168g) {
            this.f142168g.m159071I(i11, this.f142167f);
            bitmapM159154g = m159154g();
        }
        this.f142174m.sendEmptyMessageAtTime(-1, 0L);
        return bitmapM159154g;
    }

    /* renamed from: E */
    public void m159142E(@FloatRange(from = 0.0d) float f11) {
        C38960a c38960a = new C38960a(f11);
        this.f142180s = c38960a;
        c38960a.mo158920b(this.f142165d);
    }

    /* renamed from: F */
    public void m159143F(@IntRange(from = 0, m970to = WebSocketProtocol.PAYLOAD_SHORT_MAX) int i11) {
        this.f142168g.m159072J(i11);
    }

    /* renamed from: G */
    public void m159144G(@FloatRange(from = 0.0d, fromInclusive = false) float f11) {
        this.f142168g.m159074L(f11);
    }

    /* renamed from: H */
    public void m159145H(@Nullable InterfaceC38961b interfaceC38961b) {
        this.f142180s = interfaceC38961b;
        if (interfaceC38961b != null) {
            interfaceC38961b.mo158920b(this.f142165d);
        }
    }

    /* renamed from: J */
    public void m159147J(long j11) {
        if (this.f142173l) {
            this.f142164c = 0L;
            this.f142174m.sendEmptyMessageAtTime(-1, 0L);
        } else {
            m159150b();
            this.f142177p = this.f142162a.schedule(this.f142175n, Math.max(j11, 0L), TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: K */
    public final PorterDuffColorFilter m159148K(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* renamed from: a */
    public void m159149a(@NonNull InterfaceC39089a interfaceC39089a) {
        this.f142169h.add(interfaceC39089a);
    }

    /* renamed from: b */
    public final void m159150b() {
        ScheduledFuture<?> scheduledFuture = this.f142177p;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f142174m.removeMessages(-1);
    }

    /* renamed from: d */
    public long m159151d() {
        return this.f142168g.m159079b() + this.f142167f.getAllocationByteCount();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        boolean z11;
        if (this.f142171j == null || this.f142166e.getColorFilter() != null) {
            z11 = false;
        } else {
            this.f142166e.setColorFilter(this.f142171j);
            z11 = true;
        }
        InterfaceC38961b interfaceC38961b = this.f142180s;
        if (interfaceC38961b == null) {
            canvas.drawBitmap(this.f142167f, this.f142176o, this.f142165d, this.f142166e);
        } else {
            interfaceC38961b.mo158919a(canvas, this.f142166e, this.f142167f);
        }
        if (z11) {
            this.f142166e.setColorFilter(null);
        }
    }

    @Nullable
    /* renamed from: e */
    public String m159152e() {
        return this.f142168g.m159080c();
    }

    @FloatRange(from = 0.0d)
    /* renamed from: f */
    public float m159153f() {
        InterfaceC38961b interfaceC38961b = this.f142180s;
        if (interfaceC38961b instanceof C38960a) {
            return ((C38960a) interfaceC38961b).m158922d();
        }
        return 0.0f;
    }

    /* renamed from: g */
    public Bitmap m159154g() {
        Bitmap bitmap = this.f142167f;
        Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), this.f142167f.isMutable());
        bitmapCopy.setHasAlpha(this.f142167f.hasAlpha());
        return bitmapCopy;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f142166e.getAlpha();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        return 100;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f142166e.getColorFilter();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        return this.f142168g.m159083f();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        return this.f142168g.m159084g();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f142179r;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f142178q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (!this.f142168g.m159098v() || this.f142166e.getAlpha() < 255) ? -2 : -1;
    }

    /* renamed from: h */
    public int m159155h() {
        return this.f142168g.m159081d();
    }

    /* renamed from: i */
    public int m159156i() {
        int iM159082e = this.f142168g.m159082e();
        return (iM159082e == 0 || iM159082e < this.f142168g.m159087j()) ? iM159082e : iM159082e - 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return this.f142163b;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f142163b;
    }

    @NonNull
    /* renamed from: j */
    public GifError m159157j() {
        return GifError.fromCode(this.f142168g.m159089l());
    }

    /* renamed from: k */
    public int m159158k() {
        return this.f142167f.getRowBytes() * this.f142167f.getHeight();
    }

    /* renamed from: l */
    public int m159159l(@IntRange(from = 0) int i11) {
        return this.f142168g.m159085h(i11);
    }

    /* renamed from: m */
    public long m159160m() {
        return this.f142168g.m159092p();
    }

    /* renamed from: n */
    public int m159161n() {
        return this.f142168g.m159087j();
    }

    /* renamed from: o */
    public long m159162o() {
        return this.f142168g.m159088k();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f142165d.set(rect);
        InterfaceC38961b interfaceC38961b = this.f142180s;
        if (interfaceC38961b != null) {
            interfaceC38961b.mo158920b(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f142170i;
        if (colorStateList == null || (mode = this.f142172k) == null) {
            return false;
        }
        this.f142171j = m159148K(colorStateList, mode);
        return true;
    }

    /* renamed from: p */
    public int m159163p() {
        return this.f142168g.m159090n();
    }

    @NonNull
    /* renamed from: q */
    public final Paint m159164q() {
        return this.f142166e;
    }

    /* renamed from: r */
    public int m159165r(@IntRange(from = 0) int i11, @IntRange(from = 0) int i12) {
        if (i11 >= this.f142168g.m159093q()) {
            throw new IllegalArgumentException("x must be < width");
        }
        if (i12 < this.f142168g.m159086i()) {
            return this.f142167f.getPixel(i11, i12);
        }
        throw new IllegalArgumentException("y must be < height");
    }

    /* renamed from: s */
    public void m159166s(@NonNull int[] iArr) {
        this.f142167f.getPixels(iArr, 0, this.f142168g.m159093q(), 0, 0, this.f142168g.m159093q(), this.f142168g.m159086i());
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(@IntRange(from = 0, m970to = 2147483647L) int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        this.f142162a.execute(new b(this, i11));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, m970to = 255) int i11) {
        this.f142166e.setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f142166e.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z11) {
        this.f142166e.setDither(z11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z11) {
        this.f142166e.setFilterBitmap(z11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f142170i = colorStateList;
        this.f142171j = m159148K(colorStateList, this.f142172k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@Nullable PorterDuff.Mode mode) {
        this.f142172k = mode;
        this.f142171j = m159148K(this.f142170i, mode);
        invalidateSelf();
    }

    @Nullable
    /* renamed from: t */
    public InterfaceC38961b m159167t() {
        return this.f142180s;
    }

    @NonNull
    public String toString() {
        return String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, error: %d", Integer.valueOf(this.f142168g.m159093q()), Integer.valueOf(this.f142168g.m159086i()), Integer.valueOf(this.f142168g.m159090n()), Integer.valueOf(this.f142168g.m159089l()));
    }

    /* renamed from: u */
    public boolean m159168u() {
        return this.f142168g.m159097u();
    }

    /* renamed from: v */
    public boolean m159169v() {
        return this.f142168g.m159099w();
    }

    /* renamed from: x */
    public boolean m159171x(InterfaceC39089a interfaceC39089a) {
        return this.f142169h.remove(interfaceC39089a);
    }

    /* renamed from: y */
    public void m159172y() {
        this.f142162a.execute(new a(this));
    }

    /* renamed from: z */
    public final void m159173z() {
        if (this.f142173l && this.f142163b) {
            long j11 = this.f142164c;
            if (j11 != Long.MIN_VALUE) {
                long jMax = Math.max(0L, j11 - SystemClock.uptimeMillis());
                this.f142164c = Long.MIN_VALUE;
                this.f142162a.remove(this.f142175n);
                this.f142177p = this.f142162a.schedule(this.f142175n, jMax, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        if (m159163p() > 1) {
            return true;
        }
        return false;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        if (m159163p() > 1) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        m159173z();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!super.isStateful()) {
            ColorStateList colorStateList = this.f142170i;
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
    public boolean setVisible(boolean z11, boolean z12) {
        boolean visible = super.setVisible(z11, z12);
        if (!this.f142173l) {
            if (z11) {
                if (z12) {
                    m159172y();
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
    public void m159170w() {
        m159146I();
        this.f142167f.recycle();
    }

    public C39093e(@NonNull AssetManager assetManager, @NonNull String str) throws IOException {
        this(assetManager.openFd(str));
    }

    public C39093e(@NonNull String str) throws IOException {
        this(new GifInfoHandle(str), null, null, true);
    }

    public C39093e(@NonNull File file) throws IOException {
        this(file.getPath());
    }

    public C39093e(@NonNull InputStream inputStream) throws IOException {
        this(new GifInfoHandle(inputStream), null, null, true);
    }

    public C39093e(@NonNull AssetFileDescriptor assetFileDescriptor) throws IOException {
        this(new GifInfoHandle(assetFileDescriptor), null, null, true);
    }

    public C39093e(@NonNull FileDescriptor fileDescriptor) throws IOException {
        this(new GifInfoHandle(fileDescriptor), null, null, true);
    }

    public C39093e(@NonNull byte[] bArr) throws IOException {
        this(new GifInfoHandle(bArr), null, null, true);
    }

    public C39093e(@NonNull ByteBuffer byteBuffer) throws IOException {
        this(new GifInfoHandle(byteBuffer), null, null, true);
    }

    public C39093e(@Nullable ContentResolver contentResolver, @NonNull Uri uri) throws IOException {
        this(GifInfoHandle.m159062y(contentResolver, uri), null, null, true);
    }

    public C39093e(@NonNull AbstractC39100l abstractC39100l, @Nullable C39093e c39093e, @Nullable ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z11, @NonNull C39096h c39096h) throws IOException {
        this(abstractC39100l.m159225b(c39096h), c39093e, scheduledThreadPoolExecutor, z11);
    }

    public C39093e(GifInfoHandle gifInfoHandle, C39093e c39093e, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z11) {
        this.f142163b = true;
        this.f142164c = Long.MIN_VALUE;
        this.f142165d = new Rect();
        this.f142166e = new Paint(6);
        this.f142169h = new ConcurrentLinkedQueue<>();
        C39105q c39105q = new C39105q(this);
        this.f142175n = c39105q;
        this.f142173l = z11;
        this.f142162a = scheduledThreadPoolExecutor == null ? C39097i.m159203a() : scheduledThreadPoolExecutor;
        this.f142168g = gifInfoHandle;
        Bitmap bitmap = null;
        if (c39093e != null) {
            synchronized (c39093e.f142168g) {
                try {
                    if (!c39093e.f142168g.m159099w() && c39093e.f142168g.m159086i() >= gifInfoHandle.m159086i() && c39093e.f142168g.m159093q() >= gifInfoHandle.m159093q()) {
                        c39093e.m159146I();
                        bitmap = c39093e.f142167f;
                        bitmap.eraseColor(0);
                    }
                } finally {
                }
            }
        }
        if (bitmap == null) {
            this.f142167f = Bitmap.createBitmap(gifInfoHandle.m159093q(), gifInfoHandle.m159086i(), Bitmap.Config.ARGB_8888);
        } else {
            this.f142167f = bitmap;
        }
        this.f142167f.setHasAlpha(!gifInfoHandle.m159098v());
        this.f142176o = new Rect(0, 0, gifInfoHandle.m159093q(), gifInfoHandle.m159086i());
        this.f142174m = new HandlerC39101m(this);
        c39105q.doWork();
        this.f142178q = gifInfoHandle.m159093q();
        this.f142179r = gifInfoHandle.m159086i();
    }
}
