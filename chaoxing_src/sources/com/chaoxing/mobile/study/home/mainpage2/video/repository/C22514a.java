package com.chaoxing.mobile.study.home.mainpage2.video.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ax.C2815a;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.PraiseData;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoLabelData;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoListData;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.ResponseBody;
import p1063wv.C41243d;
import p1119yd.C41628a;
import p891qn.InterfaceC39302a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.repository.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22514a {

    /* renamed from: a */
    public static volatile C22514a f83054a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.repository.a$a */
    public class a extends C2815a<DataModel<VideoItem>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.repository.a$b */
    public class b extends C2815a<AttVideo> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.repository.a$c */
    public class c implements InterfaceC39534f<DataModel<VideoListData>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f83055a;

        public c(final MutableLiveData val$videoLiveData) {
            this.f83055a = val$videoLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<DataModel<VideoListData>> call, Throwable t11) {
            DataModel dataModel = new DataModel();
            dataModel.setErrorMsg(C41628a.m168537a(t11));
            this.f83055a.postValue(dataModel);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<DataModel<VideoListData>> call, C39533e0<DataModel<VideoListData>> response) {
            if (response.m160417g()) {
                this.f83055a.postValue(response.m160413a());
            } else {
                this.f83055a.postValue(new DataModel());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.repository.a$d */
    public class d extends AbstractC33340c<DataModel<VideoListData>> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public DataModel<VideoListData> mo879a(ResponseBody responseBody) throws IOException {
            return C22514a.m89908k(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.repository.a$e */
    public class e implements InterfaceC39534f<DataModel<VideoListData>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f83058a;

        public e(final MutableLiveData val$videoLiveData) {
            this.f83058a = val$videoLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<DataModel<VideoListData>> call, Throwable t11) {
            DataModel dataModel = new DataModel();
            dataModel.setErrorMsg(C41628a.m168537a(t11));
            this.f83058a.postValue(dataModel);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<DataModel<VideoListData>> call, C39533e0<DataModel<VideoListData>> response) {
            if (response.m160417g()) {
                this.f83058a.postValue(response.m160413a());
            } else {
                this.f83058a.postValue(new DataModel());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.repository.a$f */
    public class f extends AbstractC33340c<DataModel<VideoListData>> {
        public f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public DataModel<VideoListData> mo879a(ResponseBody responseBody) throws IOException {
            return C22514a.m89908k(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.repository.a$g */
    public class g extends C2815a<DataModel<VideoListData>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.repository.a$h */
    public class h extends C2815a<AttVideo> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.repository.a$i */
    public class i implements InterfaceC39534f<DataModel<VideoListData>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f83061a;

        public i(final MutableLiveData val$videoLiveData) {
            this.f83061a = val$videoLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<DataModel<VideoListData>> call, Throwable t11) {
            DataModel dataModel = new DataModel();
            dataModel.setErrorMsg(C41628a.m168537a(t11));
            this.f83061a.postValue(dataModel);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<DataModel<VideoListData>> call, C39533e0<DataModel<VideoListData>> response) {
            if (response.m160417g()) {
                this.f83061a.postValue(response.m160413a());
            } else {
                this.f83061a.postValue(new DataModel());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.repository.a$j */
    public class j extends AbstractC33340c<DataModel<VideoListData>> {
        public j() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public DataModel<VideoListData> mo879a(ResponseBody responseBody) throws IOException {
            return C22514a.m89908k(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.repository.a$k */
    public class k extends AbstractC33340c<DataModel<VideoItem>> {
        public k() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public DataModel<VideoItem> mo879a(ResponseBody responseBody) throws IOException {
            return C22514a.m89907j(responseBody.string());
        }
    }

    /* renamed from: d */
    public static C22514a m89906d() {
        if (f83054a == null) {
            synchronized (C22514a.class) {
                try {
                    if (f83054a == null) {
                        f83054a = new C22514a();
                    }
                } finally {
                }
            }
        }
        return f83054a;
    }

    /* renamed from: c */
    public LiveData<C32518b<DataModel<PraiseData>>> m89909c(String puid, String uuid) {
        return ((InterfaceC39302a) C32535s.m132434f("https://lcyd.chaoxing.com/").m160426g(InterfaceC39302a.class)).m160013g(puid, uuid);
    }

    /* renamed from: e */
    public LiveData<C32518b<DataModel<VideoItem>>> m89910e(String puid, String bbsid, String uuid) {
        return ((InterfaceC39302a) new C33346i().m135176k(new k()).m135169d(C32535s.a.f125887b, "https://lcyd.chaoxing.com/").m160426g(InterfaceC39302a.class)).m160007a(puid, bbsid, uuid);
    }

    /* renamed from: f */
    public LiveData<DataModel<VideoListData>> m89911f(String myPuid, String otherPuid, int type, int pageSize, long lastValue) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        HashMap map = new HashMap();
        map.put("myPuid", myPuid);
        map.put("puid", otherPuid);
        map.put("type", String.valueOf(type));
        map.put("pageSize", String.valueOf(pageSize));
        if (lastValue != 0) {
            map.put("lastValue", String.valueOf(lastValue));
        }
        ((InterfaceC39302a) new C33346i().m135176k(new f()).m135169d(C32535s.a.f125887b, "https://lcyd.chaoxing.com/").m160426g(InterfaceC39302a.class)).m160008b(map).mo160392i(new e(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: g */
    public LiveData<DataModel<VideoListData>> m89912g(String puid, String bbsid, String labelUuid, int type, int pageSize, long lastValue) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        HashMap map = new HashMap();
        map.put("puid", puid);
        map.put("bbsid", bbsid);
        if (!"-1".equals(labelUuid)) {
            map.put("labelUuid", labelUuid);
        }
        map.put("type", String.valueOf(type));
        map.put("pageSize", String.valueOf(pageSize));
        if (lastValue != 0) {
            map.put("lastValue", String.valueOf(lastValue));
        }
        ((InterfaceC39302a) new C33346i().m135176k(new d()).m135169d(C32535s.a.f125887b, "https://lcyd.chaoxing.com/").m160426g(InterfaceC39302a.class)).m160009c(map).mo160392i(new c(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: h */
    public LiveData<DataModel<VideoListData>> m89913h(String puid, String bbsid, int type, int pageSize, long lastValue) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        HashMap map = new HashMap();
        map.put("puid", puid);
        map.put("bbsid", bbsid);
        map.put("type", String.valueOf(type));
        map.put("pageSize", String.valueOf(pageSize));
        if (lastValue != 0) {
            map.put("lastValue", String.valueOf(lastValue));
        }
        ((InterfaceC39302a) new C33346i().m135176k(new j()).m135169d(C32535s.a.f125887b, "https://lcyd.chaoxing.com/").m160426g(InterfaceC39302a.class)).m160011e(map).mo160392i(new i(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: i */
    public LiveData<C32518b<DataModel<VideoLabelData>>> m89914i(String puid, String bbsid, int usersort, int getChild) {
        return ((InterfaceC39302a) C32535s.m132434f("https://lcyd.chaoxing.com/").m160426g(InterfaceC39302a.class)).m160015i(puid, bbsid, usersort, getChild);
    }

    /* renamed from: l */
    public LiveData<C32518b<DataModel<PraiseData>>> m89915l(String puid, String uuid) {
        return ((InterfaceC39302a) C32535s.m132434f("https://lcyd.chaoxing.com/").m160426g(InterfaceC39302a.class)).m160012f(puid, uuid);
    }

    /* renamed from: m */
    public LiveData<C32518b<DataModel>> m89916m(String puid, String bbsid, String uuids) {
        return ((InterfaceC39302a) C32535s.m132434f("https://lcyd.chaoxing.com/").m160426g(InterfaceC39302a.class)).m160014h(puid, bbsid, uuids);
    }

    /* renamed from: n */
    public LiveData<C32518b<String>> m89917n(String puid, String uuid, int type, int addHistory) {
        return ((InterfaceC39302a) C32535s.m132434f("https://lcyd.chaoxing.com/").m160426g(InterfaceC39302a.class)).m160010d(puid, uuid, type, addHistory);
    }

    /* renamed from: j */
    public static DataModel<VideoItem> m89907j(String json) {
        try {
            DataModel<VideoItem> dataModel = (DataModel) C41243d.m166798a().m107936s(json, new a().m2969g());
            if (dataModel != null && dataModel.getResult() == 1 && dataModel.getData() != null) {
                VideoItem data = dataModel.getData();
                data.setAttVideoInfo((AttVideo) C41243d.m166798a().m107936s(data.getContent(), new b().m2969g()));
            }
            return dataModel;
        } catch (Throwable th2) {
            DataModel<VideoItem> dataModel2 = new DataModel<>();
            dataModel2.setErrorMsg(C41628a.m168537a(th2));
            return dataModel2;
        }
    }

    /* renamed from: k */
    public static DataModel<VideoListData> m89908k(String json) {
        try {
            DataModel<VideoListData> dataModel = (DataModel) C41243d.m166798a().m107936s(json, new g().m2969g());
            if (dataModel != null && dataModel.getResult() == 1 && dataModel.getData() != null && dataModel.getData().getList() != null) {
                for (VideoItem videoItem : dataModel.getData().getList()) {
                    if (videoItem.getIsBanner() != 1 && C33960f.m137137m(videoItem.getContent())) {
                        videoItem.setAttVideoInfo((AttVideo) C41243d.m166798a().m107936s(videoItem.getContent(), new h().m2969g()));
                    }
                }
            }
            return dataModel;
        } catch (Throwable th2) {
            DataModel<VideoListData> dataModel2 = new DataModel<>();
            dataModel2.setErrorMsg(C41628a.m168537a(th2));
            return dataModel2;
        }
    }
}
