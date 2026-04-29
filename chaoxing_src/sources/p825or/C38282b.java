package p825or;

import com.fanzhou.util.C26119y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: or.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38282b {

    /* renamed from: a */
    public static final String f141211a = "http://seat-yd.chaoxing.com/";

    /* renamed from: a */
    public static String m158006a(int i11) {
        return m158011f("http://seat-yd.chaoxing.com/apis/library/cancelAppointment?", new String[]{"aid"}, new String[]{i11 + ""});
    }

    /* renamed from: b */
    public static String m158007b(int i11) {
        return m158011f("http://seat-yd.chaoxing.com/apis/library/earlyLeave?", new String[]{"aid"}, new String[]{i11 + ""});
    }

    /* renamed from: c */
    public static String m158008c(int i11, long j11, long j12) {
        return m158011f("http://seat-yd.chaoxing.com/apis/library/getLibraryAppointmentInfo?", new String[]{"lid", "stime", "etime"}, new String[]{i11 + "", j11 + "", j12 + ""});
    }

    /* renamed from: d */
    public static String m158009d() {
        return "https://special.zhexuezj.cn/mobile/mooc/tocourse/200326427";
    }

    /* renamed from: e */
    public static String m158010e(int i11, long j11, long j12) {
        return m158011f("http://seat-yd.chaoxing.com/apis/library/getLibraryRoomSeatInfo?", new String[]{"rid", "stime", "etime"}, new String[]{i11 + "", j11 + "", j12 + ""});
    }

    /* renamed from: f */
    public static String m158011f(String str, String[] strArr, String[] strArr2) {
        return str + C26119y.m106906W(strArr, strArr2);
    }

    /* renamed from: g */
    public static String m158012g() {
        return "http://seat-yd.chaoxing.com/apis/library/getCampusLibraryInfo";
    }

    /* renamed from: h */
    public static String m158013h() {
        return "http://seat-yd.chaoxing.com/apis/library/myLearningInfo";
    }

    /* renamed from: i */
    public static String m158014i(int i11) {
        return m158011f("http://seat-yd.chaoxing.com/apis/library/myAppointmentList?", new String[]{"page"}, new String[]{i11 + ""});
    }

    /* renamed from: j */
    public static String m158015j(int i11, int i12) {
        return m158011f("http://seat-yd.chaoxing.com/apis/library/quickSelectSeat?", new String[]{"lid", "hours"}, new String[]{i11 + "", i12 + ""});
    }

    /* renamed from: k */
    public static String m158016k(int i11, long j11, long j12) {
        return m158011f("http://seat-yd.chaoxing.com/apis/library/selectSeat?", new String[]{"sid", "stime", "etime"}, new String[]{i11 + "", j11 + "", j12 + ""});
    }

    /* renamed from: l */
    public static String m158017l(String str) {
        return m158011f("http://seat-yd.chaoxing.com/apis/library/sign?", new String[]{"signcode"}, new String[]{str});
    }
}
