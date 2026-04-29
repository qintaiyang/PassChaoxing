package gh;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.exam.bean.FaceData;
import com.fanzhou.loader.Result;
import de.C32518b;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40242f;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gh.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC33358c {

    /* renamed from: a */
    public static final String f127937a = "https://passport2-api.chaoxing.com/";

    @InterfaceC40242f("api/getUserFaceid")
    /* renamed from: a */
    LiveData<C32518b<DataModel<FaceData>>> m135191a(@InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("api/changefaceid")
    /* renamed from: b */
    LiveData<C32518b<Result>> m135192b(@InterfaceC40256t("objectid") String objectid);

    @InterfaceC40242f
    /* renamed from: c */
    InterfaceC39530d<ResponseBody> m135193c(@InterfaceC40261y String url);
}
