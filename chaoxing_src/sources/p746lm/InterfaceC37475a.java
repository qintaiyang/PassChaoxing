package p746lm;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.account.CheckPhoneResult;
import com.chaoxing.mobile.study.api.Data;
import com.chaoxing.mobile.study.bean.LoginConfig;
import de.C32518b;
import t80.InterfaceC40242f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lm.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC37475a {

    /* renamed from: a */
    public static final String f138360a = "https://learn.chaoxing.com/";

    @InterfaceC40242f("apis/service/loginConfig")
    /* renamed from: a */
    LiveData<C32518b<DataModel<LoginConfig>>> m154030a();

    @InterfaceC40242f("secVerifyLogin/getSecVerifyConfig")
    /* renamed from: b */
    LiveData<C32518b<DataModel<LoginConfig>>> m154031b();

    @InterfaceC40242f("flashLogin/getFlashLoginConfig")
    /* renamed from: c */
    LiveData<C32518b<DataModel<LoginConfig>>> m154032c();

    @InterfaceC40242f("apis/service/userRights")
    /* renamed from: d */
    LiveData<C32518b<Data<CheckPhoneResult>>> m154033d();
}
