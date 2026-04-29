package com.huawei.hms.scankit.p319p;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.text.TextUtils;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanBase;
import com.huawei.hms.p317ml.scan.HmsScanResult;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.p319p.C27791w3;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.r6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27749r6 {

    /* renamed from: a */
    private static volatile C27749r6 f104658a;

    /* renamed from: a */
    public static C27749r6 m111965a() {
        if (f104658a == null) {
            synchronized (C27749r6.class) {
                try {
                    if (f104658a == null) {
                        f104658a = new C27749r6();
                    }
                } finally {
                }
            }
        }
        return f104658a;
    }

    /* renamed from: b */
    public HmsScan[] m111971b(Bitmap bitmap, int i11, boolean z11, C27791w3 c27791w3) {
        C27791w3.c cVarM112227a;
        if (c27791w3 != null) {
            c27791w3.m112228a("single");
            cVarM112227a = c27791w3.m112227a(z11, bitmap.getHeight() * bitmap.getWidth());
            if (bitmap.getHeight() < 30 || bitmap.getWidth() < 30) {
                cVarM112227a.m112248a(-1005);
            }
        } else {
            cVarM112227a = null;
        }
        C27758s6[] c27758s6ArrM111666b = C27695m1.m111666b(bitmap, new C27803x6(i11, z11));
        C27718o4.m111794d("Scankit", "start totalParseResult");
        HmsScan[] hmsScanArrM112432a = C27812y6.m112432a(c27758s6ArrM111666b);
        if (c27791w3 != null) {
            c27791w3.m112229a(hmsScanArrM112432a, cVarM112227a);
        }
        return hmsScanArrM112432a;
    }

    /* renamed from: c */
    public static C27758s6 m111967c() {
        return new C27758s6("", null, new C27776u6[]{new C27776u6(-2.0f, -2.0f), new C27776u6(-2.0f, -2.0f), new C27776u6(-2.0f, -2.0f), new C27776u6(-2.0f, -2.0f)}, BarcodeFormat.NONE);
    }

    /* renamed from: a */
    public HmsScanResult m111968a(byte[] bArr, int i11, int i12, int i13, boolean z11, boolean z12, C27791w3 c27791w3) {
        C27791w3.c cVarM112227a;
        if (c27791w3 != null) {
            c27791w3.m112228a("single");
            cVarM112227a = c27791w3.m112227a(z11, i12 * i11);
            if (i12 < 30 || i11 < 30) {
                cVarM112227a.m112248a(-1005);
            }
        } else {
            cVarM112227a = null;
        }
        C27791w3.c cVar = cVarM112227a;
        C27718o4.m111794d("Scankit", "start decodeSingleCode");
        C27758s6[] c27758s6ArrM111669c = C27695m1.m111669c(bArr, new C27803x6(i11, i12, i13, true, z11));
        C27718o4.m111794d("Scankit", "start totalParseResult");
        HmsScan[] hmsScanArrM112432a = C27812y6.m112432a(c27758s6ArrM111669c);
        C27718o4.m111794d("Scankit", "end totalParseResult");
        if (c27791w3 != null) {
            c27791w3.m112229a(hmsScanArrM112432a, cVar);
        }
        if (!z12) {
            C27718o4.m111794d("Scankit", "start hmsResultTrans");
            hmsScanArrM112432a = C27795w7.m112310a(hmsScanArrM112432a);
            C27718o4.m111794d("Scankit", "end hmsResultTrans");
        }
        int i14 = i13 == 0 ? 8191 : i13;
        if (C27746r3.f104634d) {
            return new HmsScanResult(4099, hmsScanArrM112432a);
        }
        if (C27746r3.f104635e) {
            return new HmsScanResult(4100, hmsScanArrM112432a);
        }
        if (C27746r3.f104638h && hmsScanArrM112432a.length == 0) {
            int i15 = HmsScanBase.QRCODE_SCAN_TYPE;
            if ((i14 & i15) == i15) {
                return new HmsScanResult(4097, hmsScanArrM112432a);
            }
        }
        if (hmsScanArrM112432a.length == 0) {
            return new HmsScanResult(4096, hmsScanArrM112432a);
        }
        if (hmsScanArrM112432a.length > 0 && !TextUtils.isEmpty(hmsScanArrM112432a[0].getOriginalValue())) {
            return new HmsScanResult(0, hmsScanArrM112432a);
        }
        if (hmsScanArrM112432a.length > 0 && hmsScanArrM112432a[0].getZoomValue() > 1.0d) {
            return new HmsScanResult(4098, hmsScanArrM112432a);
        }
        return new HmsScanResult(4096, new HmsScan[0]);
    }

    /* renamed from: b */
    public static HmsScan m111966b() {
        return new HmsScan("", HmsScanBase.FORMAT_UNKNOWN, "", HmsScan.PURE_TEXT_FORM, null, new Point[]{new Point(-2, -2), new Point(-2, -2), new Point(-2, -2), new Point(-2, -2)}, null, null).setZoomValue(1.0d);
    }

    /* renamed from: a */
    public HmsScan[] m111969a(Bitmap bitmap, int i11, boolean z11, C27791w3 c27791w3) {
        C27791w3.c cVarM112227a;
        C27718o4.m111794d("Scankit", "start decodeWithBitmapWorkMulti");
        if (c27791w3 != null) {
            c27791w3.m112228a("multi");
            cVarM112227a = c27791w3.m112227a(z11, bitmap.getHeight() * bitmap.getWidth());
            if (bitmap.getHeight() < 30 || bitmap.getWidth() < 30) {
                cVarM112227a.m112248a(-1005);
            }
        } else {
            cVarM112227a = null;
        }
        C27718o4.m111794d("Scankit", "end decodeWithBitmapWorkMulti");
        C27758s6[] c27758s6ArrM111661a = C27695m1.m111661a(bitmap, new C27803x6(i11, z11));
        C27718o4.m111794d("Scankit", "start totalParseResult");
        HmsScan[] hmsScanArrM112432a = C27812y6.m112432a(c27758s6ArrM111661a);
        C27718o4.m111794d("Scankit", "end totalParseResult");
        if (c27791w3 != null) {
            c27791w3.m112229a(hmsScanArrM112432a, cVarM112227a);
        }
        return hmsScanArrM112432a;
    }

    /* renamed from: a */
    public HmsScan[] m111970a(ByteBuffer byteBuffer, int i11, int i12, int i13, boolean z11, C27791w3 c27791w3) {
        C27791w3.c cVarM112227a;
        if (c27791w3 != null) {
            c27791w3.m112228a("multi");
            int i14 = i12 * i11;
            cVarM112227a = c27791w3.m112227a(z11, i14);
            if (i11 >= 30 && i12 >= 30) {
                if (byteBuffer.array().length < i14) {
                    cVarM112227a.m112248a(-1008);
                }
            } else {
                cVarM112227a.m112248a(-1007);
            }
        } else {
            cVarM112227a = null;
        }
        HmsScan[] hmsScanArrM112432a = C27812y6.m112432a(C27695m1.m111663a(byteBuffer, new C27803x6(i11, i12, i13, true, z11)));
        if (c27791w3 != null) {
            c27791w3.m112229a(hmsScanArrM112432a, cVarM112227a);
        }
        return hmsScanArrM112432a;
    }
}
