package com.chaoxing.fanya.aphone.p212ui.course;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.resource.Resource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.ui.course.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7321e {

    /* renamed from: a */
    public static a f23303a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.e$a */
    public interface a {
        /* renamed from: a */
        void mo27217a(Resource chooseFolder);
    }

    /* renamed from: a */
    public static void m27214a(Context context, String courseId, String courseName, a callback) {
        f23303a = callback;
        Intent intent = new Intent(context, (Class<?>) MoveCourseDataActivity.class);
        intent.putExtra("mode", MoveCourseDataActivity.f22532y);
        intent.putExtra("courseId", courseId);
        intent.putExtra("courseName", courseName);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: b */
    public static void m27215b() {
        if (f23303a != null) {
            f23303a = null;
        }
    }

    /* renamed from: c */
    public static void m27216c(Resource chooseFolder) {
        a aVar = f23303a;
        if (aVar != null) {
            aVar.mo27217a(chooseFolder);
        }
        f23303a = null;
    }
}
