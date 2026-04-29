package p1160zk;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.personalinfo.dynamic.module.Subject;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoListData;
import de.C32518b;
import java.util.List;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40242f;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC41944a {
    @InterfaceC40242f("apis/data/getDataListByPuid")
    /* renamed from: a */
    InterfaceC39530d<DataModel<VideoListData>> m169826a(@InterfaceC40256t("myPuid") String myPuid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("service/subjectInterface/getSubjectByPuid")
    /* renamed from: b */
    LiveData<C32518b<DataModel<List<Subject>>>> m169827b(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("enc") String enc, @InterfaceC40256t("published") int published, @InterfaceC40256t("start") int start, @InterfaceC40256t("size") int size);

    @InterfaceC40242f("service/subjectInterface/getSubjectByPuid")
    /* renamed from: c */
    InterfaceC39530d<DataModel<List<Subject>>> m169828c(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("enc") String enc, @InterfaceC40256t("published") int published);
}
