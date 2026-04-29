package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.C5448f;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import java.io.IOException;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;
import p908r3.C39395j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 28)
/* renamed from: com.bumptech.glide.load.resource.bitmap.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5515g implements InterfaceC37616f<ImageDecoder.Source, Bitmap> {

    /* renamed from: b */
    public static final String f16254b = "BitmapImageDecoder";

    /* renamed from: a */
    public final InterfaceC5447e f16255a = new C5448f();

    /* renamed from: d */
    public boolean m18001d(@NonNull ImageDecoder.Source source, @NonNull C37615e c37615e) throws IOException {
        return true;
    }

    /* renamed from: c */
    public InterfaceC5482s<Bitmap> m18000c(@NonNull ImageDecoder.Source source, int i11, int i12, @NonNull C37615e c37615e) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new C39395j(i11, i12, c37615e));
        if (Log.isLoggable(f16254b, 2)) {
            Log.v(f16254b, "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i11 + "x" + i12 + "]");
        }
        return new C5517h(bitmapDecodeBitmap, this.f16255a);
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo17954a(@NonNull ImageDecoder.Source source, @NonNull C37615e c37615e) throws IOException {
        return m18001d(C5513f.m17996a(source), c37615e);
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: b */
    public /* bridge */ /* synthetic */ InterfaceC5482s<Bitmap> mo17955b(@NonNull ImageDecoder.Source source, int i11, int i12, @NonNull C37615e c37615e) throws IOException {
        return m18000c(C5513f.m17996a(source), i11, i12, c37615e);
    }
}
