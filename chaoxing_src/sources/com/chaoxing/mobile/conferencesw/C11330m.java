package com.chaoxing.mobile.conferencesw;

import android.os.Handler;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.conferencesw.bean.TokenInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11330m {

    /* renamed from: a */
    public static final String f38429a = "CourseOnlineConfig";

    /* renamed from: b */
    public static int f38430b = 1;

    /* renamed from: c */
    public static int f38431c = 1;

    /* renamed from: d */
    public static int f38432d = 0;

    /* renamed from: e */
    public static int f38433e = 0;

    /* renamed from: f */
    public static int f38434f = 0;

    /* renamed from: g */
    public static int f38435g = 0;

    /* renamed from: h */
    public static int f38436h = 1;

    /* renamed from: i */
    public static int f38437i = 0;

    /* renamed from: j */
    public static int f38438j = 1;

    /* renamed from: k */
    public static int f38439k = 0;

    /* renamed from: l */
    public static int f38440l = 0;

    /* renamed from: m */
    public static String f38441m = "";

    /* renamed from: n */
    public static int f38442n = 0;

    /* renamed from: o */
    public static String f38443o = "";

    /* renamed from: p */
    public static List<String> f38444p = new ArrayList();

    /* renamed from: q */
    public static String f38445q = "";

    /* renamed from: r */
    public static int f38446r = 0;

    /* renamed from: s */
    public static int f38447s = 1;

    /* renamed from: t */
    public static int f38448t = 1;

    /* renamed from: u */
    public static int f38449u = 1;

    /* renamed from: v */
    public static int f38450v = 1;

    /* renamed from: w */
    public static int f38451w = 1;

    /* renamed from: x */
    public static int f38452x = 1;

    /* renamed from: y */
    public static int f38453y = 1;

    /* renamed from: z */
    public static int f38454z = 0;

    /* renamed from: p */
    public static void m43466p(int mIsAllowToLeave, int mIsAllowUnmuteSelf, int mIsLockMeet, int mIsMuteAll, int mIsAllowExitChat, int mIsCloseVideoAll, int mIsAllowVideoSelf, int mIsCloseScreenAll, int mIsAllowScreenSelf, int mWaterMark, int mDynamicWaterMark, String mRoomBgNowForMobile, int mOnWaitRoom, int mIsAllowStudentHandsUpSpeak, int mIsAllowStudentHandsUpVideo, int mIsAllowStudentHandsUpShare, int mIsAllowStudentShare, int sMemberIntoMute, int mIsAllowStudentJoinBeforeTeacher, int mIsAllowTeacherEndMeet, String mCustomWaterMarkText, int mCustomWaterMarkSwitch, String mCustomWaterMarkImgUrl, int mSetAllowShowMembers) {
        f38430b = mIsAllowToLeave;
        f38431c = mIsAllowUnmuteSelf;
        f38432d = mIsLockMeet;
        f38433e = mIsMuteAll;
        f38434f = mIsAllowExitChat;
        f38435g = mIsCloseVideoAll;
        f38436h = mIsAllowVideoSelf;
        f38437i = mIsCloseScreenAll;
        f38438j = mIsAllowScreenSelf;
        f38439k = mWaterMark;
        f38440l = mDynamicWaterMark;
        f38445q = mRoomBgNowForMobile;
        f38446r = mOnWaitRoom;
        f38447s = mIsAllowStudentShare;
        f38448t = mIsAllowStudentHandsUpSpeak;
        f38449u = mIsAllowStudentHandsUpVideo;
        f38450v = mIsAllowStudentHandsUpShare;
        f38451w = sMemberIntoMute;
        f38452x = mIsAllowStudentJoinBeforeTeacher;
        f38453y = mIsAllowTeacherEndMeet;
        f38441m = mCustomWaterMarkText;
        f38442n = mCustomWaterMarkSwitch;
        f38443o = mCustomWaterMarkImgUrl;
        f38454z = mSetAllowShowMembers;
        C6335d.m22919d().m23008u().mo22909i(f38429a, "isAllowToLeave = " + f38430b + " isAllowUnmuteSelf = " + f38431c + " isLockMeet = " + f38432d + " isMuteAll = " + f38433e + " isAllowExitChat = " + f38434f + " isCloseVideoAll = " + f38435g + " isAllowVideoSelf = " + f38436h + " isCloseScreenAll = " + f38437i + " isAllowScreenSelf = " + f38438j + " waterMark = " + f38439k + " dynamicWaterMark = " + f38440l + " onWaitRoom = " + f38446r + "isAllowStudentHandsUpSpeak" + f38448t + "isAllowStudentHandsUpVideo" + f38449u + "isAllowStudentHandsUpShare" + f38450v + "isAllowStudentShare" + f38447s + "memberIntoMute" + f38451w + "setAllowShowMembers" + f38454z + "customWaterMarkText" + f38441m);
    }

    /* renamed from: b */
    public static void m43452b() {
        C6335d.m22919d().m23008u().mo22909i(f38429a, "doMeetingSetting");
        LessonOnlineManager lessonOnlineManagerM41729V3 = LessonOnlineManager.m41729V3();
        TokenInfo tokenInfo = lessonOnlineManagerM41729V3.f37209Q;
        if (tokenInfo != null) {
            try {
                if (lessonOnlineManagerM41729V3.m41895J3().get(String.valueOf(tokenInfo.getGroupid())) == null) {
                    m43453c();
                } else {
                    LessonOnlineManager.m41729V3().m41866F6(true, true, true, true);
                }
            } catch (Exception unused) {
                m43453c();
            }
        }
    }

    /* renamed from: c */
    public static void m43453c() {
        C6335d.m22919d().m23008u().mo22909i(f38429a, "getMeetingSetting....");
        new Handler().post(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.l
            @Override // java.lang.Runnable
            public final void run() {
                LessonOnlineManager.m41729V3().m42168p4(true);
            }
        });
    }

    /* renamed from: d */
    public static void m43454d() {
        C6335d.m22919d().mo22909i(f38429a, "CourseOnlineConfig--init----");
        f38430b = 1;
        f38431c = 1;
        f38432d = 0;
        f38433e = 0;
        f38434f = 0;
        f38435g = 0;
        f38436h = 1;
        f38437i = 0;
        f38438j = 1;
        f38439k = 0;
        f38440l = 0;
        f38444p.clear();
        f38445q = "";
        f38446r = 0;
        f38447s = 1;
        f38448t = 1;
        f38449u = 1;
        f38450v = 1;
        f38451w = 1;
        f38452x = 1;
        f38453y = 1;
        f38441m = "";
        f38442n = 0;
        f38454z = 0;
        f38443o = "";
    }

    /* renamed from: e */
    public static int m43455e() {
        LessonOnlineManager lessonOnlineManagerM41729V3 = LessonOnlineManager.m41729V3();
        if (lessonOnlineManagerM41729V3.f37209Q != null) {
            try {
                return lessonOnlineManagerM41729V3.m41895J3().get(String.valueOf(lessonOnlineManagerM41729V3.f37209Q.getGroupid())).isAllowStudentHandsUpSpeak;
            } catch (Exception unused) {
                C6335d.m22919d().m23008u().mo22907e(f38429a, "isAllowStudentHandsUpSpeak, e");
                return 1;
            }
        }
        return f38448t;
    }

    /* renamed from: f */
    public static int m43456f() {
        LessonOnlineManager lessonOnlineManagerM41729V3 = LessonOnlineManager.m41729V3();
        if (lessonOnlineManagerM41729V3.f37209Q != null) {
            try {
                return lessonOnlineManagerM41729V3.m41895J3().get(String.valueOf(lessonOnlineManagerM41729V3.f37209Q.getGroupid())).isAllowStudentHandsUpVideo;
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(f38429a, "isAllowStudentHandsUpVideo", e11);
                return 1;
            }
        }
        return f38449u;
    }

    /* renamed from: g */
    public static int m43457g() {
        LessonOnlineManager lessonOnlineManagerM41729V3 = LessonOnlineManager.m41729V3();
        if (lessonOnlineManagerM41729V3.f37209Q != null) {
            try {
                return lessonOnlineManagerM41729V3.m41895J3().get(String.valueOf(lessonOnlineManagerM41729V3.f37209Q.getGroupid())).isAllowUnmuteSelf;
            } catch (Exception unused) {
                C6335d.m22919d().m23008u().mo22907e(f38429a, "isAllowUnmuteSelf, e");
                return 1;
            }
        }
        return f38431c;
    }

    /* renamed from: h */
    public static int m43458h() {
        LessonOnlineManager lessonOnlineManagerM41729V3 = LessonOnlineManager.m41729V3();
        if (lessonOnlineManagerM41729V3.f37209Q != null) {
            try {
                return lessonOnlineManagerM41729V3.m41895J3().get(String.valueOf(lessonOnlineManagerM41729V3.f37209Q.getGroupid())).isAllowVideoSelf;
            } catch (Exception unused) {
                C6335d.m22919d().m23008u().mo22907e(f38429a, "isAllowVideoSelf, e");
                return 1;
            }
        }
        return f38436h;
    }

    /* renamed from: i */
    public static int m43459i() {
        LessonOnlineManager lessonOnlineManagerM41729V3 = LessonOnlineManager.m41729V3();
        if (lessonOnlineManagerM41729V3.f37209Q != null) {
            try {
                return lessonOnlineManagerM41729V3.m41895J3().get(String.valueOf(lessonOnlineManagerM41729V3.f37209Q.getGroupid())).isCloseVideoAll;
            } catch (Exception unused) {
                C6335d.m22919d().m23008u().mo22907e(f38429a, "isCloseVideoAll, e");
                return 0;
            }
        }
        return f38435g;
    }

    /* renamed from: j */
    public static int m43460j() {
        LessonOnlineManager lessonOnlineManagerM41729V3 = LessonOnlineManager.m41729V3();
        TokenInfo tokenInfo = lessonOnlineManagerM41729V3.f37209Q;
        if (tokenInfo != null) {
            try {
                return lessonOnlineManagerM41729V3.m41895J3().get(String.valueOf(tokenInfo.getGroupid())).isMuteAll;
            } catch (Exception unused) {
                C6335d.m22919d().m23008u().mo22907e(f38429a, "isMuteAll e");
                return 0;
            }
        }
        return f38433e;
    }

    /* renamed from: k */
    public static void m43461k(int value) {
        LessonOnlineManager lessonOnlineManagerM41729V3 = LessonOnlineManager.m41729V3();
        if (lessonOnlineManagerM41729V3.f37209Q != null) {
            try {
                C6335d.m22919d().m23008u().mo22909i(f38429a, "setAllowStudentHandsUpSpeak..." + value);
                lessonOnlineManagerM41729V3.m41895J3().get(String.valueOf(lessonOnlineManagerM41729V3.f37209Q.getGroupid())).isAllowStudentHandsUpSpeak = value;
                return;
            } catch (Exception unused) {
                C6335d.m22919d().m23008u().mo22909i(f38429a, "setAllowStudentHandsUpSpeak null");
                return;
            }
        }
        f38448t = value;
        C6335d.m22919d().m23008u().mo22909i(f38429a, "setAllowStudentHandsUpSpeak...main" + value);
    }

    /* renamed from: l */
    public static void m43462l(int value) {
        LessonOnlineManager lessonOnlineManagerM41729V3 = LessonOnlineManager.m41729V3();
        if (lessonOnlineManagerM41729V3.f37209Q != null) {
            try {
                lessonOnlineManagerM41729V3.m41895J3().get(String.valueOf(lessonOnlineManagerM41729V3.f37209Q.getGroupid())).isAllowStudentHandsUpVideo = value;
                C6335d.m22919d().m23008u().mo22909i(f38429a, "setAllowStudentHandsUpVideo..." + value);
                return;
            } catch (Exception unused) {
                C6335d.m22919d().m23008u().mo22909i(f38429a, "setAllowStudentHandsUpVideo eoor");
                return;
            }
        }
        f38449u = value;
        C6335d.m22919d().m23008u().mo22909i(f38429a, "setAllowStudentHandsUpVideo...main" + value);
    }

    /* renamed from: m */
    public static void m43463m(int value) {
        C6335d.m22919d().m23008u().mo22909i(f38429a, "setAllowUnmuteSelf..." + value);
        LessonOnlineManager lessonOnlineManagerM41729V3 = LessonOnlineManager.m41729V3();
        if (lessonOnlineManagerM41729V3.f37209Q != null) {
            try {
                lessonOnlineManagerM41729V3.m41895J3().get(String.valueOf(lessonOnlineManagerM41729V3.f37209Q.getGroupid())).isAllowUnmuteSelf = value;
            } catch (Exception unused) {
                C6335d.m22919d().m23008u().mo22909i(f38429a, "setAllowUnmuteSelf error");
            }
        } else {
            f38431c = value;
            C6335d.m22919d().m23008u().mo22909i(f38429a, "setAllowUnmuteSelf...main = " + value);
        }
    }

    /* renamed from: n */
    public static void m43464n(int value) {
        LessonOnlineManager lessonOnlineManagerM41729V3 = LessonOnlineManager.m41729V3();
        if (lessonOnlineManagerM41729V3.f37209Q != null) {
            try {
                lessonOnlineManagerM41729V3.m41895J3().get(String.valueOf(lessonOnlineManagerM41729V3.f37209Q.getGroupid())).isAllowVideoSelf = value;
                C6335d.m22919d().m23008u().mo22909i(f38429a, "setAllowVideoSelf..." + value);
                return;
            } catch (Exception unused) {
                C6335d.m22919d().m23008u().mo22909i(f38429a, "setAllowVideoSelf error");
                return;
            }
        }
        f38436h = value;
        C6335d.m22919d().m23008u().mo22909i(f38429a, "setAllowVideoSelf...main" + value);
    }

    /* renamed from: o */
    public static void m43465o(int closeVideoAll) {
        LessonOnlineManager lessonOnlineManagerM41729V3 = LessonOnlineManager.m41729V3();
        TokenInfo tokenInfo = lessonOnlineManagerM41729V3.f37209Q;
        if (tokenInfo != null) {
            try {
                lessonOnlineManagerM41729V3.m41895J3().get(String.valueOf(tokenInfo.getGroupid())).isCloseVideoAll = closeVideoAll;
                C6335d.m22919d().m23008u().mo22905d(f38429a, "setCloseVideoAll..." + closeVideoAll);
                return;
            } catch (Exception unused) {
                C6335d.m22919d().m23008u().mo22905d(f38429a, "setCloseVideoAll error");
                return;
            }
        }
        f38435g = closeVideoAll;
        C6335d.m22919d().m23008u().mo22905d(f38429a, "setCloseVideoAll...main = " + closeVideoAll);
    }

    /* renamed from: q */
    public static void m43467q(int muteAll) {
        LessonOnlineManager lessonOnlineManagerM41729V3 = LessonOnlineManager.m41729V3();
        if (lessonOnlineManagerM41729V3.f37209Q != null) {
            try {
                lessonOnlineManagerM41729V3.m41895J3().get(String.valueOf(lessonOnlineManagerM41729V3.f37209Q.getGroupid())).isMuteAll = muteAll;
                C6335d.m22919d().m23008u().mo22909i(f38429a, "setMuteAll..." + f38433e);
                return;
            } catch (Exception unused) {
                C6335d.m22919d().m23008u().mo22909i(f38429a, "setMuteAll error");
                return;
            }
        }
        f38433e = muteAll;
        C6335d.m22919d().m23008u().mo22909i(f38429a, "setMuteAll...main = " + f38433e);
    }
}
