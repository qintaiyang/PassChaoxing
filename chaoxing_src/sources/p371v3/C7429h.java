package p371v3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.C4892a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7429h implements InterfaceC6227f<InputStream, GifDrawable> {

    /* renamed from: d */
    public static final String f23108d = "StreamGifDecoder";

    /* renamed from: a */
    public final List<ImageHeaderParser> f23109a;

    /* renamed from: b */
    public final InterfaceC6227f<ByteBuffer, GifDrawable> f23110b;

    /* renamed from: c */
    public final InterfaceC4918b f23111c;

    /* renamed from: e */
    public static byte[] m24872e(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i9 = inputStream.read(bArr);
                if (i9 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i9);
            }
        } catch (IOException e10) {
            if (!Log.isLoggable(f23108d, 5)) {
                return null;
            }
            Log.w(f23108d, "Error reading data from stream", e10);
            return null;
        }
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14684a(@NonNull InputStream inputStream, @NonNull C6226e c6226e) throws IOException {
        return !((Boolean) c6226e.m20708c(C7428g.f23107b)).booleanValue() && C4892a.m14346f(this.f23109a, inputStream, this.f23111c) == ImageHeaderParser.ImageType.GIF;
    }

    public C7429h(List<ImageHeaderParser> list, InterfaceC6227f<ByteBuffer, GifDrawable> interfaceC6227f, InterfaceC4918b interfaceC4918b) {
        this.f23109a = list;
        this.f23110b = interfaceC6227f;
        this.f23111c = interfaceC4918b;
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC4956s<GifDrawable> mo14685b(@NonNull InputStream inputStream, int i9, int i10, @NonNull C6226e c6226e) throws IOException {
        byte[] bArrM24872e = m24872e(inputStream);
        if (bArrM24872e == null) {
            return null;
        }
        return this.f23110b.mo14685b(ByteBuffer.wrap(bArrM24872e), i9, i10, c6226e);
    }
}
