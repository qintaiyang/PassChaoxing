package com.chaoxing.mobile.clouddisk;

import ae.C0133a;
import android.content.Context;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;
import p047bk.C2986a;
import p1063wv.C41243d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10412t {

    /* renamed from: a */
    public static C10412t f35213a = null;

    /* renamed from: b */
    public static final int f35214b = 0;

    /* renamed from: c */
    public static final int f35215c = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.t$a */
    public class a implements InterfaceC39534f<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ e f35216a;

        public a(final e val$onSaveCallbacks) {
            this.f35216a = val$onSaveCallbacks;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CloudBaseResponse> call, Throwable t11) {
            this.f35216a.mo39704a(0, t11.getMessage());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CloudBaseResponse> call, C39533e0<CloudBaseResponse> response) {
            if (response.m160417g()) {
                if (response.m160413a() != null) {
                    if (response.m160413a().getResult()) {
                        this.f35216a.mo39704a(1, response.m160413a().getMsg());
                        return;
                    } else {
                        this.f35216a.mo39704a(0, response.m160413a().getMsg());
                        return;
                    }
                }
                this.f35216a.mo39704a(0, "保存失败");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.t$b */
    public class b extends AbstractC33340c<CloudBaseResponse> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.t$c */
    public class c implements InterfaceC39534f<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ e f35219a;

        public c(final e val$onSaveCallbacks) {
            this.f35219a = val$onSaveCallbacks;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CloudBaseResponse> call, Throwable t11) {
            this.f35219a.mo39704a(0, t11.getMessage());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CloudBaseResponse> call, C39533e0<CloudBaseResponse> response) {
            if (response.m160417g()) {
                if (response.m160413a() != null) {
                    if (response.m160413a().getResult()) {
                        this.f35219a.mo39704a(1, response.m160413a().getMsg());
                        return;
                    } else {
                        this.f35219a.mo39704a(0, response.m160413a().getMsg());
                        return;
                    }
                }
                this.f35219a.mo39704a(0, "保存失败");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.t$d */
    public class d extends AbstractC33340c<CloudBaseResponse> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.t$e */
    public interface e {
        /* renamed from: a */
        void mo39704a(int code, String message);
    }

    /* renamed from: b */
    public void m39773b(Context context, Resource resource, CloudDiskFile1 saveFolder, e onSaveCallbacks) {
        m39774c(context, resource, saveFolder, onSaveCallbacks, 4);
    }

    /* renamed from: f */
    public void m39777f(Context context, Resource resource, String folderId, e onSaveCallbacks) {
        m39775d(context, resource, folderId, onSaveCallbacks, 4);
    }

    /* renamed from: a */
    public static C10412t m39772a(Context context) {
        if (f35213a == null) {
            synchronized (C10412t.class) {
                try {
                    if (f35213a == null) {
                        f35213a = new C10412t();
                    }
                } finally {
                }
            }
        }
        return f35213a;
    }

    /* renamed from: c */
    public void m39774c(Context context, Resource resource, CloudDiskFile1 saveFolder, e onSaveCallbacks, int favoriteType) {
        if (!C10355f0.m39497o0(saveFolder)) {
            m39776e(context, resource, saveFolder, onSaveCallbacks, favoriteType);
        } else {
            m39775d(context, resource, saveFolder.getResid(), onSaveCallbacks, favoriteType);
        }
    }

    /* renamed from: d */
    public void m39775d(Context context, Resource resource, String folderId, e onSaveCallbacks, int favoriteType) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new b()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140503E(folderId, AccountManager.m97946E().m97969F().getPuid(), resource.getCataid(), C10851y.m41377a(resource), C0133a.m642g(resource), favoriteType).mo160392i(new a(onSaveCallbacks));
    }

    /* renamed from: e */
    public void m39776e(Context context, Resource resource, CloudDiskFile1 saveFolder, e onSaveCallbacks, int favoriteType) {
        try {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new d()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140525P(saveFolder.getResid(), saveFolder.getShareInfo().getShareid(), AccountManager.m97946E().m97969F().getPuid(), resource.getCataid(), C10851y.m41377a(resource), C0133a.m642g(resource), favoriteType).mo160392i(new c(onSaveCallbacks));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
