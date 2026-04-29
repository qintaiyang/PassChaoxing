package p890qm;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.home.education.bean.Education;
import com.chaoxing.mobile.study.home.education.bean.EducationStage;
import com.fanzhou.loader.Data1;
import de.C32518b;
import java.util.List;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qm.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC39300a {

    /* renamed from: a */
    public static final String f142959a = "https://appswh.chaoxing.com/";

    @InterfaceC40242f("apis/education/getEducation")
    /* renamed from: a */
    LiveData<C32518b<DataModel<Education>>> m160000a(@InterfaceC40256t("puid") String puid);

    @InterfaceC40251o("apis/education/setEducation")
    @InterfaceC40241e
    /* renamed from: b */
    LiveData<C32518b<DataModel<Education>>> m160001b(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("educationid") String educationid);

    @InterfaceC40242f("apis/education/getEducationKeyMap")
    /* renamed from: c */
    LiveData<C32518b<Data1<List<EducationStage>>>> m160002c();
}
