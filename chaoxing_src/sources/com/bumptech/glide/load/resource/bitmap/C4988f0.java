package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import java.io.IOException;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* renamed from: com.bumptech.glide.load.resource.bitmap.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4988f0 implements InterfaceC6227f<ParcelFileDescriptor, Bitmap> {

    /* renamed from: b */
    public static final int f14525b = 536870912;

    /* renamed from: a */
    public final C5013v f14526a;

    @Override // p275m3.InterfaceC6227f
    @Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC4956s<Bitmap> mo14685b(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i9, int i10, @NonNull C6226e c6226e) throws IOException {
        return this.f14526a.m14805d(parcelFileDescriptor, i9, i10, c6226e);
    }

    /* renamed from: e */
    public final boolean m14729e(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= IjkMediaMeta.AV_CH_STEREO_LEFT;
    }

    public C4988f0(C5013v c5013v) {
        this.f14526a = c5013v;
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14684a(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull C6226e c6226e) {
        if (m14729e(parcelFileDescriptor) && this.f14526a.m14813r(parcelFileDescriptor)) {
            return true;
        }
        return false;
    }
}
