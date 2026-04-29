package p783nd;

import androidx.lifecycle.LiveData;
import com.chaoxing.libhtmleditor.bean.CreatePptActiveResponse;
import com.chaoxing.libhtmleditor.bean.EditorUpdateResponse;
import com.chaoxing.mobile.note.dao.C17346r;
import com.chaoxing.mobile.study.api.Data;
import com.fanzhou.p294to.TData;
import de.C32518b;
import java.util.Map;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nd.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC37904a {
    @InterfaceC40251o("apis/draft/uploadNoteDraft")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<TData<String>>> m155901a(@InterfaceC40239c("puid") String str, @InterfaceC40239c("cid") String str2, @InterfaceC40239c("noteCid") String str3, @InterfaceC40239c("notebookCid") String str4, @InterfaceC40239c("title") String str5, @InterfaceC40239c("content") String str6, @InterfaceC40239c("files_url") String str7, @InterfaceC40239c("attachment") String str8, @InterfaceC40239c("rtf_content") String str9, @InterfaceC40239c("isRtf") int i11, @InterfaceC40239c("delete") int i12, @InterfaceC40239c("category") int i13, @InterfaceC40239c("extension") String str10, @InterfaceC40239c(C17346r.f61989K) int i14, @InterfaceC40239c(C17346r.f61987I) String str11, @InterfaceC40239c(C17346r.f61990L) int i15);

    @InterfaceC40251o("widget/teachingPlan/createPPT")
    @InterfaceC40241e
    /* renamed from: b */
    LiveData<C32518b<CreatePptActiveResponse>> m155902b(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f
    /* renamed from: c */
    LiveData<C32518b<String>> m155903c(@InterfaceC40261y String str, @InterfaceC40257u Map<String, String> map);

    @InterfaceC40242f("apis/plugin/getPlugin")
    /* renamed from: d */
    LiveData<C32518b<Data<EditorUpdateResponse>>> m155904d(@InterfaceC40256t("pluginVersion") String str, @InterfaceC40256t("type") int i11);

    @InterfaceC40251o
    @InterfaceC40241e
    /* renamed from: e */
    LiveData<C32518b<String>> m155905e(@InterfaceC40261y String str, @InterfaceC40240d Map<String, String> map);

    @InterfaceC40251o("apis/cooperate/addCooperator")
    @InterfaceC40241e
    /* renamed from: f */
    LiveData<C32518b<TData<String>>> m155906f(@InterfaceC40239c("cid") String str, @InterfaceC40239c("puids") String str2, @InterfaceC40256t("createrPuid") String str3);
}
