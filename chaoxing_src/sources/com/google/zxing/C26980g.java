package com.google.zxing;

import com.google.zxing.oned.C26993a0;
import com.google.zxing.oned.C26994b;
import com.google.zxing.oned.C26997e;
import com.google.zxing.oned.C26999g;
import com.google.zxing.oned.C27001i;
import com.google.zxing.oned.C27003k;
import com.google.zxing.oned.C27006n;
import com.google.zxing.oned.C27030t;
import com.google.zxing.oned.Code128Writer;
import java.util.Map;
import p1065wx.C41250b;
import p528dx.C32665c;
import p637hx.C33702b;
import p727kx.C37271b;
import sx.C40107d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26980g implements InterfaceC26990n {
    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: b */
    public C33702b mo108602b(String str, BarcodeFormat barcodeFormat, int i11, int i12) throws WriterException {
        return mo108601a(str, barcodeFormat, i11, i12, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101607a;

        static {
            int[] iArr = new int[BarcodeFormat.values().length];
            f101607a = iArr;
            try {
                iArr[BarcodeFormat.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101607a[BarcodeFormat.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101607a[BarcodeFormat.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f101607a[BarcodeFormat.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f101607a[BarcodeFormat.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f101607a[BarcodeFormat.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f101607a[BarcodeFormat.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f101607a[BarcodeFormat.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f101607a[BarcodeFormat.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f101607a[BarcodeFormat.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f101607a[BarcodeFormat.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f101607a[BarcodeFormat.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f101607a[BarcodeFormat.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: a */
    public C33702b mo108601a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EncodeHintType, ?> map) throws WriterException {
        InterfaceC26990n c27003k;
        switch (a.f101607a[barcodeFormat.ordinal()]) {
            case 1:
                c27003k = new C27003k();
                break;
            case 2:
                c27003k = new C26993a0();
                break;
            case 3:
                c27003k = new C27001i();
                break;
            case 4:
                c27003k = new C27030t();
                break;
            case 5:
                c27003k = new C41250b();
                break;
            case 6:
                c27003k = new C26997e();
                break;
            case 7:
                c27003k = new C26999g();
                break;
            case 8:
                c27003k = new Code128Writer();
                break;
            case 9:
                c27003k = new C27006n();
                break;
            case 10:
                c27003k = new C40107d();
                break;
            case 11:
                c27003k = new C26994b();
                break;
            case 12:
                c27003k = new C37271b();
                break;
            case 13:
                c27003k = new C32665c();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format " + barcodeFormat);
        }
        return c27003k.mo108601a(str, barcodeFormat, i11, i12, map);
    }
}
