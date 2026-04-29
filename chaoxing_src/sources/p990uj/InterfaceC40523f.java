package p990uj;

import android.content.Context;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.UserToken;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.model.Account;
import de.C32518b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ne.InterfaceC37924t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uj.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC40523f {

    /* renamed from: a */
    public static final InterfaceC40523f f147894a = new a();

    /* renamed from: a */
    int mo63252a(Context context, AttCloudDiskFile cloudFile);

    /* renamed from: b */
    List<CloudDiskFile1> mo63253b(List<Attachment> selectedCloudList);

    /* renamed from: c */
    void mo63254c(InterfaceC37924t listener);

    /* renamed from: d */
    ArrayList<CloudDiskFile1> mo63255d(String value, Account account);

    /* renamed from: e */
    String mo63256e(String thumbnail, int width, int height, int quality);

    /* renamed from: f */
    void mo63257f(List<String> uploadFile, InterfaceC10351d0 listener);

    /* renamed from: g */
    boolean mo63258g(Attachment attachment);

    /* renamed from: h */
    boolean mo63259h(AttCloudDiskFile attCloudDiskFile);

    /* renamed from: i */
    Resource mo63260i(CloudDiskFile1 cloudDiskFile1, Account account);

    /* renamed from: j */
    void mo63261j(Context context, Observer<C32518b<UserToken>> observer);

    /* renamed from: k */
    void mo63262k(File recordFile, Map<String, String> uploadConfig, InterfaceC10351d0 listener);

    /* renamed from: l */
    void mo63263l(UploadAttachment uploadAttachment);

    /* renamed from: m */
    void mo63264m(InterfaceC37924t listener);

    /* renamed from: n */
    void mo63265n(InterfaceC37924t listener);

    /* renamed from: o */
    List<Attachment> mo63266o(ArrayList<CloudDiskFile1> selectedCloudList);

    /* renamed from: p */
    boolean mo63267p(AttCloudDiskFile diskFile1);

    /* renamed from: q */
    Attachment mo63268q(Resource resource, Account account);

    /* renamed from: r */
    void mo63269r(Attachment attachment, String id2, int from);

    /* renamed from: s */
    void mo63270s(Attachment attachment, String id2, int from);

    /* renamed from: t */
    void mo63271t(UploadAttachment uploadAttachment);

    /* renamed from: u */
    void mo63272u(InterfaceC37924t listener);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uj.f$a */
    public static class a implements InterfaceC40523f {
        @Override // p990uj.InterfaceC40523f
        /* renamed from: a */
        public int mo63252a(Context context, AttCloudDiskFile cloudFile) {
            return 0;
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: b */
        public List<CloudDiskFile1> mo63253b(List<Attachment> selectedCloudList) {
            return null;
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: d */
        public ArrayList<CloudDiskFile1> mo63255d(String value, Account account) {
            return null;
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: e */
        public String mo63256e(String thumbnail, int width, int height, int quality) {
            return null;
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: g */
        public boolean mo63258g(Attachment attachment) {
            return false;
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: h */
        public boolean mo63259h(AttCloudDiskFile attCloudDiskFile) {
            return false;
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: i */
        public Resource mo63260i(CloudDiskFile1 cloudDiskFile1, Account account) {
            return null;
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: o */
        public List<Attachment> mo63266o(ArrayList<CloudDiskFile1> selectedCloudList) {
            return null;
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: p */
        public boolean mo63267p(AttCloudDiskFile diskFile1) {
            return false;
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: q */
        public Attachment mo63268q(Resource resource, Account account) {
            return null;
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: c */
        public void mo63254c(InterfaceC37924t listener) {
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: l */
        public void mo63263l(UploadAttachment uploadAttachment) {
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: m */
        public void mo63264m(InterfaceC37924t listener) {
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: n */
        public void mo63265n(InterfaceC37924t listener) {
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: t */
        public void mo63271t(UploadAttachment uploadAttachment) {
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: u */
        public void mo63272u(InterfaceC37924t listener) {
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: f */
        public void mo63257f(List<String> uploadFile, InterfaceC10351d0 listener) {
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: j */
        public void mo63261j(Context context, Observer<C32518b<UserToken>> observer) {
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: k */
        public void mo63262k(File recordFile, Map<String, String> uploadConfigs, InterfaceC10351d0 listener) {
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: r */
        public void mo63269r(Attachment attachment, String id2, int from) {
        }

        @Override // p990uj.InterfaceC40523f
        /* renamed from: s */
        public void mo63270s(Attachment attachment, String id2, int from) {
        }
    }
}
