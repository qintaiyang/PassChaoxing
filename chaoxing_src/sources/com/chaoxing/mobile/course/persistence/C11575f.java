package com.chaoxing.mobile.course.persistence;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.course.bean.CourseInfo;
import de.C32518b;
import de.C32535s;
import p684jg.InterfaceC35144c;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11575f {

    /* renamed from: b */
    public static C11575f f39615b;

    /* renamed from: a */
    public C11599t f39616a = new C11599t();

    /* renamed from: b */
    public static C11575f m44451b() {
        if (f39615b == null) {
            synchronized (C11575f.class) {
                try {
                    if (f39615b == null) {
                        f39615b = new C11575f();
                    }
                } finally {
                }
            }
        }
        return f39615b;
    }

    /* renamed from: a */
    public LiveData<C32518b<DataModel<CourseInfo>>> m44452a(String courseId, String clazzId) {
        return ((InterfaceC35144c) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139417d(courseId, clazzId, true);
    }
}
