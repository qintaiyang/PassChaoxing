package bi;

import android.graphics.Bitmap;
import com.chaoxing.mobile.secrets.Keys;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26980g;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Hashtable;
import p1065wx.C41250b;
import p637hx.C33702b;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bi.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2980e {

    /* renamed from: a */
    public static final String f3156a = "mc.m.5read.com/other/app/10050.html?d=";

    /* renamed from: b */
    public static final String f3157b = "GROUP:";

    /* renamed from: c */
    public static final String f3158c = "SIGNIN:";

    /* renamed from: d */
    public static final String f3159d = "userInfoQR:";

    /* renamed from: e */
    public static final String f3160e = "userInviteCodeQR:";

    /* renamed from: f */
    public static final String f3161f = "seatQR:";

    /* renamed from: g */
    public static final String f3162g = "https://weixin.qq.com/q";

    /* renamed from: h */
    public static final String f3163h = "https://weixin.qq.com/q";

    /* renamed from: i */
    public static final String f3164i = "INTELLIGENT_CLASSROOM:";

    /* renamed from: j */
    public static final String f3165j = "QRMARK=SSLIBRARY";

    /* renamed from: k */
    public static int f3166k;

    /* renamed from: b */
    public static Bitmap m4415b(String message, int size) {
        WriterException writerException;
        int iM136474o;
        int iM136470k;
        int[] iArr;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap = null;
        try {
            C33702b c33702bMo108602b = new C26980g().mo108602b(message, BarcodeFormat.QR_CODE, size, size);
            iM136474o = c33702bMo108602b.m136474o();
            iM136470k = c33702bMo108602b.m136470k();
            iArr = new int[iM136474o * iM136470k];
            for (int i11 = 0; i11 < iM136470k; i11++) {
                for (int i12 = 0; i12 < iM136474o; i12++) {
                    if (c33702bMo108602b.m136467f(i12, i11)) {
                        iArr[(i11 * iM136474o) + i12] = -16777216;
                    } else {
                        iArr[(i11 * iM136474o) + i12] = -1;
                    }
                }
            }
            bitmapCreateBitmap = Bitmap.createBitmap(iM136474o, iM136470k, Bitmap.Config.ARGB_8888);
        } catch (WriterException e11) {
            writerException = e11;
        }
        try {
            bitmapCreateBitmap.setPixels(iArr, 0, iM136474o, 0, 0, iM136474o, iM136470k);
            return bitmapCreateBitmap;
        } catch (WriterException e12) {
            writerException = e12;
            bitmap = bitmapCreateBitmap;
            writerException.printStackTrace();
            return bitmap;
        }
    }

    /* renamed from: c */
    public static Bitmap m4416c(String groupId, long nowTime, int size) {
        StringBuilder sb2 = new StringBuilder("{");
        sb2.append(m4414a("c", groupId));
        sb2.append(m4414a("t", nowTime + ""));
        sb2.deleteCharAt(sb2.length() + (-1));
        sb2.append(C37850f.f139769d);
        try {
            return m4415b("GROUP:mc.m.5read.com/other/app/10050.html?d=" + C26119y.m106912b(C26119y.m106936n(Keys.INF_ENC_KEY_5b002b42, sb2.toString())), size);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static Bitmap m4419f(String str, int width, int height) {
        try {
            Hashtable hashtable = new Hashtable();
            hashtable.put(EncodeHintType.CHARACTER_SET, "utf-8");
            hashtable.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            C33702b c33702bM4421h = m4421h(new C41250b().mo108602b(str, BarcodeFormat.QR_CODE, width, height));
            int iM136474o = c33702bM4421h.m136474o();
            int iM136470k = c33702bM4421h.m136470k();
            int[] iArr = new int[iM136474o * iM136470k];
            for (int i11 = 0; i11 < iM136470k; i11++) {
                for (int i12 = 0; i12 < iM136474o; i12++) {
                    if (c33702bM4421h.m136467f(i12, i11)) {
                        iArr[(i11 * iM136474o) + i12] = -16777216;
                    } else {
                        iArr[(i11 * iM136474o) + i12] = -1;
                    }
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM136474o, iM136470k, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, iM136474o, 0, 0, iM136474o, iM136470k);
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: g */
    public static Bitmap m4420g(String uid, int size) {
        try {
            return m4415b(f3159d + uid, size);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m4414a(String name, String value) {
        if (C26117w.m106865q(name)) {
            return "";
        }
        return "\"" + name + "\"" + Constants.COLON_SEPARATOR + "\"" + value + "\",";
    }

    /* renamed from: d */
    public static Bitmap m4417d(String inviteCode, int size) {
        try {
            return m4415b(inviteCode, size);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static Bitmap m4418e(String inviteCode, int size) {
        try {
            return m4419f(inviteCode, size, size);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static C33702b m4421h(C33702b matrix) {
        int[] iArrM136469j = matrix.m136469j();
        int i11 = iArrM136469j[2] + 1;
        int i12 = iArrM136469j[3] + 1;
        C33702b c33702b = new C33702b(i11, i12);
        c33702b.m136463b();
        for (int i13 = 0; i13 < i11; i13++) {
            for (int i14 = 0; i14 < i12; i14++) {
                if (matrix.m136467f(iArrM136469j[0] + i13, iArrM136469j[1] + i14)) {
                    c33702b.m136478u(i13, i14);
                }
            }
        }
        return c33702b;
    }
}
