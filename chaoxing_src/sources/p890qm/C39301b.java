package p890qm;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.home.education.bean.Education;
import com.chaoxing.mobile.study.home.education.bean.EducationStage;
import com.fanzhou.loader.Data1;
import de.C32518b;
import de.C32535s;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qm.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39301b {

    /* renamed from: a */
    public static volatile C39301b f142960a;

    /* renamed from: a */
    public static C39301b m160003a() {
        if (f142960a == null) {
            synchronized (C39301b.class) {
                try {
                    if (f142960a == null) {
                        f142960a = new C39301b();
                    }
                } finally {
                }
            }
        }
        return f142960a;
    }

    /* renamed from: b */
    public LiveData<C32518b<DataModel<Education>>> m160004b(String puid) {
        return ((InterfaceC39300a) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC39300a.class)).m160000a(puid);
    }

    /* renamed from: c */
    public LiveData<C32518b<Data1<List<EducationStage>>>> m160005c() {
        return ((InterfaceC39300a) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC39300a.class)).m160002c();
    }

    /* renamed from: d */
    public LiveData<C32518b<DataModel<Education>>> m160006d(String puid, String educationid) {
        return ((InterfaceC39300a) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC39300a.class)).m160001b(puid, educationid);
    }
}
