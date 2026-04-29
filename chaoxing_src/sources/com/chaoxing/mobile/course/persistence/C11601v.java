package com.chaoxing.mobile.course.persistence;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.course.bean.CoursePrepareDescription;
import java.util.List;
import p678j9.C35095f;
import p678j9.C35109t;
import p684jg.InterfaceC35144c;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11601v {

    /* renamed from: a */
    public static C11601v f39773a;

    /* renamed from: b */
    public static C11601v m44676b() {
        if (f39773a == null) {
            synchronized (C11601v.class) {
                try {
                    if (f39773a == null) {
                        f39773a = new C11601v();
                    }
                } finally {
                }
            }
        }
        return f39773a;
    }

    /* renamed from: a */
    public LiveData<C35109t<DataModel<List<CoursePrepareDescription>>>> m44677a(String courseId) {
        return ((InterfaceC35144c) C35095f.m139223e(C40267b.f146628r).m140462o(InterfaceC35144c.class)).m139435v(courseId);
    }
}
