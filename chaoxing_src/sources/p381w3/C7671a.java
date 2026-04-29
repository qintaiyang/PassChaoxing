package p381w3;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import java.io.ByteArrayOutputStream;
import p275m3.C6226e;
import p341s3.C7178b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7671a implements InterfaceC7675e<Bitmap, byte[]> {

    /* renamed from: a */
    public final Bitmap.CompressFormat f23590a;

    /* renamed from: b */
    public final int f23591b;

    public C7671a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public C7671a(@NonNull Bitmap.CompressFormat compressFormat, int i9) {
        this.f23590a = compressFormat;
        this.f23591b = i9;
    }

    @Override // p381w3.InterfaceC7675e
    @Nullable
    /* renamed from: a */
    public InterfaceC4956s<byte[]> mo25133a(@NonNull InterfaceC4956s<Bitmap> interfaceC4956s, @NonNull C6226e c6226e) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        interfaceC4956s.get().compress(this.f23590a, this.f23591b, byteArrayOutputStream);
        interfaceC4956s.recycle();
        return new C7178b(byteArrayOutputStream.toByteArray());
    }
}
