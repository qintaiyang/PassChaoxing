package com.chaoxing.mobile.resource.flower;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.mobile.resource.FlowerDataList;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.contacts.C24509w;
import java.util.List;
import nl.C37968a;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.flower.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21120c {

    /* renamed from: a */
    public static final int f77576a = 1;

    /* renamed from: b */
    public static final int f77577b = 2;

    /* renamed from: c */
    public static C21120c f77578c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.c$a */
    public class a implements InterfaceC40499d<FlowerDataList<SubFlowerData>> {

        /* renamed from: a */
        public final /* synthetic */ d f77579a;

        public a(final d val$listener) {
            this.f77579a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(FlowerDataList<SubFlowerData> resultData) {
            if (resultData != null) {
                if (resultData.getResult() == 1) {
                    d dVar = this.f77579a;
                    if (dVar != null) {
                        dVar.mo83435b(resultData.getData());
                        return;
                    }
                    return;
                }
                d dVar2 = this.f77579a;
                if (dVar2 != null) {
                    dVar2.mo83434a(resultData.getErrorMsg());
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.c$b */
    public interface b {
        /* renamed from: a */
        void mo83394a(String errorMsg);

        /* renamed from: b */
        void mo83395b(List<UserFlower> userFlowers);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.c$c */
    public interface c {
        /* renamed from: a */
        void mo53090a(int loadResult);

        /* renamed from: b */
        void mo53091b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.c$d */
    public interface d {
        /* renamed from: a */
        void mo83434a(String errorMsg);

        /* renamed from: b */
        void mo83435b(List<SubFlowerData> subjectFlowers);
    }

    /* renamed from: c */
    public synchronized void m83428c(Context mContext, final c listener) {
    }

    /* renamed from: a */
    public static C21120c m83426a() {
        if (f77578c == null) {
            synchronized (C21120c.class) {
                f77578c = new C21120c();
            }
        }
        return f77578c;
    }

    /* renamed from: d */
    public void m83429d(Context mContext, LifecycleOwner owner, String cataId, List<Resource> resources, final d listener) {
        if (resources == null || resources.isEmpty()) {
            return;
        }
        C21124g c21124g = new C21124g(mContext.getApplicationContext());
        c21124g.m83476l(resources);
        c21124g.m83474j(owner, cataId, new a(listener));
    }

    /* renamed from: g */
    public final void m83432g(List<UserFlower> list) {
        if (list == null) {
            return;
        }
        for (UserFlower userFlower : list) {
            C21119b.m83425g().mo38185a(new C24509w(userFlower.getUid(), userFlower.getPuid()), userFlower);
        }
    }

    /* renamed from: b */
    public boolean m83427b(Context mContext) {
        return C37968a.m156429j(mContext).m156438p(1, 2);
    }

    /* renamed from: e */
    public void m83430e(Context context, String curPuid, String puids, b listener) {
    }

    /* renamed from: f */
    public void m83431f(LifecycleOwner owner, String curPuid, String puids, b listener) {
    }
}
