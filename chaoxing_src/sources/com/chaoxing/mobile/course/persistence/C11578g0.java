package com.chaoxing.mobile.course.persistence;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.course.bean.CourseChat;
import de.C32518b;
import de.C32535s;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11578g0 {

    /* renamed from: b */
    public static C11578g0 f39623b;

    /* renamed from: a */
    public final C11574e0 f39624a = new C11574e0();

    /* renamed from: b */
    public static C11578g0 m44466b() {
        if (f39623b == null) {
            synchronized (C11578g0.class) {
                try {
                    if (f39623b == null) {
                        f39623b = new C11578g0();
                    }
                } finally {
                }
            }
        }
        return f39623b;
    }

    /* renamed from: a */
    public LiveData<C32518b<DataModel<CourseChat>>> m44467a(String chatName, String clazzId, String courseId, String personId) {
        return ((InterfaceC37478d) C32535s.m132429a().m135168c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154095N0(courseId, clazzId, chatName, personId);
    }
}
