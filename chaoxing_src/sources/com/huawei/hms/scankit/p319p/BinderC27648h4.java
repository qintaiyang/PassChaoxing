package com.huawei.hms.scankit.p319p;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.hmsscankit.api.IRemoteFrameDecoderDelegate;
import com.huawei.hms.scankit.util.OpencvJNI;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.h4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BinderC27648h4 extends IRemoteFrameDecoderDelegate.Stub {

    /* renamed from: d */
    private static volatile BinderC27648h4 f104234d = new BinderC27648h4();

    /* renamed from: a */
    Point f104235a;

    /* renamed from: b */
    int f104236b = 0;

    /* renamed from: c */
    Rect f104237c;

    /* renamed from: a */
    public static BinderC27648h4 m111404a() {
        return f104234d;
    }

    /* renamed from: b */
    public synchronized Rect m111407b(int i11, int i12) {
        try {
            Rect rect = new Rect(m111405a(i11, i12));
            Point point = new Point(i11, i12);
            Point point2 = this.f104235a;
            if (point2 == null) {
                return null;
            }
            int i13 = point2.x;
            int i14 = point2.y;
            if (i13 < i14) {
                int i15 = rect.left;
                int i16 = point.y;
                rect.left = (i15 * i16) / i13;
                rect.right = (rect.right * i16) / i13;
                int i17 = rect.top;
                int i18 = point.x;
                rect.top = (i17 * i18) / i14;
                rect.bottom = (rect.bottom * i18) / i14;
            } else {
                int i19 = rect.top;
                int i21 = point.y;
                rect.top = (i19 * i21) / i14;
                rect.bottom = (rect.bottom * i21) / i14;
                int i22 = rect.left;
                int i23 = point.x;
                rect.left = (i22 * i23) / i13;
                rect.right = (rect.right * i23) / i13;
            }
            return rect;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    private C27620e6 m111403a(byte[] bArr, int i11, int i12, int i13) {
        if (i13 == 0) {
            byte[] bArr2 = new byte[bArr.length];
            for (int i14 = 0; i14 < i12; i14++) {
                for (int i15 = 0; i15 < i11; i15++) {
                    bArr2[(((i15 * i12) + i12) - i14) - 1] = bArr[(i14 * i11) + i15];
                }
            }
            return m111406a(bArr2, i12, i11);
        }
        if (i13 == 2) {
            byte[] bArr3 = new byte[bArr.length];
            for (int i16 = 0; i16 < i12; i16++) {
                for (int i17 = 0; i17 < i11; i17++) {
                    bArr3[(((i11 - 1) - i17) * i12) + i16] = bArr[(i16 * i11) + i17];
                }
            }
            return m111406a(bArr3, i12, i11);
        }
        if (i13 != 3) {
            return m111406a(bArr, i11, i12);
        }
        byte[] bArr4 = new byte[bArr.length];
        for (int i18 = 0; i18 < i12; i18++) {
            for (int i19 = 0; i19 < i11; i19++) {
                bArr4[(((((i12 - 1) - i18) * i11) + i11) - 1) - i19] = bArr[(i18 * i11) + i19];
            }
        }
        return m111406a(bArr4, i11, i12);
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteFrameDecoderDelegate
    public C27758s6[] decode(byte[] bArr, int i11, int i12, int i13, int i14, IObjectWrapper iObjectWrapper) throws RemoteException {
        boolean z11;
        boolean z12;
        boolean z13;
        if (!C27746r3.f104630A) {
            OpencvJNI.init();
        }
        if (iObjectWrapper == null || !(ObjectWrapper.unwrap(iObjectWrapper) instanceof Bundle)) {
            z11 = true;
            z12 = false;
            z13 = false;
        } else {
            Bundle bundle = (Bundle) ObjectWrapper.unwrap(iObjectWrapper);
            this.f104235a = (Point) bundle.getParcelable("Screen");
            this.f104237c = (Rect) bundle.getParcelable("Rect");
            z12 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper)).getBoolean(DetailRect.USE_APK, false);
            z13 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper)).getBoolean(DetailRect.SUPPORT_ROLLBACK, false);
            z11 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper)).getBoolean(DetailRect.PARSE_RESULT, true);
        }
        C27746r3.f104636f = z11;
        if (z13 && !C27746r3.f104631a && z12) {
            return new C27758s6[]{C27749r6.m111967c()};
        }
        if (this.f104237c == null) {
            this.f104237c = new Rect(-1, -1, -1, -1);
        }
        if (this.f104235a == null) {
            this.f104235a = new Point(1080, 1920);
        }
        C27620e6 c27620e6M111403a = m111403a(bArr, i11, i12, i13);
        byte[] bArrMo111305b = c27620e6M111403a.mo111305b();
        C27803x6 c27803x6 = new C27803x6(c27620e6M111403a.m111850c(), c27620e6M111403a.m111849a(), i14);
        int i15 = this.f104236b;
        this.f104236b = i15 + 1;
        return C27695m1.m111669c(bArrMo111305b, c27803x6.m112368a(i15));
    }

    private BinderC27648h4() {
    }

    /* renamed from: a */
    public synchronized Rect m111405a(int i11, int i12) {
        int iMin;
        int i13;
        int i14;
        iMin = Math.min(i11, i12);
        i13 = (i11 - iMin) / 2;
        i14 = (i12 - iMin) / 2;
        return new Rect(i13, i14, i13 + iMin, iMin + i14);
    }

    /* renamed from: a */
    public C27620e6 m111406a(byte[] bArr, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        if (m111407b(i11, i12) == null) {
            return null;
        }
        int iMin = (int) (Math.min(i11, i12) * 0.8d);
        int i22 = (i11 - iMin) / 2;
        int i23 = (i12 - iMin) / 2;
        Rect rect = this.f104237c;
        if (rect == null) {
            i13 = i22;
            i14 = iMin;
        } else {
            if (rect.left == -1 && rect.right == -1 && rect.top == -1 && rect.bottom == -1) {
                iMin = (int) (i11 * 0.85d);
                i22 = (i11 - iMin) / 2;
                double d11 = i12;
                i21 = (int) (0.8d * d11);
                i23 = (int) (d11 * 0.1d);
            } else {
                iMin = (int) (Math.min(i11, i12) * 0.9d);
                i22 = (i11 - iMin) / 2;
                Rect rect2 = this.f104237c;
                Rect rect3 = new Rect(rect2.left, rect2.top, rect2.right, rect2.bottom);
                int iMax = Math.max(i11, i12);
                Point point = this.f104235a;
                if (point != null) {
                    i19 = point.x;
                    i18 = point.y;
                } else {
                    i18 = iMax;
                    i19 = i18;
                }
                float fMax = iMax / Math.max(i19, i18);
                Rect rect4 = this.f104237c;
                int i24 = (int) (rect4.top * fMax);
                rect3.top = i24;
                int i25 = (int) (rect4.bottom * fMax);
                rect3.bottom = i25;
                float f11 = i12 / 14.0f;
                if (i24 > f11) {
                    i24 -= (int) f11;
                }
                i23 = i24 < 0 ? 0 : i24;
                i21 = i25 - i23;
                if (i23 + i21 > i12) {
                    i23 = (i12 - iMin) / 2;
                    i13 = i22;
                    i14 = iMin;
                }
            }
            int i26 = i22;
            i14 = iMin;
            iMin = i21;
            i13 = i26;
        }
        C27718o4.m111789a("ScanSize", "top:" + i23 + "scanSizeHeight" + iMin + "mHeight:" + i12);
        if (i12 < i23 + iMin) {
            i15 = i12;
            i16 = 0;
        } else {
            i15 = iMin;
            i16 = i23;
        }
        if (i11 < i13 + i14) {
            i17 = i11;
            i13 = 0;
        } else {
            i17 = i14;
        }
        return new C27620e6(bArr, i11, i12, i13, i16, i17, i15, false);
    }
}
