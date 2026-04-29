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
public abstract class AbstractC6650l {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$b */
    public static class b extends AbstractC6650l {

        /* renamed from: a */
        public final AssetFileDescriptor f20068a;

        public b(@NonNull AssetFileDescriptor assetFileDescriptor) {
            super();
            this.f20068a = assetFileDescriptor;
        }

        @Override // pl.droidsonroids.gif.AbstractC6650l
        /* renamed from: c */
        public GifInfoHandle mo21962c() throws IOException {
            return new GifInfoHandle(this.f20068a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$c */
    public static final class c extends AbstractC6650l {

        /* renamed from: a */
        public final AssetManager f20069a;

        /* renamed from: b */
        public final String f20070b;

        public c(@NonNull AssetManager assetManager, @NonNull String str) {
            super();
            this.f20069a = assetManager;
            this.f20070b = str;
        }

        @Override // pl.droidsonroids.gif.AbstractC6650l
        /* renamed from: c */
        public GifInfoHandle mo21962c() throws IOException {
            return new GifInfoHandle(this.f20069a.openFd(this.f20070b));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$d */
    public static final class d extends AbstractC6650l {

        /* renamed from: a */
        public final byte[] f20071a;

        public d(@NonNull byte[] bArr) {
            super();
            this.f20071a = bArr;
        }

        @Override // pl.droidsonroids.gif.AbstractC6650l
        /* renamed from: c */
        public GifInfoHandle mo21962c() throws GifIOException {
            return new GifInfoHandle(this.f20071a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$e */
    public static final class e extends AbstractC6650l {

        /* renamed from: a */
        public final ByteBuffer f20072a;

        public e(@NonNull ByteBuffer byteBuffer) {
            super();
            this.f20072a = byteBuffer;
        }

        @Override // pl.droidsonroids.gif.AbstractC6650l
        /* renamed from: c */
        public GifInfoHandle mo21962c() throws GifIOException {
            return new GifInfoHandle(this.f20072a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$f */
    public static final class f extends AbstractC6650l {

        /* renamed from: a */
        public final FileDescriptor f20073a;

        public f(@NonNull FileDescriptor fileDescriptor) {
            super();
            this.f20073a = fileDescriptor;
        }

        @Override // pl.droidsonroids.gif.AbstractC6650l
        /* renamed from: c */
        public GifInfoHandle mo21962c() throws IOException {
            return new GifInfoHandle(this.f20073a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$g */
    public static final class g extends AbstractC6650l {

        /* renamed from: a */
        public final String f20074a;

        public g(@NonNull File file) {
            super();
            this.f20074a = file.getPath();
        }

        @Override // pl.droidsonroids.gif.AbstractC6650l
        /* renamed from: c */
        public GifInfoHandle mo21962c() throws GifIOException {
            return new GifInfoHandle(this.f20074a);
        }

        public g(@NonNull String str) {
            super();
            this.f20074a = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$h */
    public static final class h extends AbstractC6650l {

        /* renamed from: a */
        public final InputStream f20075a;

        public h(@NonNull InputStream inputStream) {
            super();
            this.f20075a = inputStream;
        }

        @Override // pl.droidsonroids.gif.AbstractC6650l
        /* renamed from: c */
        public GifInfoHandle mo21962c() throws IOException {
            return new GifInfoHandle(this.f20075a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$i */
    public static class i extends AbstractC6650l {

        /* renamed from: a */
        public final Resources f20076a;

        /* renamed from: b */
        public final int f20077b;

        public i(@NonNull Resources resources, @DrawableRes @RawRes int i9) {
            super();
            this.f20076a = resources;
            this.f20077b = i9;
        }

        @Override // pl.droidsonroids.gif.AbstractC6650l
        /* renamed from: c */
        public GifInfoHandle mo21962c() throws IOException {
            return new GifInfoHandle(this.f20076a.openRawResourceFd(this.f20077b));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.l$j */
    public static final class j extends AbstractC6650l {

        /* renamed from: a */
        public final ContentResolver f20078a;

        /* renamed from: b */
        public final Uri f20079b;

        public j(@Nullable ContentResolver contentResolver, @NonNull Uri uri) {
            super();
            this.f20078a = contentResolver;
            this.f20079b = uri;
        }

        @Override // pl.droidsonroids.gif.AbstractC6650l
        /* renamed from: c */
        public GifInfoHandle mo21962c() throws IOException {
            return GifInfoHandle.m21798y(this.f20078a, this.f20079b);
        }
    }

    /* renamed from: c */
    public abstract GifInfoHandle mo21962c() throws IOException;

    public AbstractC6650l() {
    }

    /* renamed from: a */
    public final C6643e m21960a(C6643e c6643e, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z9, C6646h c6646h) throws IOException {
        return new C6643e(m21961b(c6646h), c6643e, scheduledThreadPoolExecutor, z9);
    }

    /* renamed from: b */
    public final GifInfoHandle m21961b(@NonNull C6646h c6646h) throws IOException {
        GifInfoHandle gifInfoHandleMo21962c = mo21962c();
        gifInfoHandleMo21962c.m21809K(c6646h.f20058a, c6646h.f20059b);
        return gifInfoHandleMo21962c;
    }
}
