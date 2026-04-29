package com.chaoxing.mobile.resource.persistence;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import ax.C2815a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.resource.bean.CourseUnitDataList;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import p011aa.C0117a;
import p746lm.InterfaceC37478d;
import p961t9.C40262a;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.persistence.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21236b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.persistence.b$a */
    public class a extends AbstractC22114a<DataModel<CourseUnitDataList>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.persistence.b$a$a, reason: collision with other inner class name */
        public class C42132a extends C2815a<DataModel<CourseUnitDataList>> {
            public C42132a() {
            }
        }

        public a(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public DataModel<CourseUnitDataList> mo25639c(String json) throws IOException {
            if (!C0117a.m582d(json)) {
                return (DataModel) C40262a.m163449b(json, new C42132a().m2969g());
            }
            return null;
        }
    }

    /* renamed from: b */
    public LiveData<C32518b<DataModel<CourseUnitDataList>>> m83870b(final BaseActivity activity) {
        return ((InterfaceC37478d) new C33346i().m135176k(new a(activity, new InterfaceC22118e() { // from class: com.chaoxing.mobile.resource.persistence.a
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f78118a.m83870b(activity);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154100P();
    }
}
