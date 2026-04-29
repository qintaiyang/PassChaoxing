package com.chaoxing.mobile.fanya.persistence;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.fanya.model.ClassManageStudent;
import com.chaoxing.mobile.fanya.model.StudentIntegral;
import java.util.List;
import p678j9.C35095f;
import p678j9.C35109t;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.persistence.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12314h {
    /* renamed from: a */
    public final String m47563a(List<ClassManageStudent> list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (i11 == list.size() - 1) {
                sb2.append(list.get(i11).getUid());
            } else {
                sb2.append(list.get(i11).getUid());
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public LiveData<C35109t<DataModel<List<StudentIntegral>>>> m47564b(String courseId, String clazzId, List<ClassManageStudent> list) {
        return list == null ? new MediatorLiveData() : ((InterfaceC37478d) C35095f.m139223e(C40267b.f146621k).m140462o(InterfaceC37478d.class)).m154168o0(courseId, clazzId, m47563a(list));
    }
}
