package p1167zs;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.study.settings.FaceCollectionStatus;
import de.C32518b;
import de.C32535s;
import ie.C33964j;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zs.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41981f {
    /* renamed from: a */
    public LiveData<C32518b<ResponseResult<UnitAccountData>>> m170014a(String puid) throws NoSuchAlgorithmException {
        return ((InterfaceC41976a) C32535s.m132434f("https://passport2.chaoxing.com/").m160426g(InterfaceC41976a.class)).m170010b(puid, C33964j.m137169c(puid + "uWwjeEKsri"), 1, 1);
    }

    /* renamed from: c */
    public LiveData<C32518b<DataModel<String>>> m170016c(HashMap<String, String> map) {
        return ((InterfaceC41976a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC41976a.class)).m170009a(map);
    }

    /* renamed from: d */
    public LiveData<C32518b<DataModel<String>>> m170017d(String configJson) {
        return ((InterfaceC41976a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41976a.class)).m170012d(configJson);
    }

    /* renamed from: b */
    public LiveData<C32518b<FaceCollectionStatus>> m170015b() {
        return ((InterfaceC41976a) C32535s.m132430b().m135168c("https://mooc1-api.chaoxing.com/").m160426g(InterfaceC41976a.class)).m170011c();
    }
}
