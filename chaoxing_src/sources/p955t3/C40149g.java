package p955t3;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.C5418a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p058c4.C3103a;
import p058c4.C3116n;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;
import p908r3.C39395j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(28)
/* renamed from: t3.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40149g {

    /* renamed from: a */
    public final List<ImageHeaderParser> f146348a;

    /* renamed from: b */
    public final InterfaceC5444b f146349b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t3.g$a */
    public static final class a implements InterfaceC5482s<Drawable> {

        /* renamed from: b */
        public static final int f146350b = 2;

        /* renamed from: a */
        public final AnimatedImageDrawable f146351a;

        @Override // com.bumptech.glide.load.engine.InterfaceC5482s
        @NonNull
        /* renamed from: a */
        public Class<Drawable> mo17880a() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC5482s
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f146351a;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC5482s
        public int getSize() {
            return this.f146351a.getIntrinsicWidth() * this.f146351a.getIntrinsicHeight() * C3116n.m5092i(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC5482s
        public void recycle() {
            this.f146351a.stop();
            this.f146351a.clearAnimationCallbacks();
        }

        public a(AnimatedImageDrawable animatedImageDrawable) {
            this.f146351a = animatedImageDrawable;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t3.g$b */
    public static final class b implements InterfaceC37616f<ByteBuffer, Drawable> {

        /* renamed from: a */
        public final C40149g f146352a;

        @Override // p758m3.InterfaceC37616f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo17954a(@NonNull ByteBuffer byteBuffer, @NonNull C37615e c37615e) throws IOException {
            return this.f146352a.m163136d(byteBuffer);
        }

        public b(C40149g c40149g) {
            this.f146352a = c40149g;
        }

        @Override // p758m3.InterfaceC37616f
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC5482s<Drawable> mo17955b(@NonNull ByteBuffer byteBuffer, int i11, int i12, @NonNull C37615e c37615e) throws IOException {
            return this.f146352a.m163134b(ImageDecoder.createSource(byteBuffer), i11, i12, c37615e);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t3.g$c */
    public static final class c implements InterfaceC37616f<InputStream, Drawable> {

        /* renamed from: a */
        public final C40149g f146353a;

        @Override // p758m3.InterfaceC37616f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo17954a(@NonNull InputStream inputStream, @NonNull C37615e c37615e) throws IOException {
            return this.f146353a.m163135c(inputStream);
        }

        public c(C40149g c40149g) {
            this.f146353a = c40149g;
        }

        @Override // p758m3.InterfaceC37616f
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC5482s<Drawable> mo17955b(@NonNull InputStream inputStream, int i11, int i12, @NonNull C37615e c37615e) throws IOException {
            return this.f146353a.m163134b(ImageDecoder.createSource(C3103a.m5035b(inputStream)), i11, i12, c37615e);
        }
    }

    /* renamed from: a */
    public static InterfaceC37616f<ByteBuffer, Drawable> m163132a(List<ImageHeaderParser> list, InterfaceC5444b interfaceC5444b) {
        return new b(new C40149g(list, interfaceC5444b));
    }

    /* renamed from: f */
    public static InterfaceC37616f<InputStream, Drawable> m163133f(List<ImageHeaderParser> list, InterfaceC5444b interfaceC5444b) {
        return new c(new C40149g(list, interfaceC5444b));
    }

    /* renamed from: b */
    public InterfaceC5482s<Drawable> m163134b(@NonNull ImageDecoder.Source source, int i11, int i12, @NonNull C37615e c37615e) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new C39395j(i11, i12, c37615e));
        if (C40143a.m163126a(drawableDecodeDrawable)) {
            return new a(C40144b.m163127a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated webp, failing: " + drawableDecodeDrawable);
    }

    /* renamed from: c */
    public boolean m163135c(InputStream inputStream) throws IOException {
        return m163137e(C5418a.m17616f(this.f146348a, inputStream, this.f146349b));
    }

    /* renamed from: d */
    public boolean m163136d(ByteBuffer byteBuffer) throws IOException {
        return m163137e(C5418a.m17617g(this.f146348a, byteBuffer));
    }

    /* renamed from: e */
    public final boolean m163137e(ImageHeaderParser.ImageType imageType) {
        return imageType == ImageHeaderParser.ImageType.ANIMATED_WEBP;
    }

    public C40149g(List<ImageHeaderParser> list, InterfaceC5444b interfaceC5444b) {
        this.f146348a = list;
        this.f146349b = interfaceC5444b;
    }
}
