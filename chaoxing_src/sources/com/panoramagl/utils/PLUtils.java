package com.panoramagl.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.panoramagl.enumerations.PLTextureColorFormat;
import com.umeng.ccg.C30869a;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLUtils {
    private static float sAndroidVersion;

    public static Bitmap convertBitmap(Bitmap bitmap, PLTextureColorFormat pLTextureColorFormat) {
        return convertBitmap(bitmap, convertTextureColorFormatToBitmapConfig(pLTextureColorFormat));
    }

    public static Bitmap getBitmap(byte[] bArr) {
        return getBitmap(bArr, Bitmap.Config.ARGB_8888);
    }

    public static ByteBuffer makeByteBuffer(byte[] bArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        byteBufferAllocateDirect.put(bArr);
        byteBufferAllocateDirect.position(0);
        return byteBufferAllocateDirect;
    }

    public static FloatBuffer makeFloatBuffer(int i11) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i11 * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    public static IntBuffer makeIntBuffer(int[] iArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        IntBuffer intBufferAsIntBuffer = byteBufferAllocateDirect.asIntBuffer();
        intBufferAsIntBuffer.put(iArr);
        intBufferAsIntBuffer.position(0);
        return intBufferAsIntBuffer;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.panoramagl.utils.PLUtils$1 */
    public static /* synthetic */ class C298751 {
        static final /* synthetic */ int[] $SwitchMap$com$panoramagl$enumerations$PLTextureColorFormat;

        static {
            int[] iArr = new int[PLTextureColorFormat.values().length];
            $SwitchMap$com$panoramagl$enumerations$PLTextureColorFormat = iArr;
            try {
                iArr[PLTextureColorFormat.PLTextureColorFormatRGB565.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$panoramagl$enumerations$PLTextureColorFormat[PLTextureColorFormat.PLTextureColorFormatRGBA4444.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static Bitmap convertBitmap(Bitmap bitmap, Bitmap.Config config) {
        if (bitmap != null && bitmap.getConfig() != config) {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), config);
                Canvas canvas = new Canvas();
                canvas.setBitmap(bitmapCreateBitmap);
                Paint paint = new Paint();
                paint.setFilterBitmap(true);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                return bitmapCreateBitmap;
            } catch (Throwable th2) {
                PLLog.error("PLUtils::convertBitmap", th2);
            }
        }
        return bitmap;
    }

    public static Bitmap.Config convertTextureColorFormatToBitmapConfig(PLTextureColorFormat pLTextureColorFormat) {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        int i11 = C298751.$SwitchMap$com$panoramagl$enumerations$PLTextureColorFormat[pLTextureColorFormat.ordinal()];
        return i11 != 1 ? i11 != 2 ? config : Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565;
    }

    public static float getAndroidVersion() {
        if (sAndroidVersion == 0.0f) {
            String strTrim = Build.VERSION.RELEASE.trim();
            try {
                int iIndexOf = strTrim.indexOf(46);
                int iIndexOf2 = strTrim.indexOf(46, iIndexOf + 1);
                if (iIndexOf2 != -1 && iIndexOf2 < 6) {
                    iIndexOf = iIndexOf2;
                }
                sAndroidVersion = Float.parseFloat(strTrim.substring(0, iIndexOf));
            } catch (Throwable unused) {
                sAndroidVersion = Float.parseFloat(strTrim.substring(0, 1));
            }
        }
        return sAndroidVersion;
    }

    public static Bitmap getBitmap(byte[] bArr, PLTextureColorFormat pLTextureColorFormat) {
        return getBitmap(bArr, convertTextureColorFormatToBitmapConfig(pLTextureColorFormat));
    }

    public static boolean isEmulator() {
        String str = Build.PRODUCT;
        if (str != null) {
            return str.equals(C30869a.f118770u) || str.contains("_sdk") || str.contains("sdk_");
        }
        return false;
    }

    public static Bitmap getBitmap(byte[] bArr, Bitmap.Config config) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inDither = true;
            options.inPreferredConfig = config;
            return NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length, options);
        } catch (Throwable th2) {
            PLLog.error("PLUtils::getBitmap", th2);
            return null;
        }
    }

    public static float getDisplayPPI() {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        return (displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f;
    }

    public static FloatBuffer makeFloatBuffer(float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    public static Bitmap getBitmap(Context context, String str) {
        return getBitmap(context, str, Bitmap.Config.ARGB_8888);
    }

    public static Bitmap getBitmap(Context context, String str, PLTextureColorFormat pLTextureColorFormat) {
        return getBitmap(context, str, convertTextureColorFormatToBitmapConfig(pLTextureColorFormat));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap getBitmap(Context context, String str, Bitmap.Config config) {
        InputStream fileInputStream;
        try {
            String strTrim = str.trim();
            if (strTrim.startsWith("res://")) {
                int iLastIndexOf = strTrim.lastIndexOf("/");
                fileInputStream = context.getResources().openRawResource(context.getResources().getIdentifier(strTrim.substring(iLastIndexOf + 1), strTrim.substring(6, iLastIndexOf), context.getPackageName()));
            } else if (strTrim.startsWith("file://")) {
                File file = new File(strTrim.substring(7));
                fileInputStream = file.canRead() ? new FileInputStream(file) : null;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inDither = true;
            options.inPreferredConfig = config;
            Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(fileInputStream, new Rect(), options);
            fileInputStream.close();
            return bitmapDecodeStream;
        } catch (Throwable th2) {
            PLLog.error("PLUtils::getBitmap", th2);
            return null;
        }
    }

    public static FloatBuffer makeFloatBuffer(float[][] fArr, int i11, int i12) {
        float[] fArr2 = new float[i11 * i12];
        int i13 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = 0;
            while (i15 < i12) {
                fArr2[i13] = fArr[i14][i15];
                i15++;
                i13++;
            }
        }
        return makeFloatBuffer(fArr2);
    }

    public static Bitmap getBitmap(Context context, int i11) {
        return getBitmap(context, i11, Bitmap.Config.ARGB_8888);
    }

    public static Bitmap getBitmap(Context context, int i11, PLTextureColorFormat pLTextureColorFormat) {
        return getBitmap(context, i11, convertTextureColorFormatToBitmapConfig(pLTextureColorFormat));
    }

    public static Bitmap getBitmap(Context context, int i11, Bitmap.Config config) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inDither = true;
            options.inPreferredConfig = config;
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i11);
            Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(inputStreamOpenRawResource, new Rect(), options);
            inputStreamOpenRawResource.close();
            return bitmapDecodeStream;
        } catch (Throwable th2) {
            PLLog.error("PLUtils::getBitmap", th2);
            return null;
        }
    }
}
