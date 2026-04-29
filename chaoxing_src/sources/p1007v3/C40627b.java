package p1007v3;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import p732l3.InterfaceC37310a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40627b implements InterfaceC37310a.a {

    /* renamed from: a */
    public final InterfaceC5447e f148210a;

    /* renamed from: b */
    @Nullable
    public final InterfaceC5444b f148211b;

    public C40627b(InterfaceC5447e interfaceC5447e) {
        this(interfaceC5447e, null);
    }

    public C40627b(InterfaceC5447e interfaceC5447e, @Nullable InterfaceC5444b interfaceC5444b) {
        this.f148210a = interfaceC5447e;
        this.f148211b = interfaceC5444b;
    }

    @Override // p732l3.InterfaceC37310a.a
    @NonNull
    /* renamed from: a */
    public byte[] mo153525a(int i11) {
        InterfaceC5444b interfaceC5444b = this.f148211b;
        return interfaceC5444b == null ? new byte[i11] : (byte[]) interfaceC5444b.mo17695c(i11, byte[].class);
    }

    @Override // p732l3.InterfaceC37310a.a
    @NonNull
    /* renamed from: b */
    public Bitmap mo153526b(int i11, int i12, @NonNull Bitmap.Config config) {
        return this.f148210a.mo17718g(i11, i12, config);
    }

    @Override // p732l3.InterfaceC37310a.a
    /* renamed from: c */
    public void mo153527c(@NonNull Bitmap bitmap) {
        this.f148210a.mo17715d(bitmap);
    }

    @Override // p732l3.InterfaceC37310a.a
    @NonNull
    /* renamed from: d */
    public int[] mo153528d(int i11) {
        InterfaceC5444b interfaceC5444b = this.f148211b;
        return interfaceC5444b == null ? new int[i11] : (int[]) interfaceC5444b.mo17695c(i11, int[].class);
    }

    @Override // p732l3.InterfaceC37310a.a
    /* renamed from: e */
    public void mo153529e(@NonNull byte[] bArr) {
        InterfaceC5444b interfaceC5444b = this.f148211b;
        if (interfaceC5444b == null) {
            return;
        }
        interfaceC5444b.put(bArr);
    }

    @Override // p732l3.InterfaceC37310a.a
    /* renamed from: f */
    public void mo153530f(@NonNull int[] iArr) {
        InterfaceC5444b interfaceC5444b = this.f148211b;
        if (interfaceC5444b == null) {
            return;
        }
        interfaceC5444b.put(iArr);
    }
}
