package com.meizu.p372y;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.NetworkOnMainThreadException;
import android.widget.ImageView;
import com.meizu.p365r.C29014b;
import com.meizu.p365r.C29015c;
import com.meizu.p366s.C29018a;
import com.meizu.p367t.C29029k;
import com.meizu.p371x.C29044g;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.meizu.y.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29054b {
    /* renamed from: a */
    public static int m116487a(int i11, int i12, int i13, int i14) {
        double dMin = Math.min(i11 / i13, i12 / i14);
        float f11 = 1.0f;
        while (true) {
            float f12 = 2.0f * f11;
            if (f12 > dMin) {
                return (int) f11;
            }
            f11 = f12;
        }
    }

    /* renamed from: b */
    public static C29018a m116496b(C29018a c29018a) {
        c29018a.m116266a(0);
        c29018a.m116269b("parseError");
        c29018a.m116267a(c29018a.getMessage());
        return c29018a;
    }

    /* renamed from: a */
    private static int m116488a(int i11, int i12, int i13, int i14, ImageView.ScaleType scaleType) {
        if (i11 != 0 || i12 != 0) {
            if (scaleType != ImageView.ScaleType.FIT_XY) {
                if (i11 == 0) {
                    return (int) (i13 * (i12 / i14));
                }
                if (i12 == 0) {
                    return i11;
                }
                double d11 = i14 / i13;
                if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                    double d12 = i12;
                    return ((double) i11) * d11 < d12 ? (int) (d12 / d11) : i11;
                }
                double d13 = i12;
                return ((double) i11) * d11 > d13 ? (int) (d13 / d11) : i11;
            }
            if (i11 != 0) {
                return i11;
            }
        }
        return i13;
    }

    /* renamed from: a */
    public static C29015c<Bitmap> m116489a(C29029k c29029k, int i11, int i12, Bitmap.Config config, ImageView.ScaleType scaleType) {
        Bitmap bitmapCreateScaledBitmap;
        byte[] bArrMo116437b = new byte[0];
        try {
            bArrMo116437b = C29044g.m116464a(c29029k.m116384a().mo116300f()).mo116437b();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (i11 != 0 || i12 != 0) {
            options.inJustDecodeBounds = true;
            NBSBitmapFactoryInstrumentation.decodeByteArray(bArrMo116437b, 0, bArrMo116437b.length, options);
            int i13 = options.outWidth;
            int i14 = options.outHeight;
            int iM116488a = m116488a(i11, i12, i13, i14, scaleType);
            int iM116488a2 = m116488a(i12, i11, i14, i13, scaleType);
            options.inJustDecodeBounds = false;
            options.inSampleSize = m116487a(i13, i14, iM116488a, iM116488a2);
            Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArrMo116437b, 0, bArrMo116437b.length, options);
            if (m116495a(bitmapDecodeByteArray, iM116488a, iM116488a2)) {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iM116488a, iM116488a2, true);
                bitmapDecodeByteArray.recycle();
            } else {
                bitmapCreateScaledBitmap = bitmapDecodeByteArray;
            }
        } else {
            options.inPreferredConfig = config;
            bitmapCreateScaledBitmap = NBSBitmapFactoryInstrumentation.decodeByteArray(bArrMo116437b, 0, bArrMo116437b.length, options);
        }
        return bitmapCreateScaledBitmap == null ? C29015c.m116259a(m116496b(new C29018a(c29029k))) : C29015c.m116260a(bitmapCreateScaledBitmap);
    }

    /* renamed from: a */
    public static C29018a m116490a(C29018a c29018a) {
        c29018a.m116269b("connectionError");
        c29018a.m116266a(0);
        c29018a.m116267a(c29018a.getMessage());
        return c29018a;
    }

    /* renamed from: a */
    public static C29018a m116491a(C29018a c29018a, C29014b c29014b, int i11) {
        C29018a c29018aM116179a = c29014b.m116179a(c29018a);
        c29018aM116179a.m116266a(i11);
        c29018aM116179a.m116269b("responseFromServerError");
        return c29018aM116179a;
    }

    /* renamed from: a */
    public static C29018a m116492a(Exception exc) {
        C29018a c29018a = new C29018a(exc);
        c29018a.m116269b(exc instanceof NetworkOnMainThreadException ? "networkOnMainThreadError" : "connectionError");
        c29018a.m116266a(0);
        return c29018a;
    }

    /* renamed from: a */
    public static String m116493a(String str) {
        String contentTypeFor = URLConnection.getFileNameMap().getContentTypeFor(str);
        return contentTypeFor == null ? "application/octet-stream" : contentTypeFor;
    }

    /* renamed from: a */
    public static void m116494a(C29029k c29029k, String str, String str2) throws Throwable {
        InputStream inputStreamM116400e;
        byte[] bArr = new byte[2048];
        FileOutputStream fileOutputStream = null;
        try {
            inputStreamM116400e = c29029k.m116384a().m116400e();
            try {
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file, str2));
                while (true) {
                    try {
                        int i11 = inputStreamM116400e.read(bArr);
                        if (i11 == -1) {
                            break;
                        } else {
                            fileOutputStream2.write(bArr, 0, i11);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (inputStreamM116400e != null) {
                            try {
                                inputStreamM116400e.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        if (fileOutputStream == null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e12) {
                            e12.printStackTrace();
                            throw th;
                        }
                    }
                }
                fileOutputStream2.flush();
                try {
                    inputStreamM116400e.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
                try {
                    fileOutputStream2.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamM116400e = null;
        }
    }

    /* renamed from: a */
    private static boolean m116495a(Bitmap bitmap, int i11, int i12) {
        if (bitmap == null) {
            return false;
        }
        return bitmap.getWidth() > i11 || bitmap.getHeight() > i12;
    }
}
