package com.chaoxing.mobile.clouddisk.upload;

import android.net.Uri;
import androidx.activity.C0264s;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.clouddisk.C10295a;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse;
import com.chaoxing.mobile.clouddisk.bean.FileCrcResponse;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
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
/* renamed from: com.chaoxing.mobile.clouddisk.upload.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10809d {

    /* renamed from: a */
    public static C10809d f36420a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.d$a */
    public class a implements InterfaceC39534f<CloudUploadResponse> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36421a;

        public a(final InterfaceC10351d0 val$listener) {
            this.f36421a = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CloudUploadResponse> call, Throwable t11) {
            Result result = new Result();
            result.setMessage(t11.getMessage());
            C10809d.this.m41135g(result, this.f36421a);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CloudUploadResponse> call, C39533e0<CloudUploadResponse> response) {
            if (response.m160417g() && response.m160413a() != null) {
                C10809d.this.m41138k(response.m160413a(), this.f36421a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.d$b */
    public class b extends AbstractC33340c<CloudUploadResponse> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudUploadResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudUploadResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudUploadResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.d$c */
    public class c implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f36424a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC10351d0 f36425b;

        public c(final CloudDiskFile1 val$saveFolder, final InterfaceC10351d0 val$listener) {
            this.f36424a = val$saveFolder;
            this.f36425b = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            C10809d.this.m41140m(uriFile, this.f36424a, this.f36425b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.d$d */
    public class d implements InterfaceC39534f<FileCrcResponse> {

        /* renamed from: a */
        public final /* synthetic */ UriFile f36427a;

        /* renamed from: b */
        public final /* synthetic */ CloudDiskFile1 f36428b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC10351d0 f36429c;

        public d(final UriFile val$file, final CloudDiskFile1 val$saveFolder, final InterfaceC10351d0 val$listener) {
            this.f36427a = val$file;
            this.f36428b = val$saveFolder;
            this.f36429c = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<FileCrcResponse> call, Throwable t11) {
            if (this.f36429c != null) {
                Result result = new Result();
                result.setMessage(t11.getMessage());
                C10809d.this.m41135g(result, this.f36429c);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<FileCrcResponse> call, C39533e0<FileCrcResponse> response) {
            if (response.m160417g() && response.m160413a() != null) {
                C10809d.this.m41141n(this.f36427a, response.m160413a(), this.f36428b, this.f36429c);
            } else if (this.f36429c != null) {
                C10809d.this.m41135g(new Result(), this.f36429c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.d$e */
    public class e extends AbstractC33340c<FileCrcResponse> {
        public e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public FileCrcResponse mo879a(ResponseBody responseBody) throws IOException {
            return (FileCrcResponse) C41243d.m166798a().m107935r(responseBody.string(), FileCrcResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.d$f */
    public class f implements InterfaceC10812g {
        public f() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.d$g */
    public class g implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36433a;

        /* renamed from: b */
        public final /* synthetic */ Result f36434b;

        public g(final InterfaceC10351d0 val$listener, final Result val$result) {
            this.f36433a = val$listener;
            this.f36434b = val$result;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
            this.f36434b.setMessage(t11.getMessage());
            C10809d.this.m41135g(this.f36434b, this.f36433a);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                C10809d.this.m41139l(response, this.f36433a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.d$h */
    public class h implements InterfaceC10812g {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36436a;

        public h(final InterfaceC10351d0 val$listener) {
            this.f36436a = val$listener;
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            if (C0264s.m968a(this.f36436a)) {
                this.f36436a.mo30155b((int) bytesWritten, (int) contentLength);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.d$i */
    public class i implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36438a;

        /* renamed from: b */
        public final /* synthetic */ Result f36439b;

        public i(final InterfaceC10351d0 val$listener, final Result val$result) {
            this.f36438a = val$listener;
            this.f36439b = val$result;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
            this.f36439b.setMessage(t11.getMessage());
            C10809d.this.m41135g(this.f36439b, this.f36438a);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g()) {
                if (!C26117w.m106867s(response.m160413a())) {
                    C10809d.this.m41139l(response, this.f36438a);
                }
            } else {
                this.f36439b.setMessage("网络异常");
                C10809d.this.m41135g(this.f36439b, this.f36438a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.d$j */
    public class j implements InterfaceC39534f<CloudUploadResponse> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36441a;

        public j(final InterfaceC10351d0 val$listener) {
            this.f36441a = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CloudUploadResponse> call, Throwable t11) {
            Result result = new Result();
            result.setMessage(t11.getMessage());
            C10809d.this.m41135g(result, this.f36441a);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CloudUploadResponse> call, C39533e0<CloudUploadResponse> response) {
            if (response.m160417g() && response.m160413a() != null) {
                C10809d.this.m41138k(response.m160413a(), this.f36441a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.d$k */
    public class k extends AbstractC33340c<CloudUploadResponse> {
        public k() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudUploadResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudUploadResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudUploadResponse.class);
        }
    }

    /* renamed from: j */
    public static C10809d m41133j() {
        if (f36420a == null) {
            synchronized (C10809d.class) {
                try {
                    if (f36420a == null) {
                        f36420a = new C10809d();
                    }
                } finally {
                }
            }
        }
        return f36420a;
    }

    /* renamed from: g */
    public final void m41135g(Result result, InterfaceC10351d0 listener) {
        if (listener != null) {
            listener.mo30154a(result);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m41137i(UriFile file) throws IOException {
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

    /* renamed from: k */
    public final void m41138k(CloudUploadResponse data, InterfaceC10351d0 listener) {
        Result result = new Result();
        try {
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
                result.setData(data2);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (listener != null) {
            listener.mo30154a(result);
        }
    }

    /* renamed from: l */
    public final void m41139l(C39533e0<String> data, InterfaceC10351d0 listener) {
        Result result = new Result();
        try {
            JSONObject jSONObject = new JSONObject(data.m160413a());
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
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (listener != null) {
            listener.mo30154a(result);
        }
    }

    /* renamed from: q */
    public void m41144q(Uri file, CloudDiskFile1 saveFolder, InterfaceC10351d0 listener) {
        if (file != null) {
            UriFile.factory().mo22841d().mo22828a(C8104e.m30969l().m30979m(), file).observeForever(new c(saveFolder, listener));
        }
    }

    /* renamed from: a */
    public final void m41134a(FileCrcResponse data, UriFile file, CloudDiskFile1 shareFolder, InterfaceC10351d0 listener) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new k()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140532S0(AccountManager.m97946E().m97969F().getPuid(), shareFolder.getShareInfo().getShareid(), data.getData().getCrc(), file.length(), file.getName(), shareFolder.getShareInfo().getRw().getResid()).mo160392i(new j(listener));
    }

    /* renamed from: h */
    public final void m41136h(FileCrcResponse response, UriFile saveFile, CloudDiskFile1 saveFolder, InterfaceC10351d0 listener) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new b()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140502D0(AccountManager.m97946E().m97969F().getPuid(), saveFile.length(), saveFile.getName(), saveFile.getName(), System.currentTimeMillis(), response.getData().getCrc(), saveFolder.getResid()).mo160392i(new a(listener));
    }

    /* renamed from: m */
    public final void m41140m(UriFile file, CloudDiskFile1 saveFolder, InterfaceC10351d0 listener) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new e()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140614z0(AccountManager.m97946E().m97969F().getPuid(), m41137i(file)).mo160392i(new d(file, saveFolder, listener));
    }

    /* renamed from: n */
    public final void m41141n(UriFile file, FileCrcResponse data, CloudDiskFile1 saveFolder, InterfaceC10351d0 listener) {
        if (!C10355f0.m39497o0(saveFolder)) {
            m41143p(data, file, saveFolder, listener);
        } else {
            m41142o(data, file, saveFolder, listener);
        }
    }

    /* renamed from: o */
    public final void m41142o(FileCrcResponse data, UriFile saveFile, CloudDiskFile1 saveFolder, InterfaceC10351d0 listener) {
        C10818m c10818m;
        if (!data.isExist()) {
            Result result = new Result();
            try {
                c10818m = new C10818m(saveFile, new h(listener));
            } catch (Exception e11) {
                e11.printStackTrace();
                c10818m = null;
            }
            if (c10818m == null) {
                result.setMessage("文件读取失败");
                m41135g(result, listener);
                return;
            } else {
                ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140550b(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", saveFile.getName(), c10818m).addFormDataPart("fldid", saveFolder.getResid()).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid()).build()).mo160392i(new i(listener, result));
                return;
            }
        }
        m41136h(data, saveFile, saveFolder, listener);
    }

    /* renamed from: p */
    public final void m41143p(FileCrcResponse data, UriFile saveFile, CloudDiskFile1 saveFolder, InterfaceC10351d0 listener) {
        C10818m c10818m;
        if (!data.isExist()) {
            Result result = new Result();
            try {
                c10818m = new C10818m(saveFile, new f());
            } catch (Exception e11) {
                e11.printStackTrace();
                c10818m = null;
            }
            if (c10818m == null) {
                result.setMessage("文件读取失败");
                m41135g(result, listener);
                return;
            } else {
                ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140592p(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", saveFile.getName(), c10818m).addFormDataPart("fldid", saveFolder.getResid()).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid()).addFormDataPart("shareid", saveFolder.getShareInfo().getShareid()).build()).mo160392i(new g(listener, result));
                return;
            }
        }
        m41134a(data, saveFile, saveFolder, listener);
    }
}
