package p891qn;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.PraiseData;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoLabelData;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoListData;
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
/* renamed from: qn.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC39302a {

    /* renamed from: a */
    public static final String f142961a = "https://lcyd.chaoxing.com/";

    @InterfaceC40242f("apis/data/getOneData")
    /* renamed from: a */
    LiveData<C32518b<DataModel<VideoItem>>> m160007a(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("uuid") String uuid);

    @InterfaceC40251o("/apis/data/getDataListByPuid")
    @InterfaceC40241e
    /* renamed from: b */
    InterfaceC39530d<DataModel<VideoListData>> m160008b(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40251o("apis/data/getDataList")
    @InterfaceC40241e
    /* renamed from: c */
    InterfaceC39530d<DataModel<VideoListData>> m160009c(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40251o("apis/tong/addUsage")
    @InterfaceC40241e
    /* renamed from: d */
    LiveData<C32518b<String>> m160010d(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuid") String uuid, @InterfaceC40239c("type") int type, @InterfaceC40239c("addHistory") int addHistory);

    @InterfaceC40251o("apis/data/getMyPlayHistoryList")
    @InterfaceC40241e
    /* renamed from: e */
    InterfaceC39530d<DataModel<VideoListData>> m160011e(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40251o("apis/praise/addPraise")
    @InterfaceC40241e
    /* renamed from: f */
    LiveData<C32518b<DataModel<PraiseData>>> m160012f(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuid") String uuid);

    @InterfaceC40251o("apis/praise/cancelPraise")
    @InterfaceC40241e
    /* renamed from: g */
    LiveData<C32518b<DataModel<PraiseData>>> m160013g(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuid") String uuid);

    @InterfaceC40251o("apis/label/labelSortByPerson")
    @InterfaceC40241e
    /* renamed from: h */
    LiveData<C32518b<DataModel>> m160014h(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("bbsid") String bbsid, @InterfaceC40239c("uuids") String uuids);

    @InterfaceC40242f("apis/label/getLabelList")
    /* renamed from: i */
    LiveData<C32518b<DataModel<VideoLabelData>>> m160015i(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("usersort") int usersort, @InterfaceC40256t("getChild") int getChild);
}
