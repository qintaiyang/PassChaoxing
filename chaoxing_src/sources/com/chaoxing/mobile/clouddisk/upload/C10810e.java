package com.chaoxing.mobile.clouddisk.upload;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.clouddisk.C10295a;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse;
import com.chaoxing.mobile.clouddisk.bean.FileCrcResponse;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.upload.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10810e {

    /* renamed from: a */
    public static C10810e f36444a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.e$a */
    public class a implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f36445a;

        /* renamed from: b */
        public final /* synthetic */ CloudDiskFile1 f36446b;

        /* renamed from: c */
        public final /* synthetic */ Observer f36447c;

        public a(final LifecycleOwner val$context, final CloudDiskFile1 val$shareFolder, final Observer val$observer) {
            this.f36445a = val$context;
            this.f36446b = val$shareFolder;
            this.f36447c = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            C10810e.this.m41158j(this.f36445a, uriFile, this.f36446b, this.f36447c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.e$b */
    public class b implements Observer<C32518b<FileCrcResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f36449a;

        /* renamed from: b */
        public final /* synthetic */ UriFile f36450b;

        /* renamed from: c */
        public final /* synthetic */ CloudDiskFile1 f36451c;

        /* renamed from: d */
        public final /* synthetic */ Observer f36452d;

        public b(final LifecycleOwner val$context, final UriFile val$file, final CloudDiskFile1 val$shareFolder, final Observer val$observer) {
            this.f36449a = val$context;
            this.f36450b = val$file;
            this.f36451c = val$shareFolder;
            this.f36452d = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<FileCrcResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    FileCrcResponse fileCrcResponse = apiResponse.f125855c;
                    if (fileCrcResponse != null) {
                        C10810e.this.m41159k(this.f36449a, this.f36450b, fileCrcResponse, this.f36451c, this.f36452d);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.e$c */
    public class c extends AbstractC33340c<FileCrcResponse> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public FileCrcResponse mo879a(ResponseBody responseBody) throws IOException {
            return (FileCrcResponse) C41243d.m166798a().m107935r(responseBody.string(), FileCrcResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.e$d */
    public class d implements InterfaceC10812g {
        public d() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.e$e */
    public class e implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ Observer f36456a;

        public e(final Observer val$observer) {
            this.f36456a = val$observer;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                C10810e.this.m41157i(response, this.f36456a);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.e$f */
    public class f implements Observer<C32518b<CloudUploadResponse>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f36458a;

        public f(final Observer val$observer) {
            this.f36458a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudUploadResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudUploadResponse cloudUploadResponse = apiResponse.f125855c;
                    if (cloudUploadResponse != null) {
                        C10810e.this.m41156h(cloudUploadResponse, this.f36458a);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.e$g */
    public class g extends AbstractC33340c<CloudUploadResponse> {
        public g() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudUploadResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudUploadResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudUploadResponse.class);
        }
    }

    /* renamed from: g */
    public static C10810e m41153g() {
        if (f36444a == null) {
            synchronized (C10810e.class) {
                try {
                    if (f36444a == null) {
                        f36444a = new C10810e();
                    }
                } finally {
                }
            }
        }
        return f36444a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m41155f(UriFile file) throws IOException {
        String strM39293b;
        try {
            InputStream inputStreamOpenInputStream = C8104e.m30969l().m30979m().getContentResolver().openInputStream(file.getUri());
            strM39293b = C10295a.m39293b(inputStreamOpenInputStream);
            try {
                inputStreamOpenInputStream.close();
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
                if (!C26117w.m106865q(strM39293b)) {
                }
            }
        } catch (Exception e12) {
            e = e12;
            strM39293b = "";
        }
        return !C26117w.m106865q(strM39293b) ? "" : strM39293b;
    }

    /* renamed from: h */
    public final void m41156h(CloudUploadResponse data, Observer observer) {
        try {
            Result result = new Result();
            result.setMessage(data.getMsg());
            int i11 = 1;
            if (!data.getResult()) {
                i11 = 0;
            }
            result.setStatus(i11);
            if (data.getResult()) {
                CloudDiskFile1 data2 = data.getData();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("objectId", data2.getObjectId());
                data2.setParentPath(jSONObject.toString());
            }
            observer.onChanged(result);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public final void m41157i(C39533e0<String> data, Observer observer) {
        try {
            JSONObject jSONObject = new JSONObject(data.m160413a());
            Result result = new Result();
            boolean zOptBoolean = jSONObject.optBoolean("result");
            result.setMessage(jSONObject.optString("msg"));
            int i11 = 1;
            if (!zOptBoolean) {
                i11 = 0;
            }
            result.setStatus(i11);
            if (zOptBoolean) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), CloudDiskFile1.class);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("objectId", cloudDiskFile1.getObjectId());
                cloudDiskFile1.setParentPath(jSONObject2.toString());
                result.setData(cloudDiskFile1);
                observer.onChanged(result);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: l */
    public void m41160l(LifecycleOwner context, Uri file, CloudDiskFile1 shareFolder, Observer<Result> observer) {
        if (file != null) {
            UriFile.factory().mo22841d().mo22828a(C8104e.m30969l().m30979m(), file).observeForever(new a(context, shareFolder, observer));
        }
    }

    /* renamed from: a */
    public final void m41154a(LifecycleOwner context, FileCrcResponse data, UriFile file, CloudDiskFile1 shareFolder, Observer observer) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new g()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140596q0(AccountManager.m97946E().m97969F().getPuid(), shareFolder.getShareInfo().getShareid(), data.getData().getCrc(), file.length(), file.getName(), shareFolder.getShareInfo().getRw().getResid()).observe(context, new f(observer));
    }

    /* renamed from: j */
    public final void m41158j(LifecycleOwner context, UriFile file, CloudDiskFile1 shareFolder, Observer observer) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new c()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140546Z0(AccountManager.m97946E().m97969F().getPuid(), m41155f(file)).observe(context, new b(context, file, shareFolder, observer));
    }

    /* renamed from: k */
    public final void m41159k(LifecycleOwner context, UriFile file, FileCrcResponse data, CloudDiskFile1 shareFolder, Observer observer) {
        C10818m c10818m;
        if (!data.isExist()) {
            try {
                c10818m = new C10818m(file, new d());
            } catch (Exception e11) {
                e11.printStackTrace();
                c10818m = null;
            }
            if (c10818m == null) {
                observer.onChanged(null);
                return;
            } else {
                ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140592p(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", file.getName(), c10818m).addFormDataPart("fldid", shareFolder.getShareInfo().getRw().getResid()).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid()).addFormDataPart("shareid", shareFolder.getShareInfo().getShareid()).build()).mo160392i(new e(observer));
                return;
            }
        }
        m41154a(context, data, file, shareFolder, observer);
    }
}
