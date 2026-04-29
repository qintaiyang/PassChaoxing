package com.huawei.hms.scankit.p319p;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.hmsscankit.C27485f;
import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.p317ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.p317ml.scan.HmsScanBase;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.ksyun.media.streamer.kit.StreamerConstants;
import java.util.Hashtable;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.c5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27599c5 implements InterfaceC27692l8 {
    @Override // com.huawei.hms.scankit.p319p.InterfaceC27692l8
    /* renamed from: a */
    public C27751s mo111183a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EnumC27772u2, ?> map) throws WriterException {
        InterfaceC27692l8 c27745r2;
        switch (a.f103980a[barcodeFormat.ordinal()]) {
            case 1:
                c27745r2 = new C27745r2();
                break;
            case 2:
                c27745r2 = new C27768t7();
                break;
            case 3:
                c27745r2 = new C27726p2();
                break;
            case 4:
                c27745r2 = new C27701m7();
                break;
            case 5:
                c27745r2 = new C27680k6();
                break;
            case 6:
                c27745r2 = new C27770u0();
                break;
            case 7:
                c27745r2 = new C27788w0();
                break;
            case 8:
                c27745r2 = new C27752s0();
                break;
            case 9:
                c27745r2 = new C27678k4();
                break;
            case 10:
                c27745r2 = new C27775u5();
                break;
            case 11:
                c27745r2 = new C27734q0();
                break;
            case 12:
                c27745r2 = new C27665j1();
                break;
            case 13:
                c27745r2 = new C27653i();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format " + barcodeFormat);
        }
        return c27745r2.mo111183a(str, barcodeFormat, i11, i12, map);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.c5$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f103980a;

        static {
            int[] iArr = new int[BarcodeFormat.values().length];
            f103980a = iArr;
            try {
                iArr[BarcodeFormat.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f103980a[BarcodeFormat.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f103980a[BarcodeFormat.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f103980a[BarcodeFormat.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f103980a[BarcodeFormat.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f103980a[BarcodeFormat.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f103980a[BarcodeFormat.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f103980a[BarcodeFormat.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f103980a[BarcodeFormat.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f103980a[BarcodeFormat.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f103980a[BarcodeFormat.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f103980a[BarcodeFormat.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f103980a[BarcodeFormat.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:12|(2:15|(1:17)(2:18|(1:36)(1:14)))(0)|37|(8:39|(1:42)|43|(1:46)|47|(1:50)|51|(1:53)(1:55))|54|56|(4:(1:58)(2:60|(1:62)(4:63|(1:65)(1:(1:68)(2:69|(1:71)(2:72|(1:74)(2:75|(1:77)(2:78|(1:80)(2:81|(1:83)(2:84|(1:86)(2:87|(1:89)(2:90|(1:92)(2:93|(1:95)(1:96)))))))))))|66|(8:236|105|235|(3:249|108|(3:110|111|(1:113)(10:246|114|115|(4:117|(3:119|(2:137|(2:139|255)(2:140|253))(4:127|239|128|254)|141)|252|142)|251|143|144|242|145|(2:209|210)(2:211|212))))|167|244|168|(1:170)(11:171|(4:173|(3:175|(2:177|259)(2:182|258)|183)|257|184)|256|185|186|247|187|188|241|(2:206|207)(3:194|(2:196|197)(1:205)|198)|(0)(0)))(2:103|104)))|244|168|(0)(0))|59|(1:98)|236|105|235|(3:249|108|(0))|167) */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x02df, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x02f5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x01d6: MOVE (r8 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY]), block:B:136:0x01d6 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0132 A[Catch: OutOfMemoryError -> 0x0222, Exception -> 0x0227, IllegalArgumentException -> 0x022d, TRY_LEAVE, TryCatch #20 {OutOfMemoryError -> 0x0222, blocks: (B:105:0x0128, B:108:0x012e, B:110:0x0132, B:114:0x0150), top: B:236:0x0128 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0243 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0244 A[Catch: OutOfMemoryError -> 0x01d5, Exception -> 0x0262, IllegalArgumentException -> 0x0265, TryCatch #10 {OutOfMemoryError -> 0x01d5, blocks: (B:128:0x01c2, B:141:0x01ed, B:137:0x01da, B:139:0x01e2, B:140:0x01e8, B:142:0x01f2, B:143:0x01f7, B:168:0x023d, B:171:0x0244, B:175:0x0256, B:177:0x025c, B:183:0x026d, B:182:0x0268, B:184:0x0270, B:185:0x0273), top: B:235:0x012a }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02cd  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap m111182a(String str, int i11, int i12, int i13, HmsBuildBitmapOption hmsBuildBitmapOption) throws WriterException {
        int i14;
        BarcodeFormat barcodeFormat;
        BarcodeFormat barcodeFormat2;
        BarcodeFormat barcodeFormat3;
        boolean z11;
        Bitmap bitmap;
        Bitmap bitmap2;
        C27751s c27751sMo111183a;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmapM112296a;
        Bundle bundleM110582a = C27485f.m110582a(str, i11, i12, i13, hmsBuildBitmapOption);
        Bitmap bitmap3 = null;
        if (i12 > 0 && i13 > 0 && i12 <= 5120 && i13 <= 5120) {
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 2953) {
                    int i15 = HmsScanBase.QRCODE_SCAN_TYPE;
                    if (i11 != i15) {
                        if (i11 == HmsScanBase.PDF417_SCAN_TYPE) {
                            i14 = i12 / 30;
                        } else {
                            i14 = (i11 == HmsScanBase.EAN13_SCAN_TYPE || i11 == HmsScanBase.EAN8_SCAN_TYPE || i11 == HmsScanBase.CODE39_SCAN_TYPE || i11 == HmsScanBase.CODE93_SCAN_TYPE || i11 == HmsScanBase.CODE128_SCAN_TYPE || i11 == HmsScanBase.CODABAR_SCAN_TYPE || i11 == HmsScanBase.ITF14_SCAN_TYPE || i11 == HmsScanBase.UPCCODE_A_SCAN_TYPE || i11 == HmsScanBase.UPCCODE_E_SCAN_TYPE) ? 6 : 1;
                        }
                    }
                    EnumC27587b3 enumC27587b3 = EnumC27587b3.L;
                    String string = enumC27587b3.toString();
                    if (hmsBuildBitmapOption != null) {
                        int i16 = hmsBuildBitmapOption.margin;
                        if (i16 != 1) {
                            i14 = i16;
                        }
                        int i17 = hmsBuildBitmapOption.bimapColor;
                        i = i17 != -1 ? i17 : -16777216;
                        int i18 = hmsBuildBitmapOption.bitmapBackgroundColor;
                        i = i18 != -1 ? i18 : -197381;
                        HmsBuildBitmapOption.ErrorCorrectionLevel errorCorrectionLevel = hmsBuildBitmapOption.QRErrorCorrection;
                        string = errorCorrectionLevel == null ? enumC27587b3.toString() : errorCorrectionLevel.value;
                    }
                    String str2 = string;
                    int i19 = i14;
                    Hashtable hashtable = new Hashtable();
                    hashtable.put(EnumC27772u2.CHARACTER_SET, "utf-8");
                    hashtable.put(EnumC27772u2.MARGIN, Integer.valueOf(i19));
                    try {
                        try {
                            try {
                                if (i11 == HmsScanBase.AZTEC_SCAN_TYPE) {
                                    barcodeFormat = BarcodeFormat.AZTEC;
                                } else if (i11 == HmsScanBase.DATAMATRIX_SCAN_TYPE) {
                                    barcodeFormat = BarcodeFormat.DATA_MATRIX;
                                } else {
                                    if (i11 == HmsScanBase.PDF417_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.PDF_417;
                                        hashtable.put(EnumC27772u2.ERROR_CORRECTION, 2);
                                    } else if (i11 == i15) {
                                        barcodeFormat = BarcodeFormat.QR_CODE;
                                        hashtable.put(EnumC27772u2.ERROR_CORRECTION, str2);
                                    } else if (i11 == HmsScanBase.CODABAR_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.CODABAR;
                                    } else if (i11 == HmsScanBase.CODE39_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.CODE_39;
                                    } else if (i11 == HmsScanBase.CODE93_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.CODE_93;
                                    } else if (i11 == HmsScanBase.CODE128_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.CODE_128;
                                    } else if (i11 == HmsScanBase.EAN8_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.EAN_8;
                                    } else if (i11 == HmsScanBase.EAN13_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.EAN_13;
                                    } else if (i11 == HmsScanBase.ITF14_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.ITF;
                                    } else if (i11 == HmsScanBase.UPCCODE_A_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.UPC_A;
                                    } else if (i11 == HmsScanBase.UPCCODE_E_SCAN_TYPE) {
                                        barcodeFormat2 = BarcodeFormat.UPC_E;
                                    } else {
                                        barcodeFormat = BarcodeFormat.QR_CODE;
                                        hashtable.put(EnumC27772u2.ERROR_CORRECTION, str2);
                                    }
                                    barcodeFormat3 = barcodeFormat2;
                                    z11 = true;
                                    if (hmsBuildBitmapOption == null && hmsBuildBitmapOption.logoBitmap != null && barcodeFormat3 != BarcodeFormat.QR_CODE) {
                                        throw new WriterException("Non-QR code should not contains logos");
                                    }
                                    if (barcodeFormat3 == BarcodeFormat.QR_CODE && hmsBuildBitmapOption != null) {
                                        try {
                                            if (hmsBuildBitmapOption.logoBitmap != null) {
                                                hashtable.put(EnumC27772u2.ERROR_CORRECTION, EnumC27587b3.H.toString());
                                                hashtable.put(EnumC27772u2.LOGO, Boolean.TRUE);
                                                C27751s c27751sMo111183a2 = mo111183a(str, barcodeFormat3, i12, i13, hashtable);
                                                BarcodeFormat barcodeFormat4 = barcodeFormat3;
                                                if (c27751sMo111183a2 == null) {
                                                    return null;
                                                }
                                                try {
                                                    int iM111984e = (c27751sMo111183a2.m111984e() - (i19 * 2)) / 8;
                                                    int iM111984e2 = c27751sMo111183a2.m111984e() / 2;
                                                    int iM111981c = c27751sMo111183a2.m111981c() / 2;
                                                    Matrix matrix = new Matrix();
                                                    float f11 = iM111984e * 2.0f;
                                                    matrix.setScale(f11 / hmsBuildBitmapOption.logoBitmap.getWidth(), f11 / hmsBuildBitmapOption.logoBitmap.getHeight());
                                                    Bitmap bitmap4 = hmsBuildBitmapOption.logoBitmap;
                                                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap4, 0, 0, bitmap4.getWidth(), hmsBuildBitmapOption.logoBitmap.getHeight(), matrix, false);
                                                    int[] iArr = new int[i12 * i12];
                                                    for (int i21 = 0; i21 < i12; i21++) {
                                                        int i22 = 0;
                                                        while (i22 < i12) {
                                                            if (i22 > iM111984e2 - iM111984e && i22 < iM111984e2 + iM111984e && i21 > iM111981c - iM111984e && i21 < iM111981c + iM111984e) {
                                                                bitmap2 = bitmap3;
                                                                try {
                                                                    iArr[(i21 * i12) + i22] = bitmapCreateBitmap2.getPixel((i22 - iM111984e2) + iM111984e, (i21 - iM111981c) + iM111984e);
                                                                } catch (IllegalArgumentException e11) {
                                                                    e = e11;
                                                                    barcodeFormat3 = barcodeFormat4;
                                                                    bitmap3 = bitmap2;
                                                                    C27485f.m110585a(-1016, bitmap3, bundleM110582a);
                                                                    throw new WriterException(e.getMessage(), barcodeFormat3.toString());
                                                                } catch (Exception e12) {
                                                                    e = e12;
                                                                    barcodeFormat3 = barcodeFormat4;
                                                                    bitmap3 = bitmap2;
                                                                    C27485f.m110585a(-1013, bitmap3, bundleM110582a);
                                                                    throw new WriterException(e.getMessage(), barcodeFormat3.toString());
                                                                }
                                                            } else {
                                                                bitmap2 = bitmap3;
                                                                if (c27751sMo111183a2.m111980b(i22, i21)) {
                                                                    iArr[(i21 * i12) + i22] = i;
                                                                } else {
                                                                    iArr[(i21 * i12) + i22] = i;
                                                                }
                                                            }
                                                            i22++;
                                                            bitmap3 = bitmap2;
                                                        }
                                                    }
                                                    bitmap2 = bitmap3;
                                                    bitmapCreateBitmap = Bitmap.createBitmap(i12, i12, Bitmap.Config.ARGB_8888);
                                                    try {
                                                        bitmapCreateBitmap.setPixels(iArr, 0, i12, 0, 0, i12, i12);
                                                        if (bitmapCreateBitmap == null) {
                                                            C27485f.m110585a(0, bitmapCreateBitmap, bundleM110582a);
                                                            return bitmapCreateBitmap;
                                                        }
                                                        C27485f.m110585a(-1015, bitmapCreateBitmap, bundleM110582a);
                                                        return bitmapCreateBitmap;
                                                    } catch (IllegalArgumentException e13) {
                                                        e = e13;
                                                        bitmap3 = bitmapCreateBitmap;
                                                        barcodeFormat3 = barcodeFormat4;
                                                        C27485f.m110585a(-1016, bitmap3, bundleM110582a);
                                                        throw new WriterException(e.getMessage(), barcodeFormat3.toString());
                                                    } catch (Exception e14) {
                                                        e = e14;
                                                        bitmap3 = bitmapCreateBitmap;
                                                        barcodeFormat3 = barcodeFormat4;
                                                        C27485f.m110585a(-1013, bitmap3, bundleM110582a);
                                                        throw new WriterException(e.getMessage(), barcodeFormat3.toString());
                                                    } catch (OutOfMemoryError e15) {
                                                        e = e15;
                                                        bitmap3 = bitmapCreateBitmap;
                                                        C27485f.m110585a(-1014, bitmap3, bundleM110582a);
                                                        throw new WriterException(e.getMessage());
                                                    }
                                                } catch (IllegalArgumentException e16) {
                                                    e = e16;
                                                } catch (Exception e17) {
                                                    e = e17;
                                                }
                                            }
                                        } catch (IllegalArgumentException e18) {
                                            e = e18;
                                            C27485f.m110585a(-1016, bitmap3, bundleM110582a);
                                            throw new WriterException(e.getMessage(), barcodeFormat3.toString());
                                        } catch (Exception e19) {
                                            e = e19;
                                            C27485f.m110585a(-1013, bitmap3, bundleM110582a);
                                            throw new WriterException(e.getMessage(), barcodeFormat3.toString());
                                        }
                                    }
                                    bitmap2 = null;
                                    c27751sMo111183a = mo111183a(str, barcodeFormat3, i12, i13, hashtable);
                                    if (c27751sMo111183a != null) {
                                        return null;
                                    }
                                    int iM111984e3 = c27751sMo111183a.m111984e();
                                    int iM111981c2 = c27751sMo111183a.m111981c();
                                    int[] iArr2 = new int[iM111984e3 * iM111981c2];
                                    for (int i23 = 0; i23 < iM111981c2; i23++) {
                                        for (int i24 = 0; i24 < iM111984e3; i24++) {
                                            if (c27751sMo111183a.m111980b(i24, i23)) {
                                                iArr2[(i23 * iM111984e3) + i24] = i;
                                            } else {
                                                iArr2[(i23 * iM111984e3) + i24] = i;
                                            }
                                        }
                                    }
                                    Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(iM111984e3, iM111981c2, Bitmap.Config.ARGB_8888);
                                    try {
                                        bitmapCreateBitmap3.setPixels(iArr2, 0, iM111984e3, 0, 0, iM111984e3, iM111981c2);
                                        bitmap3 = bitmapCreateBitmap3;
                                        float f12 = iM111984e3;
                                        float f13 = f12 / i12;
                                        float f14 = iM111981c2;
                                        float f15 = f14 / i13;
                                        try {
                                            if (f13 == 1.0f || f15 == 1.0f || !z11) {
                                                C27718o4.m111789a("MultiFormatWriter", "wMultiple == 1f || hMultiple == 1f || !reFormFlag");
                                                bitmapCreateBitmap = bitmap3;
                                            } else {
                                                if (f13 > f15) {
                                                    bitmapM112296a = C27795w7.m112296a(bitmap3, i12, (int) (f14 / f13));
                                                } else {
                                                    bitmapM112296a = C27795w7.m112296a(bitmap3, (int) (f12 / f15), i13);
                                                }
                                                bitmapCreateBitmap = bitmapM112296a;
                                            }
                                            if (bitmapCreateBitmap == null) {
                                            }
                                        } catch (IllegalArgumentException e21) {
                                            e = e21;
                                            C27485f.m110585a(-1016, bitmap3, bundleM110582a);
                                            throw new WriterException(e.getMessage(), barcodeFormat3.toString());
                                        } catch (Exception e22) {
                                            e = e22;
                                            C27485f.m110585a(-1013, bitmap3, bundleM110582a);
                                            throw new WriterException(e.getMessage(), barcodeFormat3.toString());
                                        } catch (OutOfMemoryError e23) {
                                            e = e23;
                                            C27485f.m110585a(-1014, bitmap3, bundleM110582a);
                                            throw new WriterException(e.getMessage());
                                        }
                                    } catch (IllegalArgumentException e24) {
                                        e = e24;
                                        bitmap3 = bitmapCreateBitmap3;
                                    } catch (Exception e25) {
                                        e = e25;
                                        bitmap3 = bitmapCreateBitmap3;
                                    } catch (OutOfMemoryError e26) {
                                        e = e26;
                                        bitmap3 = bitmapCreateBitmap3;
                                    }
                                }
                                c27751sMo111183a = mo111183a(str, barcodeFormat3, i12, i13, hashtable);
                                if (c27751sMo111183a != null) {
                                }
                            } catch (IllegalArgumentException e27) {
                                e = e27;
                                bitmap3 = bitmap2;
                                C27485f.m110585a(-1016, bitmap3, bundleM110582a);
                                throw new WriterException(e.getMessage(), barcodeFormat3.toString());
                            } catch (Exception e28) {
                                e = e28;
                                bitmap3 = bitmap2;
                                C27485f.m110585a(-1013, bitmap3, bundleM110582a);
                                throw new WriterException(e.getMessage(), barcodeFormat3.toString());
                            }
                            if (barcodeFormat3 == BarcodeFormat.QR_CODE) {
                                if (hmsBuildBitmapOption.logoBitmap != null) {
                                }
                            }
                            bitmap2 = null;
                        } catch (OutOfMemoryError e29) {
                            e = e29;
                            bitmap3 = bitmap;
                        }
                    } catch (OutOfMemoryError e31) {
                        e = e31;
                    }
                    barcodeFormat3 = barcodeFormat;
                    z11 = false;
                    if (hmsBuildBitmapOption == null) {
                    }
                } else {
                    C27485f.m110585a(-1012, (Bitmap) null, bundleM110582a);
                    throw new WriterException("IllegalArgumentException:contents.length > 2953");
                }
            } else {
                C27485f.m110585a(StreamerConstants.KSY_STREAMER_AUDIO_ENCODER_ERROR_UNKNOWN, (Bitmap) null, bundleM110582a);
                throw new WriterException("Content is empty");
            }
        } else {
            C27485f.m110585a(-1010, (Bitmap) null, bundleM110582a);
            throw new WriterException("IllegalArgumentException:width & height should >0 & <5120");
        }
    }
}
