package com.chaoxing.mobile.study.home.mainpage2.active.respository;

import androidx.lifecycle.LiveData;
import ax.C2815a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.ActiveListData;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainActiveTab;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainHotGroup;
import com.fanzhou.loader.Data1;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import okhttp3.ResponseBody;
import om.InterfaceC38256a;
import p047bk.C2986a;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.respository.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22417a {

    /* renamed from: a */
    public static volatile C22417a f82657a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.respository.a$a */
    public class a extends AbstractC33340c<DataModel<ActiveListData>> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public DataModel<ActiveListData> mo879a(ResponseBody responseBody) throws IOException {
            return C22417a.this.m89402i(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.respository.a$b */
    public class b extends C2815a<DataModel<ActiveListData>> {
        public b() {
        }
    }

    /* renamed from: b */
    public static C22417a m89395b() {
        if (f82657a == null) {
            synchronized (C22417a.class) {
                try {
                    if (f82657a == null) {
                        f82657a = new C22417a();
                    }
                } finally {
                }
            }
        }
        return f82657a;
    }

    /* renamed from: c */
    public LiveData<C32518b<Data1<ActiveListData>>> m89396c(String puid, String cataid, int pageSize, long lastValue) {
        HashMap map = new HashMap();
        map.put("puid", puid);
        map.put("cataid", cataid);
        map.put("pageSize", pageSize + "");
        if (lastValue != 0) {
            map.put("lastValue", lastValue + "");
        }
        return ((InterfaceC38256a) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157976w(map);
    }

    /* renamed from: d */
    public LiveData<C32518b<Data1<List<MainActiveTab>>>> m89397d(String puid) {
        return ((InterfaceC38256a) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157955b(puid);
    }

    /* renamed from: e */
    public LiveData<C32518b<DataModel<ActiveListData>>> m89398e(String puid, String labelId, int pageSize, long lastValue) {
        HashMap map = new HashMap();
        map.put("puid", puid);
        map.put("labelid", labelId);
        map.put("pageSize", pageSize + "");
        map.put("ignoreField", "extendParam");
        if (lastValue >= 0) {
            map.put("lastValue", lastValue + "");
        }
        return ((InterfaceC38256a) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157975v(map);
    }

    /* renamed from: f */
    public LiveData<C32518b<DataModel<ActiveListData>>> m89399f(String puid, String cataid, int pageSize, long lastValue) {
        HashMap map = new HashMap();
        map.put("puid", puid);
        map.put("cataid", cataid);
        map.put("pageSize", pageSize + "");
        map.put("ignoreField", "extendParam");
        if (lastValue >= 0) {
            map.put("lastValue", lastValue + "");
        }
        return ((InterfaceC38256a) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125887b, "https://appswh.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157978y(map);
    }

    /* renamed from: g */
    public LiveData<C32518b<DataModel<List<String>>>> m89400g(String puid, List<String> uuidList) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = uuidList.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(",");
        }
        String string = sb2.toString();
        if (string.endsWith(",")) {
            string = string.substring(0, string.length() - 1);
        }
        return ((InterfaceC38256a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC38256a.class)).m157963j(puid, string);
    }

    /* renamed from: h */
    public LiveData<C32518b<DataModel<List<MainActiveTab>>>> m89401h(String cataid, String puid) {
        return ((InterfaceC38256a) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157977x(cataid, puid);
    }

    /* renamed from: j */
    public final void m89403j(List<Resource> resourceList) throws Exception {
        if (resourceList == null || resourceList.isEmpty()) {
            return;
        }
        List<Group> listM53112F = GroupManager.m53092I(C8104e.m30969l().m30979m()).m53112F();
        for (Resource resource : resourceList) {
            if (resource.getContents() instanceof MainHotGroup) {
                MainHotGroup mainHotGroup = (MainHotGroup) resource.getContents();
                mainHotGroup.setJoinState(0);
                Iterator<Group> it = listM53112F.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Objects.equals(it.next().getBbsid(), mainHotGroup.getBbsid())) {
                            mainHotGroup.setJoinState(1);
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
    }

    /* renamed from: i */
    public final DataModel<ActiveListData> m89402i(String json) {
        Topic topic;
        DataModel<ActiveListData> dataModel = (DataModel) C41243d.m166798a().m107936s(json, new b().m2969g());
        if (dataModel.getData() != null && dataModel.getData().getList() != null) {
            List<Resource> list = dataModel.getData().getList();
            Iterator<Resource> it = list.iterator();
            while (it.hasNext()) {
                Resource next = it.next();
                if (Objects.equals(next.getCataid(), "100000013") && C33960f.m137137m(next.getContent())) {
                    MainHotGroup mainHotGroup = (MainHotGroup) C41243d.m166798a().m107935r(next.getContent(), MainHotGroup.class);
                    if (mainHotGroup == null) {
                        it.remove();
                    } else {
                        if (mainHotGroup.getMostPraiseList() != null && !mainHotGroup.getMostPraiseList().isEmpty()) {
                            topic = mainHotGroup.getMostPraiseList().get(0);
                        } else if (mainHotGroup.getEssenceList() != null && !mainHotGroup.getEssenceList().isEmpty()) {
                            topic = mainHotGroup.getEssenceList().get(0);
                        } else if (C33960f.m137137m(mainHotGroup.getLastUpdateTopic())) {
                            try {
                                topic = (Topic) C41243d.m166798a().m107935r(mainHotGroup.getLastUpdateTopic(), Topic.class);
                            } catch (Exception unused) {
                            }
                        } else {
                            topic = null;
                        }
                        if (topic == null) {
                            it.remove();
                        } else {
                            mainHotGroup.setShowHotTopic(topic);
                            next.setContents(mainHotGroup);
                        }
                    }
                }
            }
            try {
                m89403j(list);
            } catch (Exception unused2) {
            }
        }
        return dataModel;
    }
}
