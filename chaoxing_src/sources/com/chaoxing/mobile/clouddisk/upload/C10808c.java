package com.chaoxing.mobile.clouddisk.upload;

import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.clouddisk.C10295a;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse;
import com.chaoxing.mobile.clouddisk.bean.FileCrcResponse;
import com.chaoxing.mobile.clouddisk.bean.MoocFileCrcResponse;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p011aa.C0117a;
import p047bk.C2986a;
import p047bk.C2987b;
import p1063wv.C41243d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.clouddisk.upload.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10808c {

    /* renamed from: d */
    public static final String f36379d = "c";

    /* renamed from: e */
    public static C10808c f36380e;

    /* renamed from: a */
    public List<Uri> f36381a = null;

    /* renamed from: b */
    public List<JSONObject> f36382b = null;

    /* renamed from: c */
    public InterfaceC39530d<String> f36383c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.c$a */
    public class a implements Observer<C32518b<CloudUploadResponse>> {

        /* renamed from: a */
        public final /* synthetic */ UriFile f36384a;

        /* renamed from: b */
        public final /* synthetic */ Observer f36385b;

        public a(final UriFile val$file, final Observer val$observer) {
            this.f36384a = val$file;
            this.f36385b = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudUploadResponse> apiResponse) {
            CloudUploadResponse cloudUploadResponse;
            if (apiResponse.m132376g() && (cloudUploadResponse = apiResponse.f125855c) != null) {
                C10808c.this.m41114s(this.f36384a, cloudUploadResponse, this.f36385b);
            } else if (apiResponse.m132373d()) {
                C10808c.this.m41120y(this.f36385b, new Result());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.c$b */
    public class b implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ Observer f36387a;

        /* renamed from: b */
        public final /* synthetic */ CloudUploadConfig f36388b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f36389c;

        /* renamed from: d */
        public final /* synthetic */ k f36390d;

        public b(final Observer val$observer, final CloudUploadConfig val$config, final LifecycleOwner val$context, final k val$progressListener) {
            this.f36387a = val$observer;
            this.f36388b = val$config;
            this.f36389c = val$context;
            this.f36390d = val$progressListener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            if (uriFile == null) {
                Result result = new Result();
                result.setMessage("本地文件异常");
                C10808c.this.m41120y(this.f36387a, result);
                return;
            }
            CloudUploadConfig cloudUploadConfig = this.f36388b;
            if (cloudUploadConfig == null) {
                C10808c.this.m41107H(uriFile, this.f36389c, this.f36390d, null, this.f36387a);
                return;
            }
            Map<String, String> uploadConfigs = cloudUploadConfig.getUploadConfigs();
            if (uploadConfigs == null || !"0".equals(uploadConfigs.remove("checkCrc"))) {
                if (uploadConfigs == null || !uploadConfigs.isEmpty()) {
                    C10808c.this.m41117v(this.f36389c, this.f36390d, this.f36388b, uriFile, this.f36387a);
                    return;
                } else {
                    C10808c.this.m41118w(this.f36389c, this.f36390d, this.f36388b, uriFile, this.f36387a);
                    return;
                }
            }
            if (uploadConfigs == null || uploadConfigs.isEmpty()) {
                C10808c.this.m41107H(uriFile, this.f36389c, this.f36390d, this.f36388b, this.f36387a);
                return;
            }
            String str = uploadConfigs.get("uploadUrl");
            if (!C33960f.m137137m(str)) {
                C10808c.this.m41107H(uriFile, this.f36389c, this.f36390d, this.f36388b, this.f36387a);
            } else {
                uploadConfigs.put("uploadUrl", C10808c.this.m41121z(str, this.f36388b.getParams()));
                C10808c.this.m41106G(uriFile, this.f36389c, this.f36390d, this.f36388b, this.f36387a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.c$c */
    public class c implements Observer<C32518b<MoocFileCrcResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f36392a;

        /* renamed from: b */
        public final /* synthetic */ k f36393b;

        /* renamed from: c */
        public final /* synthetic */ UriFile f36394c;

        /* renamed from: d */
        public final /* synthetic */ CloudUploadConfig f36395d;

        /* renamed from: e */
        public final /* synthetic */ Observer f36396e;

        public c(final LifecycleOwner val$context, final k val$progressListener, final UriFile val$uriFile, final CloudUploadConfig val$config, final Observer val$observer) {
            this.f36392a = val$context;
            this.f36393b = val$progressListener;
            this.f36394c = val$uriFile;
            this.f36395d = val$config;
            this.f36396e = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<MoocFileCrcResponse> apiResponse) {
            MoocFileCrcResponse moocFileCrcResponse;
            if (apiResponse.m132376g() && (moocFileCrcResponse = apiResponse.f125855c) != null) {
                C10808c.this.m41101B(this.f36392a, this.f36393b, this.f36394c, this.f36395d, moocFileCrcResponse, this.f36396e);
            } else if (apiResponse.m132373d()) {
                Result result = new Result();
                C6335d.m22919d().m23008u().mo22909i(C10808c.f36379d, "loadFileCrcFromCs response::error");
                C10808c.this.m41120y(this.f36396e, result);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.c$d */
    public class d extends AbstractC33340c<MoocFileCrcResponse> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public MoocFileCrcResponse mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            C6335d.m22919d().m23008u().mo22909i(C10808c.f36379d, "loadFileCrcFromCs response::" + strString);
            return (MoocFileCrcResponse) C41243d.m166798a().m107935r(strString, MoocFileCrcResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.c$e */
    public class e implements Observer<C32518b<FileCrcResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f36399a;

        /* renamed from: b */
        public final /* synthetic */ k f36400b;

        /* renamed from: c */
        public final /* synthetic */ UriFile f36401c;

        /* renamed from: d */
        public final /* synthetic */ CloudUploadConfig f36402d;

        /* renamed from: e */
        public final /* synthetic */ Observer f36403e;

        public e(final LifecycleOwner val$context, final k val$progressListener, final UriFile val$file, final CloudUploadConfig val$config, final Observer val$observer) {
            this.f36399a = val$context;
            this.f36400b = val$progressListener;
            this.f36401c = val$file;
            this.f36402d = val$config;
            this.f36403e = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<FileCrcResponse> apiResponse) {
            FileCrcResponse fileCrcResponse;
            if (apiResponse.m132376g() && (fileCrcResponse = apiResponse.f125855c) != null) {
                C10808c.this.m41100A(this.f36399a, this.f36400b, this.f36401c, this.f36402d, fileCrcResponse, this.f36403e);
            } else if (apiResponse.m132373d()) {
                C10808c.this.m41120y(this.f36403e, new Result());
                C6335d.m22919d().m23008u().mo22909i(C10808c.f36379d, "loadFileCrcFromCs response::error");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.c$f */
    public class f extends AbstractC33340c<FileCrcResponse> {
        public f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public FileCrcResponse mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            C6335d.m22919d().m23008u().mo22909i(C10808c.f36379d, "loadFileCrcFromCs response::" + strString);
            return (FileCrcResponse) C41243d.m166798a().m107935r(strString, FileCrcResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.c$g */
    public class g implements InterfaceC10812g {

        /* renamed from: a */
        public final /* synthetic */ k f36406a;

        public g(final k val$progressListener) {
            this.f36406a = val$progressListener;
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            k kVar = this.f36406a;
            if (kVar != null) {
                kVar.mo33984a(bytesWritten, contentLength, done);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.c$h */
    public class h implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ UriFile f36408a;

        /* renamed from: b */
        public final /* synthetic */ Observer f36409b;

        /* renamed from: c */
        public final /* synthetic */ k f36410c;

        /* renamed from: d */
        public final /* synthetic */ Result f36411d;

        public h(final UriFile val$file, final Observer val$observer, final k val$progressListener, final Result val$result) {
            this.f36408a = val$file;
            this.f36409b = val$observer;
            this.f36410c = val$progressListener;
            this.f36411d = val$result;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
            Result result = new Result();
            C6335d.m22919d().m23008u().mo22909i(C10808c.f36379d, "handleUpload response::onFailure " + t11.getMessage());
            C10808c.this.m41120y(this.f36409b, result);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                C10808c.this.m41116u(response, this.f36408a, this.f36409b, this.f36410c);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(C10808c.f36379d, "handleUpload response::error " + response.m160414b());
            C10808c.this.m41120y(this.f36409b, this.f36411d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.c$i */
    public class i implements InterfaceC10812g {

        /* renamed from: a */
        public final /* synthetic */ k f36413a;

        public i(final k val$progressListener) {
            this.f36413a = val$progressListener;
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            k kVar = this.f36413a;
            if (kVar != null) {
                kVar.mo33984a(bytesWritten, contentLength, done);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.c$j */
    public class j implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ UriFile f36415a;

        /* renamed from: b */
        public final /* synthetic */ Observer f36416b;

        /* renamed from: c */
        public final /* synthetic */ k f36417c;

        /* renamed from: d */
        public final /* synthetic */ Result f36418d;

        public j(final UriFile val$file, final Observer val$observer, final k val$progressListener, final Result val$result) {
            this.f36415a = val$file;
            this.f36416b = val$observer;
            this.f36417c = val$progressListener;
            this.f36418d = val$result;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
            Result result = new Result();
            result.setMessage(t11.getMessage());
            C10808c.this.m41120y(this.f36416b, result);
            C6335d.m22919d().m23008u().mo22909i(C10808c.f36379d, "handleUpload response::onFailure " + t11.getMessage());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (!response.m160417g()) {
                C10808c.this.m41120y(this.f36416b, this.f36418d);
                C6335d.m22919d().m23008u().mo22909i(C10808c.f36379d, "handleUpload response::fail " + response.m160414b());
                return;
            }
            if (!C26117w.m106867s(response.m160413a())) {
                C10808c.this.m41116u(response, this.f36415a, this.f36416b, this.f36417c);
            } else {
                C10808c.this.m41120y(this.f36416b, this.f36418d);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.upload.c$k */
    public interface k {
        /* renamed from: a */
        void mo33984a(long bytesWritten, long contentLength, boolean done);

        void onStart();
    }

    /* renamed from: C */
    public void m41102C(LifecycleOwner context, Uri file, Observer<Object> observer) {
        m41104E(context, null, null, file, observer);
    }

    /* renamed from: D */
    public void m41103D(LifecycleOwner context, k progressListener, Uri file, Observer<Object> observer) {
        m41104E(context, progressListener, null, file, observer);
    }

    /* renamed from: F */
    public void m41105F(LifecycleOwner context, CloudUploadConfig config, Uri file, Observer<Object> observer) {
        m41104E(context, null, config, file, observer);
    }

    /* renamed from: l */
    public void m41108l(LifecycleOwner context, List<Uri> list, Observer<Object> observer) {
        m41109m(context, list, null, observer);
    }

    /* renamed from: p */
    public final long[] m41112p(UriFile file) {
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

    /* renamed from: y */
    public final void m41120y(Observer observer, Result result) {
        result.setStatus(0);
        if (C0117a.m582d(result.getMessage())) {
            result.setMessage("访问接口异常");
        }
        observer.onChanged(result);
    }

    /* renamed from: q */
    public static C10808c m41099q() {
        if (f36380e == null) {
            synchronized (C10808c.class) {
                try {
                    if (f36380e == null) {
                        f36380e = new C10808c();
                    }
                } finally {
                }
            }
        }
        return f36380e;
    }

    /* renamed from: B */
    public final void m41101B(LifecycleOwner context, k progressListener, UriFile file, CloudUploadConfig config, MoocFileCrcResponse data, Observer observer) {
        C10818m c10818m;
        Result result = new Result();
        if (data.isExist()) {
            m41113r(file, data, observer);
            return;
        }
        String str = config.getUploadConfigs().get("uploadUrl");
        C6335d.m22919d().m23008u().mo22909i(f36379d, "startUploadCs::uploadUrl==" + str);
        if (C33960f.m137127c(str)) {
            m41120y(observer, result);
            return;
        }
        try {
            c10818m = new C10818m(file, new g(progressListener));
        } catch (Exception e11) {
            e11.printStackTrace();
            c10818m = null;
        }
        if (c10818m == null) {
            m41120y(observer, result);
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
        InterfaceC39530d<String> interfaceC39530dM140598r0 = ((InterfaceC35306b) c33346iM132429a.m135177l(2147483647L).m135180o(2147483647L).m135168c(C2987b.m4497r("", 0, "")).m160426g(InterfaceC35306b.class)).m140598r0(str, map, type.build());
        this.f36383c = interfaceC39530dM140598r0;
        interfaceC39530dM140598r0.mo160392i(new h(file, observer, progressListener, result));
    }

    /* renamed from: E */
    public void m41104E(LifecycleOwner context, k progressListener, CloudUploadConfig config, Uri file, Observer<Object> observer) {
        if (file != null) {
            if (progressListener != null) {
                progressListener.onStart();
            }
            UriFile.factory().mo22841d().mo22828a(C8104e.m30969l().m30979m(), file).observeForever(new b(observer, config, context, progressListener));
        }
    }

    /* renamed from: G */
    public final void m41106G(UriFile uriFile, LifecycleOwner context, k progressListener, CloudUploadConfig config, Observer<Object> observer) {
        MoocFileCrcResponse moocFileCrcResponse = new MoocFileCrcResponse();
        moocFileCrcResponse.setExist(false);
        m41101B(context, progressListener, uriFile, config, moocFileCrcResponse, observer);
    }

    /* renamed from: H */
    public final void m41107H(@Nullable UriFile uriFile, LifecycleOwner context, k progressListener, CloudUploadConfig config, Observer<Object> observer) {
        FileCrcResponse fileCrcResponse = new FileCrcResponse();
        fileCrcResponse.setExist(false);
        m41100A(context, progressListener, uriFile, config, fileCrcResponse, observer);
    }

    /* renamed from: m */
    public void m41109m(LifecycleOwner context, List<Uri> list, CloudUploadConfig uploadConfig, Observer<Object> observer) {
        this.f36382b = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.f36381a = arrayList;
        arrayList.addAll(list);
        if (list.size() > 0) {
            Iterator<Uri> it = list.iterator();
            while (it.hasNext()) {
                m41104E(context, null, uploadConfig, it.next(), observer);
            }
        }
    }

    /* renamed from: n */
    public void m41110n() {
        InterfaceC39530d<String> interfaceC39530d = this.f36383c;
        if (interfaceC39530d == null || !interfaceC39530d.isExecuted()) {
            return;
        }
        this.f36383c.cancel();
        this.f36383c = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m41111o(UriFile file) throws IOException {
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

    /* renamed from: r */
    public final void m41113r(UriFile uriFile, MoocFileCrcResponse moocFileCrcResponse, Observer observer) {
        try {
            Result result = new Result();
            String msg = moocFileCrcResponse.getMsg();
            CloudDiskFile1 data = moocFileCrcResponse.getData();
            result.setMessage(msg);
            result.setStatus(moocFileCrcResponse.getResult() ? 1 : 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("objectId", data.getObjectId());
            data.setParentPath(jSONObject.toString());
            result.setData(data);
            m41119x(result, data, uriFile, observer);
        } catch (Exception e11) {
            e11.printStackTrace();
            m41120y(observer, new Result());
        }
    }

    /* renamed from: s */
    public final void m41114s(UriFile uriFile, CloudUploadResponse cloudUploadResponse, Observer observer) {
        try {
            Result result = new Result();
            result.setMessage(cloudUploadResponse.getMsg());
            result.setStatus(cloudUploadResponse.getResult() ? 1 : 0);
            if (!cloudUploadResponse.getResult()) {
                m41120y(observer, result);
                return;
            }
            CloudDiskFile1 data = cloudUploadResponse.getData();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("objectId", data.getObjectId());
            data.setParentPath(jSONObject.toString());
            m41119x(result, data, uriFile, observer);
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(f36379d, (String) null, e11);
            m41120y(observer, new Result());
        }
    }

    /* renamed from: u */
    public final void m41116u(C39533e0<String> c39533e0, UriFile uriFile, Observer observer, k kVar) {
        try {
            JSONObject jSONObject = new JSONObject(c39533e0.m160413a());
            C6335d.m22919d().m23008u().mo22909i(f36379d, "handleUpload response::" + jSONObject.toString());
            Result result = new Result();
            boolean zOptBoolean = jSONObject.optBoolean("result");
            result.setMessage(jSONObject.optString("msg"));
            result.setStatus(zOptBoolean ? 1 : 0);
            if (!zOptBoolean) {
                m41120y(observer, result);
                return;
            }
            CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), CloudDiskFile1.class);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("objectId", cloudDiskFile1.getObjectId());
            cloudDiskFile1.setParentPath(jSONObject2.toString());
            result.setData(cloudDiskFile1);
            m41119x(result, cloudDiskFile1, uriFile, observer);
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(f36379d, (String) null, e11);
            m41120y(observer, new Result());
        }
    }

    /* renamed from: w */
    public final void m41118w(LifecycleOwner context, k progressListener, CloudUploadConfig config, UriFile uriFile, Observer observer) {
        String str = config.getUploadConfigs().get("uploadCrcUrl");
        C6335d.m22919d().m23008u().mo22909i(f36379d, "loadFileCrcFromCs::uploadCrcUrl==" + str);
        if (C33960f.m137127c(str)) {
            m41107H(uriFile, context, progressListener, config, observer);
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
        ((InterfaceC35306b) c33346iM132429a.m135176k(new d()).m135168c(C2987b.m4497r("", 0, "")).m160426g(InterfaceC35306b.class)).m140552b1(str, AccountManager.m97946E().m97969F().getPuid(), m41111o(uriFile)).observe(context, new c(context, progressListener, uriFile, config, observer));
    }

    /* renamed from: x */
    public final void m41119x(Result result, CloudDiskFile1 cloudDiskFile1, UriFile file, Observer observer) {
        if (this.f36381a == null) {
            result.setData(cloudDiskFile1);
            observer.onChanged(result);
            return;
        }
        try {
            long[] jArrM41112p = m41112p(file);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("objectid", cloudDiskFile1.getObjectId());
            jSONObject.put("resid", cloudDiskFile1.getResid());
            jSONObject.put("imgUrl", cloudDiskFile1.getPreviewUrl());
            jSONObject.put("width", jArrM41112p[0]);
            jSONObject.put("height", jArrM41112p[1]);
            jSONObject.put("size", file.length());
            jSONObject.put("localUri", file.getUri().toString());
            this.f36382b.add(jSONObject);
            if (this.f36382b.size() == this.f36381a.size()) {
                observer.onChanged(this.f36382b);
                this.f36381a = null;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: z */
    public final String m41121z(String uploadUrl, Map<String, String> mapParams) {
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
                        map.put(str4, mapParams.remove(str4));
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

    /* renamed from: A */
    public final void m41100A(LifecycleOwner context, k progressListener, UriFile file, CloudUploadConfig config, FileCrcResponse data, Observer observer) {
        C10818m c10818m;
        long readTimeOut;
        long writeTimeOut;
        C6335d.m22919d().m23008u().mo22909i(f36379d, "startUpload::");
        Result result = new Result();
        if (!data.isExist()) {
            try {
                c10818m = new C10818m(file, new i(progressListener));
            } catch (Exception e11) {
                e11.printStackTrace();
                c10818m = null;
            }
            if (c10818m == null) {
                m41120y(observer, result);
                return;
            }
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            HashMap map = new HashMap();
            if (config != null) {
                readTimeOut = config.getReadTimeOut();
                writeTimeOut = config.getWriteTimeOut();
                if (!config.getParams().isEmpty()) {
                    for (String str : config.getParams().keySet()) {
                        map.put(str, config.getParams().get(str));
                    }
                }
            } else {
                readTimeOut = 2147483647L;
                writeTimeOut = 2147483647L;
            }
            type.addFormDataPart("file", file.getName(), c10818m).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid());
            InterfaceC39530d<String> interfaceC39530dM140520M0 = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135177l(readTimeOut).m135180o(writeTimeOut).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140520M0(map, type.build());
            this.f36383c = interfaceC39530dM140520M0;
            interfaceC39530dM140520M0.mo160392i(new j(file, observer, progressListener, result));
            return;
        }
        m41115t(context, data, file, observer);
    }

    /* renamed from: t */
    public final void m41115t(LifecycleOwner context, FileCrcResponse data, UriFile file, Observer observer) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140545Z(AccountManager.m97946E().m97969F().getPuid(), file.length(), file.getName(), System.currentTimeMillis(), data.getData().getCrc()).observe(context, new a(file, observer));
    }

    /* renamed from: v */
    public final void m41117v(LifecycleOwner context, k progressListener, CloudUploadConfig config, UriFile file, Observer observer) {
        C6335d.m22919d().m23008u().mo22909i(f36379d, "loadFileCrc::");
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new f()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140546Z0(AccountManager.m97946E().m97969F().getPuid(), m41111o(file)).observe(context, new e(context, progressListener, file, config, observer));
    }
}
