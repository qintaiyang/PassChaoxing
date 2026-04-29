package p371v3;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import p265l3.InterfaceC6122a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7423b implements InterfaceC6122a.a {

    /* renamed from: a */
    public final InterfaceC4921e f23101a;

    /* renamed from: b */
    @Nullable
    public final InterfaceC4918b f23102b;

    public C7423b(InterfaceC4921e interfaceC4921e) {
        this(interfaceC4921e, null);
    }

    public C7423b(InterfaceC4921e interfaceC4921e, @Nullable InterfaceC4918b interfaceC4918b) {
        this.f23101a = interfaceC4921e;
        this.f23102b = interfaceC4918b;
    }

    @Override // p265l3.InterfaceC6122a.a
    @NonNull
    /* renamed from: a */
    public byte[] mo20556a(int i9) {
        InterfaceC4918b interfaceC4918b = this.f23102b;
        return interfaceC4918b == null ? new byte[i9] : (byte[]) interfaceC4918b.mo14425c(i9, byte[].class);
    }

    @Override // p265l3.InterfaceC6122a.a
    @NonNull
    /* renamed from: b */
    public Bitmap mo20557b(int i9, int i10, @NonNull Bitmap.Config config) {
        return this.f23101a.mo14448g(i9, i10, config);
    }

    @Override // p265l3.InterfaceC6122a.a
    /* renamed from: c */
    public void mo20558c(@NonNull Bitmap bitmap) {
        this.f23101a.mo14445d(bitmap);
    }

    @Override // p265l3.InterfaceC6122a.a
    @NonNull
    /* renamed from: d */
    public int[] mo20559d(int i9) {
        InterfaceC4918b interfaceC4918b = this.f23102b;
        return interfaceC4918b == null ? new int[i9] : (int[]) interfaceC4918b.mo14425c(i9, int[].class);
    }

    @Override // p265l3.InterfaceC6122a.a
    /* renamed from: e */
    public void mo20560e(@NonNull byte[] bArr) {
        InterfaceC4918b interfaceC4918b = this.f23102b;
        if (interfaceC4918b == null) {
            return;
        }
        interfaceC4918b.put(bArr);
    }

    @Override // p265l3.InterfaceC6122a.a
    /* renamed from: f */
    public void mo20561f(@NonNull int[] iArr) {
        InterfaceC4918b interfaceC4918b = this.f23102b;
        if (interfaceC4918b == null) {
            return;
        }
        interfaceC4918b.put(iArr);
    }
}
