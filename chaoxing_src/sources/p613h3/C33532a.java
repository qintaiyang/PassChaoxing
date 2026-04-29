package p613h3;

import com.chaoxing.mobile.mobileoa.schedule.C17268t;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33532a {

    /* renamed from: a */
    public static final long[] f128341a = {19416, 19168, 42352, 21717, 53856, 55632, 91476, 22176, 39632, 21970, 19168, 42422, 42192, 53840, 119381, 46400, 54944, 44450, 38320, 84343, 18800, 42160, 46261, 27216, 27968, 109396, 11104, 38256, 21234, 18800, 25958, 54432, 59984, 28309, 23248, 11104, 100067, 37600, 116951, 51536, 54432, 120998, 46416, 22176, 107956, 9680, 37584, 53938, 43344, 46423, 27808, 46416, 86869, 19872, 42416, 83315, 21168, 43432, 59728, 27296, 44710, 43856, 19296, 43748, 42352, 21088, 62051, 55632, 23383, 22176, 38608, 19925, 19152, 42192, 54484, 53840, 54616, 46400, 46752, 103846, 38320, 18864, 43380, 42160, 45690, 27216, 27968, 44870, 43872, 38256, 19189, 18800, 25776, 29859, 59984, 27480, 21952, 43872, 38613, 37600, 51552, 55636, 54432, 55888, 30034, 22176, 43959, 9680, 37584, 51893, 43344, 46240, 47780, 44368, 21977, 19360, 42416, 86390, 21168, 43312, 31060, 27296, 44368, 23378, 19296, 42726, 42208, 53856, 60005, 54576, 23200, 30371, 38608, 19195, 19152, 42192, 118966, 53840, 54560, 56645, 46496, 22224, 21938, 18864, 42359, 42160, 43600, 111189, 27936, 44448, 84835, 37744, 18936, 18800, 25776, 92326, 59984, 27424, 108228, 43744, 41696, 53987, 51552, 54615, 54432, 55888, 23893, 22176, 42704, 21972, 21200, 43448, 43344, 46240, 46758, 44368, 21920, 43940, 42416, 21168, 45683, 26928, 29495, 27296, 44368, 84821, 19296, 42352, 21732, 53600, 59752, 54560, 55968, 92838, 22224, 19168, 43476, 41680, 53584, 62034, 54560};

    /* renamed from: b */
    public static final String[] f128342b = {"", "正", "二", "三", "四", "五", "六", "七", "八", "九", C17268t.f61805k, "冬", "腊"};

    /* renamed from: c */
    public static final String[] f128343c = {"甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸"};

    /* renamed from: d */
    public static final String[] f128344d = {"子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥"};

    /* renamed from: e */
    public static final String[] f128345e = {"鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊", "猴", "鸡", "狗", "猪"};

    /* renamed from: f */
    public static SimpleDateFormat f128346f = new SimpleDateFormat("yyyy年M月d日 EEEEE");

    /* renamed from: b */
    public static final long[] m135720b(int i11, int i12, int i13) {
        char c11;
        long[] jArr = new long[7];
        int i14 = 1900;
        long time = (new GregorianCalendar(i11, i12 - 1, i13).getTime().getTime() - new GregorianCalendar(1900, 0, 31).getTime().getTime()) / 86400000;
        jArr[5] = 40 + time;
        jArr[4] = 14;
        int iM135732n = 0;
        while (i14 < 2100 && time > 0) {
            iM135732n = m135729k(i14);
            time -= iM135732n;
            jArr[4] = jArr[4] + 12;
            i14++;
        }
        if (time < 0) {
            time += iM135732n;
            i14--;
            jArr[4] = jArr[4] - 12;
        }
        jArr[0] = i14;
        jArr[3] = i14 - 1864;
        int iM135731m = m135731m(i14);
        char c12 = 6;
        jArr[6] = 0;
        int i15 = 1;
        while (i15 < 13 && time > 0) {
            if (iM135731m > 0 && i15 == iM135731m + 1 && jArr[c12] == 0) {
                i15--;
                jArr[c12] = 1;
                c11 = 6;
                iM135732n = m135730l((int) jArr[0]);
            } else {
                c11 = 6;
                iM135732n = m135732n((int) jArr[0], i15);
            }
            if (jArr[c11] == 1 && i15 == iM135731m + 1) {
                jArr[c11] = 0;
            }
            time -= iM135732n;
            if (jArr[c11] == 0) {
                jArr[4] = jArr[4] + 1;
            }
            i15++;
            c12 = 6;
        }
        if (time == 0 && iM135731m > 0 && i15 == iM135731m + 1) {
            if (jArr[6] == 1) {
                jArr[6] = 0;
            } else {
                jArr[6] = 1;
                i15--;
                jArr[4] = jArr[4] - 1;
            }
        }
        if (time < 0) {
            time += iM135732n;
            i15--;
            jArr[4] = jArr[4] - 1;
        }
        jArr[1] = i15;
        jArr[2] = time + 1;
        return jArr;
    }

    /* renamed from: a */
    public static final String m135719a(int i11) {
        return f128345e[(i11 - 4) % 12];
    }

    /* renamed from: c */
    public static final String m135721c(int i11) {
        return m135722d(i11 - 1864);
    }

    /* renamed from: d */
    public static final String m135722d(int i11) {
        return f128343c[i11 % 10] + f128344d[i11 % 12];
    }

    /* renamed from: e */
    public static final String m135723e(int i11) {
        if (i11 == 10) {
            return "初十";
        }
        if (i11 == 20) {
            return "二十";
        }
        if (i11 == 30) {
            return "三十";
        }
        int i12 = i11 / 10;
        String str = i12 == 0 ? "初" : "";
        if (i12 == 1) {
            str = C17268t.f61805k;
        }
        if (i12 == 2) {
            str = "廿";
        }
        if (i12 == 3) {
            str = "三";
        }
        switch (i11 % 10) {
            case 1:
                return str + "一";
            case 2:
                return str + "二";
            case 3:
                return str + "三";
            case 4:
                return str + "四";
            case 5:
                return str + "五";
            case 6:
                return str + "六";
            case 7:
                return str + "七";
            case 8:
                return str + "八";
            case 9:
                return str + "九";
            default:
                return str;
        }
    }

    /* renamed from: f */
    public static String m135724f() {
        Calendar calendar = Calendar.getInstance(Locale.SIMPLIFIED_CHINESE);
        int i11 = calendar.get(1);
        long[] jArrM135720b = m135720b(i11, calendar.get(2) + 1, calendar.get(5));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(f128346f.format(calendar.getTime()));
        stringBuffer.append(" 农历");
        stringBuffer.append(m135721c(i11));
        stringBuffer.append('(');
        stringBuffer.append(m135719a(i11));
        stringBuffer.append(")年");
        stringBuffer.append(f128342b[(int) jArrM135720b[1]]);
        stringBuffer.append("月");
        stringBuffer.append(m135723e((int) jArrM135720b[2]));
        return stringBuffer.toString();
    }

    /* renamed from: g */
    public static ArrayList<String> m135725g(int i11) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i12 = 1; i12 <= i11; i12++) {
            arrayList.add(m135723e(i12));
        }
        return arrayList;
    }

    /* renamed from: h */
    public static String m135726h(int i11) {
        StringBuilder sb2 = new StringBuilder();
        int i12 = i11 - 4;
        sb2.append(f128343c[i12 % 10]);
        sb2.append(f128344d[i12 % 12]);
        sb2.append("年");
        return sb2.toString();
    }

    /* renamed from: i */
    public static ArrayList<String> m135727i(int i11) {
        String[] strArr;
        ArrayList<String> arrayList = new ArrayList<>();
        int i12 = 1;
        while (true) {
            strArr = f128342b;
            if (i12 >= strArr.length) {
                break;
            }
            arrayList.add(strArr[i12] + "月");
            i12++;
        }
        if (m135731m(i11) != 0) {
            arrayList.add(m135731m(i11), "闰" + strArr[m135731m(i11)] + "月");
        }
        return arrayList;
    }

    /* renamed from: j */
    public static ArrayList<String> m135728j(int i11, int i12) {
        ArrayList<String> arrayList = new ArrayList<>();
        while (i11 < i12) {
            arrayList.add(String.format("%s(%d)", m135726h(i11), Integer.valueOf(i11)));
            i11++;
        }
        return arrayList;
    }

    /* renamed from: k */
    public static final int m135729k(int i11) {
        int i12 = 348;
        for (int i13 = 32768; i13 > 8; i13 >>= 1) {
            if ((f128341a[i11 - 1900] & i13) != 0) {
                i12++;
            }
        }
        return i12 + m135730l(i11);
    }

    /* renamed from: m */
    public static final int m135731m(int i11) {
        return (int) (f128341a[i11 - 1900] & 15);
    }

    /* renamed from: n */
    public static final int m135732n(int i11, int i12) {
        return (((long) (65536 >> i12)) & f128341a[i11 + (-1900)]) == 0 ? 29 : 30;
    }

    /* renamed from: l */
    public static final int m135730l(int i11) {
        if (m135731m(i11) != 0) {
            if ((f128341a[i11 - 1900] & 65536) != 0) {
                return 30;
            }
            return 29;
        }
        return 0;
    }

    /* renamed from: o */
    public static String m135733o(int i11, int i12, int i13) {
        long[] jArrM135720b = m135720b(i11, i12, i13);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(" 农历");
        stringBuffer.append(m135721c(i11));
        stringBuffer.append('(');
        stringBuffer.append(m135719a(i11));
        stringBuffer.append(")年");
        stringBuffer.append(f128342b[(int) jArrM135720b[1]]);
        stringBuffer.append("月");
        stringBuffer.append(m135723e((int) jArrM135720b[2]));
        return stringBuffer.toString();
    }
}
