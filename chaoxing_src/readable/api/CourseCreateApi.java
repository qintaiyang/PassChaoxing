package p745ll;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.bean.SubjectList;
import com.chaoxing.mobile.resource.bean.SubjectResponse;
import com.chaoxing.mobile.resource.bean.SubjectResponse2;
import com.fanzhou.p294to.TDataList;
import de.C32518b;
import okhttp3.MultipartBody;
import t80.InterfaceC40237a;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ll.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC37474b {

    /* renamed from: a */
    public static final String f138356a = "https://mooc1-api.chaoxing.com/";

    /* renamed from: b */
    public static final String f138357b = "https://yz4.chaoxing.com/";

    /* renamed from: c */
    public static final String f138358c = "https://apps.chaoxing.com/";

    /* renamed from: d */
    public static final String f138359d = "https://mooc1-api.chaoxing.com/gas/course?id=%s&fields=id,name,mappingcourseid,imageurl,teacherfactor,unfinishedJobcount,jobcount,state,knowledge.fields(id,name,indexOrder,parentnodeid,status,layer,label,card.fields(id,title,cardorder,knowledgeid))&view=json";

    @InterfaceC40251o("phone/uploadfile")
    /* renamed from: a */
    LiveData<C32518b<String>> m154018a(@InterfaceC40237a MultipartBody params);

    @InterfaceC40251o("edit/phone/insertnewchapter")
    /* renamed from: b */
    LiveData<C32518b<String>> m154019b(@InterfaceC40237a MultipartBody params);

    @InterfaceC40251o("phone/data/import-ztchapter-zt")
    /* renamed from: c */
    LiveData<C32518b<SubjectResponse2>> m154020c(@InterfaceC40237a MultipartBody params);

    @InterfaceC40242f("apis/log/getUserOperLogSection.jspx")
    /* renamed from: d */
    LiveData<C32518b<String>> m154021d(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("key") String key, @InterfaceC40256t("cataid") String cataid);

    @InterfaceC40251o("phone/coursecontroller/createbynote")
    /* renamed from: e */
    LiveData<C32518b<SubjectResponse<Resource>>> m154022e(@InterfaceC40237a MultipartBody params);

    @InterfaceC40251o("phone/coursecontroller/create")
    /* renamed from: f */
    LiveData<C32518b<SubjectResponse<Resource>>> m154023f(@InterfaceC40237a MultipartBody params);

    @InterfaceC40251o("phone/edit/sortchapter")
    /* renamed from: g */
    LiveData<C32518b<SubjectResponse>> m154024g(@InterfaceC40237a MultipartBody params);

    @InterfaceC40251o("selfBuiltProject/addOrUpdateFolder")
    /* renamed from: h */
    LiveData<C32518b<SubjectResponse>> m154025h(@InterfaceC40237a MultipartBody params);

    @InterfaceC40242f("edit/deletechapter")
    /* renamed from: i */
    LiveData<C32518b<SubjectResponse>> m154026i(@InterfaceC40256t("courseid") String courseid, @InterfaceC40256t("nodeid") String nodeid);

    @InterfaceC40251o("phone/data/addnoteresource")
    /* renamed from: j */
    LiveData<C32518b<SubjectResponse2>> m154027j(@InterfaceC40237a MultipartBody params);

    @InterfaceC40242f("apis/note_note/getNoteList2")
    /* renamed from: k */
    LiveData<C32518b<TDataList<NoteInfo>>> m154028k(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("notebookCid") String notebookCid);

    @InterfaceC40242f
    /* renamed from: l */
    LiveData<C32518b<SubjectList>> m154029l(@InterfaceC40261y String url);
}
