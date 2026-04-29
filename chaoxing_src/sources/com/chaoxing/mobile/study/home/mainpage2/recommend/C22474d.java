package com.chaoxing.mobile.study.home.mainpage2.recommend;

import androidx.lifecycle.LiveData;
import ax.C2815a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.recent.C20734b;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.ImageItem;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendListData;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendNote;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendTopic;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import ie.C33964j;
import io.socket.engineio.client.Socket;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import okhttp3.ResponseBody;
import om.InterfaceC38256a;
import p1063wv.C41243d;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22474d {

    /* renamed from: a */
    public static final String f82863a = "qK`b3XjC";

    /* renamed from: b */
    public static volatile C22474d f82864b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.d$a */
    public class a extends AbstractC33340c<DataModel<RecommendListData>> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public DataModel<RecommendListData> mo879a(ResponseBody responseBody) throws IOException {
            return C22474d.this.m89671i(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.d$b */
    public class b extends C2815a<DataModel<RecommendListData>> {
        public b() {
        }
    }

    /* renamed from: j */
    public static boolean m89664j(List<Resource> list) {
        boolean z11 = false;
        if (list != null && !list.isEmpty()) {
            List<Group> listM53112F = GroupManager.m53092I(C8104e.m30969l().m30979m()).m53112F();
            for (Resource resource : list) {
                if (resource.getContents() instanceof RecommendTopic) {
                    RecommendTopic recommendTopic = (RecommendTopic) resource.getContents();
                    boolean zM89663h = m89663h(listM53112F, recommendTopic.getBbsid());
                    if (recommendTopic.getJoinState() != zM89663h) {
                        z11 = true;
                    }
                    recommendTopic.setJoinState(zM89663h ? 1 : 0);
                }
            }
        }
        return z11;
    }

    /* renamed from: e */
    public static C22474d m89662e() {
        if (f82864b == null) {
            synchronized (C22474d.class) {
                try {
                    if (f82864b == null) {
                        f82864b = new C22474d();
                    }
                } finally {
                }
            }
        }
        return f82864b;
    }

    /* renamed from: k */
    public static boolean m89665k(List<ResourceLog> resourceLogList) {
        if (resourceLogList == null || resourceLogList.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (ResourceLog resourceLog : resourceLogList) {
            if (resourceLog.getResource() != null) {
                arrayList.add(resourceLog.getResource());
            }
        }
        return m89664j(arrayList);
    }

    /* renamed from: d */
    public final List<ImageItem> m89668d(List<String> imageList, List<Attachment> attList) {
        ArrayList arrayList = new ArrayList();
        if (attList != null && !attList.isEmpty()) {
            Iterator<Attachment> it = attList.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 29) {
                    if (next.getAtt_video() != null) {
                        arrayList.add(ImageItem.newVideo(next.getAtt_video().getCoverUrl(), next));
                    }
                    it.remove();
                }
            }
        }
        if (imageList != null) {
            Iterator<String> it2 = imageList.iterator();
            while (it2.hasNext()) {
                arrayList.add(ImageItem.newImage(it2.next()));
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public final String[] m89669f(List<Attachment> attList, int atSourceType) {
        if (attList == null || attList.isEmpty()) {
            return null;
        }
        Attachment attachment = attList.get(0);
        return attachment.getAttachmentType() == 25 ? atSourceType == 1 ? C20734b.m82038d() : atSourceType == 2 ? C20734b.m82040f() : C20734b.m82039e(attachment) : C20734b.m82039e(attachment);
    }

    /* renamed from: h */
    public static boolean m89663h(List<Group> groupList, String bbsid) {
        Iterator<Group> it = groupList.iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().getBbsid(), bbsid)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public LiveData<C32518b<String>> m89666b(String rid) throws NoSuchAlgorithmException {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return ((InterfaceC38256a) C32535s.m132431c("https://data-xxt.aichaoxing.com/").m160426g(InterfaceC38256a.class)).m157951E(puid, "-999", rid, C33964j.m137169c(rid + "-999" + puid + "qK`b3XjC"));
    }

    /* renamed from: c */
    public InterfaceC39530d<String> m89667c(String rids) throws NoSuchAlgorithmException {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return ((InterfaceC38256a) C32535s.m132431c("https://data-xxt.aichaoxing.com/").m160426g(InterfaceC38256a.class)).m157966m(puid, "-999", rids, C33964j.m137169c(rids + "-999" + puid + "qK`b3XjC"));
    }

    /* renamed from: g */
    public LiveData<C32518b<DataModel<RecommendListData>>> m89670g(String lastValue, int flush, int top2) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap map = new HashMap();
        map.put("puid", puid);
        map.put("pageSize", "20");
        map.put("ignoreField", "extendParam");
        if (lastValue != null) {
            map.put("lastValue", lastValue);
        }
        map.put("tag", "1");
        map.put(Socket.EVENT_FLUSH, flush + "");
        map.put("top", top2 + "");
        return ((InterfaceC38256a) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125887b, "https://appswh.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157948B(map);
    }

    /* renamed from: i */
    public final DataModel<RecommendListData> m89671i(String json) {
        DataModel<RecommendListData> dataModel = (DataModel) C41243d.m166798a().m107936s(json, new b().m2969g());
        RecommendListData data = dataModel.getData();
        if (data != null && data.getList() != null) {
            Iterator<Resource> it = dataModel.getData().getList().iterator();
            while (it.hasNext()) {
                Resource next = it.next();
                if (C33960f.m137127c(next.getContent())) {
                    it.remove();
                } else if (Objects.equals(next.getCataid(), "100000020")) {
                    RecommendTopic recommendTopic = (RecommendTopic) C41243d.m166798a().m107935r(next.getContent(), RecommendTopic.class);
                    recommendTopic.setImageItems(m89668d(recommendTopic.getImgs(), recommendTopic.getAttachment()));
                    String[] strArrM89669f = m89669f(recommendTopic.getAttachment(), recommendTopic.getAtSourceType());
                    if (strArrM89669f != null && strArrM89669f.length == 2) {
                        recommendTopic.setAttResCataId(strArrM89669f[0]);
                        recommendTopic.setAttResKey(strArrM89669f[1]);
                    }
                    Group group = new Group();
                    group.setId(recommendTopic.getCircleId());
                    group.setName(recommendTopic.getCircleName());
                    group.setBbsid(recommendTopic.getBbsid());
                    recommendTopic.setGroup(group);
                    next.setContents(recommendTopic);
                } else if (Objects.equals(next.getCataid(), "100000021")) {
                    RecommendNote recommendNote = (RecommendNote) C41243d.m166798a().m107935r(next.getContent(), RecommendNote.class);
                    recommendNote.setImageItems(m89668d(recommendNote.getImgs(), recommendNote.getAttachment()));
                    recommendNote.setwCardNumber(data.getwCardNumber());
                    recommendNote.setwContributorNumber(data.getwContributorNumber());
                    recommendNote.setzCardNumber(data.getzCardNumber());
                    recommendNote.setzContributorNumber(data.getzContributorNumber());
                    String[] strArrM89669f2 = m89669f(recommendNote.getAttachment(), recommendNote.getAtSourceType());
                    if (strArrM89669f2 != null && strArrM89669f2.length == 2) {
                        recommendNote.setAttResCataId(strArrM89669f2[0]);
                        recommendNote.setAttResKey(strArrM89669f2[1]);
                    }
                    next.setContents(recommendNote);
                } else {
                    it.remove();
                }
            }
        }
        return dataModel;
    }
}
