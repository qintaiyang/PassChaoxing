package com.google.zxing.oned.rss.expanded.decoders;

import com.alibaba.fastjson2.C3841a;
import com.google.zxing.NotFoundException;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.tencent.connect.common.Constants;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27027q {

    /* renamed from: a */
    public static final Map<String, a> f101769a;

    /* renamed from: b */
    public static final Map<String, a> f101770b;

    /* renamed from: c */
    public static final Map<String, a> f101771c;

    /* renamed from: d */
    public static final Map<String, a> f101772d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.oned.rss.expanded.decoders.q$a */
    public static final class a {

        /* renamed from: a */
        public final boolean f101773a;

        /* renamed from: b */
        public final int f101774b;

        /* renamed from: a */
        public static a m108725a(int i11) {
            return new a(false, i11);
        }

        /* renamed from: b */
        public static a m108726b(int i11) {
            return new a(true, i11);
        }

        public a(boolean z11, int i11) {
            this.f101773a = z11;
            this.f101774b = i11;
        }
    }

    /* renamed from: c */
    public static String m108724c(int i11, int i12, String str) throws NotFoundException {
        String strSubstring = str.substring(0, i11);
        int iMin = Math.min(str.length(), i12 + i11);
        String strSubstring2 = str.substring(i11, iMin);
        String str2 = '(' + strSubstring + ')' + strSubstring2;
        String strM108722a = m108722a(str.substring(iMin));
        if (strM108722a == null) {
            return str2;
        }
        return str2 + strM108722a;
    }

    static {
        HashMap map = new HashMap();
        f101769a = map;
        map.put("00", a.m108725a(18));
        map.put(HiAnalyticsConstant.KeyAndValue.NUMBER_01, a.m108725a(14));
        map.put("02", a.m108725a(14));
        map.put("10", a.m108726b(20));
        map.put("11", a.m108725a(6));
        map.put("12", a.m108725a(6));
        map.put("13", a.m108725a(6));
        map.put("15", a.m108725a(6));
        map.put(Constants.VIA_REPORT_TYPE_START_GROUP, a.m108725a(6));
        map.put("20", a.m108725a(2));
        map.put("21", a.m108726b(20));
        map.put("22", a.m108726b(29));
        map.put("30", a.m108726b(8));
        map.put("37", a.m108726b(8));
        for (int i11 = 90; i11 <= 99; i11++) {
            f101769a.put(String.valueOf(i11), a.m108726b(30));
        }
        HashMap map2 = new HashMap();
        f101770b = map2;
        map2.put("240", a.m108726b(30));
        map2.put("241", a.m108726b(30));
        map2.put("242", a.m108726b(6));
        map2.put("250", a.m108726b(30));
        map2.put("251", a.m108726b(30));
        map2.put("253", a.m108726b(17));
        map2.put("254", a.m108726b(20));
        map2.put("400", a.m108726b(30));
        map2.put("401", a.m108726b(30));
        map2.put("402", a.m108725a(17));
        map2.put("403", a.m108726b(30));
        map2.put("410", a.m108725a(13));
        map2.put("411", a.m108725a(13));
        map2.put("412", a.m108725a(13));
        map2.put("413", a.m108725a(13));
        map2.put("414", a.m108725a(13));
        map2.put("420", a.m108726b(20));
        map2.put("421", a.m108726b(15));
        map2.put("422", a.m108725a(3));
        map2.put("423", a.m108726b(15));
        map2.put("424", a.m108725a(3));
        map2.put("425", a.m108725a(3));
        map2.put("426", a.m108725a(3));
        f101771c = new HashMap();
        for (int i12 = 310; i12 <= 316; i12++) {
            f101771c.put(String.valueOf(i12), a.m108725a(6));
        }
        for (int i13 = 320; i13 <= 336; i13++) {
            f101771c.put(String.valueOf(i13), a.m108725a(6));
        }
        for (int i14 = C3841a.f7738g; i14 <= 357; i14++) {
            f101771c.put(String.valueOf(i14), a.m108725a(6));
        }
        for (int i15 = 360; i15 <= 369; i15++) {
            f101771c.put(String.valueOf(i15), a.m108725a(6));
        }
        Map<String, a> map3 = f101771c;
        map3.put("390", a.m108726b(15));
        map3.put("391", a.m108726b(18));
        map3.put("392", a.m108726b(15));
        map3.put("393", a.m108726b(18));
        map3.put("703", a.m108726b(30));
        HashMap map4 = new HashMap();
        f101772d = map4;
        map4.put("7001", a.m108725a(13));
        map4.put("7002", a.m108726b(30));
        map4.put("7003", a.m108725a(10));
        map4.put("8001", a.m108725a(14));
        map4.put("8002", a.m108726b(20));
        map4.put("8003", a.m108726b(30));
        map4.put("8004", a.m108726b(30));
        map4.put("8005", a.m108725a(6));
        map4.put("8006", a.m108725a(18));
        map4.put("8007", a.m108726b(30));
        map4.put("8008", a.m108726b(12));
        map4.put("8018", a.m108725a(18));
        map4.put("8020", a.m108726b(25));
        map4.put("8100", a.m108725a(6));
        map4.put("8101", a.m108725a(10));
        map4.put("8102", a.m108725a(2));
        map4.put("8110", a.m108726b(70));
        map4.put("8200", a.m108726b(70));
    }

    /* renamed from: a */
    public static String m108722a(String str) throws NotFoundException {
        if (str.isEmpty()) {
            return null;
        }
        if (str.length() >= 2) {
            a aVar = f101769a.get(str.substring(0, 2));
            if (aVar != null) {
                if (aVar.f101773a) {
                    return m108724c(2, aVar.f101774b, str);
                }
                return m108723b(2, aVar.f101774b, str);
            }
            if (str.length() >= 3) {
                String strSubstring = str.substring(0, 3);
                a aVar2 = f101770b.get(strSubstring);
                if (aVar2 != null) {
                    if (aVar2.f101773a) {
                        return m108724c(3, aVar2.f101774b, str);
                    }
                    return m108723b(3, aVar2.f101774b, str);
                }
                if (str.length() >= 4) {
                    a aVar3 = f101771c.get(strSubstring);
                    if (aVar3 != null) {
                        if (aVar3.f101773a) {
                            return m108724c(4, aVar3.f101774b, str);
                        }
                        return m108723b(4, aVar3.f101774b, str);
                    }
                    a aVar4 = f101772d.get(str.substring(0, 4));
                    if (aVar4 != null) {
                        if (aVar4.f101773a) {
                            return m108724c(4, aVar4.f101774b, str);
                        }
                        return m108723b(4, aVar4.f101774b, str);
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                throw NotFoundException.getNotFoundInstance();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    public static String m108723b(int i11, int i12, String str) throws NotFoundException {
        if (str.length() >= i11) {
            String strSubstring = str.substring(0, i11);
            int i13 = i12 + i11;
            if (str.length() >= i13) {
                String strSubstring2 = str.substring(i11, i13);
                String str2 = '(' + strSubstring + ')' + strSubstring2;
                String strM108722a = m108722a(str.substring(i13));
                if (strM108722a == null) {
                    return str2;
                }
                return str2 + strM108722a;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
