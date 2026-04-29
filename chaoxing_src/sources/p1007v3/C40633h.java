package p1007v3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.C5418a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40633h implements InterfaceC37616f<InputStream, GifDrawable> {

    /* renamed from: d */
    public static final String f148217d = "StreamGifDecoder";

    /* renamed from: a */
    public final List<ImageHeaderParser> f148218a;

    /* renamed from: b */
    public final InterfaceC37616f<ByteBuffer, GifDrawable> f148219b;

    /* renamed from: c */
    public final InterfaceC5444b f148220c;

    /* renamed from: e */
    public static byte[] m165311e(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (IOException e11) {
            if (!Log.isLoggable(f148217d, 5)) {
                return null;
            }
            Log.w(f148217d, "Error reading data from stream", e11);
            return null;
        }
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo17954a(@NonNull InputStream inputStream, @NonNull C37615e c37615e) throws IOException {
        return !((Boolean) c37615e.m154617c(C40632g.f148216b)).booleanValue() && C5418a.m17616f(this.f148218a, inputStream, this.f148220c) == ImageHeaderParser.ImageType.GIF;
    }

    public C40633h(List<ImageHeaderParser> list, InterfaceC37616f<ByteBuffer, GifDrawable> interfaceC37616f, InterfaceC5444b interfaceC5444b) {
        this.f148218a = list;
        this.f148219b = interfaceC37616f;
        this.f148220c = interfaceC5444b;
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC5482s<GifDrawable> mo17955b(@NonNull InputStream inputStream, int i11, int i12, @NonNull C37615e c37615e) throws IOException {
        byte[] bArrM165311e = m165311e(inputStream);
        if (bArrM165311e == null) {
            return null;
        }
        return this.f148219b.mo17955b(ByteBuffer.wrap(bArrM165311e), i11, i12, c37615e);
    }
}
