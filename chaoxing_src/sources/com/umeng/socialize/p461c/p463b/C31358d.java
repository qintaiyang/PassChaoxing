package com.umeng.socialize.p461c.p463b;

import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.UmengText;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.c.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31358d {

    /* renamed from: a */
    public static final int f120659a = 0;

    /* renamed from: b */
    public static final int f120660b = 1;

    /* renamed from: c */
    public static final int f120661c = 2;

    /* renamed from: d */
    public static final int f120662d = 3;

    /* renamed from: e */
    public static final int f120663e = 4;

    /* renamed from: f */
    public static final int f120664f = 5;

    /* renamed from: g */
    public static final int f120665g = 6;

    /* renamed from: h */
    public static final int f120666h = 7;

    /* renamed from: i */
    public static final int f120667i = 8;

    /* renamed from: j */
    public static final int f120668j = 9;

    /* renamed from: k */
    public static final int f120669k = 10;

    /* renamed from: l */
    public static final int f120670l = 11;

    /* renamed from: m */
    public static final String[] f120671m = {"jpeg", "gif", "png", "bmp", "pcx", "iff", "ras", "pbm", "pgm", "ppm", "psd", "swf"};

    /* renamed from: a */
    public static String m127107a(byte[] bArr) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        String str;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            int i11 = byteArrayInputStream.read();
            int i12 = byteArrayInputStream.read();
            if (i11 == 71 && i12 == 73) {
                str = f120671m[1];
            } else if (i11 == 137 && i12 == 80) {
                str = f120671m[2];
            } else if (i11 == 255 && i12 == 216) {
                str = f120671m[0];
            } else if (i11 == 66 && i12 == 77) {
                str = f120671m[3];
            } else if (i11 == 10 && i12 < 6) {
                str = f120671m[4];
            } else if (i11 == 70 && i12 == 79) {
                str = f120671m[5];
            } else if (i11 == 89 && i12 == 166) {
                str = f120671m[6];
            } else {
                if (i11 == 80 && i12 >= 49 && i12 <= 54) {
                    int i13 = i12 - 48;
                    if (i13 >= 1 && i13 <= 6) {
                        str = f120671m[new int[]{7, 8, 9}[(i12 - 49) % 3]];
                    }
                    byteArrayInputStream.close();
                    return "";
                }
                if (i11 != 56 || i12 != 66) {
                    if (i11 == 70 && i12 == 87) {
                        str = f120671m[11];
                    }
                    try {
                        byteArrayInputStream.close();
                        return "";
                    } catch (IOException e12) {
                        SLog.error(UmengText.IMAGE.CLOSE, e12);
                        return "";
                    }
                }
                str = f120671m[10];
            }
            try {
                byteArrayInputStream.close();
                return str;
            } catch (IOException e13) {
                SLog.error(UmengText.IMAGE.CLOSE, e13);
                return str;
            }
        } catch (Exception e14) {
            e = e14;
            byteArrayInputStream2 = byteArrayInputStream;
            SLog.error(UmengText.IMAGE.CHECK_FORMAT_ERROR, e);
            if (byteArrayInputStream2 != null) {
                try {
                    byteArrayInputStream2.close();
                } catch (IOException e15) {
                    SLog.error(UmengText.IMAGE.CLOSE, e15);
                }
            }
            return "";
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream2 = byteArrayInputStream;
            if (byteArrayInputStream2 != null) {
                try {
                    byteArrayInputStream2.close();
                } catch (IOException e16) {
                    SLog.error(UmengText.IMAGE.CLOSE, e16);
                }
            }
            throw th;
        }
    }
}
