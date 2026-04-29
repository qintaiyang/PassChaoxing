package p394x6;

import android.text.TextUtils;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aicore.xuegong.model.Data;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p404y6.C7824b;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6808f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7759a {

    /* renamed from: e */
    public static volatile C7759a f23818e;

    /* renamed from: a */
    public final List<b> f23819a = new CopyOnWriteArrayList();

    /* renamed from: b */
    public final Map<String, List<StudentAffairsRobot>> f23820b = new ConcurrentHashMap();

    /* renamed from: c */
    public String f23821c;

    /* renamed from: d */
    public InterfaceC6804d<AiDataModel<Data<List<StudentAffairsRobot>>>> f23822d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x6.a$a */
    public class a implements InterfaceC6808f<AiDataModel<Data<List<StudentAffairsRobot>>>> {

        /* renamed from: a */
        public final /* synthetic */ String f23823a;

        public a(final String val$fid) {
            this.f23823a = val$fid;
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: a */
        public void mo1968a(InterfaceC6804d<AiDataModel<Data<List<StudentAffairsRobot>>>> call, Throwable t9) {
            C7759a.this.m25414m(this.f23823a);
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: b */
        public void mo1969b(InterfaceC6804d<AiDataModel<Data<List<StudentAffairsRobot>>>> call, C6807e0<AiDataModel<Data<List<StudentAffairsRobot>>>> response) {
            if (!response.m22286g() || response.m22282a() == null || response.m22282a().getResult() != 1) {
                C7759a.this.m25414m(this.f23823a);
            } else {
                C7759a.this.m25412k(this.f23823a, response.m22282a().getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x6.a$b */
    public interface b {
        /* renamed from: a */
        void mo17590a(String fid, List<StudentAffairsRobot> robots, boolean isDataChanged);
    }

    /* renamed from: f */
    public static C7759a m25404f() {
        if (f23818e == null) {
            synchronized (C7759a.class) {
                try {
                    if (f23818e == null) {
                        f23818e = new C7759a();
                    }
                } finally {
                }
            }
        }
        return f23818e;
    }

    /* renamed from: c */
    public void m25405c(b callback) {
        if (this.f23819a.contains(callback)) {
            return;
        }
        this.f23819a.add(callback);
    }

    /* renamed from: d */
    public void m25406d() {
        InterfaceC6804d<AiDataModel<Data<List<StudentAffairsRobot>>>> interfaceC6804d = this.f23822d;
        if (interfaceC6804d != null && !interfaceC6804d.isCanceled()) {
            this.f23822d.cancel();
        }
        this.f23822d = null;
    }

    /* renamed from: g */
    public String m25408g() {
        return this.f23821c;
    }

    /* renamed from: h */
    public List<StudentAffairsRobot> m25409h() {
        return m25410i(this.f23821c);
    }

    /* renamed from: k */
    public final void m25412k(String fid, Data<List<StudentAffairsRobot>> data) {
        ArrayList arrayList = new ArrayList();
        List<StudentAffairsRobot> list = data.getList();
        if (list != null && !list.isEmpty()) {
            if (list.size() > 4) {
                list = list.subList(0, 4);
            }
            arrayList.addAll(list);
        }
        boolean zM25413l = m25413l(fid, arrayList);
        if (zM25413l) {
            this.f23820b.put(fid, arrayList);
        }
        m25415n(fid, list, zM25413l);
    }

    /* renamed from: l */
    public final boolean m25413l(String fid, List<StudentAffairsRobot> newList) {
        List<StudentAffairsRobot> list = this.f23820b.get(fid);
        if (list == null) {
            return !newList.isEmpty();
        }
        if (list.size() != newList.size()) {
            return true;
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (!list.get(i9).equals(newList.get(i9))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public final void m25414m(String fid) {
        this.f23820b.remove(fid);
        m25415n(fid, null, false);
    }

    /* renamed from: n */
    public final void m25415n(String fid, List<StudentAffairsRobot> robots, boolean isDataChanged) {
        for (b bVar : this.f23819a) {
            if (bVar != null) {
                bVar.mo17590a(fid, robots, isDataChanged);
            }
        }
    }

    /* renamed from: o */
    public void m25416o(b callback) {
        this.f23819a.remove(callback);
    }

    /* renamed from: e */
    public void m25407e() {
        m25406d();
        this.f23821c = null;
        this.f23820b.clear();
    }

    /* renamed from: i */
    public List<StudentAffairsRobot> m25410i(String fid) {
        if (TextUtils.isEmpty(fid)) {
            return null;
        }
        return this.f23820b.get(fid);
    }

    /* renamed from: j */
    public void m25411j(String fid) {
        m25406d();
        this.f23821c = fid;
        InterfaceC6804d<AiDataModel<Data<List<StudentAffairsRobot>>>> interfaceC6804dM25837a = C7824b.m25837a(fid);
        this.f23822d = interfaceC6804dM25837a;
        interfaceC6804dM25837a.mo22261i(new a(fid));
    }
}
