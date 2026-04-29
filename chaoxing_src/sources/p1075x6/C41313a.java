package p1075x6;

import android.text.TextUtils;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aicore.xuegong.model.Data;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p1112y6.C41584b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41313a {

    /* renamed from: e */
    public static volatile C41313a f150047e;

    /* renamed from: a */
    public final List<b> f150048a = new CopyOnWriteArrayList();

    /* renamed from: b */
    public final Map<String, List<StudentAffairsRobot>> f150049b = new ConcurrentHashMap();

    /* renamed from: c */
    public String f150050c;

    /* renamed from: d */
    public InterfaceC39530d<AiDataModel<Data<List<StudentAffairsRobot>>>> f150051d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x6.a$a */
    public class a implements InterfaceC39534f<AiDataModel<Data<List<StudentAffairsRobot>>>> {

        /* renamed from: a */
        public final /* synthetic */ String f150052a;

        public a(final String val$fid) {
            this.f150052a = val$fid;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<AiDataModel<Data<List<StudentAffairsRobot>>>> call, Throwable t11) {
            C41313a.this.m167157m(this.f150052a);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<AiDataModel<Data<List<StudentAffairsRobot>>>> call, C39533e0<AiDataModel<Data<List<StudentAffairsRobot>>>> response) {
            if (!response.m160417g() || response.m160413a() == null || response.m160413a().getResult() != 1) {
                C41313a.this.m167157m(this.f150052a);
            } else {
                C41313a.this.m167155k(this.f150052a, response.m160413a().getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x6.a$b */
    public interface b {
        /* renamed from: a */
        void mo20849a(String fid, List<StudentAffairsRobot> robots, boolean isDataChanged);
    }

    /* renamed from: f */
    public static C41313a m167147f() {
        if (f150047e == null) {
            synchronized (C41313a.class) {
                try {
                    if (f150047e == null) {
                        f150047e = new C41313a();
                    }
                } finally {
                }
            }
        }
        return f150047e;
    }

    /* renamed from: c */
    public void m167148c(b callback) {
        if (this.f150048a.contains(callback)) {
            return;
        }
        this.f150048a.add(callback);
    }

    /* renamed from: d */
    public void m167149d() {
        InterfaceC39530d<AiDataModel<Data<List<StudentAffairsRobot>>>> interfaceC39530d = this.f150051d;
        if (interfaceC39530d != null && !interfaceC39530d.isCanceled()) {
            this.f150051d.cancel();
        }
        this.f150051d = null;
    }

    /* renamed from: g */
    public String m167151g() {
        return this.f150050c;
    }

    /* renamed from: h */
    public List<StudentAffairsRobot> m167152h() {
        return m167153i(this.f150050c);
    }

    /* renamed from: k */
    public final void m167155k(String fid, Data<List<StudentAffairsRobot>> data) {
        ArrayList arrayList = new ArrayList();
        List<StudentAffairsRobot> list = data.getList();
        if (list != null && !list.isEmpty()) {
            if (list.size() > 4) {
                list = list.subList(0, 4);
            }
            arrayList.addAll(list);
        }
        boolean zM167156l = m167156l(fid, arrayList);
        if (zM167156l) {
            this.f150049b.put(fid, arrayList);
        }
        m167158n(fid, list, zM167156l);
    }

    /* renamed from: l */
    public final boolean m167156l(String fid, List<StudentAffairsRobot> newList) {
        List<StudentAffairsRobot> list = this.f150049b.get(fid);
        if (list == null) {
            return !newList.isEmpty();
        }
        if (list.size() != newList.size()) {
            return true;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (!list.get(i11).equals(newList.get(i11))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public final void m167157m(String fid) {
        this.f150049b.remove(fid);
        m167158n(fid, null, false);
    }

    /* renamed from: n */
    public final void m167158n(String fid, List<StudentAffairsRobot> robots, boolean isDataChanged) {
        for (b bVar : this.f150048a) {
            if (bVar != null) {
                bVar.mo20849a(fid, robots, isDataChanged);
            }
        }
    }

    /* renamed from: o */
    public void m167159o(b callback) {
        this.f150048a.remove(callback);
    }

    /* renamed from: e */
    public void m167150e() {
        m167149d();
        this.f150050c = null;
        this.f150049b.clear();
    }

    /* renamed from: i */
    public List<StudentAffairsRobot> m167153i(String fid) {
        if (TextUtils.isEmpty(fid)) {
            return null;
        }
        return this.f150049b.get(fid);
    }

    /* renamed from: j */
    public void m167154j(String fid) {
        m167149d();
        this.f150050c = fid;
        InterfaceC39530d<AiDataModel<Data<List<StudentAffairsRobot>>>> interfaceC39530dM168421a = C41584b.m168421a(fid);
        this.f150051d = interfaceC39530dM168421a;
        interfaceC39530dM168421a.mo160392i(new a(fid));
    }
}
