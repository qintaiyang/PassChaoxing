package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.huawei.hms.android.SystemUtils;
import java.io.IOException;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* renamed from: com.bumptech.glide.load.resource.bitmap.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5514f0 implements InterfaceC37616f<ParcelFileDescriptor, Bitmap> {

    /* renamed from: b */
    public static final int f16252b = 536870912;

    /* renamed from: a */
    public final C5539v f16253a;

    @Override // p758m3.InterfaceC37616f
    @Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC5482s<Bitmap> mo17955b(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i11, int i12, @NonNull C37615e c37615e) throws IOException {
        return this.f16253a.m18075d(parcelFileDescriptor, i11, i12, c37615e);
    }

    /* renamed from: e */
    public final boolean m17999e(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || SystemUtils.PRODUCT_HONOR.equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    public C5514f0(C5539v c5539v) {
        this.f16253a = c5539v;
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo17954a(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull C37615e c37615e) {
        if (m17999e(parcelFileDescriptor) && this.f16253a.m18083r(parcelFileDescriptor)) {
            return true;
        }
        return false;
    }
}
