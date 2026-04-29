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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
/* renamed from: com.chaoxing.mobile.clouddisk.upload.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10806a {

    /* renamed from: c */
    public static final String f36322c = "a";

    /* renamed from: a */
    public List<InterfaceC39530d> f36323a = new ArrayList();

    /* renamed from: b */
    public MirrorConfig f36324b = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.a$a */
    public class a implements InterfaceC39534f<CloudUploadResponse> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36325a;

        public a(final InterfaceC10351d0 val$listener) {
            this.f36325a = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CloudUploadResponse> call, Throwable t11) {
            if (this.f36325a != null) {
                Result result = new Result();
                result.setMessage(t11.getMessage());
                C10806a.this.m41036k(result, this.f36325a);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CloudUploadResponse> call, C39533e0<CloudUploadResponse> response) {
            if (response.m160417g() && response.m160413a() != null) {
                C10806a.this.m41040o(response.m160413a(), this.f36325a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.a$b */
    public class b implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ CloudUploadConfig f36327a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC10351d0 f36328b;

        public b(final CloudUploadConfig val$config, final InterfaceC10351d0 val$listener) {
            this.f36327a = val$config;
            this.f36328b = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            CloudUploadConfig cloudUploadConfig = this.f36327a;
            if (cloudUploadConfig == null) {
                C10806a.this.m41051z(uriFile, null, this.f36328b);
                return;
            }
            Map<String, String> uploadConfigs = cloudUploadConfig.getUploadConfigs();
            if (uploadConfigs == null || !"0".equals(uploadConfigs.remove("checkCrc"))) {
                CloudUploadConfig cloudUploadConfig2 = this.f36327a;
                if (cloudUploadConfig2 == null || cloudUploadConfig2.getUploadConfigs().isEmpty()) {
                    C10806a.this.m41043r(uriFile, this.f36327a, this.f36328b);
                    return;
                } else {
                    C10806a.this.m41044s(uriFile, this.f36327a, this.f36328b);
                    return;
                }
            }
            if (uploadConfigs == null || uploadConfigs.isEmpty()) {
                C10806a.this.m41051z(uriFile, this.f36327a, this.f36328b);
            } else if (C33960f.m137137m(uploadConfigs.get("uploadUrl"))) {
                C10806a.this.m41050y(uriFile, this.f36327a, this.f36328b);
            } else {
                C10806a.this.m41051z(uriFile, this.f36327a, this.f36328b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.a$c */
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
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.a$d */
    public class d implements InterfaceC39534f<FileCrcResponse> {

        /* renamed from: a */
        public final /* synthetic */ UriFile f36331a;

        /* renamed from: b */
        public final /* synthetic */ CloudUploadConfig f36332b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC10351d0 f36333c;

        public d(final UriFile val$file, final CloudUploadConfig val$config, final InterfaceC10351d0 val$listener) {
            this.f36331a = val$file;
            this.f36332b = val$config;
            this.f36333c = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<FileCrcResponse> call, Throwable t11) {
            if (this.f36333c != null) {
                Result result = new Result();
                result.setMessage(t11.getMessage());
                C10806a.this.m41036k(result, this.f36333c);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<FileCrcResponse> call, C39533e0<FileCrcResponse> response) {
            if (response.m160417g() && response.m160413a() != null) {
                C10806a.this.m41046u(this.f36331a, this.f36332b, response.m160413a(), this.f36333c);
            } else if (this.f36333c != null) {
                C10806a.this.m41036k(new Result(), this.f36333c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.a$e */
    public class e extends AbstractC33340c<MoocFileCrcResponse> {
        public e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public MoocFileCrcResponse mo879a(ResponseBody responseBody) throws IOException {
            return (MoocFileCrcResponse) C41243d.m166798a().m107935r(responseBody.string(), MoocFileCrcResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.a$f */
    public class f implements InterfaceC39534f<MoocFileCrcResponse> {

        /* renamed from: a */
        public final /* synthetic */ UriFile f36336a;

        /* renamed from: b */
        public final /* synthetic */ CloudUploadConfig f36337b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC10351d0 f36338c;

        public f(final UriFile val$file, final CloudUploadConfig val$config, final InterfaceC10351d0 val$listener) {
            this.f36336a = val$file;
            this.f36337b = val$config;
            this.f36338c = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<MoocFileCrcResponse> call, Throwable t11) {
            if (this.f36338c != null) {
                Result result = new Result();
                result.setMessage(t11.getMessage());
                C10806a.this.m41036k(result, this.f36338c);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<MoocFileCrcResponse> call, C39533e0<MoocFileCrcResponse> response) {
            if (response.m160417g() && response.m160413a() != null) {
                C10806a.this.m41047v(this.f36336a, this.f36337b, response.m160413a(), this.f36338c);
            } else if (this.f36338c != null) {
                C10806a.this.m41036k(new Result(), this.f36338c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.a$g */
    public class g implements InterfaceC10812g {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36340a;

        public g(final InterfaceC10351d0 val$listener) {
            this.f36340a = val$listener;
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            InterfaceC10351d0 interfaceC10351d0 = this.f36340a;
            if (interfaceC10351d0 != null) {
                interfaceC10351d0.mo30155b((int) bytesWritten, (int) contentLength);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.a$h */
    public class h implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36342a;

        /* renamed from: b */
        public final /* synthetic */ Result f36343b;

        public h(final InterfaceC10351d0 val$listener, final Result val$result) {
            this.f36342a = val$listener;
            this.f36343b = val$result;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
            if (this.f36342a != null) {
                this.f36343b.setMessage(t11.getMessage());
                C10806a.this.m41036k(this.f36343b, this.f36342a);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                C10806a.this.m41042q(response, this.f36342a);
                return;
            }
            InterfaceC10351d0 interfaceC10351d0 = this.f36342a;
            if (interfaceC10351d0 != null) {
                C10806a.this.m41036k(this.f36343b, interfaceC10351d0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.a$i */
    public class i implements InterfaceC10812g {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36345a;

        public i(final InterfaceC10351d0 val$listener) {
            this.f36345a = val$listener;
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            InterfaceC10351d0 interfaceC10351d0 = this.f36345a;
            if (interfaceC10351d0 != null) {
                interfaceC10351d0.mo30155b((int) bytesWritten, (int) contentLength);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.a$j */
    public class j implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10351d0 f36347a;

        /* renamed from: b */
        public final /* synthetic */ Result f36348b;

        public j(final InterfaceC10351d0 val$listener, final Result val$result) {
            this.f36347a = val$listener;
            this.f36348b = val$result;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
            if (this.f36347a != null) {
                this.f36348b.setMessage(t11.getMessage());
                C10806a.this.m41036k(this.f36348b, this.f36347a);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                C10806a.this.m41042q(response, this.f36347a);
                return;
            }
            InterfaceC10351d0 interfaceC10351d0 = this.f36347a;
            if (interfaceC10351d0 != null) {
                C10806a.this.m41036k(this.f36348b, interfaceC10351d0);
            }
        }
    }

    /* renamed from: m */
    public final long[] m41038m(UriFile file) {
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

    /* renamed from: w */
    public void m41048w(Uri file, InterfaceC10351d0 listener) {
        m41049x(file, null, listener);
    }

    /* renamed from: j */
    public void m41035j() {
        if (this.f36323a.isEmpty()) {
            return;
        }
        for (InterfaceC39530d interfaceC39530d : this.f36323a) {
            if (interfaceC39530d != null && !interfaceC39530d.isCanceled()) {
                interfaceC39530d.cancel();
            }
        }
        this.f36323a.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m41037l(UriFile file) throws IOException {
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

    /* renamed from: n */
    public final void m41039n(UriFile uriFile, MoocFileCrcResponse moocFileCrcResponse, InterfaceC10351d0 interfaceC10351d0) {
        try {
            Result result = new Result();
            String msg = moocFileCrcResponse.getMsg();
            CloudDiskFile1 data = moocFileCrcResponse.getData();
            result.setMessage(msg);
            result.setStatus(moocFileCrcResponse.getResult() ? 1 : 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("objectId", data.getObjectId());
            data.setParentPath(jSONObject.toString());
            data.setIsMirror(this.f36324b.getIsMirror());
            if (this.f36324b.getIsMirror() == 1) {
                data.setFid(this.f36324b.getFid());
                data.setMirrorConfig(C2987b.m4488i(this.f36324b.getFid()));
            }
            result.setData(data);
            if (interfaceC10351d0 != null) {
                result.setMessage(moocFileCrcResponse.getMsg());
                m41036k(result, interfaceC10351d0);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            if (interfaceC10351d0 != null) {
                Result result2 = new Result();
                result2.setMessage(e11.getMessage());
                m41036k(result2, interfaceC10351d0);
            }
        }
    }

    /* renamed from: o */
    public final void m41040o(CloudUploadResponse cloudUploadResponse, InterfaceC10351d0 interfaceC10351d0) {
        try {
            Result result = new Result();
            result.setMessage(cloudUploadResponse.getMsg());
            result.setStatus(cloudUploadResponse.getResult() ? 1 : 0);
            if (cloudUploadResponse.getResult()) {
                CloudDiskFile1 data = cloudUploadResponse.getData();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("objectId", data.getObjectId());
                data.setParentPath(jSONObject.toString());
                data.setIsMirror(this.f36324b.getIsMirror());
                if (this.f36324b.getIsMirror() == 1) {
                    data.setFid(this.f36324b.getFid());
                    data.setMirrorConfig(C2987b.m4488i(this.f36324b.getFid()));
                }
                result.setData(data);
            }
            if (interfaceC10351d0 != null) {
                result.setMessage(cloudUploadResponse.getMsg());
                m41036k(result, interfaceC10351d0);
            }
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(f36322c, (String) null, e11);
            if (interfaceC10351d0 != null) {
                Result result2 = new Result();
                result2.setMessage(e11.getMessage());
                m41036k(result2, interfaceC10351d0);
            }
        }
    }

    /* renamed from: q */
    public final void m41042q(C39533e0<String> c39533e0, InterfaceC10351d0 interfaceC10351d0) {
        try {
            JSONObject jSONObject = new JSONObject(c39533e0.m160413a());
            Result result = new Result();
            boolean zOptBoolean = jSONObject.optBoolean("result");
            result.setMessage(jSONObject.optString("msg"));
            result.setStatus(zOptBoolean ? 1 : 0);
            if (zOptBoolean) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), CloudDiskFile1.class);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("objectId", cloudDiskFile1.getObjectId());
                cloudDiskFile1.setParentPath(jSONObject2.toString());
                cloudDiskFile1.setIsMirror(this.f36324b.getIsMirror());
                if (this.f36324b.getIsMirror() == 1) {
                    cloudDiskFile1.setFid(this.f36324b.getFid());
                    cloudDiskFile1.setMirrorConfig(C2987b.m4488i(this.f36324b.getFid()));
                }
                result.setData(cloudDiskFile1);
            }
            if (interfaceC10351d0 != null) {
                m41036k(result, interfaceC10351d0);
            }
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(f36322c, (String) null, e11);
        }
    }

    /* renamed from: s */
    public final void m41044s(UriFile file, CloudUploadConfig config, InterfaceC10351d0 listener) {
        String str = config.getUploadConfigs().get("uploadCrcUrl");
        if (C33960f.m137127c(str)) {
            MoocFileCrcResponse moocFileCrcResponse = new MoocFileCrcResponse();
            moocFileCrcResponse.setExist(false);
            m41047v(file, config, moocFileCrcResponse, listener);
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
        InterfaceC39530d<MoocFileCrcResponse> interfaceC39530dM140560e0 = ((InterfaceC35306b) c33346iM132429a.m135166a(new C35308d(this.f36324b.getFid(), this.f36324b.getIsMirror(), this.f36324b.getMirrorConfig())).m135176k(new e()).m135168c(C2987b.m4497r(this.f36324b.getFid(), this.f36324b.getIsMirror(), this.f36324b.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140560e0(str, AccountManager.m97946E().m97969F().getPuid(), m41037l(file));
        this.f36323a.add(interfaceC39530dM140560e0);
        if (!interfaceC39530dM140560e0.isCanceled()) {
            interfaceC39530dM140560e0.mo160392i(new f(file, config, listener));
        } else if (listener != null) {
            m41036k(new Result(), listener);
        }
    }

    /* renamed from: t */
    public void m41045t(MirrorConfig mirror) {
        if (mirror != null) {
            this.f36324b.setMirrorConfig(mirror.getMirrorConfig());
            this.f36324b.setIsMirror(mirror.getIsMirror());
            this.f36324b.setFid(mirror.getFid());
        }
    }

    /* renamed from: v */
    public final void m41047v(UriFile file, CloudUploadConfig config, MoocFileCrcResponse data, InterfaceC10351d0 listener) {
        C10818m c10818m;
        if (data.isExist()) {
            m41039n(file, data, listener);
            return;
        }
        Result result = new Result();
        String str = config.getUploadConfigs().get("uploadUrl");
        if (C33960f.m137127c(str)) {
            result.setMessage("上传文件出错了");
            m41036k(result, listener);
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
                m41036k(result, listener);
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
        InterfaceC39530d<String> interfaceC39530dM140598r0 = ((InterfaceC35306b) c33346iM132429a.m135177l(2147483647L).m135180o(2147483647L).m135168c(C2987b.m4497r(this.f36324b.getFid(), this.f36324b.getIsMirror(), this.f36324b.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140598r0(str, map, type.build());
        this.f36323a.add(interfaceC39530dM140598r0);
        if (!interfaceC39530dM140598r0.isCanceled()) {
            interfaceC39530dM140598r0.mo160392i(new j(listener, result));
        } else if (listener != null) {
            m41036k(result, listener);
        }
    }

    /* renamed from: x */
    public void m41049x(Uri file, CloudUploadConfig config, InterfaceC10351d0 listener) {
        if (file != null) {
            if (listener != null) {
                listener.onStart();
            }
            UriFile.factory().mo22841d().mo22828a(C8104e.m30969l().m30979m(), file).observeForever(new b(config, listener));
        }
    }

    /* renamed from: y */
    public final void m41050y(UriFile uriFile, CloudUploadConfig config, InterfaceC10351d0 listener) {
        MoocFileCrcResponse moocFileCrcResponse = new MoocFileCrcResponse();
        moocFileCrcResponse.setExist(false);
        m41047v(uriFile, config, moocFileCrcResponse, listener);
    }

    /* renamed from: z */
    public final void m41051z(UriFile uriFile, CloudUploadConfig config, InterfaceC10351d0 listener) {
        FileCrcResponse fileCrcResponse = new FileCrcResponse();
        fileCrcResponse.setExist(false);
        m41046u(uriFile, config, fileCrcResponse, listener);
    }

    /* renamed from: k */
    public final void m41036k(Result result, InterfaceC10351d0 listener) {
        listener.mo30154a(result);
        MirrorConfig mirrorConfig = this.f36324b;
        if (mirrorConfig == null) {
            this.f36324b = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");
            return;
        }
        mirrorConfig.setMirrorConfig("");
        this.f36324b.setIsMirror(0);
        this.f36324b.setFid(AccountManager.m97946E().m97969F().getFid());
    }

    /* renamed from: p */
    public final void m41041p(FileCrcResponse data, UriFile file, InterfaceC10351d0 listener) {
        InterfaceC39530d<CloudUploadResponse> interfaceC39530dM140539W = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36324b.getFid(), this.f36324b.getIsMirror(), this.f36324b.getMirrorConfig())).m135168c(C2987b.m4497r(this.f36324b.getFid(), this.f36324b.getIsMirror(), this.f36324b.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140539W(AccountManager.m97946E().m97969F().getPuid(), file.length(), file.getName(), System.currentTimeMillis(), data.getData().getCrc());
        this.f36323a.add(interfaceC39530dM140539W);
        if (!interfaceC39530dM140539W.isCanceled()) {
            interfaceC39530dM140539W.mo160392i(new a(listener));
        } else if (listener != null) {
            m41036k(new Result(), listener);
        }
    }

    /* renamed from: r */
    public final void m41043r(UriFile file, CloudUploadConfig config, InterfaceC10351d0 listener) {
        InterfaceC39530d<FileCrcResponse> interfaceC39530dM140614z0 = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36324b.getFid(), this.f36324b.getIsMirror(), this.f36324b.getMirrorConfig())).m135176k(new c()).m135168c(C2987b.m4497r(this.f36324b.getFid(), this.f36324b.getIsMirror(), this.f36324b.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140614z0(AccountManager.m97946E().m97969F().getPuid(), m41037l(file));
        this.f36323a.add(interfaceC39530dM140614z0);
        if (!interfaceC39530dM140614z0.isCanceled()) {
            interfaceC39530dM140614z0.mo160392i(new d(file, config, listener));
        } else if (listener != null) {
            m41036k(new Result(), listener);
        }
    }

    /* renamed from: u */
    public final void m41046u(UriFile file, CloudUploadConfig config, FileCrcResponse data, InterfaceC10351d0 listener) {
        C10818m c10818m;
        if (!data.isExist()) {
            Result result = new Result();
            if (file == null) {
                if (listener != null) {
                    result.setMessage("上传失败");
                    m41036k(result, listener);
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
                    m41036k(result, listener);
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
            InterfaceC39530d<String> interfaceC39530dM140520M0 = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36324b.getFid(), this.f36324b.getIsMirror(), this.f36324b.getMirrorConfig())).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2987b.m4497r(this.f36324b.getFid(), this.f36324b.getIsMirror(), this.f36324b.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140520M0(map, type.build());
            this.f36323a.add(interfaceC39530dM140520M0);
            if (!interfaceC39530dM140520M0.isCanceled()) {
                interfaceC39530dM140520M0.mo160392i(new h(listener, result));
                return;
            } else {
                if (listener != null) {
                    m41036k(result, listener);
                    return;
                }
                return;
            }
        }
        m41041p(data, file, listener);
    }
}
