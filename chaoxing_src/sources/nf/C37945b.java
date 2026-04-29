package nf;

import ae.C0133a;
import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudFolderShareResponse;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.util.List;
import okhttp3.ResponseBody;
import p047bk.C2987b;
import p1063wv.C41243d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nf.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37945b {

    /* renamed from: a */
    public MirrorConfig f140183a = new MirrorConfig("", 0, "");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nf.b$a */
    public class a extends AbstractC33340c<CloudBaseResponse> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C0133a.m637b(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nf.b$b */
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
    /* renamed from: nf.b$c */
    public class c extends AbstractC33340c<CloudBaseResponse> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nf.b$d */
    public class d extends AbstractC33340c<CloudFolderShareResponse> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudFolderShareResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudFolderShareResponse) C0133a.m637b(responseBody.string(), CloudFolderShareResponse.class);
        }
    }

    /* renamed from: f */
    public void m156283f(MirrorConfig mirrorConfig) {
        this.f140183a = mirrorConfig;
        if (mirrorConfig == null) {
            this.f140183a = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");
        }
    }

    /* renamed from: a */
    public LiveData<C32518b<CloudBaseResponse>> m156278a(String puid, String resIds) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f140183a.getFid(), this.f140183a.getIsMirror(), this.f140183a.getMirrorConfig())).m135176k(new b()).m135168c(C2987b.m4497r(this.f140183a.getFid(), this.f140183a.getIsMirror(), this.f140183a.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140542X0(puid, resIds);
    }

    /* renamed from: b */
    public LiveData<C32518b<CloudBaseResponse>> m156279b(String puid, String shareId, String resIds) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f140183a.getFid(), this.f140183a.getIsMirror(), this.f140183a.getMirrorConfig())).m135176k(new c()).m135168c(C2987b.m4497r(this.f140183a.getFid(), this.f140183a.getIsMirror(), this.f140183a.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140573i1(puid, shareId, resIds);
    }

    /* renamed from: c */
    public LiveData<C32518b<CloudBaseResponse>> m156280c(String puid, String resIds, String fid) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f140183a.getFid(), this.f140183a.getIsMirror(), this.f140183a.getMirrorConfig())).m135176k(new a()).m135168c(C2987b.m4497r(this.f140183a.getFid(), this.f140183a.getIsMirror(), this.f140183a.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140518L0(puid, resIds, fid);
    }

    /* renamed from: d */
    public LiveData<C32518b<DataModel<List<CloudObject>>>> m156281d(String resIds, String objectIds, MirrorConfig mirrorConfig) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(mirrorConfig.getFid(), mirrorConfig.getIsMirror(), mirrorConfig.getMirrorConfig())).m135168c(C2987b.m4497r(mirrorConfig.getFid(), mirrorConfig.getIsMirror(), mirrorConfig.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140602t0(resIds, AccountManager.m97946E().m97969F().getPuid(), objectIds);
    }

    /* renamed from: e */
    public LiveData<C32518b<CloudFolderShareResponse>> m156282e(String puid, String folderIds) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f140183a.getFid(), this.f140183a.getIsMirror(), this.f140183a.getMirrorConfig())).m135176k(new d()).m135168c(C2987b.m4497r(this.f140183a.getFid(), this.f140183a.getIsMirror(), this.f140183a.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140557d0(puid, folderIds, "SHARE_APP", "VT_FOREVER", "USER_PAN");
    }

    /* renamed from: g */
    public LiveData<C32518b<CloudBaseResponse>> m156284g(String puid, String folderId, String resIds, String sorts) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f140183a.getFid(), this.f140183a.getIsMirror(), this.f140183a.getMirrorConfig())).m135168c(C2987b.m4497r(this.f140183a.getFid(), this.f140183a.getIsMirror(), this.f140183a.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140564f1(puid, folderId, resIds, sorts);
    }

    /* renamed from: h */
    public LiveData<C32518b<CloudBaseResponse>> m156285h(String puid, String folderId, String resIds, String sorts) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f140183a.getFid(), this.f140183a.getIsMirror(), this.f140183a.getMirrorConfig())).m135168c(C2987b.m4497r(this.f140183a.getFid(), this.f140183a.getIsMirror(), this.f140183a.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140508G0(puid, folderId, resIds, sorts);
    }
}
