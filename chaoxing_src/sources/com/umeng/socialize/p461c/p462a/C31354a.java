package com.umeng.socialize.p461c.p462a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.net.utils.SocializeNetUtils;
import com.umeng.socialize.p461c.p463b.C31356b;
import com.umeng.socialize.p461c.p463b.C31357c;
import com.umeng.socialize.p461c.p463b.C31358d;
import com.umeng.socialize.utils.DefaultClass;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.SocializeUtils;
import com.umeng.socialize.utils.UmengText;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.socialize.c.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31354a {
    /* renamed from: a */
    public static byte[] m127088a(UMImage uMImage, int i11) {
        if (uMImage == null) {
            return DefaultClass.getBytes();
        }
        if (uMImage.asBinImage() == null || m127081a(uMImage) < i11) {
            return uMImage.asBinImage();
        }
        if (uMImage.compressStyle == UMImage.CompressStyle.QUALITY) {
            return m127091a(uMImage.asBinImage(), i11, uMImage.compressFormat);
        }
        try {
            byte[] bArrAsBinImage = uMImage.asBinImage();
            if (bArrAsBinImage == null) {
                return new byte[1];
            }
            if (bArrAsBinImage.length <= 0) {
                return uMImage.asBinImage();
            }
            Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArrAsBinImage, 0, bArrAsBinImage.length);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(bArrAsBinImage, 0, bArrAsBinImage.length);
            while (byteArrayOutputStream.toByteArray().length > i11) {
                double dSqrt = Math.sqrt((bArrAsBinImage.length * 1.0d) / i11);
                bitmapDecodeByteArray = Bitmap.createScaledBitmap(bitmapDecodeByteArray, (int) (bitmapDecodeByteArray.getWidth() / dSqrt), (int) (bitmapDecodeByteArray.getHeight() / dSqrt), true);
                byteArrayOutputStream.reset();
                if (bitmapDecodeByteArray != null) {
                    bitmapDecodeByteArray.compress(uMImage.compressFormat, 100, byteArrayOutputStream);
                    bArrAsBinImage = byteArrayOutputStream.toByteArray();
                }
            }
            if (byteArrayOutputStream.toByteArray().length > i11) {
                return null;
            }
            return bArrAsBinImage;
        } catch (Throwable th2) {
            SLog.error(th2);
            return DefaultClass.getBytes();
        }
    }

    /* renamed from: b */
    private static byte[] m127094b(Bitmap bitmap, Bitmap.CompressFormat compressFormat) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        if (bitmap != null) {
            try {
                if (!bitmap.isRecycled()) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    } catch (Exception e11) {
                        e = e11;
                    }
                    try {
                        float rowBytes = (bitmap.getRowBytes() * bitmap.getHeight()) / 1024;
                        float f11 = C31357c.f120658b;
                        bitmap.compress(compressFormat, rowBytes > f11 ? (int) ((f11 / rowBytes) * 100) : 100, byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            byteArrayOutputStream.close();
                            return byteArray;
                        } catch (IOException e12) {
                            SLog.error(UmengText.IMAGE.CLOSE, e12);
                            return byteArray;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        byteArrayOutputStream2 = byteArrayOutputStream;
                        SLog.error(UmengText.IMAGE.BITMAOTOBINARY, e);
                        if (byteArrayOutputStream2 != null) {
                            try {
                                byteArrayOutputStream2.close();
                            } catch (IOException e14) {
                                SLog.error(UmengText.IMAGE.CLOSE, e14);
                            }
                        }
                        return DefaultClass.getBytes();
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayOutputStream2 = byteArrayOutputStream;
                        if (byteArrayOutputStream2 != null) {
                            try {
                                byteArrayOutputStream2.close();
                            } catch (IOException e15) {
                                SLog.error(UmengText.IMAGE.CLOSE, e15);
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    /* renamed from: d */
    private static BitmapFactory.Options m127097d(byte[] bArr) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length, options);
        int iCeil = (int) Math.ceil(options.outWidth / UMImage.MAX_WIDTH);
        int iCeil2 = (int) Math.ceil(options.outHeight / UMImage.MAX_HEIGHT);
        if (iCeil2 <= 1 || iCeil <= 1) {
            if (iCeil2 > 2) {
                options.inSampleSize = iCeil2;
            } else if (iCeil > 2) {
                options.inSampleSize = iCeil;
            }
        } else if (iCeil2 > iCeil) {
            options.inSampleSize = iCeil2;
        } else {
            options.inSampleSize = iCeil;
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    /* renamed from: e */
    private static int m127098e(byte[] bArr) {
        if (bArr != null) {
            return bArr.length;
        }
        return 0;
    }

    /* renamed from: c */
    public static String m127096c(byte[] bArr) {
        return C31358d.m127107a(bArr);
    }

    /* renamed from: b */
    public static File m127093b(byte[] bArr) {
        try {
            return m127085a(bArr, C31356b.m127102a().m127104b());
        } catch (IOException e11) {
            SLog.error(UmengText.IMAGE.BINARYTOFILE, e11);
            return null;
        }
    }

    /* renamed from: b */
    private static byte[] m127095b(File file, Bitmap.CompressFormat compressFormat) {
        if (file != null && file.getAbsoluteFile().exists()) {
            byte[] bArrM127103a = C31356b.m127102a().m127103a(file);
            if (SocializeUtils.assertBinaryInvalid(bArrM127103a)) {
                return C31358d.f120671m[1].equals(C31358d.m127107a(bArrM127103a)) ? bArrM127103a : m127092a(bArrM127103a, compressFormat);
            }
        }
        return null;
    }

    /* renamed from: a */
    public static byte[] m127090a(String str) {
        return SocializeNetUtils.getNetData(str);
    }

    /* renamed from: a */
    public static Bitmap m127084a(byte[] bArr) {
        if (bArr != null) {
            return NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
        }
        return null;
    }

    /* renamed from: a */
    private static File m127085a(byte[] bArr, File file) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                } catch (IOException e11) {
                    SLog.error(UmengText.IMAGE.CLOSE, e11);
                    return file;
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedOutputStream.write(bArr);
            bufferedOutputStream.close();
            return file;
        } catch (Exception e13) {
            e = e13;
            bufferedOutputStream2 = bufferedOutputStream;
            SLog.error(UmengText.IMAGE.GET_FILE_FROM_BINARY, e);
            if (bufferedOutputStream2 != null) {
                bufferedOutputStream2.close();
            }
            return file;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e14) {
                    SLog.error(UmengText.IMAGE.CLOSE, e14);
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static byte[] m127087a(Bitmap bitmap, Bitmap.CompressFormat compressFormat) {
        return m127094b(bitmap, compressFormat);
    }

    /* renamed from: a */
    private static Bitmap m127083a(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* renamed from: a */
    public static byte[] m127086a(Context context, int i11, boolean z11, Bitmap.CompressFormat compressFormat) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (!z11) {
            Bitmap bitmapM127083a = m127083a(context.getResources().getDrawable(i11, null));
            if (bitmapM127083a != null) {
                bitmapM127083a.compress(compressFormat, 100, byteArrayOutputStream);
            }
            return byteArrayOutputStream.toByteArray();
        }
        byte[] bArr = new byte[0];
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(context.getResources().openRawResource(i11), null, options);
            if (bitmapDecodeStream != null) {
                bitmapDecodeStream.compress(compressFormat, 100, byteArrayOutputStream);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Error e11) {
            SLog.error(UmengText.IMAGE.TOOBIG, e11);
            return bArr;
        }
    }

    /* renamed from: a */
    public static byte[] m127089a(File file, Bitmap.CompressFormat compressFormat) {
        return m127095b(file, compressFormat);
    }

    /* renamed from: a */
    public static int m127081a(UMImage uMImage) {
        if (uMImage.getImageStyle() == UMImage.FILE_IMAGE) {
            return m127082a(uMImage.asFileImage());
        }
        return m127098e(uMImage.asBinImage());
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x001f: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:8:0x001f */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static byte[] m127092a(byte[] bArr, Bitmap.CompressFormat compressFormat) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        byteArray = null;
        byte[] byteArray = null;
        try {
            try {
                Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length, m127097d(bArr));
                byteArrayOutputStream = new ByteArrayOutputStream();
                if (bitmapDecodeByteArray != null) {
                    try {
                        bitmapDecodeByteArray.compress(compressFormat, 100, byteArrayOutputStream);
                        bitmapDecodeByteArray.recycle();
                        System.gc();
                    } catch (Exception e11) {
                        e = e11;
                        SLog.error(UmengText.IMAGE.FILE_TO_BINARY_ERROR, e);
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        return byteArray;
                    }
                }
                byteArray = byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream3 = byteArrayOutputStream2;
                if (byteArrayOutputStream3 != null) {
                    try {
                        byteArrayOutputStream3.close();
                    } catch (IOException e12) {
                        SLog.error(UmengText.IMAGE.CLOSE, e12);
                    }
                }
                throw th;
            }
        } catch (Exception e13) {
            e = e13;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (byteArrayOutputStream3 != null) {
            }
            throw th;
        }
        try {
            byteArrayOutputStream.close();
        } catch (IOException e14) {
            SLog.error(UmengText.IMAGE.CLOSE, e14);
        }
        return byteArray;
    }

    /* renamed from: a */
    public static byte[] m127091a(byte[] bArr, int i11, Bitmap.CompressFormat compressFormat) {
        if (bArr == null || bArr.length < i11) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        boolean z11 = false;
        Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
        int i12 = 1;
        while (!z11 && i12 <= 10) {
            int iPow = (int) (Math.pow(0.8d, i12) * 100.0d);
            if (bitmapDecodeByteArray != null) {
                bitmapDecodeByteArray.compress(compressFormat, iPow, byteArrayOutputStream);
            }
            if (byteArrayOutputStream.size() < i11) {
                z11 = true;
            } else {
                byteArrayOutputStream.reset();
                i12++;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (!bitmapDecodeByteArray.isRecycled()) {
            bitmapDecodeByteArray.recycle();
        }
        if (byteArray != null && byteArray.length <= 0) {
            SLog.m127187E(UmengText.IMAGE.THUMB_ERROR);
        }
        return byteArray;
    }

    /* renamed from: a */
    private static int m127082a(File file) {
        if (file == null) {
            return 0;
        }
        try {
            return new FileInputStream(file).available();
        } catch (Throwable th2) {
            SLog.error(UmengText.IMAGE.GET_IMAGE_SCALE_ERROR, th2);
            return 0;
        }
    }
}
