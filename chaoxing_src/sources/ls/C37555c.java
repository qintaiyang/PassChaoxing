package ls;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ls.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final /* synthetic */ class C37555c {
    /* renamed from: a */
    public static String m154427a(String courseId, String classId, long groupId, int pageNum, int pageSize, int getAllStudent, String lastClazzPersonId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/getclassperson?classId=%s&courseId=%s&innerGroupId=%d&page=%d&pageSize=%d&getAllStudent=%d&lastClazzPersonId=%s", classId, courseId, Long.valueOf(groupId), Integer.valueOf(pageNum), Integer.valueOf(pageSize), Integer.valueOf(getAllStudent), lastClazzPersonId);
    }

    /* renamed from: b */
    public static String m154428b(String classId, String courseId, String keyWord, long groupId, int pageNum, int pageSize) throws UnsupportedEncodingException {
        try {
            keyWord = URLEncoder.encode(keyWord, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/fetchClsDetailByHistory_client?classId=%s&courseId=%s&innerGroupId=%d&require=%s&page=%d&pageSize=%d&isStudent=1", classId, courseId, Long.valueOf(groupId), keyWord, Integer.valueOf(pageNum), Integer.valueOf(pageSize));
    }

    /* renamed from: c */
    public static String m154429c(String courseId, String classId, long groupId, int pageNum, int pageSize, String lastClazzPersonId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/getclassperson?classId=%s&courseId=%s&innerGroupId=%d&page=%d&pageSize=%d&lastClazzPersonId=%s&isStudent=1&view=json", classId, courseId, Long.valueOf(groupId), Integer.valueOf(pageNum), Integer.valueOf(pageSize), lastClazzPersonId);
    }

    /* renamed from: d */
    public static String m154430d(String courseId, String classId, long groupId, int pageNum, int pageSize, String lastClazzPersonId) {
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/getclassperson?classId=%s&courseId=%s&innerGroupId=%d&page=%d&pageSize=%d&lastClazzPersonId=%s&isStudent=0&view=json", classId, courseId, Long.valueOf(groupId), Integer.valueOf(pageNum), Integer.valueOf(pageSize), lastClazzPersonId);
    }

    /* renamed from: e */
    public static String m154431e(String classId, String courseId, String keyWord, long groupId, int pageNum, int pageSize) throws UnsupportedEncodingException {
        try {
            keyWord = URLEncoder.encode(keyWord, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        return String.format(C40267b.f146614d + "teachingClassPhoneManage/phone/fetchClsDetailByHistory_client?classId=%s&courseId=%s&innerGroupId=%d&require=%s&page=%d&pageSize=%d&isStudent=0", classId, courseId, Long.valueOf(groupId), keyWord, Integer.valueOf(pageNum), Integer.valueOf(pageSize));
    }
}
