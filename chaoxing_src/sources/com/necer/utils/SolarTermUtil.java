package com.necer.utils;

import com.baidu.platform.comapi.UIMsg;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.rongkecloud.chat.RKCloudChatErrorCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SolarTermUtil {

    /* renamed from: a */
    public static final double f109639a = 0.2422d;

    /* renamed from: b */
    public static final Map<String, Integer[]> f109640b;

    /* renamed from: c */
    public static final Map<String, Integer[]> f109641c;

    /* renamed from: d */
    public static final double[][] f109642d;

    /* renamed from: e */
    public static int f109643e;

    /* renamed from: f */
    public static List<String> f109644f;

    /* renamed from: g */
    public static List<String> f109645g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SolarTermsEnum {
        LICHUN,
        YUSHUI,
        JINGZHE,
        CHUNFEN,
        QINGMING,
        GUYU,
        LIXIA,
        XIAOMAN,
        MANGZHONG,
        XIAZHI,
        XIAOSHU,
        DASHU,
        LIQIU,
        CHUSHU,
        BAILU,
        QIUFEN,
        HANLU,
        SHUANGJIANG,
        LIDONG,
        XIAOXUE,
        DAXUE,
        DONGZHI,
        XIAOHAN,
        DAHAN
    }

    static {
        HashMap map = new HashMap();
        f109640b = map;
        HashMap map2 = new HashMap();
        f109641c = map2;
        map2.put(SolarTermsEnum.YUSHUI.name(), new Integer[]{Integer.valueOf(RKCloudChatErrorCode.CHAT_GROUP_UNAUTH_INVITE)});
        map.put(SolarTermsEnum.CHUNFEN.name(), new Integer[]{2084});
        map.put(SolarTermsEnum.XIAOMAN.name(), new Integer[]{2008});
        map.put(SolarTermsEnum.MANGZHONG.name(), new Integer[]{1902});
        map.put(SolarTermsEnum.XIAZHI.name(), new Integer[]{1928});
        map.put(SolarTermsEnum.XIAOSHU.name(), new Integer[]{1925, 2016});
        map.put(SolarTermsEnum.DASHU.name(), new Integer[]{1922});
        map.put(SolarTermsEnum.LIQIU.name(), new Integer[]{2002});
        map.put(SolarTermsEnum.BAILU.name(), new Integer[]{1927});
        map.put(SolarTermsEnum.QIUFEN.name(), new Integer[]{1942});
        map.put(SolarTermsEnum.SHUANGJIANG.name(), new Integer[]{2089});
        map.put(SolarTermsEnum.LIDONG.name(), new Integer[]{2089});
        map.put(SolarTermsEnum.XIAOXUE.name(), new Integer[]{1978});
        map.put(SolarTermsEnum.DAXUE.name(), new Integer[]{1954});
        map2.put(SolarTermsEnum.DONGZHI.name(), new Integer[]{1918, Integer.valueOf(RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST)});
        SolarTermsEnum solarTermsEnum = SolarTermsEnum.XIAOHAN;
        map.put(solarTermsEnum.name(), new Integer[]{1982});
        map2.put(solarTermsEnum.name(), new Integer[]{2019});
        map.put(SolarTermsEnum.DAHAN.name(), new Integer[]{Integer.valueOf(UIMsg.MsgDefine.MSG_MAP_DATA_NET_RESPONSE)});
        f109642d = new double[][]{new double[]{4.6295d, 19.4599d, 6.3826d, 21.4155d, 5.59d, 20.888d, 6.318d, 21.86d, 6.5d, 22.2d, 7.928d, 23.65d, 8.35d, 23.95d, 8.44d, 23.822d, 9.098d, 24.218d, 8.218d, 23.08d, 7.9d, 22.6d, 6.11d, 20.84d}, new double[]{3.87d, 18.73d, 5.63d, 20.646d, 4.81d, 20.1d, 5.52d, 21.04d, 5.678d, 21.37d, 7.108d, 22.83d, 7.5d, 23.13d, 7.646d, 23.042d, 8.318d, 23.438d, 7.438d, 22.36d, 7.18d, 21.94d, 5.4055d, 20.12d}};
        f109644f = new ArrayList();
        f109645g = new ArrayList();
    }

    /* renamed from: c */
    public static String m116717c(int i11, String str) {
        if (i11 != f109643e) {
            m116718d(i11);
        }
        if (f109644f.contains(str)) {
            return f109645g.get(f109644f.indexOf(str));
        }
        return null;
    }

    /* renamed from: d */
    public static void m116718d(int i11) {
        f109643e = i11;
        List<String> list = f109644f;
        if (list != null) {
            list.clear();
        } else {
            f109644f = new ArrayList();
        }
        List<String> list2 = f109645g;
        if (list2 != null) {
            list2.clear();
        } else {
            f109645g = new ArrayList();
        }
        f109645g.add("立春");
        f109644f.add("02" + m116716b(i11, SolarTermsEnum.LICHUN.name()));
        f109645g.add("雨水");
        f109644f.add("02" + m116716b(i11, SolarTermsEnum.YUSHUI.name()));
        f109645g.add("惊蛰");
        f109644f.add("03" + m116716b(i11, SolarTermsEnum.JINGZHE.name()));
        f109645g.add("春分");
        f109644f.add("03" + m116716b(i11, SolarTermsEnum.CHUNFEN.name()));
        f109645g.add("清明");
        f109644f.add("04" + m116716b(i11, SolarTermsEnum.QINGMING.name()));
        f109645g.add("谷雨");
        f109644f.add("04" + m116716b(i11, SolarTermsEnum.GUYU.name()));
        f109645g.add("立夏");
        f109644f.add("05" + m116716b(i11, SolarTermsEnum.LIXIA.name()));
        f109645g.add("小满");
        f109644f.add("05" + m116716b(i11, SolarTermsEnum.XIAOMAN.name()));
        f109645g.add("芒种");
        f109644f.add("06" + m116716b(i11, SolarTermsEnum.MANGZHONG.name()));
        f109645g.add("夏至");
        f109644f.add("06" + m116716b(i11, SolarTermsEnum.XIAZHI.name()));
        f109645g.add("小暑");
        f109644f.add("07" + m116716b(i11, SolarTermsEnum.XIAOSHU.name()));
        f109645g.add("大暑");
        f109644f.add("07" + m116716b(i11, SolarTermsEnum.DASHU.name()));
        f109645g.add("立秋");
        f109644f.add("08" + m116716b(i11, SolarTermsEnum.LIQIU.name()));
        f109645g.add("处暑");
        f109644f.add("08" + m116716b(i11, SolarTermsEnum.CHUSHU.name()));
        f109645g.add("白露");
        f109644f.add("09" + m116716b(i11, SolarTermsEnum.BAILU.name()));
        f109645g.add("秋分");
        f109644f.add("09" + m116716b(i11, SolarTermsEnum.QIUFEN.name()));
        f109645g.add("寒露");
        f109644f.add("10" + m116716b(i11, SolarTermsEnum.HANLU.name()));
        f109645g.add("霜降");
        f109644f.add("10" + m116716b(i11, SolarTermsEnum.SHUANGJIANG.name()));
        f109645g.add("立冬");
        f109644f.add("11" + m116716b(i11, SolarTermsEnum.LIDONG.name()));
        f109645g.add("小雪");
        f109644f.add("11" + m116716b(i11, SolarTermsEnum.XIAOXUE.name()));
        f109645g.add("大雪");
        f109644f.add("12" + m116716b(i11, SolarTermsEnum.DAXUE.name()));
        f109645g.add("冬至");
        f109644f.add("12" + m116716b(i11, SolarTermsEnum.DONGZHI.name()));
        f109645g.add("小寒");
        f109644f.add(HiAnalyticsConstant.KeyAndValue.NUMBER_01 + m116716b(i11, SolarTermsEnum.XIAOHAN.name()));
        f109645g.add("大寒");
        f109644f.add(HiAnalyticsConstant.KeyAndValue.NUMBER_01 + m116716b(i11, SolarTermsEnum.DAHAN.name()));
    }

    /* renamed from: e */
    public static int m116719e(int i11, String str) {
        return m116715a(f109641c, i11, str, -1) + m116715a(f109640b, i11, str, 1);
    }

    /* renamed from: a */
    public static int m116715a(Map<String, Integer[]> map, int i11, String str, int i12) {
        Integer[] numArr = map.get(str);
        if (numArr != null) {
            for (Integer num : numArr) {
                if (num.intValue() == i11) {
                    return i12;
                }
            }
        }
        return 0;
    }

    /* renamed from: b */
    public static int m116716b(int i11, String str) {
        char c11;
        String upperCase = str.trim().toUpperCase();
        int iOrdinal = SolarTermsEnum.valueOf(upperCase).ordinal();
        if (i11 >= 1901 && i11 <= 2000) {
            c11 = 0;
        } else if (i11 >= 2001 && i11 <= 2100) {
            c11 = 1;
        } else {
            throw new RuntimeException("不支持此年份：" + i11 + "，目前只支持1901年到2100年的时间范围");
        }
        double d11 = f109642d[c11][iOrdinal];
        int i12 = i11 % 100;
        if (((i11 % 4 == 0 && i12 != 0) || i11 % 400 == 0) && (iOrdinal == SolarTermsEnum.XIAOHAN.ordinal() || iOrdinal == SolarTermsEnum.DAHAN.ordinal() || iOrdinal == SolarTermsEnum.LICHUN.ordinal() || iOrdinal == SolarTermsEnum.YUSHUI.ordinal())) {
            i12--;
        }
        return (((int) ((i12 * 0.2422d) + d11)) - (i12 / 4)) + m116719e(i11, upperCase);
    }
}
