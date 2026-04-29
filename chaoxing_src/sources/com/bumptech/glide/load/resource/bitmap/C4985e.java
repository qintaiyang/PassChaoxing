package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.data.C4896c;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p028c4.C2665h;
import p028c4.C2671n;
import p182d4.C5698b;
import p275m3.C6225d;
import p275m3.C6226e;
import p275m3.InterfaceC6228g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4985e implements InterfaceC6228g<Bitmap> {

    /* renamed from: b */
    public static final C6225d<Integer> f14519b = C6225d.m20703g("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* renamed from: c */
    public static final C6225d<Bitmap.CompressFormat> f14520c = C6225d.m20702f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* renamed from: d */
    public static final String f14521d = "BitmapEncoder";

    /* renamed from: a */
    @Nullable
    public final InterfaceC4918b f14522a;

    public C4985e(@NonNull InterfaceC4918b interfaceC4918b) {
        this.f14522a = interfaceC4918b;
    }

    @Override // p275m3.InterfaceC6228g
    @NonNull
    /* renamed from: b */
    public EncodeStrategy mo14696b(@NonNull C6226e c6226e) {
        return EncodeStrategy.TRANSFORMED;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0079 A[Catch: all -> 0x0058, TRY_LEAVE, TryCatch #4 {all -> 0x0058, blocks: (B:3:0x0023, B:16:0x0054, B:32:0x0073, B:34:0x0079, B:38:0x00ca, B:39:0x00cd, B:29:0x006e), top: B:49:0x0023 }] */
    @Override // p275m3.InterfaceC6222a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo14695a(@NonNull InterfaceC4956s<Bitmap> interfaceC4956s, @NonNull File file, @NonNull C6226e c6226e) {
        boolean z9;
        FileOutputStream fileOutputStream;
        Bitmap bitmap = interfaceC4956s.get();
        Bitmap.CompressFormat compressFormatM14721d = m14721d(bitmap, c6226e);
        C5698b.m19198e("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatM14721d);
        try {
            long jM2131b = C2665h.m2131b();
            int iIntValue = ((Integer) c6226e.m20708c(f14519b)).intValue();
            OutputStream c4896c = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e10) {
                e = e10;
            }
            try {
                c4896c = this.f14522a != null ? new C4896c(fileOutputStream, this.f14522a) : fileOutputStream;
                bitmap.compress(compressFormatM14721d, iIntValue, c4896c);
                c4896c.close();
                try {
                    c4896c.close();
                } catch (IOException unused) {
                }
                z9 = true;
            } catch (IOException e11) {
                e = e11;
                c4896c = fileOutputStream;
                if (Log.isLoggable(f14521d, 3)) {
                    Log.d(f14521d, "Failed to encode Bitmap", e);
                }
                if (c4896c != null) {
                    try {
                        c4896c.close();
                    } catch (IOException unused2) {
                    }
                }
                z9 = false;
                if (Log.isLoggable(f14521d, 2)) {
                }
                return z9;
            } catch (Throwable th2) {
                th = th2;
                c4896c = fileOutputStream;
                if (c4896c != null) {
                    try {
                        c4896c.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
            if (Log.isLoggable(f14521d, 2)) {
                Log.v(f14521d, "Compressed with type: " + compressFormatM14721d + " of size " + C2671n.m2160h(bitmap) + " in " + C2665h.m2130a(jM2131b) + ", options format: " + c6226e.m20708c(f14520c) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z9;
        } finally {
            C5698b.m19199f();
        }
    }

    /* renamed from: d */
    public final Bitmap.CompressFormat m14721d(Bitmap bitmap, C6226e c6226e) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) c6226e.m20708c(f14520c);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Deprecated
    public C4985e() {
        this.f14522a = null;
    }
}
