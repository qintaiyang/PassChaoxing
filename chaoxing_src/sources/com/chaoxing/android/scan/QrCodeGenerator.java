package com.chaoxing.android.scan;

import android.content.Context;
import android.graphics.Bitmap;
import com.huawei.hms.hmsscankit.ScanUtil;
import com.huawei.hms.p317ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.p317ml.scan.HmsScanBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class QrCodeGenerator {

    /* renamed from: a */
    public final Context f19899a;

    /* renamed from: b */
    public final String f19900b;

    /* renamed from: c */
    public final int f19901c;

    /* renamed from: d */
    public final int f19902d;

    /* renamed from: e */
    public final int f19903e;

    /* renamed from: f */
    public final int f19904f;

    /* renamed from: g */
    public final Bitmap f19905g;

    /* renamed from: h */
    public final ErrorCorrectionLevel f19906h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ErrorCorrectionLevel {
        L,
        M,
        Q,
        H
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.QrCodeGenerator$b */
    public static class C6450b {

        /* renamed from: a */
        public Context f19912a;

        /* renamed from: b */
        public String f19913b;

        /* renamed from: g */
        public Bitmap f19918g;

        /* renamed from: c */
        public int f19914c = 600;

        /* renamed from: d */
        public int f19915d = 2;

        /* renamed from: e */
        public int f19916e = -16777216;

        /* renamed from: f */
        public int f19917f = -1;

        /* renamed from: h */
        public ErrorCorrectionLevel f19919h = ErrorCorrectionLevel.L;

        /* renamed from: a */
        public QrCodeGenerator m23450a() {
            return new QrCodeGenerator(this, null);
        }

        /* renamed from: c */
        public C6450b m23452c(int i11) {
            this.f19916e = i11;
            return this;
        }

        /* renamed from: d */
        public C6450b m23453d(int i11) {
            this.f19917f = i11;
            return this;
        }

        /* renamed from: e */
        public C6450b m23454e(String str) {
            this.f19913b = str;
            return this;
        }

        /* renamed from: f */
        public C6450b m23455f(ErrorCorrectionLevel errorCorrectionLevel) {
            this.f19919h = errorCorrectionLevel;
            return this;
        }

        /* renamed from: g */
        public C6450b m23456g(Bitmap bitmap) {
            this.f19918g = bitmap;
            return this;
        }

        /* renamed from: h */
        public C6450b m23457h(int i11) {
            this.f19915d = i11;
            return this;
        }

        /* renamed from: i */
        public C6450b m23458i(int i11) {
            this.f19914c = i11;
            return this;
        }

        public C6450b(Context context) {
            this.f19912a = context;
        }

        /* renamed from: b */
        public Bitmap m23451b() {
            return m23450a().m23449b();
        }
    }

    public /* synthetic */ QrCodeGenerator(C6450b c6450b, C6449a c6449a) {
        this(c6450b);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.QrCodeGenerator$a */
    public static /* synthetic */ class C6449a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19911a;

        static {
            int[] iArr = new int[ErrorCorrectionLevel.values().length];
            f19911a = iArr;
            try {
                iArr[ErrorCorrectionLevel.M.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19911a[ErrorCorrectionLevel.Q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19911a[ErrorCorrectionLevel.H.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public QrCodeGenerator(C6450b c6450b) {
        this.f19899a = c6450b.f19912a.getApplicationContext();
        this.f19900b = c6450b.f19913b;
        this.f19901c = c6450b.f19914c;
        this.f19902d = c6450b.f19915d;
        this.f19903e = c6450b.f19916e;
        this.f19904f = c6450b.f19917f;
        this.f19905g = c6450b.f19918g;
        this.f19906h = c6450b.f19919h;
    }

    /* renamed from: a */
    public final HmsBuildBitmapOption.ErrorCorrectionLevel m23448a(ErrorCorrectionLevel errorCorrectionLevel) {
        int i11 = C6449a.f19911a[errorCorrectionLevel.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? HmsBuildBitmapOption.ErrorCorrectionLevel.L : HmsBuildBitmapOption.ErrorCorrectionLevel.H : HmsBuildBitmapOption.ErrorCorrectionLevel.Q : HmsBuildBitmapOption.ErrorCorrectionLevel.M;
    }

    /* renamed from: b */
    public Bitmap m23449b() {
        try {
            HmsBuildBitmapOption hmsBuildBitmapOptionCreate = new HmsBuildBitmapOption.Creator().setBitmapMargin((int) Math.ceil(this.f19902d / this.f19899a.getResources().getDisplayMetrics().density)).setBitmapColor(this.f19903e).setBitmapBackgroundColor(this.f19904f).setQRLogoBitmap(this.f19905g).setQRErrorCorrection(m23448a(this.f19906h)).create();
            String str = this.f19900b;
            int i11 = HmsScanBase.QRCODE_SCAN_TYPE;
            int i12 = this.f19901c;
            return ScanUtil.buildBitmap(str, i11, i12, i12, hmsBuildBitmapOptionCreate);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
