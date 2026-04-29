package p748lo;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.home.mainpage2.bean.MicroRecordData;
import de.C32518b;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40255s;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lo.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC37484a {

    /* renamed from: a */
    public static final String f138378a = "https://apps.chaoxing.com/";

    @InterfaceC40251o("apis/recent/delRecord.jspx")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<String>> m154215a(@InterfaceC40239c("cataid") String cataid, @InterfaceC40239c("key") String key);

    @InterfaceC40251o("apis/recent/openCommonUse.jspx")
    @InterfaceC40241e
    /* renamed from: b */
    LiveData<C32518b<String>> m154216b(@InterfaceC40239c("cataid") String cataid, @InterfaceC40239c("key") String key, @InterfaceC40239c("content") String content);

    @InterfaceC40251o("apis/recent/openCommonUse.jspx")
    @InterfaceC40241e
    /* renamed from: c */
    InterfaceC39530d<String> m154217c(@InterfaceC40239c("cataid") String cataid, @InterfaceC40239c("key") String key, @InterfaceC40239c("content") String content);

    @InterfaceC40251o("apis/recent/orderRecord.jspx")
    @InterfaceC40241e
    /* renamed from: d */
    LiveData<C32518b<Boolean>> m154218d(@InterfaceC40239c("channelList") String channelList);

    @InterfaceC40251o("apis/recent/addCommonUse.jspx")
    @InterfaceC40241e
    /* renamed from: e */
    LiveData<C32518b<String>> m154219e(@InterfaceC40239c("cataid") String cataid, @InterfaceC40239c("key") String key, @InterfaceC40239c("content") String content);

    @InterfaceC40251o("apis/recent/batchDelRecords.jspx")
    @InterfaceC40241e
    /* renamed from: f */
    InterfaceC39530d<DataModel<String>> m154220f(@InterfaceC40239c("delList") String delList);

    @InterfaceC40251o("apis/recent/orderRecord.jspx")
    @InterfaceC40241e
    /* renamed from: g */
    InterfaceC39530d<Boolean> m154221g(@InterfaceC40239c("channelList") String channelList);

    @InterfaceC40242f("api/subject/recommend/disinterest/{resourceKey}")
    /* renamed from: h */
    LiveData<C32518b<DataModel<String>>> m154222h(@InterfaceC40255s("resourceKey") String key, @InterfaceC40256t("uid") String puid, @InterfaceC40256t("type") String type, @InterfaceC40256t("sn") String sn2);

    @InterfaceC40251o("apis/recent/delRecord.jspx")
    @InterfaceC40241e
    /* renamed from: i */
    InterfaceC39530d<String> m154223i(@InterfaceC40239c("cataid") String cataid, @InterfaceC40239c("key") String key);

    @InterfaceC40251o("apis/recent/addCommonUse.jspx")
    @InterfaceC40241e
    /* renamed from: j */
    InterfaceC39530d<String> m154224j(@InterfaceC40239c("cataid") String cataid, @InterfaceC40239c("key") String key, @InterfaceC40239c("content") String content, @InterfaceC40239c("top") int top2);

    @InterfaceC40251o("apis/recent/addCommonUse.jspx")
    @InterfaceC40241e
    /* renamed from: k */
    LiveData<C32518b<String>> m154225k(@InterfaceC40239c("cataid") String cataid, @InterfaceC40239c("key") String key, @InterfaceC40239c("content") String content, @InterfaceC40239c("top") int top2);

    @InterfaceC40242f("appInter/getFidApps")
    /* renamed from: l */
    LiveData<C32518b<DataModel<MicroRecordData>>> m154226l(@InterfaceC40256t("fid") String fid, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("enc") String enc, @InterfaceC40256t("dwcode") String dwcode);

    @InterfaceC40251o("apis/recent/addCommonUse.jspx")
    @InterfaceC40241e
    /* renamed from: m */
    InterfaceC39530d<String> m154227m(@InterfaceC40239c("cataid") String cataid, @InterfaceC40239c("key") String key, @InterfaceC40239c("content") String content);

    @InterfaceC40251o("apis/recent/batchAddCommonUse.jspx")
    @InterfaceC40241e
    /* renamed from: n */
    InterfaceC39530d<DataModel<String>> m154228n(@InterfaceC40239c("addList") String addList);

    @InterfaceC40251o("apis/recent/batchDelRecords.jspx")
    @InterfaceC40241e
    /* renamed from: o */
    LiveData<C32518b<DataModel<String>>> m154229o(@InterfaceC40239c("delList") String delList);
}
