package com.chaoxing.mobile.course.persistence;

import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.course.bean.CourseInfo;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.schedulers.C34864b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import o40.C38092b;
import p1063wv.C41243d;
import p684jg.InterfaceC35144c;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11585k {

    /* renamed from: a */
    public static C11585k f39683a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.k$a */
    public class a implements InterfaceC34352g0<Resource> {

        /* renamed from: a */
        public final /* synthetic */ d f39684a;

        public a(final d val$callBack) {
            this.f39684a = val$callBack;
        }

        @Override // io.reactivex.InterfaceC34352g0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Resource resource) {
            this.f39684a.mo2912a(resource);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable e11) {
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b d11) {
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.k$b */
    public class b implements InterfaceC34336c0<Resource> {

        /* renamed from: a */
        public final /* synthetic */ String f39686a;

        public b(final String val$keyWords) {
            this.f39686a = val$keyWords;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Resource> emitter) throws Exception {
            List<Resource> listM44559d = C11585k.this.m44559d(this.f39686a);
            if (listM44559d == null || listM44559d.isEmpty()) {
                emitter.onNext(null);
            } else {
                emitter.onNext(listM44559d.get(0));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.k$c */
    public class c extends AbstractC22114a<CourseBaseResponse> {
        public c(LifecycleOwner owner, InterfaceC22118e callback) {
            super(owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.k$d */
    public interface d {
        /* renamed from: a */
        void mo2912a(Resource resource);
    }

    /* renamed from: f */
    public static C11585k m44556f() {
        if (f39683a == null) {
            synchronized (C11585k.class) {
                try {
                    if (f39683a == null) {
                        f39683a = new C11585k();
                    }
                } finally {
                }
            }
        }
        return f39683a;
    }

    /* renamed from: b */
    public LiveData<C32518b<CourseBaseResponse>> m44557b(final LifecycleOwner owner, final String id2, final String cpi, final int state) {
        return ((InterfaceC35144c) new C33346i().m135176k(new c(owner, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.persistence.j
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f39678a.m44557b(owner, id2, cpi, state);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139413L(id2, cpi, state == 1 ? 0 : 1);
    }

    /* renamed from: c */
    public void m44558c(String keyWords, d callBack) {
        AbstractC34882z.create(new b(keyWords)).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new a(callBack));
    }

    /* renamed from: e */
    public LiveData<C32518b<DataModel<CourseInfo>>> m44560e(String courseId, String clazzId) {
        return ((InterfaceC35144c) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139417d(courseId, clazzId, true);
    }

    @Nullable
    /* renamed from: d */
    public List<Resource> m44559d(String keyWords) {
        String str;
        List<Resource> listM83264C = C21097f.m83252H().m83264C();
        ArrayList arrayList = new ArrayList();
        for (Resource resource : listM83264C) {
            if (!C26117w.m106852d(keyWords, keyWords)) {
                return null;
            }
            Object objM82675A = ResourceClassBridge.m82675A(resource);
            if (objM82675A instanceof Course) {
                str = ((Course) objM82675A).name;
            } else if (objM82675A instanceof Clazz) {
                str = ((Clazz) objM82675A).course.name;
            } else {
                continue;
            }
            StringBuilder sb2 = new StringBuilder("");
            if (!C26117w.m106865q(str)) {
                sb2.append(str);
            }
            String string = sb2.toString();
            if (C26117w.m106865q(string)) {
                if (!C26117w.m106852d(keyWords, keyWords)) {
                    return null;
                }
            } else if (string.toUpperCase().contains(keyWords.toUpperCase())) {
                arrayList.add(resource);
            }
        }
        return arrayList;
    }
}
