package com.chaoxing.mobile.course.persistence;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.course.bean.CourseUnit;
import com.chaoxing.mobile.course.bean.TData;
import de.C32518b;
import de.C32535s;
import p684jg.InterfaceC35144c;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11557a {

    /* renamed from: b */
    public static C11557a f39533b;

    /* renamed from: a */
    public C11599t f39534a = new C11599t();

    /* renamed from: b */
    public static C11557a m44291b() {
        if (f39533b == null) {
            synchronized (C11557a.class) {
                try {
                    if (f39533b == null) {
                        f39533b = new C11557a();
                    }
                } finally {
                }
            }
        }
        return f39533b;
    }

    /* renamed from: a */
    public LiveData<C32518b<TData<CourseUnit>>> m44292a(String courseId, String name) {
        return ((InterfaceC35144c) C32535s.m132431c(C40267b.f146629s).m160426g(InterfaceC35144c.class)).m139434u(courseId, name);
    }
}
