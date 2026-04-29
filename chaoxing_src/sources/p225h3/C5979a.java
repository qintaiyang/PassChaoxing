package p225h3;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5979a {

    /* renamed from: a */
    public static final long[] f18661a = {19416, 19168, 42352, 21717, 53856, 55632, 91476, 22176, 39632, 21970, 19168, 42422, 42192, 53840, 119381, 46400, 54944, 44450, 38320, 84343, 18800, 42160, 46261, 27216, 27968, 109396, 11104, 38256, 21234, 18800, 25958, 54432, 59984, 28309, 23248, 11104, 100067, 37600, 116951, 51536, 54432, 120998, 46416, 22176, 107956, 9680, 37584, 53938, 43344, 46423, 27808, 46416, 86869, 19872, 42416, 83315, 21168, 43432, 59728, 27296, 44710, 43856, 19296, 43748, 42352, 21088, 62051, 55632, 23383, 22176, 38608, 19925, 19152, 42192, 54484, 53840, 54616, 46400, 46752, 103846, 38320, 18864, 43380, 42160, 45690, 27216, 27968, 44870, 43872, 38256, 19189, 18800, 25776, 29859, 59984, 27480, 21952, 43872, 38613, 37600, 51552, 55636, 54432, 55888, 30034, 22176, 43959, 9680, 37584, 51893, 43344, 46240, 47780, 44368, 21977, 19360, 42416, 86390, 21168, 43312, 31060, 27296, 44368, 23378, 19296, 42726, 42208, 53856, 60005, 54576, 23200, 30371, 38608, 19195, 19152, 42192, 118966, 53840, 54560, 56645, 46496, 22224, 21938, 18864, 42359, 42160, 43600, 111189, 27936, 44448, 84835, 37744, 18936, 18800, 25776, 92326, 59984, 27424, 108228, 43744, 41696, 53987, 51552, 54615, 54432, 55888, 23893, 22176, 42704, 21972, 21200, 43448, 43344, 46240, 46758, 44368, 21920, 43940, 42416, 21168, 45683, 26928, 29495, 27296, 44368, 84821, 19296, 42352, 21732, 53600, 59752, 54560, 55968, 92838, 22224, 19168, 43476, 41680, 53584, 62034, 54560};

    /* renamed from: b */
    public static final String[] f18662b = {"", "正", "二", "三", "四", "五", "六", "七", "八", "九", "十", "冬", "腊"};

    /* renamed from: c */
    public static final String[] f18663c = {"甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸"};

    /* renamed from: d */
    public static final String[] f18664d = {"子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥"};

    /* renamed from: e */
    public static final String[] f18665e = {"鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊", "猴", "鸡", "狗", "猪"};

    /* renamed from: f */
    public static SimpleDateFormat f18666f = new SimpleDateFormat("yyyy年M月d日 EEEEE");

    /* renamed from: b */
    public static final long[] m20106b(int i9, int i10, int i11) {
        char c10;
        long[] jArr = new long[7];
        int i12 = 1900;
        long time = (new GregorianCalendar(i9, i10 - 1, i11).getTime().getTime() - new GregorianCalendar(1900, 0, 31).getTime().getTime()) / 86400000;
        jArr[5] = 40 + time;
        jArr[4] = 14;
        int iM20118n = 0;
        while (i12 < 2100 && time > 0) {
            iM20118n = m20115k(i12);
            time -= iM20118n;
            jArr[4] = jArr[4] + 12;
            i12++;
        }
        if (time < 0) {
            time += iM20118n;
            i12--;
            jArr[4] = jArr[4] - 12;
        }
        jArr[0] = i12;
        jArr[3] = i12 - 1864;
        int iM20117m = m20117m(i12);
        char c11 = 6;
        jArr[6] = 0;
        int i13 = 1;
        while (i13 < 13 && time > 0) {
            if (iM20117m > 0 && i13 == iM20117m + 1 && jArr[c11] == 0) {
                i13--;
                jArr[c11] = 1;
                c10 = 6;
                iM20118n = m20116l((int) jArr[0]);
            } else {
                c10 = 6;
                iM20118n = m20118n((int) jArr[0], i13);
            }
            if (jArr[c10] == 1 && i13 == iM20117m + 1) {
                jArr[c10] = 0;
            }
            time -= iM20118n;
            if (jArr[c10] == 0) {
                jArr[4] = jArr[4] + 1;
            }
            i13++;
            c11 = 6;
        }
        if (time == 0 && iM20117m > 0 && i13 == iM20117m + 1) {
            if (jArr[6] == 1) {
                jArr[6] = 0;
            } else {
                jArr[6] = 1;
                i13--;
                jArr[4] = jArr[4] - 1;
            }
        }
        if (time < 0) {
            time += iM20118n;
            i13--;
            jArr[4] = jArr[4] - 1;
        }
        jArr[1] = i13;
        jArr[2] = time + 1;
        return jArr;
    }

    /* renamed from: a */
    public static final String m20105a(int i9) {
        return f18665e[(i9 - 4) % 12];
    }

    /* renamed from: c */
    public static final String m20107c(int i9) {
        return m20108d(i9 - 1864);
    }

    /* renamed from: d */
    public static final String m20108d(int i9) {
        return f18663c[i9 % 10] + f18664d[i9 % 12];
    }

    /* renamed from: e */
    public static final String m20109e(int i9) {
        if (i9 == 10) {
            return "初十";
        }
        if (i9 == 20) {
            return "二十";
        }
        if (i9 == 30) {
            return "三十";
        }
        int i10 = i9 / 10;
        String str = i10 == 0 ? "初" : "";
        if (i10 == 1) {
            str = "十";
        }
        if (i10 == 2) {
            str = "廿";
        }
        if (i10 == 3) {
            str = "三";
        }
        switch (i9 % 10) {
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
    public static String m20110f() {
        Calendar calendar = Calendar.getInstance(Locale.SIMPLIFIED_CHINESE);
        int i9 = calendar.get(1);
        long[] jArrM20106b = m20106b(i9, calendar.get(2) + 1, calendar.get(5));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(f18666f.format(calendar.getTime()));
        stringBuffer.append(" 农历");
        stringBuffer.append(m20107c(i9));
        stringBuffer.append('(');
        stringBuffer.append(m20105a(i9));
        stringBuffer.append(")年");
        stringBuffer.append(f18662b[(int) jArrM20106b[1]]);
        stringBuffer.append("月");
        stringBuffer.append(m20109e((int) jArrM20106b[2]));
        return stringBuffer.toString();
    }

    /* renamed from: g */
    public static ArrayList<String> m20111g(int i9) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i10 = 1; i10 <= i9; i10++) {
            arrayList.add(m20109e(i10));
        }
        return arrayList;
    }

    /* renamed from: h */
    public static String m20112h(int i9) {
        StringBuilder sb = new StringBuilder();
        int i10 = i9 - 4;
        sb.append(f18663c[i10 % 10]);
        sb.append(f18664d[i10 % 12]);
        sb.append("年");
        return sb.toString();
    }

    /* renamed from: i */
    public static ArrayList<String> m20113i(int i9) {
        String[] strArr;
        ArrayList<String> arrayList = new ArrayList<>();
        int i10 = 1;
        while (true) {
            strArr = f18662b;
            if (i10 >= strArr.length) {
                break;
            }
            arrayList.add(strArr[i10] + "月");
            i10++;
        }
        if (m20117m(i9) != 0) {
            arrayList.add(m20117m(i9), "闰" + strArr[m20117m(i9)] + "月");
        }
        return arrayList;
    }

    /* renamed from: j */
    public static ArrayList<String> m20114j(int i9, int i10) {
        ArrayList<String> arrayList = new ArrayList<>();
        while (i9 < i10) {
            arrayList.add(String.format("%s(%d)", m20112h(i9), Integer.valueOf(i9)));
            i9++;
        }
        return arrayList;
    }

    /* renamed from: k */
    public static final int m20115k(int i9) {
        int i10 = 348;
        for (int i11 = 32768; i11 > 8; i11 >>= 1) {
            if ((f18661a[i9 - 1900] & i11) != 0) {
                i10++;
            }
        }
        return i10 + m20116l(i9);
    }

    /* renamed from: m */
    public static final int m20117m(int i9) {
        return (int) (f18661a[i9 - 1900] & 15);
    }

    /* renamed from: n */
    public static final int m20118n(int i9, int i10) {
        return (((long) (65536 >> i10)) & f18661a[i9 + (-1900)]) == 0 ? 29 : 30;
    }

    /* renamed from: l */
    public static final int m20116l(int i9) {
        if (m20117m(i9) != 0) {
            if ((f18661a[i9 - 1900] & 65536) != 0) {
                return 30;
            }
            return 29;
        }
        return 0;
    }

    /* renamed from: o */
    public static String m20119o(int i9, int i10, int i11) {
        long[] jArrM20106b = m20106b(i9, i10, i11);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(" 农历");
        stringBuffer.append(m20107c(i9));
        stringBuffer.append('(');
        stringBuffer.append(m20105a(i9));
        stringBuffer.append(")年");
        stringBuffer.append(f18662b[(int) jArrM20106b[1]]);
        stringBuffer.append("月");
        stringBuffer.append(m20109e((int) jArrM20106b[2]));
        return stringBuffer.toString();
    }
}
