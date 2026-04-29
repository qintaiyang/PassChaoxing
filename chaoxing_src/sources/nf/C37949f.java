package nf;

import ae.C0133a;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudFolderShareResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudZipResponse;
import com.chaoxing.mobile.clouddisk.bean.FileCrcResponse;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;
import p047bk.C2986a;
import p047bk.C2987b;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nf.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37949f {

    /* renamed from: b */
    public static volatile C37949f f140192b;

    /* renamed from: a */
    public C37948e f140193a = new C37948e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nf.f$a */
    public class a extends AbstractC33340c<CloudObject> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudObject mo879a(ResponseBody responseBody) throws IOException {
            return C37949f.this.f140193a.m156299a(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nf.f$b */
    public class b extends AbstractC33340c<CloudObject> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudObject mo879a(ResponseBody responseBody) throws IOException {
            return C37949f.this.f140193a.m156299a(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nf.f$c */
    public class c extends AbstractC33340c<CloudZipResponse> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudZipResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudZipResponse) C0133a.m637b(responseBody.string(), CloudZipResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nf.f$d */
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
    public static C37949f m156301f() {
        if (f140192b == null) {
            synchronized (C37949f.class) {
                try {
                    if (f140192b == null) {
                        f140192b = new C37949f();
                    }
                } finally {
                }
            }
        }
        return f140192b;
    }

    /* renamed from: b */
    public LiveData<C32518b<FileCrcResponse>> m156302b(String crc) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140546Z0(AccountManager.m97946E().m97969F().getPuid(), crc);
    }

    /* renamed from: c */
    public LiveData<C32518b<CloudFolderShareResponse>> m156303c(CloudDiskFile1 folder) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(folder.getFid(), folder.getIsMirror(), folder.getMirrorConfig())).m135176k(new d()).m135168c(C2987b.m4497r(folder.getFid(), folder.getIsMirror(), folder.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140556d(folder.getResid(), AccountManager.m97946E().m97969F().getPuid(), folder.getPuid(), folder.getResid(), "SHARE_APP", "VT_FOREVER", "USER_PAN");
    }

    /* renamed from: d */
    public LiveData<C32518b<CloudObject>> m156304d(String resid, String objectId) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new a()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140537V(resid, AccountManager.m97946E().m97969F().getPuid(), objectId);
    }

    /* renamed from: e */
    public LiveData<C32518b<CloudObject>> m156305e(String resid, String objectId, String fid, int isMirror, String mirrorConfig) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(fid, isMirror, mirrorConfig)).m135176k(new b()).m135168c(C2987b.m4497r(fid, isMirror, mirrorConfig)).m160426g(InterfaceC35306b.class)).m140537V(resid, AccountManager.m97946E().m97969F().getPuid(), objectId);
    }

    /* renamed from: g */
    public LiveData<C32518b<CloudZipResponse>> m156306g(CloudDiskFile1 cloudDiskFile1, String puid, String frompuid, String cfid, boolean visibility) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(cloudDiskFile1.getFid(), cloudDiskFile1.getIsMirror(), cloudDiskFile1.getMirrorConfig())).m135176k(new c()).m135168c(C2987b.m4497r(cloudDiskFile1.getFid(), cloudDiskFile1.getIsMirror(), cloudDiskFile1.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140522N0(cloudDiskFile1.getResid(), puid, frompuid, cfid, visibility);
    }
}
