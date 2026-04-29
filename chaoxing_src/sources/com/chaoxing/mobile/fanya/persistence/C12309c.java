package com.chaoxing.mobile.fanya.persistence;

import ae.C0133a;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.persistence.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12309c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.c$a */
    public class a extends AbstractC22114a<CourseBaseResponse> {
        public a(LifecycleOwner owner, InterfaceC22118e callback) {
            super(owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C0133a.m637b(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.c$b */
    public class b extends AbstractC22114a<CourseBaseResponse> {
        public b(LifecycleOwner owner, InterfaceC22118e callback) {
            super(owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C0133a.m637b(json, CourseBaseResponse.class);
        }
    }

    /* renamed from: c */
    public LiveData<C32518b<CourseBaseResponse>> m47519c(final LifecycleOwner owner, final String groupId, final String courseId, final String classId, final String personId) {
        return ((InterfaceC37478d) new C33346i().m135176k(new b(owner, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.persistence.b
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f42273a.m47519c(owner, groupId, courseId, classId, personId);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154056A0(groupId, personId, classId, courseId);
    }

    /* renamed from: d */
    public LiveData<C32518b<CourseBaseResponse>> m47520d(final LifecycleOwner owner, final String groupId, final String courseId, final String classId, final String personId) {
        return ((InterfaceC37478d) new C33346i().m135176k(new a(owner, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.persistence.a
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f42267a.m47520d(owner, groupId, courseId, classId, personId);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154148h1(groupId, personId, classId, courseId);
    }
}
