package com.chaoxing.mobile.librarys.common;

import ae.C0133a;
import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.manager.C8780s3;
import com.chaoxing.mobile.clouddisk.AsyncTaskC10296a0;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.UserToken;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.loader.Result;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ne.InterfaceC37924t;
import okhttp3.ResponseBody;
import p047bk.C2986a;
import p1063wv.C41243d;
import p716kf.InterfaceC35306b;
import p990uj.InterfaceC40523f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16366f implements InterfaceC40523f {

    /* renamed from: b */
    public Context f58460b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.f$a */
    public class a implements AsyncTaskC10296a0.a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f58461a;

        public a(final InterfaceC10351d0 val$listener) {
            this.f58461a = val$listener;
        }

        @Override // com.chaoxing.mobile.clouddisk.AsyncTaskC10296a0.a
        /* renamed from: a */
        public void mo39294a(Result result) {
            InterfaceC10351d0 interfaceC10351d0 = this.f58461a;
            if (interfaceC10351d0 != null) {
                interfaceC10351d0.mo30154a(result);
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.AsyncTaskC10296a0.a
        /* renamed from: b */
        public void mo39295b(int upload, int total) {
            InterfaceC10351d0 interfaceC10351d0 = this.f58461a;
            if (interfaceC10351d0 != null) {
                interfaceC10351d0.mo30155b(upload, total);
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.AsyncTaskC10296a0.a
        public void onStart() {
            InterfaceC10351d0 interfaceC10351d0 = this.f58461a;
            if (interfaceC10351d0 != null) {
                interfaceC10351d0.onStart();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.f$b */
    public class b extends C2815a<Map<String, String>> {
        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.f$c */
    public class c extends AbstractC33340c<UserToken> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public UserToken mo879a(ResponseBody responseBody) throws IOException {
            return (UserToken) C41243d.m166798a().m107935r(responseBody.string(), UserToken.class);
        }
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: f */
    public void mo63257f(List<String> uploadFile, InterfaceC10351d0 listener) {
        if (uploadFile == null || uploadFile.isEmpty()) {
            return;
        }
        AsyncTaskC10296a0 asyncTaskC10296a0 = new AsyncTaskC10296a0(this.f58460b, uploadFile);
        asyncTaskC10296a0.setUploadFileListener(new a(listener));
        asyncTaskC10296a0.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p990uj.InterfaceC40523f
    /* renamed from: j */
    public void mo63261j(Context context, Observer<C32518b<UserToken>> observer) {
        if (context == 0 || observer == null || !(context instanceof LifecycleOwner)) {
            return;
        }
        ((InterfaceC35306b) C32535s.m132429a().m135176k(new c()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140505F().observe((LifecycleOwner) context, observer);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: k */
    public void mo63262k(File recordFile, Map<String, String> uploadConfig, InterfaceC10351d0 listener) {
        if (recordFile == null || !recordFile.exists()) {
            return;
        }
        if (uploadConfig == null || uploadConfig.isEmpty()) {
            C10807b.m41066p().m41067A(Uri.fromFile(recordFile), listener);
            return;
        }
        String strRemove = uploadConfig.remove("uploadConfigs");
        MirrorConfig mirrorConfig = (MirrorConfig) C0133a.m637b(uploadConfig.remove("mirrorConfig"), MirrorConfig.class);
        CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
        for (String str : uploadConfig.keySet()) {
            cloudUploadConfig.putRequestParams(str, uploadConfig.get(str));
        }
        if (C33960f.m137137m(strRemove)) {
            cloudUploadConfig.setUploadConfigs((Map) C0133a.m638c(strRemove, new b().m2969g()));
        }
        C10807b.m41066p().m41082x(mirrorConfig);
        C10807b.m41066p().m41068B(Uri.fromFile(recordFile), cloudUploadConfig, listener);
    }

    public C16366f(@NonNull Context context) {
        this.f58460b = context.getApplicationContext();
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: a */
    public int mo63252a(Context context, AttCloudDiskFile cloudFile) {
        return C10355f0.m39440D(context, cloudFile);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: b */
    public List<CloudDiskFile1> mo63253b(List<Attachment> selectedCloudList) {
        return C10355f0.m39498p(selectedCloudList);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: c */
    public void mo63254c(InterfaceC37924t listener) {
        C8780s3.m34062s(C6759c.m24570a()).m34074z(listener);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: d */
    public ArrayList<CloudDiskFile1> mo63255d(String value, Account account) {
        return C10355f0.m39480g(value, account);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: e */
    public String mo63256e(String thumbnail, int width, int height, int quality) {
        return C10355f0.m39434A(thumbnail, width, height, quality);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: g */
    public boolean mo63258g(Attachment attachment) {
        return C10355f0.m39479f0(C10355f0.m39518z(attachment));
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: h */
    public boolean mo63259h(AttCloudDiskFile attCloudDiskFile) {
        return C10355f0.m39465X(attCloudDiskFile);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: i */
    public Resource mo63260i(CloudDiskFile1 cloudDiskFile1, Account account) {
        return C10355f0.m39500q(cloudDiskFile1, account);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: l */
    public void mo63263l(UploadAttachment uploadAttachment) {
        C8780s3.m34062s(C6759c.m24570a()).m34069l(uploadAttachment);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: m */
    public void mo63264m(InterfaceC37924t listener) {
        C8780s3.m34062s(C6759c.m24570a()).m34071n(listener);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: n */
    public void mo63265n(InterfaceC37924t listener) {
        C8700c4.m33018k(C6759c.m24570a()).m33028p(listener);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: o */
    public List<Attachment> mo63266o(ArrayList<CloudDiskFile1> selectedCloudList) {
        return C10355f0.m39484i(selectedCloudList);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: p */
    public boolean mo63267p(AttCloudDiskFile diskFile1) {
        return C10355f0.m39511v0(diskFile1);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: q */
    public Attachment mo63268q(Resource resource, Account account) {
        return C13449m.m51860u(resource, account);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: r */
    public void mo63269r(Attachment attachment, String id2, int from) {
        C8780s3.m34062s(C6759c.m24570a()).m34067A(attachment, id2, from);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: s */
    public void mo63270s(Attachment attachment, String id2, int from) {
        C8700c4.m33018k(C6759c.m24570a()).m33029q(attachment, id2, from);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: t */
    public void mo63271t(UploadAttachment uploadAttachment) {
        C8700c4.m33018k(C6759c.m24570a()).m33022g(uploadAttachment);
    }

    @Override // p990uj.InterfaceC40523f
    /* renamed from: u */
    public void mo63272u(InterfaceC37924t listener) {
        C8700c4.m33018k(C6759c.m24570a()).m33025j(listener);
    }
}
