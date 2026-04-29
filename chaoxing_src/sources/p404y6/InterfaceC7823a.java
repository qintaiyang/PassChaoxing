package p404y6;

import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aicore.xuegong.model.Data;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import java.util.List;
import retrofit2.InterfaceC6804d;
import t80.InterfaceC7310f;
import t80.InterfaceC7324t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC7823a {

    /* renamed from: a */
    public static final String f24277a = "https://xbxg.qmx.chaoxing.com/";

    @InterfaceC7310f("pedestal/apis/robot/getRobots")
    /* renamed from: a */
    InterfaceC6804d<AiDataModel<Data<List<StudentAffairsRobot>>>> m25836a(@InterfaceC7324t("fid") String fid);
}
