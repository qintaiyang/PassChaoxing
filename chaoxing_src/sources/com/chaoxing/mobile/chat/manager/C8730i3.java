package com.chaoxing.mobile.chat.manager;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.util.C22775j0;
import java.lang.reflect.InvocationTargetException;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.i3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8730i3 {
    /* renamed from: a */
    public static void m33473a(Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C22775j0.m91372k(context, "sp_live_imgroup_id");
        C22775j0.m91372k(context, "sp_live_chat_id");
        C22775j0.m91372k(context, "sp_live_info");
        C22775j0.m91372k(context, "sp_live_anchor_id");
        C22775j0.m91372k(context, "sp_live_course_info");
    }

    /* renamed from: b */
    public static String m33474b(Context context) {
        return C22775j0.m91367f(context, "sp_live_info", "");
    }

    /* renamed from: c */
    public static boolean m33475c(Context context, String chatid, boolean isGroup, ChatCourseInfo chatCourseInfo) {
        Intent intent;
        if (chatCourseInfo != null) {
            intent = new Intent(context, (Class<?>) CourseChatActivity.class);
            intent.putExtra("chatCourseInfo", chatCourseInfo);
        } else {
            intent = new Intent(context, (Class<?>) ChattingActivity.class);
        }
        if (isGroup) {
            intent.putExtra("imGroupName", chatid);
        } else {
            intent.putExtra("imUsername", chatid);
        }
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        return true;
    }

    /* renamed from: d */
    public static boolean m33476d(Context context, String liveData) {
        Intent intent;
        if (TextUtils.isEmpty(liveData)) {
            return false;
        }
        String strM91367f = C22775j0.m91367f(context, "sp_live_course_info", "");
        if (!TextUtils.isEmpty(strM91367f)) {
            ChatCourseInfo chatCourseInfo = (ChatCourseInfo) C41243d.m166798a().m107935r(strM91367f, ChatCourseInfo.class);
            if (chatCourseInfo == null) {
                return false;
            }
            intent = new Intent(context, (Class<?>) CourseChatActivity.class);
            intent.putExtra("chatCourseInfo", chatCourseInfo);
        } else {
            intent = new Intent(context, (Class<?>) ChattingActivity.class);
        }
        intent.putExtra("liveData", liveData);
        String strM91367f2 = C22775j0.m91367f(context, "sp_live_chat_id", "");
        if (!TextUtils.isEmpty(strM91367f2)) {
            intent.putExtra("imUsername", strM91367f2);
        } else {
            String strM91367f3 = C22775j0.m91367f(context, "sp_live_imgroup_id", "");
            if (TextUtils.isEmpty(strM91367f3)) {
                return false;
            }
            intent.putExtra("imGroupName", strM91367f3);
        }
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        return true;
    }
}
