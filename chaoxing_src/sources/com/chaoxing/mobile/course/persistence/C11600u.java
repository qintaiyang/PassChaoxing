package com.chaoxing.mobile.course.persistence;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.fanya.ClassPPT;
import de.C32518b;
import de.C32535s;
import p684jg.InterfaceC35144c;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11600u {

    /* renamed from: a */
    public static volatile C11600u f39772a;

    /* renamed from: b */
    public static C11600u m44674b() {
        if (f39772a == null) {
            synchronized (C11600u.class) {
                try {
                    if (f39772a == null) {
                        f39772a = new C11600u();
                    }
                } finally {
                }
            }
        }
        return f39772a;
    }

    /* renamed from: a */
    public LiveData<C32518b<DataModel<ClassPPT>>> m44675a(String courseId, String teachPlanId, String paid) {
        return ((InterfaceC35144c) C32535s.m132429a().m135168c(C40267b.f146621k).m160426g(InterfaceC35144c.class)).m139421h(courseId, teachPlanId, paid);
    }
}
