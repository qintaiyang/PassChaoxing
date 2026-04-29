package com.chaoxing.mobile.intelligentclassroom;

import android.app.Activity;
import android.content.Context;
import com.android.common.utils.CommonUtils;
import com.chaoxing.mobile.attachment.bean.AttShareTeacherScreenData;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroom.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16180z0 {
    /* renamed from: a */
    public static void m62528a(Context context, AttShareTeacherScreenData data) {
        m62529b(context, data, -1);
    }

    /* renamed from: c */
    public static void m62530c(Context context, String screenName, List<String> screenIps) {
        m62531d(context, screenName, screenIps, false);
    }

    /* renamed from: b */
    public static void m62529b(Context context, AttShareTeacherScreenData data, int command) {
        if (CommonUtils.isFastClick(500L)) {
            return;
        }
        new C16129i0(context, data, command).m62463f();
    }

    /* renamed from: d */
    public static void m62531d(Context context, String screenName, List<String> screenIps, boolean isInputIp) {
        if (CommonUtils.isFastClick(500L)) {
            return;
        }
        new C16141m0(context, screenName, screenIps, isInputIp).m62483f();
    }

    /* renamed from: e */
    public static void m62532e(Activity activity, String screenName, List<String> screenIps, boolean isInputIp, String connectCode) {
        new C16123g0(activity, screenName, screenIps, isInputIp, connectCode).m62453g();
    }

    /* renamed from: f */
    public static void m62533f(Context context, int screenShareType, String classId, String courseId) {
        C16129i0.m62462l(context, screenShareType, classId, courseId);
    }
}
