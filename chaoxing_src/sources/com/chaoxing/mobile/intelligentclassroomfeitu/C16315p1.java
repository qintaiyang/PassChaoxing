package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.app.Activity;
import android.content.Context;
import com.android.common.utils.CommonUtils;
import com.chaoxing.mobile.attachment.bean.AttShareTeacherScreenData;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16315p1 {
    /* renamed from: a */
    public static void m63075a(Context context, AttShareTeacherScreenData data) {
        m63076b(context, data, -1);
    }

    /* renamed from: c */
    public static void m63077c(Context context, String screenName, List<String> screenIps) {
        m63078d(context, screenName, screenIps, false);
    }

    /* renamed from: b */
    public static void m63076b(Context context, AttShareTeacherScreenData data, int command) {
        if (CommonUtils.isFastClick(500L)) {
            return;
        }
        new C16345y0(context, data, command).m63132f();
    }

    /* renamed from: d */
    public static void m63078d(Context context, String screenName, List<String> screenIps, boolean isInputIp) {
        if (CommonUtils.isFastClick(500L)) {
            return;
        }
        new C16232c1(context, screenName, screenIps, isInputIp).m62790f();
    }

    /* renamed from: e */
    public static void m63079e(Activity activity, String screenName, List<String> screenIps, boolean isInputIp, String connectCode) {
        new C16339w0(activity, screenName, screenIps, isInputIp, connectCode).m63122g();
    }

    /* renamed from: f */
    public static void m63080f(Context context, int screenShareType, String classId, String courseId) {
        C16345y0.m63131l(context, screenShareType, classId, courseId);
    }
}
