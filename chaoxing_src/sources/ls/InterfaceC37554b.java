package ls;

import androidx.lifecycle.LiveData;
import bf.C2970w;
import com.chaoxing.dao.care.SpecialCareInfo;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.bean.ResponseCareUserBean;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.p294to.TList;
import com.fanzhou.p294to.TMsgList2;
import de.C32518b;
import java.util.Map;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ls.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC37554b {
    @InterfaceC40251o("apis/other/getPickConfig")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<String>> m154421a(@InterfaceC40239c("appids") String appids, @InterfaceC40239c("fid") String fid, @InterfaceC40239c("fids") String fids);

    @InterfaceC40242f("apis/fans/checkFans")
    /* renamed from: b */
    LiveData<C32518b<TData<ResponseCareUserBean>>> m154422b(@InterfaceC40256t(C2970w.f3128i) String myTuid, @InterfaceC40256t("ftuid") String ftuid);

    @InterfaceC40242f("apis/fans/getFansList")
    /* renamed from: c */
    LiveData<C32518b<TDataList<SpecialCareInfo>>> m154423c(@InterfaceC40256t(C2970w.f3128i) String tuid, @InterfaceC40256t("lastValue") String lastValue);

    @InterfaceC40251o("apis/roster/searchRosterUser4Client")
    @InterfaceC40241e
    /* renamed from: d */
    InterfaceC39530d<TMsgList2<TList<ContactPersonInfo>>> m154424d(@InterfaceC40240d Map<String, String> hashMap);

    @InterfaceC40251o("apis/roster/getUserUnitList")
    @InterfaceC40241e
    /* renamed from: e */
    LiveData<C32518b<TDataListNew<MultipleUnitsInfo>>> m154425e(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("type") String type);

    @InterfaceC40242f("apis/fans/editFans")
    /* renamed from: f */
    LiveData<C32518b<TData<String>>> m154426f(@InterfaceC40256t(C2970w.f3128i) String myTuid, @InterfaceC40256t("ftuid") String ftuid, @InterfaceC40256t("type") int type);
}
