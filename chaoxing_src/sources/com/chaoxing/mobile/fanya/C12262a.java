package com.chaoxing.mobile.fanya;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.fanya.p229ui.PersonalMissionLibrary;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12262a {

    /* renamed from: a */
    public static a f42130a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.a$a */
    public interface a {
        /* renamed from: a */
        void mo36509a(List<ClassTask> chooseList);
    }

    /* renamed from: a */
    public static void m47289a(Context context, String courseId, String clazzId, String extraInfo, a callback) {
        f42130a = callback;
        Intent intent = new Intent(context, (Class<?>) PersonalMissionLibrary.class);
        Bundle bundle = new Bundle();
        Course course = new Course();
        course.f23564id = courseId;
        Clazz clazz = new Clazz();
        clazz.f23564id = clazzId;
        bundle.putParcelable("course", course);
        bundle.putParcelable("clazz", clazz);
        bundle.putString("extraInfo", extraInfo);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: b */
    public static void m47290b() {
        if (f42130a != null) {
            f42130a = null;
        }
    }

    /* renamed from: c */
    public static void m47291c(List<ClassTask> chooseList) {
        a aVar = f42130a;
        if (aVar != null) {
            aVar.mo36509a(chooseList);
        }
        f42130a = null;
    }
}
