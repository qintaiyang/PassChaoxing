package com.chaoxing.mobile.fanya.p229ui;

import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.ui.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13188j0 {

    /* renamed from: a */
    public static C13188j0 f45217a = new C13188j0();

    /* renamed from: b */
    public static a f45218b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.j0$a */
    public interface a {
        /* renamed from: a */
        void mo26205a(Course mCourse, ArrayList<Knowledge> mSelectChapterList);
    }

    /* renamed from: b */
    public static synchronized C13188j0 m50812b() {
        try {
            if (f45217a == null) {
                synchronized (C13188j0.class) {
                    try {
                        if (f45217a == null) {
                            f45217a = new C13188j0();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f45217a;
    }

    /* renamed from: a */
    public void m50813a() {
        if (f45218b != null) {
            f45218b = null;
        }
    }

    /* renamed from: c */
    public a m50814c() {
        return f45218b;
    }

    /* renamed from: d */
    public void m50815d(Course course, ArrayList<Knowledge> mSelectChapterList) {
        a aVar = f45218b;
        if (aVar != null) {
            aVar.mo26205a(course, mSelectChapterList);
        }
        f45218b = null;
    }

    /* renamed from: e */
    public void m50816e(a selectorCallback) {
        f45218b = selectorCallback;
    }
}
