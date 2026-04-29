package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.C4922f;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import java.io.IOException;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;
import p330r3.C6754j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 28)
/* renamed from: com.bumptech.glide.load.resource.bitmap.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4989g implements InterfaceC6227f<ImageDecoder.Source, Bitmap> {

    /* renamed from: b */
    public static final String f14527b = "BitmapImageDecoder";

    /* renamed from: a */
    public final InterfaceC4921e f14528a = new C4922f();

    /* renamed from: d */
    public boolean m14731d(@NonNull ImageDecoder.Source source, @NonNull C6226e c6226e) throws IOException {
        return true;
    }

    /* renamed from: c */
    public InterfaceC4956s<Bitmap> m14730c(@NonNull ImageDecoder.Source source, int i9, int i10, @NonNull C6226e c6226e) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new C6754j(i9, i10, c6226e));
        if (Log.isLoggable(f14527b, 2)) {
            Log.v(f14527b, "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i9 + "x" + i10 + "]");
        }
        return new C4991h(bitmapDecodeBitmap, this.f14528a);
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo14684a(@NonNull ImageDecoder.Source source, @NonNull C6226e c6226e) throws IOException {
        return m14731d(C4987f.m14726a(source), c6226e);
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: b */
    public /* bridge */ /* synthetic */ InterfaceC4956s<Bitmap> mo14685b(@NonNull ImageDecoder.Source source, int i9, int i10, @NonNull C6226e c6226e) throws IOException {
        return m14730c(C4987f.m14726a(source), i9, i10, c6226e);
    }
}
