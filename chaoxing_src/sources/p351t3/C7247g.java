package p351t3;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.C4892a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p028c4.C2658a;
import p028c4.C2671n;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;
import p330r3.C6754j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(28)
/* renamed from: t3.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7247g {

    /* renamed from: a */
    public final List<ImageHeaderParser> f22695a;

    /* renamed from: b */
    public final InterfaceC4918b f22696b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t3.g$a */
    public static final class a implements InterfaceC4956s<Drawable> {

        /* renamed from: b */
        public static final int f22697b = 2;

        /* renamed from: a */
        public final AnimatedImageDrawable f22698a;

        @Override // com.bumptech.glide.load.engine.InterfaceC4956s
        @NonNull
        /* renamed from: a */
        public Class<Drawable> mo14610a() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC4956s
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f22698a;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC4956s
        public int getSize() {
            return this.f22698a.getIntrinsicWidth() * this.f22698a.getIntrinsicHeight() * C2671n.m2161i(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC4956s
        public void recycle() {
            this.f22698a.stop();
            this.f22698a.clearAnimationCallbacks();
        }

        public a(AnimatedImageDrawable animatedImageDrawable) {
            this.f22698a = animatedImageDrawable;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t3.g$b */
    public static final class b implements InterfaceC6227f<ByteBuffer, Drawable> {

        /* renamed from: a */
        public final C7247g f22699a;

        @Override // p275m3.InterfaceC6227f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo14684a(@NonNull ByteBuffer byteBuffer, @NonNull C6226e c6226e) throws IOException {
            return this.f22699a.m24236d(byteBuffer);
        }

        public b(C7247g c7247g) {
            this.f22699a = c7247g;
        }

        @Override // p275m3.InterfaceC6227f
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC4956s<Drawable> mo14685b(@NonNull ByteBuffer byteBuffer, int i9, int i10, @NonNull C6226e c6226e) throws IOException {
            return this.f22699a.m24234b(ImageDecoder.createSource(byteBuffer), i9, i10, c6226e);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t3.g$c */
    public static final class c implements InterfaceC6227f<InputStream, Drawable> {

        /* renamed from: a */
        public final C7247g f22700a;

        @Override // p275m3.InterfaceC6227f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo14684a(@NonNull InputStream inputStream, @NonNull C6226e c6226e) throws IOException {
            return this.f22700a.m24235c(inputStream);
        }

        public c(C7247g c7247g) {
            this.f22700a = c7247g;
        }

        @Override // p275m3.InterfaceC6227f
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC4956s<Drawable> mo14685b(@NonNull InputStream inputStream, int i9, int i10, @NonNull C6226e c6226e) throws IOException {
            return this.f22700a.m24234b(ImageDecoder.createSource(C2658a.m2104b(inputStream)), i9, i10, c6226e);
        }
    }

    /* renamed from: a */
    public static InterfaceC6227f<ByteBuffer, Drawable> m24232a(List<ImageHeaderParser> list, InterfaceC4918b interfaceC4918b) {
        return new b(new C7247g(list, interfaceC4918b));
    }

    /* renamed from: f */
    public static InterfaceC6227f<InputStream, Drawable> m24233f(List<ImageHeaderParser> list, InterfaceC4918b interfaceC4918b) {
        return new c(new C7247g(list, interfaceC4918b));
    }

    /* renamed from: b */
    public InterfaceC4956s<Drawable> m24234b(@NonNull ImageDecoder.Source source, int i9, int i10, @NonNull C6226e c6226e) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new C6754j(i9, i10, c6226e));
        if (C7241a.m24226a(drawableDecodeDrawable)) {
            return new a(C7242b.m24227a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated webp, failing: " + drawableDecodeDrawable);
    }

    /* renamed from: c */
    public boolean m24235c(InputStream inputStream) throws IOException {
        return m24237e(C4892a.m14346f(this.f22695a, inputStream, this.f22696b));
    }

    /* renamed from: d */
    public boolean m24236d(ByteBuffer byteBuffer) throws IOException {
        return m24237e(C4892a.m14347g(this.f22695a, byteBuffer));
    }

    /* renamed from: e */
    public final boolean m24237e(ImageHeaderParser.ImageType imageType) {
        return imageType == ImageHeaderParser.ImageType.ANIMATED_WEBP;
    }

    public C7247g(List<ImageHeaderParser> list, InterfaceC4918b interfaceC4918b) {
        this.f22695a = list;
        this.f22696b = interfaceC4918b;
    }
}
