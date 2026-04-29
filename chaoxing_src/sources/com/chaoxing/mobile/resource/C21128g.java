package com.chaoxing.mobile.resource;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.course.p225ui.MyCourseActivity;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.webkit.WebLink;
import cu.C32300a;
import ie.C33960f;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21128g {

    /* renamed from: a */
    public static final int f77632a = 0;

    /* renamed from: b */
    public static final int f77633b = 1;

    /* renamed from: c */
    public static void m83504c(Context context) {
        Intent intent = new Intent(context, (Class<?>) MyCourseActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("toolBar", 1);
        bundle.putInt("mode", 26928);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: d */
    public static int m83505d(Resource resource) {
        try {
            return new JSONObject(resource.getContent()).optInt("role");
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public static void m83502a(Context context, int from) {
        if (AccountManager.m97946E().m98020k0()) {
            if (AccountManager.m97946E().m98026n0(AccountManager.m97946E().m97997T())) {
                m83504c(context);
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m87146la());
            webViewerParams.setTitle("课程");
            webViewerParams.setUseClientTool(1);
            Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return;
        }
        String strM97985N = AccountManager.m97946E().m97985N(AccountManager.m97946E().m97969F().getFid());
        if (C33960f.m137137m(strM97985N)) {
            C32300a.m131644a().m131646b().mo4595a(context, new WebLink().setUrl(strM97985N).setToolbarType(2).setTitle("课程"));
        } else {
            m83504c(context);
        }
    }

    /* renamed from: b */
    public static void m83503b(Context context, int from, ChatCourseInfo chatCourse) {
        if (AccountManager.m97946E().m98020k0()) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m87146la());
            webViewerParams.setTitle("课程");
            webViewerParams.setUseClientTool(1);
            Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return;
        }
        String strM97985N = AccountManager.m97946E().m97985N(AccountManager.m97946E().m97969F().getFid());
        if (C33960f.m137137m(strM97985N)) {
            C32300a.m131644a().m131646b().mo4595a(context, new WebLink().setUrl(strM97985N).setToolbarType(2).setTitle("课程"));
            return;
        }
        Intent intent2 = new Intent(context, (Class<?>) MyCourseActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("toolBar", 1);
        bundle.putInt("mode", 26928);
        bundle.putInt("comeFrom", from);
        bundle.putParcelable("chatCourse", chatCourse);
        if (chatCourse.isTeacher()) {
            bundle.putInt("showMode", 1);
        } else {
            bundle.putInt("showMode", 2);
        }
        intent2.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent2.addFlags(268435456);
        }
        context.startActivity(intent2);
    }
}
