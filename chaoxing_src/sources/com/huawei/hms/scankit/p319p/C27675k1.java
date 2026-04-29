package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27675k1 {

    /* renamed from: a */
    public static final Set<BarcodeFormat> f104376a;

    /* renamed from: b */
    public static final Set<BarcodeFormat> f104377b;

    /* renamed from: c */
    public static final Set<BarcodeFormat> f104378c;

    /* renamed from: d */
    public static final Set<BarcodeFormat> f104379d;

    /* renamed from: e */
    public static final Set<BarcodeFormat> f104380e;

    /* renamed from: f */
    public static final Set<BarcodeFormat> f104381f;

    /* renamed from: g */
    public static final Set<BarcodeFormat> f104382g;

    /* renamed from: h */
    private static final Map<String, Set<BarcodeFormat>> f104383h;

    static {
        EnumSet enumSetOf = EnumSet.of(BarcodeFormat.QR_CODE);
        f104379d = enumSetOf;
        EnumSet enumSetOf2 = EnumSet.of(BarcodeFormat.AZTEC);
        f104380e = enumSetOf2;
        EnumSet enumSetOf3 = EnumSet.of(BarcodeFormat.DATA_MATRIX);
        f104381f = enumSetOf3;
        EnumSet enumSetOf4 = EnumSet.of(BarcodeFormat.PDF_417);
        f104382g = enumSetOf4;
        EnumSet enumSetOf5 = EnumSet.of(BarcodeFormat.CODE_39, BarcodeFormat.CODE_93, BarcodeFormat.CODE_128, BarcodeFormat.ITF, BarcodeFormat.CODABAR);
        f104378c = enumSetOf5;
        EnumSet enumSetOf6 = EnumSet.of(BarcodeFormat.UPC_A, BarcodeFormat.UPC_E, BarcodeFormat.EAN_13, BarcodeFormat.EAN_8);
        f104376a = enumSetOf6;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) enumSetOf6);
        f104377b = enumSetCopyOf;
        enumSetCopyOf.addAll(enumSetOf5);
        HashMap map = new HashMap();
        f104383h = map;
        map.put("ONE_D_MODE", enumSetCopyOf);
        map.put("QR_CODE_MODE", enumSetOf);
        map.put("PRODUCT_MODE", enumSetOf6);
        map.put("AZTEC_MODE", enumSetOf2);
        map.put("DATA_MATRIX_MODE", enumSetOf3);
        map.put("PDF417_MODE", enumSetOf4);
    }
}
