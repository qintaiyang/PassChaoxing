package com.chaoxing.mobile.course.persistence;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.study.model.Data;
import de.C32518b;
import de.C32535s;
import java.util.HashMap;
import p684jg.InterfaceC35144c;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11558a0 {

    /* renamed from: b */
    public static C11558a0 f39535b;

    /* renamed from: a */
    public C11599t f39536a = new C11599t();

    /* renamed from: c */
    public static C11558a0 m44293c() {
        if (f39535b == null) {
            synchronized (C11558a0.class) {
                try {
                    if (f39535b == null) {
                        f39535b = new C11558a0();
                    }
                } finally {
                }
            }
        }
        return f39535b;
    }

    /* renamed from: a */
    public LiveData<C32518b<Data>> m44294a(String courseId, String unitId) {
        return ((InterfaceC35144c) C32535s.m132431c(C40267b.f146629s).m160426g(InterfaceC35144c.class)).m139406E(courseId, unitId);
    }

    /* renamed from: b */
    public LiveData<C32518b<Data>> m44295b(HashMap<String, Object> map) {
        return ((InterfaceC35144c) C32535s.m132431c(C40267b.f146629s).m160426g(InterfaceC35144c.class)).m139428o(map);
    }
}
