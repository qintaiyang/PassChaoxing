package p743lh;

import androidx.lifecycle.LiveData;
import com.chaoxing.facedetection.sensetime.bean.SenseLiveResult;
import com.chaoxing.facedetection.sensetime.bean.SenseSession;
import com.chaoxing.library.data.DataModel;
import java.util.Map;
import p678j9.C35109t;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40251o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lh.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC37460a {

    /* renamed from: a */
    public static final String f138304a = "https://mooc1-api.chaoxing.com/";

    @InterfaceC40251o("idaas-ans/app/v1/liveness/session-result")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C35109t<DataModel<SenseLiveResult>>> m153926a(@InterfaceC40239c("session_id") String sessionId);

    @InterfaceC40251o("idaas-ans/app/v1/liveness/create-session")
    @InterfaceC40241e
    /* renamed from: b */
    LiveData<C35109t<DataModel<SenseSession>>> m153927b(@InterfaceC40240d Map<String, String> params);
}
