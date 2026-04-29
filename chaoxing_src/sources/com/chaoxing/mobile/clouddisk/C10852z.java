package com.chaoxing.mobile.clouddisk;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.SubscribeStatus;
import com.chaoxing.mobile.clouddisk.bean.SubscribeStatusResponse;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p047bk.C2986a;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10852z {

    /* renamed from: a */
    public int f36637a = 20;

    /* renamed from: b */
    public Set<Resource> f36638b = new HashSet();

    /* renamed from: c */
    public MediatorLiveData<List<SubscribeStatus>> f36639c = new MediatorLiveData<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.z$a */
    public class a implements Observer<C32518b<SubscribeStatusResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36640a;

        /* renamed from: b */
        public final /* synthetic */ List f36641b;

        public a(final LiveData val$liveData, final List val$requestResources) {
            this.f36640a = val$liveData;
            this.f36641b = val$requestResources;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SubscribeStatusResponse> apiResponse) {
            if (apiResponse.m132376g()) {
                C10852z.this.f36639c.removeSource(this.f36640a);
                SubscribeStatusResponse subscribeStatusResponse = apiResponse.f125855c;
                if (subscribeStatusResponse != null && subscribeStatusResponse.getResult()) {
                    List<SubscribeStatus> data = apiResponse.f125855c.getData();
                    C10852z.this.m41381d(this.f36641b);
                    if (data != null) {
                        C10852z.this.f36639c.postValue(data);
                        return;
                    } else {
                        C10852z.this.f36639c.postValue(new ArrayList());
                        return;
                    }
                }
                return;
            }
            if (!apiResponse.m132375f() && apiResponse.m132373d()) {
                C10852z.this.f36639c.removeSource(this.f36640a);
                C10852z.this.f36639c.postValue(new ArrayList());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.z$b */
    public class b implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f36643a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f36644b;

        /* renamed from: c */
        public final /* synthetic */ SubscribeStatus f36645c;

        public b(final MediatorLiveData val$cancelSubscribeLiveData, final LiveData val$liveData, final SubscribeStatus val$subscribeStatus) {
            this.f36643a = val$cancelSubscribeLiveData;
            this.f36644b = val$liveData;
            this.f36645c = val$subscribeStatus;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132376g()) {
                this.f36643a.removeSource(this.f36644b);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    this.f36645c.setStatus(false);
                }
                this.f36643a.postValue(this.f36645c);
                return;
            }
            if (!apiResponse.m132375f() && apiResponse.m132373d()) {
                this.f36643a.removeSource(this.f36644b);
                this.f36643a.postValue(this.f36645c);
            }
        }
    }

    /* renamed from: e */
    public LiveData<List<SubscribeStatus>> m41382e(List<Resource> resources) {
        if (C33960f.m137131g(resources)) {
            this.f36639c.postValue(new ArrayList());
            return this.f36639c;
        }
        ArrayList<Resource> arrayList = new ArrayList();
        int size = resources.size();
        int i11 = this.f36637a;
        if (size > i11) {
            arrayList.addAll(resources.subList(0, i11));
            this.f36638b.addAll(resources);
        } else {
            arrayList.addAll(resources);
        }
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        JSONArray jSONArray = new JSONArray();
        for (Resource resource : arrayList) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("resourceId", resource.getKey());
                jSONObject.put("cataId", resource.getCataid());
                jSONArray.put(jSONObject);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        map.put("resourceArray", jSONArray.toString());
        LiveData<C32518b<SubscribeStatusResponse>> liveDataM140536U0 = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140536U0(map);
        this.f36639c.addSource(liveDataM140536U0, new a(liveDataM140536U0, arrayList));
        return this.f36639c;
    }

    /* renamed from: c */
    public LiveData<SubscribeStatus> m41380c(Resource resource) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        SubscribeStatus subscribeStatus = new SubscribeStatus();
        subscribeStatus.setStatus(true);
        subscribeStatus.setCataId(resource.getCataid());
        subscribeStatus.setResourceId(resource.getKey());
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("resourceId", resource.getKey());
        map.put("cataId", resource.getCataid());
        LiveData<C32518b<CloudBaseResponse>> liveDataM140555c1 = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140555c1(map);
        mediatorLiveData.addSource(liveDataM140555c1, new b(mediatorLiveData, liveDataM140555c1, subscribeStatus));
        return mediatorLiveData;
    }

    /* renamed from: d */
    public final void m41381d(List<Resource> requestResources) {
        if (!C33960f.m137131g(this.f36638b)) {
            for (Resource resource : requestResources) {
                Iterator<Resource> it = this.f36638b.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Objects.equals(resource.getKey(), it.next().getKey())) {
                            it.remove();
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f36638b);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i11 = this.f36637a;
        if (size > i11) {
            arrayList2.addAll(arrayList.subList(0, i11));
        } else {
            arrayList2.addAll(arrayList);
        }
        if (C33960f.m137131g(arrayList)) {
            return;
        }
        m41382e(arrayList);
    }

    public C10852z() {
        this.f36638b.clear();
    }
}
