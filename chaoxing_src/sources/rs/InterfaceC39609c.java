package rs;

import com.chaoxing.study.screencast.bean.ScreenCastStatusResponseResult;
import de.C32518b;
import java.util.HashMap;
import java.util.Map;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rs.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC39609c {

    /* renamed from: a */
    public static final String f143781a = "https://x.chaoxing.com/";

    /* renamed from: b */
    public static final String f143782b = "https://mobilelearn.chaoxing.com/";

    /* renamed from: c */
    public static final String f143783c = "https://mooc1-api.chaoxing.com/";

    @InterfaceC40251o("apis/toScreen/imMessageToScreen")
    @InterfaceC40241e
    /* renamed from: a */
    InterfaceC39530d<String> m160797a(@InterfaceC40239c("panelid") String str, @InterfaceC40239c("messageType") int i11, @InterfaceC40239c("puid") String str2, @InterfaceC40239c("timeLong") long j11, @InterfaceC40239c("atime") long j12, @InterfaceC40239c("opt") int i12);

    @InterfaceC40251o("apis/toScreen/noteToScreen")
    @InterfaceC40241e
    /* renamed from: b */
    InterfaceC39530d<String> m160798b(@InterfaceC40239c("uuid") String str, @InterfaceC40239c("opt") int i11, @InterfaceC40239c("openInCurrent") int i12);

    @InterfaceC40242f
    /* renamed from: c */
    InterfaceC39530d<String> m160799c(@InterfaceC40261y String str);

    @InterfaceC40242f("apis/toScreen/toScreenSwitchStatus")
    /* renamed from: d */
    InterfaceC39530d<C32518b<ScreenCastStatusResponseResult>> m160800d(@InterfaceC40257u Map<String, Object> map);

    @InterfaceC40242f("apis/choiceClass/choice")
    /* renamed from: e */
    InterfaceC39530d<String> m160801e(@InterfaceC40256t("courseId") String str, @InterfaceC40256t("classId") String str2);

    @InterfaceC40251o("teachPlanToScreen")
    @InterfaceC40241e
    /* renamed from: f */
    InterfaceC39530d<String> m160802f(@InterfaceC40240d HashMap<String, String> map);

    @InterfaceC40251o
    @InterfaceC40241e
    /* renamed from: g */
    InterfaceC39530d<String> m160803g(@InterfaceC40261y String str, @InterfaceC40240d Map<String, Object> map);

    @InterfaceC40251o("apis/toScreen/sendCmdToClient")
    @InterfaceC40241e
    /* renamed from: h */
    InterfaceC39530d<String> m160804h(@InterfaceC40240d Map<String, Object> map);

    @InterfaceC40251o("apis/toScreen/noticeToScreen")
    @InterfaceC40241e
    /* renamed from: i */
    InterfaceC39530d<String> m160805i(@InterfaceC40239c("idCode") String str, @InterfaceC40239c("opt") int i11);

    @InterfaceC40242f
    /* renamed from: j */
    InterfaceC39530d<String> m160806j(@InterfaceC40261y String str);

    @InterfaceC40251o("apis/toScreen/courseCatalogToScreen")
    @InterfaceC40241e
    /* renamed from: k */
    InterfaceC39530d<String> m160807k(@InterfaceC40239c("courseId") String str, @InterfaceC40239c("opt") int i11);

    @InterfaceC40251o("apis/toScreen/topicToScreen")
    @InterfaceC40241e
    /* renamed from: l */
    InterfaceC39530d<String> m160808l(@InterfaceC40239c("uuid") String str, @InterfaceC40239c("topicId") String str2, @InterfaceC40239c("opt") int i11, @InterfaceC40239c("isoUnit") int i12, @InterfaceC40239c("isoFid") String str3);
}
