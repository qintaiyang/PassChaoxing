package p1037w3;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import java.io.ByteArrayOutputStream;
import p758m3.C37615e;
import p940s3.C39977b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41109a implements InterfaceC41113e<Bitmap, byte[]> {

    /* renamed from: a */
    public final Bitmap.CompressFormat f149278a;

    /* renamed from: b */
    public final int f149279b;

    public C41109a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public C41109a(@NonNull Bitmap.CompressFormat compressFormat, int i11) {
        this.f149278a = compressFormat;
        this.f149279b = i11;
    }

    @Override // p1037w3.InterfaceC41113e
    @Nullable
    /* renamed from: a */
    public InterfaceC5482s<byte[]> mo166210a(@NonNull InterfaceC5482s<Bitmap> interfaceC5482s, @NonNull C37615e c37615e) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        interfaceC5482s.get().compress(this.f149278a, this.f149279b, byteArrayOutputStream);
        interfaceC5482s.recycle();
        return new C39977b(byteArrayOutputStream.toByteArray());
    }
}
