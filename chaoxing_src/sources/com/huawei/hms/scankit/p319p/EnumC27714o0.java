package com.huawei.hms.scankit.p319p;

import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.CharEncoding;
import p501d1.InterfaceC32369r;
import p637hx.C33715o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum EnumC27714o0 {
    Cp437(new int[]{0, 2}, new String[0]),
    ISO8859_1(new int[]{1, 3}, "ISO-8859-1"),
    ISO8859_2(4, "ISO-8859-2"),
    ISO8859_3(5, "ISO-8859-3"),
    ISO8859_4(6, "ISO-8859-4"),
    ISO8859_5(7, "ISO-8859-5"),
    ISO8859_6(8, "ISO-8859-6"),
    ISO8859_7(9, "ISO-8859-7"),
    ISO8859_8(10, "ISO-8859-8"),
    ISO8859_9(11, "ISO-8859-9"),
    ISO8859_10(12, "ISO-8859-10"),
    ISO8859_11(13, "ISO-8859-11"),
    ISO8859_13(15, "ISO-8859-13"),
    ISO8859_14(16, "ISO-8859-14"),
    ISO8859_15(17, "ISO-8859-15"),
    ISO8859_16(18, "ISO-8859-16"),
    SJIS(20, "Shift_JIS"),
    Cp1250(21, "windows-1250"),
    Cp1251(22, "windows-1251"),
    Cp1252(23, "windows-1252"),
    Cp1256(24, "windows-1256"),
    UnicodeBigUnmarked(25, CharEncoding.UTF_16BE, "UnicodeBig"),
    UTF8(26, "UTF-8"),
    ASCII(new int[]{27, InterfaceC32369r.f125177W0}, "US-ASCII"),
    Big5(28),
    GB18030(29, C33715o.f129071g, "EUC_CN", "GBK"),
    EUC_KR(30, "EUC-KR");


    /* renamed from: D */
    private static final Map<Integer, EnumC27714o0> f104498D = new HashMap();

    /* renamed from: E */
    private static final Map<String, EnumC27714o0> f104499E = new HashMap();

    /* renamed from: a */
    private final int[] f104525a;

    /* renamed from: b */
    private final String[] f104526b;

    EnumC27714o0(int i11) {
        this(new int[]{i11}, new String[0]);
    }

    /* renamed from: a */
    public int m111761a() {
        return this.f104525a[0];
    }

    static {
        for (EnumC27714o0 enumC27714o0 : values()) {
            for (int i11 : enumC27714o0.f104525a) {
                f104498D.put(Integer.valueOf(i11), enumC27714o0);
            }
            f104499E.put(enumC27714o0.name(), enumC27714o0);
            for (String str : enumC27714o0.f104526b) {
                f104499E.put(str, enumC27714o0);
            }
        }
    }

    EnumC27714o0(int i11, String... strArr) {
        this.f104525a = new int[]{i11};
        this.f104526b = strArr;
    }

    /* renamed from: a */
    public static EnumC27714o0 m111759a(int i11) throws C27573a {
        if (i11 < 0 || i11 >= 900) {
            throw C27573a.m110993a();
        }
        return f104498D.get(Integer.valueOf(i11));
    }

    /* renamed from: a */
    public static EnumC27714o0 m111760a(String str) {
        return f104499E.get(str);
    }

    EnumC27714o0(int[] iArr, String... strArr) {
        this.f104525a = iArr;
        this.f104526b = strArr;
    }
}
