package com.chaoxing.mobile.clouddisk.upload;

import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.clouddisk.C10295a;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse;
import com.chaoxing.mobile.clouddisk.bean.FileCrcResponse;
import com.chaoxing.mobile.clouddisk.bean.MoocFileCrcResponse;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;
import p1063wv.C41243d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.clouddisk.upload.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10807b {

    /* renamed from: c */
    public static final String f36350c = "b";

    /* renamed from: d */
    public static C10807b f36351d;

    /* renamed from: a */
    public InterfaceC39530d<String> f36352a;

    /* renamed from: b */
    public MirrorConfig f36353b = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.b$a */
    public class a implements InterfaceC39534f<CloudUploadResponse> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36354a;

        public a(final InterfaceC10351d0 val$listener) {
            this.f36354a = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CloudUploadResponse> call, Throwable t11) {
            if (this.f36354a != null) {
                Result result = new Result();
                result.setMessage(t11.getMessage());
                C10807b.this.m41071l(result, this.f36354a);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CloudUploadResponse> call, C39533e0<CloudUploadResponse> response) {
            if (response.m160417g() && response.m160413a() != null) {
                C10807b.this.m41076r(response.m160413a(), this.f36354a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.b$b */
    public class b implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ CloudUploadConfig f36356a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC10351d0 f36357b;

        public b(final CloudUploadConfig val$config, final InterfaceC10351d0 val$listener) {
            this.f36356a = val$config;
            this.f36357b = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            CloudUploadConfig cloudUploadConfig = this.f36356a;
            if (cloudUploadConfig == null) {
                C10807b.this.m41070D(uriFile, null, this.f36357b);
                return;
            }
            Map<String, String> uploadConfigs = cloudUploadConfig.getUploadConfigs();
            if (uploadConfigs == null || !"0".equals(uploadConfigs.remove("checkCrc"))) {
                CloudUploadConfig cloudUploadConfig2 = this.f36356a;
                if (cloudUploadConfig2 == null || cloudUploadConfig2.getUploadConfigs().isEmpty()) {
                    C10807b.this.m41079u(uriFile, this.f36356a, this.f36357b);
                    return;
                } else {
                    C10807b.this.m41080v(uriFile, this.f36356a, this.f36357b);
                    return;
                }
            }
            if (uploadConfigs == null || uploadConfigs.isEmpty()) {
                C10807b.this.m41070D(uriFile, this.f36356a, this.f36357b);
                return;
            }
            String str = uploadConfigs.get("uploadUrl");
            if (!C33960f.m137137m(str)) {
                C10807b.this.m41070D(uriFile, this.f36356a, this.f36357b);
            } else {
                uploadConfigs.put("uploadUrl", C10807b.this.m41081w(str, uploadConfigs));
                C10807b.this.m41069C(uriFile, this.f36356a, this.f36357b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.b$c */
    public class c implements InterfaceC39534f<FileCrcResponse> {

        /* renamed from: a */
        public final /* synthetic */ UriFile f36359a;

        /* renamed from: b */
        public final /* synthetic */ CloudUploadConfig f36360b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC10351d0 f36361c;

        public c(final UriFile val$file, final CloudUploadConfig val$config, final InterfaceC10351d0 val$listener) {
            this.f36359a = val$file;
            this.f36360b = val$config;
            this.f36361c = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<FileCrcResponse> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22909i(C10807b.f36350c, "loadFileCrcFromCs  onFailure::" + t11.getMessage());
            if (this.f36361c != null) {
                Result result = new Result();
                result.setMessage(t11.getMessage());
                C10807b.this.m41071l(result, this.f36361c);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<FileCrcResponse> call, C39533e0<FileCrcResponse> response) {
            if (response.m160417g() && response.m160413a() != null) {
                C10807b.this.m41083y(this.f36359a, this.f36360b, response.m160413a(), this.f36361c);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(C10807b.f36350c, "loadFileCrcFromCs  onResponse fail::" + response.m160414b());
            if (this.f36361c != null) {
                C10807b.this.m41071l(new Result(), this.f36361c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.b$d */
    public class d extends AbstractC33340c<FileCrcResponse> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public FileCrcResponse mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            C6335d.m22919d().m23008u().mo22909i(C10807b.f36350c, "loadFileCrc result::" + strString);
            return (FileCrcResponse) C41243d.m166798a().m107935r(strString, FileCrcResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.b$e */
    public class e implements InterfaceC39534f<MoocFileCrcResponse> {

        /* renamed from: a */
        public final /* synthetic */ UriFile f36364a;

        /* renamed from: b */
        public final /* synthetic */ CloudUploadConfig f36365b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC10351d0 f36366c;

        public e(final UriFile val$file, final CloudUploadConfig val$config, final InterfaceC10351d0 val$listener) {
            this.f36364a = val$file;
            this.f36365b = val$config;
            this.f36366c = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<MoocFileCrcResponse> call, Throwable t11) {
            if (this.f36366c != null) {
                Result result = new Result();
                C6335d.m22919d().m23008u().mo22909i(C10807b.f36350c, "loadFileCrcFromCs  onFailure::" + t11.getMessage());
                result.setMessage(t11.getMessage());
                C10807b.this.m41071l(result, this.f36366c);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<MoocFileCrcResponse> call, C39533e0<MoocFileCrcResponse> response) {
            if (response.m160417g() && response.m160413a() != null) {
                C10807b.this.m41084z(this.f36364a, this.f36365b, response.m160413a(), this.f36366c);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(C10807b.f36350c, "loadFileCrcFromCs  onResponse fail::" + response.m160414b());
            if (this.f36366c != null) {
                C10807b.this.m41071l(new Result(), this.f36366c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.b$f */
    public class f extends AbstractC33340c<MoocFileCrcResponse> {
        public f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public MoocFileCrcResponse mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            C6335d.m22919d().m23008u().mo22909i(C10807b.f36350c, "loadFileCrcFromCs::" + strString);
            return (MoocFileCrcResponse) C41243d.m166798a().m107935r(strString, MoocFileCrcResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.b$g */
    public class g implements InterfaceC10812g {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36369a;

        public g(final InterfaceC10351d0 val$listener) {
            this.f36369a = val$listener;
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            InterfaceC10351d0 interfaceC10351d0 = this.f36369a;
            if (interfaceC10351d0 != null) {
                interfaceC10351d0.mo30155b((int) bytesWritten, (int) contentLength);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.b$h */
    public class h implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36371a;

        /* renamed from: b */
        public final /* synthetic */ Result f36372b;

        public h(final InterfaceC10351d0 val$listener, final Result val$result) {
            this.f36371a = val$listener;
            this.f36372b = val$result;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
            if (this.f36371a != null) {
                this.f36372b.setMessage(t11.getMessage());
                C10807b.this.m41071l(this.f36372b, this.f36371a);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                C10807b.this.m41078t(response, this.f36371a);
                return;
            }
            InterfaceC10351d0 interfaceC10351d0 = this.f36371a;
            if (interfaceC10351d0 != null) {
                C10807b.this.m41071l(this.f36372b, interfaceC10351d0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.b$i */
    public class i implements InterfaceC10812g {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36374a;

        public i(final InterfaceC10351d0 val$listener) {
            this.f36374a = val$listener;
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            InterfaceC10351d0 interfaceC10351d0 = this.f36374a;
            if (interfaceC10351d0 != null) {
                interfaceC10351d0.mo30155b((int) bytesWritten, (int) contentLength);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.b$j */
    public class j implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36376a;

        /* renamed from: b */
        public final /* synthetic */ Result f36377b;

        public j(final InterfaceC10351d0 val$listener, final Result val$result) {
            this.f36376a = val$listener;
            this.f36377b = val$result;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
            C6335d.m22919d().m23008u().mo22909i(C10807b.f36350c, " Upload onFailure::" + t11.getMessage());
            if (this.f36376a != null) {
                this.f36377b.setMessage(t11.getMessage());
                C10807b.this.m41071l(this.f36377b, this.f36376a);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                C10807b.this.m41078t(response, this.f36376a);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(C10807b.f36350c, " Upload response failure::" + response.m160414b());
            InterfaceC10351d0 interfaceC10351d0 = this.f36376a;
            if (interfaceC10351d0 != null) {
                C10807b.this.m41071l(this.f36377b, interfaceC10351d0);
            }
        }
    }

    /* renamed from: A */
    public void m41067A(Uri file, InterfaceC10351d0 listener) {
        m41068B(file, null, listener);
    }

    /* renamed from: o */
    public final long[] m41074o(UriFile file) {
        long[] jArr = new long[2];
        if (file == null) {
            return jArr;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            NBSBitmapFactoryInstrumentation.decodeStream(C8104e.m30969l().m30979m().getContentResolver().openInputStream(file.getUri()), null, options);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        jArr[0] = options.outWidth;
        jArr[1] = options.outHeight;
        return jArr;
    }

    /* renamed from: p */
    public static C10807b m41066p() {
        if (f36351d == null) {
            synchronized (C10807b.class) {
                try {
                    if (f36351d == null) {
                        f36351d = new C10807b();
                    }
                } finally {
                }
            }
        }
        return f36351d;
    }

    /* renamed from: B */
    public void m41068B(Uri file, CloudUploadConfig config, InterfaceC10351d0 listener) {
        if (file != null) {
            if (listener != null) {
                listener.onStart();
            }
            UriFile.factory().mo22841d().mo22828a(C8104e.m30969l().m30979m(), file).observeForever(new b(config, listener));
        }
    }

    /* renamed from: C */
    public final void m41069C(UriFile uriFile, CloudUploadConfig config, InterfaceC10351d0 listener) {
        MoocFileCrcResponse moocFileCrcResponse = new MoocFileCrcResponse();
        moocFileCrcResponse.setExist(false);
        C6335d.m22919d().m23008u().mo22909i(f36350c, "uploadCustomerCenter");
        m41084z(uriFile, config, moocFileCrcResponse, listener);
    }

    /* renamed from: D */
    public final void m41070D(UriFile uriFile, CloudUploadConfig config, InterfaceC10351d0 listener) {
        FileCrcResponse fileCrcResponse = new FileCrcResponse();
        fileCrcResponse.setExist(false);
        C6335d.m22919d().m23008u().mo22909i(f36350c, "uploadYunPanCenter");
        m41083y(uriFile, config, fileCrcResponse, listener);
    }

    /* renamed from: m */
    public InterfaceC39530d<String> m41072m() {
        return this.f36352a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m41073n(UriFile file) throws IOException {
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

    /* renamed from: q */
    public final void m41075q(UriFile uriFile, MoocFileCrcResponse moocFileCrcResponse, InterfaceC10351d0 interfaceC10351d0) {
        try {
            Result result = new Result();
            String msg = moocFileCrcResponse.getMsg();
            CloudDiskFile1 data = moocFileCrcResponse.getData();
            result.setMessage(msg);
            result.setStatus(moocFileCrcResponse.getResult() ? 1 : 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("objectId", data.getObjectId());
            data.setParentPath(jSONObject.toString());
            data.setIsMirror(this.f36353b.getIsMirror());
            if (this.f36353b.getIsMirror() == 1) {
                data.setFid(this.f36353b.getFid());
                data.setMirrorConfig(C2987b.m4488i(this.f36353b.getFid()));
            }
            result.setData(data);
            if (interfaceC10351d0 != null) {
                result.setMessage(moocFileCrcResponse.getMsg());
                m41071l(result, interfaceC10351d0);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            if (interfaceC10351d0 != null) {
                Result result2 = new Result();
                result2.setMessage(e11.getMessage());
                m41071l(result2, interfaceC10351d0);
            }
        }
    }

    /* renamed from: r */
    public final void m41076r(CloudUploadResponse cloudUploadResponse, InterfaceC10351d0 interfaceC10351d0) {
        try {
            Result result = new Result();
            result.setMessage(cloudUploadResponse.getMsg());
            result.setStatus(cloudUploadResponse.getResult() ? 1 : 0);
            if (cloudUploadResponse.getResult()) {
                CloudDiskFile1 data = cloudUploadResponse.getData();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("objectId", data.getObjectId());
                data.setParentPath(jSONObject.toString());
                data.setIsMirror(this.f36353b.getIsMirror());
                if (this.f36353b.getIsMirror() == 1) {
                    data.setFid(this.f36353b.getFid());
                    data.setMirrorConfig(C2987b.m4488i(this.f36353b.getFid()));
                }
                result.setData(data);
            }
            if (interfaceC10351d0 != null) {
                result.setMessage(cloudUploadResponse.getMsg());
                m41071l(result, interfaceC10351d0);
            }
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(f36350c, (String) null, e11);
            if (interfaceC10351d0 != null) {
                Result result2 = new Result();
                result2.setMessage(e11.getMessage());
                m41071l(result2, interfaceC10351d0);
            }
        }
    }

    /* renamed from: t */
    public final void m41078t(C39533e0<String> c39533e0, InterfaceC10351d0 interfaceC10351d0) {
        try {
            JSONObject jSONObject = new JSONObject(c39533e0.m160413a());
            C6335d.m22919d().m23008u().mo22909i(f36350c, " Upload result::" + jSONObject.toString());
            Result result = new Result();
            boolean zOptBoolean = jSONObject.optBoolean("result");
            result.setMessage(jSONObject.optString("msg"));
            result.setStatus(zOptBoolean ? 1 : 0);
            if (zOptBoolean) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), CloudDiskFile1.class);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("objectId", cloudDiskFile1.getObjectId());
                cloudDiskFile1.setParentPath(jSONObject2.toString());
                cloudDiskFile1.setIsMirror(this.f36353b.getIsMirror());
                if (this.f36353b.getIsMirror() == 1) {
                    cloudDiskFile1.setFid(this.f36353b.getFid());
                    cloudDiskFile1.setMirrorConfig(C2987b.m4488i(this.f36353b.getFid()));
                }
                result.setData(cloudDiskFile1);
            }
            if (interfaceC10351d0 != null) {
                m41071l(result, interfaceC10351d0);
            }
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(f36350c, (String) null, e11);
        }
    }

    /* renamed from: v */
    public final void m41080v(UriFile file, CloudUploadConfig config, InterfaceC10351d0 listener) {
        String str = config.getUploadConfigs().get("uploadCrcUrl");
        C6335d.m22919d().m23008u().mo22909i(f36350c, " uploadCrcUrl::" + str);
        if (C33960f.m137127c(str)) {
            MoocFileCrcResponse moocFileCrcResponse = new MoocFileCrcResponse();
            moocFileCrcResponse.setExist(false);
            m41084z(file, config, moocFileCrcResponse, listener);
            return;
        }
        C33346i c33346iM132429a = C32535s.m132429a();
        try {
            if (config.getUploadConfigs() != null && !config.getUploadConfigs().isEmpty() && config.getUploadConfigs().containsKey("isYunPan") && Integer.parseInt(config.getUploadConfigs().get("isYunPan")) == 1) {
                if (config.getUploadConfigs().containsKey("isMirror")) {
                    c33346iM132429a.m135166a(new C35308d(config.getUploadConfigs().get("fid"), Integer.parseInt(config.getUploadConfigs().get("isMirror"))));
                } else {
                    c33346iM132429a.m135166a(new C35308d());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        ((InterfaceC35306b) c33346iM132429a.m135166a(new C35308d(this.f36353b.getFid(), this.f36353b.getIsMirror(), this.f36353b.getMirrorConfig())).m135176k(new f()).m135168c(C2987b.m4497r(this.f36353b.getFid(), this.f36353b.getIsMirror(), this.f36353b.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140560e0(str, AccountManager.m97946E().m97969F().getPuid(), m41073n(file)).mo160392i(new e(file, config, listener));
    }

    /* renamed from: w */
    public final String m41081w(String uploadUrl, Map<String, String> mapParams) {
        if (uploadUrl != null && !uploadUrl.isEmpty() && mapParams != null && !mapParams.isEmpty()) {
            try {
                String[] strArrSplit = uploadUrl.split("\\?");
                String str = strArrSplit[0];
                String str2 = strArrSplit.length > 1 ? strArrSplit[1] : "";
                HashMap map = new HashMap();
                if (!str2.isEmpty()) {
                    for (String str3 : str2.split("&")) {
                        String[] strArrSplit2 = str3.split("=");
                        if (strArrSplit2.length > 0) {
                            map.put(strArrSplit2[0], strArrSplit2.length > 1 ? strArrSplit2[1] : "");
                        }
                    }
                }
                for (String str4 : mapParams.keySet()) {
                    if (map.containsKey(str4)) {
                        map.put(str4, mapParams.get(str4));
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                for (Map.Entry entry : map.entrySet()) {
                    if (sb2.length() > 0) {
                        sb2.append("&");
                    }
                    sb2.append((String) entry.getKey());
                    sb2.append("=");
                    sb2.append((String) entry.getValue());
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append(sb2.length() > 0 ? "?" + sb2.toString() : "");
                return sb3.toString();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return uploadUrl;
    }

    /* renamed from: x */
    public void m41082x(MirrorConfig mirror) {
        if (mirror != null) {
            this.f36353b.setMirrorConfig(mirror.getMirrorConfig());
            this.f36353b.setIsMirror(mirror.getIsMirror());
            this.f36353b.setFid(mirror.getFid());
        }
    }

    /* renamed from: z */
    public final void m41084z(UriFile file, CloudUploadConfig config, MoocFileCrcResponse data, InterfaceC10351d0 listener) {
        C10818m c10818m;
        if (data.isExist()) {
            m41075q(file, data, listener);
            return;
        }
        Result result = new Result();
        String str = config.getUploadConfigs().get("uploadUrl");
        C6335d.m22919d().m23008u().mo22909i(f36350c, " uploadUrl::" + str);
        if (C33960f.m137127c(str)) {
            result.setMessage("上传文件出错了");
            m41071l(result, listener);
            return;
        }
        C10811f.m41167b(new HashMap(), "puid", AccountManager.m97946E().m97969F().getPuid());
        try {
            c10818m = new C10818m(file, new i(listener));
        } catch (Exception e11) {
            e11.printStackTrace();
            c10818m = null;
        }
        if (c10818m == null) {
            if (listener != null) {
                result.setMessage("上传失败");
                m41071l(result, listener);
                return;
            }
            return;
        }
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        HashMap map = new HashMap();
        if (!config.getParams().isEmpty()) {
            for (String str2 : config.getParams().keySet()) {
                map.put(str2, config.getParams().get(str2));
            }
        }
        type.addFormDataPart("file", file.getName(), c10818m).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid());
        C33346i c33346iM132429a = C32535s.m132429a();
        try {
            if (config.getUploadConfigs() != null && !config.getUploadConfigs().isEmpty() && config.getUploadConfigs().containsKey("isYunPan") && Integer.parseInt(config.getUploadConfigs().get("isYunPan")) == 1) {
                if (config.getUploadConfigs().containsKey("isMirror")) {
                    c33346iM132429a.m135166a(new C35308d(config.getUploadConfigs().get("fid"), Integer.parseInt(config.getUploadConfigs().get("isMirror"))));
                } else {
                    c33346iM132429a.m135166a(new C35308d());
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        InterfaceC39530d<String> interfaceC39530dM140598r0 = ((InterfaceC35306b) c33346iM132429a.m135177l(2147483647L).m135180o(2147483647L).m135168c(C2987b.m4497r(this.f36353b.getFid(), this.f36353b.getIsMirror(), this.f36353b.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140598r0(str, map, type.build());
        this.f36352a = interfaceC39530dM140598r0;
        interfaceC39530dM140598r0.mo160392i(new j(listener, result));
    }

    /* renamed from: l */
    public final void m41071l(Result result, InterfaceC10351d0 listener) {
        listener.mo30154a(result);
        MirrorConfig mirrorConfig = this.f36353b;
        if (mirrorConfig == null) {
            this.f36353b = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");
            return;
        }
        mirrorConfig.setMirrorConfig("");
        this.f36353b.setIsMirror(0);
        this.f36353b.setFid(AccountManager.m97946E().m97969F().getFid());
    }

    /* renamed from: s */
    public final void m41077s(FileCrcResponse data, UriFile file, InterfaceC10351d0 listener) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36353b.getFid(), this.f36353b.getIsMirror(), this.f36353b.getMirrorConfig())).m135168c(C2987b.m4497r(this.f36353b.getFid(), this.f36353b.getIsMirror(), this.f36353b.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140539W(AccountManager.m97946E().m97969F().getPuid(), file.length(), file.getName(), System.currentTimeMillis(), data.getData().getCrc()).mo160392i(new a(listener));
    }

    /* renamed from: u */
    public final void m41079u(UriFile file, CloudUploadConfig config, InterfaceC10351d0 listener) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36353b.getFid(), this.f36353b.getIsMirror(), this.f36353b.getMirrorConfig())).m135176k(new d()).m135168c(C2987b.m4497r(this.f36353b.getFid(), this.f36353b.getIsMirror(), this.f36353b.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140614z0(AccountManager.m97946E().m97969F().getPuid(), m41073n(file)).mo160392i(new c(file, config, listener));
    }

    /* renamed from: y */
    public final void m41083y(UriFile file, CloudUploadConfig config, FileCrcResponse data, InterfaceC10351d0 listener) {
        C10818m c10818m;
        if (!data.isExist()) {
            Result result = new Result();
            if (file == null) {
                if (listener != null) {
                    result.setMessage("上传失败");
                    m41071l(result, listener);
                    return;
                }
                return;
            }
            C10811f.m41167b(new HashMap(), "puid", AccountManager.m97946E().m97969F().getPuid());
            try {
                c10818m = new C10818m(file, new g(listener));
            } catch (Exception e11) {
                e11.printStackTrace();
                c10818m = null;
            }
            if (c10818m == null) {
                if (listener != null) {
                    result.setMessage("上传失败");
                    m41071l(result, listener);
                    return;
                }
                return;
            }
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            HashMap map = new HashMap();
            if (config != null && !config.getParams().isEmpty()) {
                for (String str : config.getParams().keySet()) {
                    map.put(str, config.getParams().get(str));
                }
            }
            type.addFormDataPart("file", file.getName(), c10818m).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid());
            InterfaceC39530d<String> interfaceC39530dM140520M0 = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36353b.getFid(), this.f36353b.getIsMirror(), this.f36353b.getMirrorConfig())).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2987b.m4497r(this.f36353b.getFid(), this.f36353b.getIsMirror(), this.f36353b.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140520M0(map, type.build());
            this.f36352a = interfaceC39530dM140520M0;
            interfaceC39530dM140520M0.mo160392i(new h(listener, result));
            return;
        }
        m41077s(data, file, listener);
    }
}
