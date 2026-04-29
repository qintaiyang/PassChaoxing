package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39100l {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$b */
    public static class b extends AbstractC39100l {

        /* renamed from: a */
        public final AssetFileDescriptor f142196a;

        public b(@NonNull AssetFileDescriptor assetFileDescriptor) {
            super();
            this.f142196a = assetFileDescriptor;
        }

        @Override // pl.droidsonroids.gif.AbstractC39100l
        /* renamed from: c */
        public GifInfoHandle mo159226c() throws IOException {
            return new GifInfoHandle(this.f142196a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$c */
    public static final class c extends AbstractC39100l {

        /* renamed from: a */
        public final AssetManager f142197a;

        /* renamed from: b */
        public final String f142198b;

        public c(@NonNull AssetManager assetManager, @NonNull String str) {
            super();
            this.f142197a = assetManager;
            this.f142198b = str;
        }

        @Override // pl.droidsonroids.gif.AbstractC39100l
        /* renamed from: c */
        public GifInfoHandle mo159226c() throws IOException {
            return new GifInfoHandle(this.f142197a.openFd(this.f142198b));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$d */
    public static final class d extends AbstractC39100l {

        /* renamed from: a */
        public final byte[] f142199a;

        public d(@NonNull byte[] bArr) {
            super();
            this.f142199a = bArr;
        }

        @Override // pl.droidsonroids.gif.AbstractC39100l
        /* renamed from: c */
        public GifInfoHandle mo159226c() throws GifIOException {
            return new GifInfoHandle(this.f142199a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$e */
    public static final class e extends AbstractC39100l {

        /* renamed from: a */
        public final ByteBuffer f142200a;

        public e(@NonNull ByteBuffer byteBuffer) {
            super();
            this.f142200a = byteBuffer;
        }

        @Override // pl.droidsonroids.gif.AbstractC39100l
        /* renamed from: c */
        public GifInfoHandle mo159226c() throws GifIOException {
            return new GifInfoHandle(this.f142200a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$f */
    public static final class f extends AbstractC39100l {

        /* renamed from: a */
        public final FileDescriptor f142201a;

        public f(@NonNull FileDescriptor fileDescriptor) {
            super();
            this.f142201a = fileDescriptor;
        }

        @Override // pl.droidsonroids.gif.AbstractC39100l
        /* renamed from: c */
        public GifInfoHandle mo159226c() throws IOException {
            return new GifInfoHandle(this.f142201a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$g */
    public static final class g extends AbstractC39100l {

        /* renamed from: a */
        public final String f142202a;

        public g(@NonNull File file) {
            super();
            this.f142202a = file.getPath();
        }

        @Override // pl.droidsonroids.gif.AbstractC39100l
        /* renamed from: c */
        public GifInfoHandle mo159226c() throws GifIOException {
            return new GifInfoHandle(this.f142202a);
        }

        public g(@NonNull String str) {
            super();
            this.f142202a = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$h */
    public static final class h extends AbstractC39100l {

        /* renamed from: a */
        public final InputStream f142203a;

        public h(@NonNull InputStream inputStream) {
            super();
            this.f142203a = inputStream;
        }

        @Override // pl.droidsonroids.gif.AbstractC39100l
        /* renamed from: c */
        public GifInfoHandle mo159226c() throws IOException {
            return new GifInfoHandle(this.f142203a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$i */
    public static class i extends AbstractC39100l {

        /* renamed from: a */
        public final Resources f142204a;

        /* renamed from: b */
        public final int f142205b;

        public i(@NonNull Resources resources, @DrawableRes @RawRes int i11) {
            super();
            this.f142204a = resources;
            this.f142205b = i11;
        }

        @Override // pl.droidsonroids.gif.AbstractC39100l
        /* renamed from: c */
        public GifInfoHandle mo159226c() throws IOException {
            return new GifInfoHandle(this.f142204a.openRawResourceFd(this.f142205b));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$j */
    public static final class j extends AbstractC39100l {

        /* renamed from: a */
        public final ContentResolver f142206a;

        /* renamed from: b */
        public final Uri f142207b;

        public j(@Nullable ContentResolver contentResolver, @NonNull Uri uri) {
            super();
            this.f142206a = contentResolver;
            this.f142207b = uri;
        }

        @Override // pl.droidsonroids.gif.AbstractC39100l
        /* renamed from: c */
        public GifInfoHandle mo159226c() throws IOException {
            return GifInfoHandle.m159062y(this.f142206a, this.f142207b);
        }
    }

    /* renamed from: c */
    public abstract GifInfoHandle mo159226c() throws IOException;

    public AbstractC39100l() {
    }

    /* renamed from: a */
    public final C39093e m159224a(C39093e c39093e, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z11, C39096h c39096h) throws IOException {
        return new C39093e(m159225b(c39096h), c39093e, scheduledThreadPoolExecutor, z11);
    }

    /* renamed from: b */
    public final GifInfoHandle m159225b(@NonNull C39096h c39096h) throws IOException {
        GifInfoHandle gifInfoHandleMo159226c = mo159226c();
        gifInfoHandleMo159226c.m159073K(c39096h.f142186a, c39096h.f142187b);
        return gifInfoHandleMo159226c;
    }
}
