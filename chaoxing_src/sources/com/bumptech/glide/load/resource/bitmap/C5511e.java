package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.data.C5422c;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p058c4.C3110h;
import p058c4.C3116n;
import p504d4.C32387b;
import p758m3.C37614d;
import p758m3.C37615e;
import p758m3.InterfaceC37617g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5511e implements InterfaceC37617g<Bitmap> {

    /* renamed from: b */
    public static final C37614d<Integer> f16246b = C37614d.m154612g("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* renamed from: c */
    public static final C37614d<Bitmap.CompressFormat> f16247c = C37614d.m154611f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* renamed from: d */
    public static final String f16248d = "BitmapEncoder";

    /* renamed from: a */
    @Nullable
    public final InterfaceC5444b f16249a;

    public C5511e(@NonNull InterfaceC5444b interfaceC5444b) {
        this.f16249a = interfaceC5444b;
    }

    @Override // p758m3.InterfaceC37617g
    @NonNull
    /* renamed from: b */
    public EncodeStrategy mo17966b(@NonNull C37615e c37615e) {
        return EncodeStrategy.TRANSFORMED;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0079 A[Catch: all -> 0x0058, TRY_LEAVE, TryCatch #4 {all -> 0x0058, blocks: (B:3:0x0023, B:16:0x0054, B:32:0x0073, B:34:0x0079, B:38:0x00ca, B:39:0x00cd, B:29:0x006e), top: B:49:0x0023 }] */
    @Override // p758m3.InterfaceC37611a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo17965a(@NonNull InterfaceC5482s<Bitmap> interfaceC5482s, @NonNull File file, @NonNull C37615e c37615e) {
        boolean z11;
        FileOutputStream fileOutputStream;
        Bitmap bitmap = interfaceC5482s.get();
        Bitmap.CompressFormat compressFormatM17991d = m17991d(bitmap, c37615e);
        C32387b.m131953e("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatM17991d);
        try {
            long jM5062b = C3110h.m5062b();
            int iIntValue = ((Integer) c37615e.m154617c(f16246b)).intValue();
            OutputStream c5422c = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e11) {
                e = e11;
            }
            try {
                c5422c = this.f16249a != null ? new C5422c(fileOutputStream, this.f16249a) : fileOutputStream;
                bitmap.compress(compressFormatM17991d, iIntValue, c5422c);
                c5422c.close();
                try {
                    c5422c.close();
                } catch (IOException unused) {
                }
                z11 = true;
            } catch (IOException e12) {
                e = e12;
                c5422c = fileOutputStream;
                if (Log.isLoggable(f16248d, 3)) {
                    Log.d(f16248d, "Failed to encode Bitmap", e);
                }
                if (c5422c != null) {
                    try {
                        c5422c.close();
                    } catch (IOException unused2) {
                    }
                }
                z11 = false;
                if (Log.isLoggable(f16248d, 2)) {
                }
                return z11;
            } catch (Throwable th3) {
                th = th3;
                c5422c = fileOutputStream;
                if (c5422c != null) {
                    try {
                        c5422c.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
            if (Log.isLoggable(f16248d, 2)) {
                Log.v(f16248d, "Compressed with type: " + compressFormatM17991d + " of size " + C3116n.m5091h(bitmap) + " in " + C3110h.m5061a(jM5062b) + ", options format: " + c37615e.m154617c(f16247c) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z11;
        } finally {
            C32387b.m131954f();
        }
    }

    /* renamed from: d */
    public final Bitmap.CompressFormat m17991d(Bitmap bitmap, C37615e c37615e) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) c37615e.m154617c(f16247c);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Deprecated
    public C5511e() {
        this.f16249a = null;
    }
}
