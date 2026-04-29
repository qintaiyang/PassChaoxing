package com.ksyun.media.streamer.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BitmapLoader {

    /* renamed from: a */
    private static final String f108052a = "BitmapLoader";

    /* renamed from: b */
    private static final int f108053b = 2048;

    /* renamed from: a */
    private static Bitmap m114498a(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(inputStreamOpen);
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Exception unused) {
                    }
                }
                return bitmapDecodeStream;
            } catch (Exception unused2) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Exception unused3) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStreamOpen;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            inputStreamOpen = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static Bitmap loadBitmap(Context context, String str) {
        return loadBitmap(context, str, 2048, 2048);
    }

    public static Bitmap loadBitmap(Context context, String str, int i11, int i12) throws Throwable {
        Bitmap bitmapM114498a;
        if (context == null || str == null || str.isEmpty()) {
            Log.e(f108052a, "loadBitmap " + str + " failed!");
            return null;
        }
        if (str.startsWith("file://")) {
            bitmapM114498a = NBSBitmapFactoryInstrumentation.decodeFile(str.substring(7));
        } else if (str.startsWith("assets://")) {
            bitmapM114498a = m114498a(context, str.substring(9));
        } else {
            Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(str);
            bitmapM114498a = bitmapDecodeFile == null ? m114498a(context, str) : bitmapDecodeFile;
        }
        if (bitmapM114498a == null) {
            Log.e(f108052a, "loadBitmap " + str + " failed!");
            return null;
        }
        if (i11 == 0 && i12 == 0) {
            if (bitmapM114498a.getWidth() > bitmapM114498a.getHeight()) {
                i11 = 2048;
            } else {
                i12 = 2048;
            }
        }
        if ((bitmapM114498a.getWidth() <= i11 || i11 <= 0) && (bitmapM114498a.getHeight() <= i12 || i12 <= 0)) {
            return bitmapM114498a;
        }
        if (bitmapM114498a.getWidth() <= i11 || i11 <= 0) {
            i11 = (bitmapM114498a.getWidth() * i12) / bitmapM114498a.getHeight();
        } else {
            i12 = (bitmapM114498a.getHeight() * i11) / bitmapM114498a.getWidth();
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapM114498a, (i11 / 2) * 2, (i12 / 2) * 2, true);
        bitmapM114498a.recycle();
        return bitmapCreateScaledBitmap;
    }
}
