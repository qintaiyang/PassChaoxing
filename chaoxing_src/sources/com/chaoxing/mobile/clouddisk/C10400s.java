package com.chaoxing.mobile.clouddisk;

import ae.C0133a;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.StringUtils;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.attachment.model.MicroCourse;
import com.chaoxing.mobile.clouddisk.C10412t;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse;
import com.chaoxing.mobile.clouddisk.bean.FileCrcResponse;
import com.chaoxing.mobile.clouddisk.upload.C10818m;
import com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g;
import com.chaoxing.mobile.forward.ForwardHeader;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.resource.C21232n;
import com.chaoxing.mobile.resource.ResMicroCourse;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import org.json.JSONArray;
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
/* renamed from: com.chaoxing.mobile.clouddisk.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10400s {

    /* renamed from: b */
    public static C10400s f35119b = null;

    /* renamed from: c */
    public static final int f35120c = 0;

    /* renamed from: d */
    public static final int f35121d = 1;

    /* renamed from: a */
    public InterfaceC39530d<String> f35122a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$a */
    public class a extends AbstractC33340c<CloudBaseResponse> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$a0 */
    public class a0 extends AbstractC33340c<CloudBaseResponse> {
        public a0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$b */
    public class b implements Observer<C32518b<FileCrcResponse>> {

        /* renamed from: a */
        public final /* synthetic */ Context f35125a;

        /* renamed from: b */
        public final /* synthetic */ UriFile f35126b;

        /* renamed from: c */
        public final /* synthetic */ CloudDiskFile1 f35127c;

        /* renamed from: d */
        public final /* synthetic */ CloudDiskFile1 f35128d;

        /* renamed from: e */
        public final /* synthetic */ h0 f35129e;

        public b(final Context val$context, final UriFile val$saveFile, final CloudDiskFile1 val$chooseFolder, final CloudDiskFile1 val$rootFolder, final h0 val$onSaveCallbacks) {
            this.f35125a = val$context;
            this.f35126b = val$saveFile;
            this.f35127c = val$chooseFolder;
            this.f35128d = val$rootFolder;
            this.f35129e = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<FileCrcResponse> apiResponse) {
            h0 h0Var;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    FileCrcResponse fileCrcResponse = apiResponse.f125855c;
                    if (fileCrcResponse != null) {
                        C10400s.this.m39678q(this.f35125a, fileCrcResponse, AccountManager.m97946E().m97969F(), this.f35126b, this.f35127c, this.f35128d, this.f35129e);
                        return;
                    }
                    h0 h0Var2 = this.f35129e;
                    if (h0Var2 != null) {
                        h0Var2.mo34947a(0, apiResponse.f125856d.getMessage());
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d() && (h0Var = this.f35129e) != null) {
                    h0Var.mo34947a(0, apiResponse.f125856d.getMessage());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$b0 */
    public class b0 implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ h0 f35131a;

        public b0(final h0 val$onSaveCallbacks) {
            this.f35131a = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            h0 h0Var;
            h0 h0Var2;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                    if (cloudBaseResponse != null && (h0Var2 = this.f35131a) != null) {
                        h0Var2.mo34947a(1, cloudBaseResponse.getMsg());
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d() && (h0Var = this.f35131a) != null) {
                    h0Var.mo34947a(0, apiResponse.f125856d.getMessage());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$c */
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
    /* renamed from: com.chaoxing.mobile.clouddisk.s$c0 */
    public class c0 extends AbstractC33340c<CloudBaseResponse> {
        public c0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$d */
    public class d implements Observer<C32518b<FileCrcResponse>> {

        /* renamed from: a */
        public final /* synthetic */ Context f35135a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f35136b;

        /* renamed from: c */
        public final /* synthetic */ CloudDiskFile1 f35137c;

        /* renamed from: d */
        public final /* synthetic */ CloudDiskFile1 f35138d;

        /* renamed from: e */
        public final /* synthetic */ h0 f35139e;

        public d(final Context val$context, final Attachment val$saveFile, final CloudDiskFile1 val$saveFolder, final CloudDiskFile1 val$rootFolder, final h0 val$onSaveCallbacks) {
            this.f35135a = val$context;
            this.f35136b = val$saveFile;
            this.f35137c = val$saveFolder;
            this.f35138d = val$rootFolder;
            this.f35139e = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<FileCrcResponse> apiResponse) {
            h0 h0Var;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    FileCrcResponse fileCrcResponse = apiResponse.f125855c;
                    if (fileCrcResponse != null) {
                        if (fileCrcResponse.getData() != null) {
                            C10400s.this.m39677p(this.f35135a, apiResponse.f125855c.getData().getObjectid(), AccountManager.m97946E().m97969F(), this.f35136b, this.f35137c, this.f35138d, this.f35139e);
                            return;
                        }
                        h0 h0Var2 = this.f35139e;
                        if (h0Var2 != null) {
                            h0Var2.mo34947a(0, apiResponse.f125855c.getMsg());
                            return;
                        }
                        return;
                    }
                    h0 h0Var3 = this.f35139e;
                    if (h0Var3 != null) {
                        h0Var3.mo34947a(0, apiResponse.f125856d.getMessage());
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d() && (h0Var = this.f35139e) != null) {
                    h0Var.mo34947a(0, apiResponse.f125856d.getMessage());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$d0 */
    public class d0 implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ h0 f35141a;

        public d0(final h0 val$onSaveCallbacks) {
            this.f35141a = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            h0 h0Var;
            h0 h0Var2;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                    if (cloudBaseResponse != null && (h0Var2 = this.f35141a) != null) {
                        h0Var2.mo34947a(1, cloudBaseResponse.getMsg());
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d() && (h0Var = this.f35141a) != null) {
                    h0Var.mo34947a(0, apiResponse.f125856d.getMessage());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$e */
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
    /* renamed from: com.chaoxing.mobile.clouddisk.s$e0 */
    public class e0 extends AbstractC33340c<CloudBaseResponse> {
        public e0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$f */
    public class f implements Observer<C32518b<CloudUploadResponse>> {

        /* renamed from: a */
        public final /* synthetic */ h0 f35145a;

        public f(final h0 val$onSaveCallbacks) {
            this.f35145a = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudUploadResponse> apiResponse) {
            h0 h0Var;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudUploadResponse cloudUploadResponse = apiResponse.f125855c;
                    if (cloudUploadResponse != null) {
                        if (cloudUploadResponse.getResult()) {
                            h0 h0Var2 = this.f35145a;
                            if (h0Var2 != null) {
                                h0Var2.mo34947a(1, "保存成功");
                                return;
                            }
                            return;
                        }
                        h0 h0Var3 = this.f35145a;
                        if (h0Var3 != null) {
                            h0Var3.mo34947a(0, "保存文件失败");
                            return;
                        }
                        return;
                    }
                    h0 h0Var4 = this.f35145a;
                    if (h0Var4 != null) {
                        h0Var4.mo34947a(0, "保存文件失败");
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d() && (h0Var = this.f35145a) != null) {
                    h0Var.mo34947a(0, "保存文件失败");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$f0 */
    public class f0 implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ h0 f35147a;

        public f0(final h0 val$onSaveCallbacks) {
            this.f35147a = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            h0 h0Var;
            h0 h0Var2;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                    if (cloudBaseResponse != null && (h0Var2 = this.f35147a) != null) {
                        h0Var2.mo34947a(1, cloudBaseResponse.getMsg());
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d() && (h0Var = this.f35147a) != null) {
                    h0Var.mo34947a(0, apiResponse.f125856d.getMessage());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$g */
    public class g extends AbstractC33340c<CloudUploadResponse> {
        public g() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudUploadResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudUploadResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudUploadResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$g0 */
    public interface g0 extends h0 {
        /* renamed from: b */
        void mo39701b(int code, CloudDiskFile1 cloudDiskFile1);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$h */
    public class h implements Observer<C32518b<CloudUploadResponse>> {

        /* renamed from: a */
        public final /* synthetic */ h0 f35150a;

        public h(final h0 val$onSaveCallbacks) {
            this.f35150a = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudUploadResponse> apiResponse) {
            h0 h0Var;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudUploadResponse cloudUploadResponse = apiResponse.f125855c;
                    if (cloudUploadResponse != null) {
                        if (cloudUploadResponse.getResult()) {
                            h0 h0Var2 = this.f35150a;
                            if (h0Var2 != null) {
                                h0Var2.mo34947a(1, "保存成功");
                                return;
                            }
                            return;
                        }
                        h0 h0Var3 = this.f35150a;
                        if (h0Var3 != null) {
                            h0Var3.mo34947a(0, "保存文件失败");
                            return;
                        }
                        return;
                    }
                    h0 h0Var4 = this.f35150a;
                    if (h0Var4 != null) {
                        h0Var4.mo34947a(0, "保存文件失败");
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d() && (h0Var = this.f35150a) != null) {
                    h0Var.mo34947a(0, "保存文件失败");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$h0 */
    public interface h0 {
        /* renamed from: a */
        void mo34947a(int code, String message);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$i */
    public class i extends AbstractC33340c<CloudUploadResponse> {
        public i() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudUploadResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudUploadResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudUploadResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$i0 */
    public interface i0 extends g0 {
        void onProgress(long upload, long total);

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$j */
    public class j implements InterfaceC10812g {

        /* renamed from: a */
        public final /* synthetic */ h0 f35153a;

        public j(final h0 val$onSaveCallbacks) {
            this.f35153a = val$onSaveCallbacks;
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            h0 h0Var = this.f35153a;
            if (h0Var instanceof i0) {
                ((i0) h0Var).onProgress(bytesWritten, contentLength);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$k */
    public class k implements C10412t.e {

        /* renamed from: a */
        public final /* synthetic */ h0 f35155a;

        /* renamed from: b */
        public final /* synthetic */ Context f35156b;

        @Override // com.chaoxing.mobile.clouddisk.C10412t.e
        /* renamed from: a */
        public void mo39704a(int code, String message) {
            if (code == 1) {
                this.f35155a.mo34947a(1, "");
                C6518a.m23606k(this.f35156b, "速课保存到云盘成功").m23623s();
            } else {
                this.f35155a.mo34947a(0, message);
                C6518a.m23606k(this.f35156b, "速课保存到云盘失败").m23623s();
            }
        }

        public k(final h0 val$onSaveCallbacks, final Context val$context) {
            this.f35155a = val$onSaveCallbacks;
            this.f35156b = val$context;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$l */
    public class l implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ h0 f35158a;

        public l(final h0 val$onSaveCallbacks) {
            this.f35158a = val$onSaveCallbacks;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
            h0 h0Var = this.f35158a;
            if (h0Var != null) {
                h0Var.mo34947a(0, t11.getMessage());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g()) {
                if (!C26117w.m106867s(response.m160413a())) {
                    C10400s.this.m39679r(response, this.f35158a);
                }
            } else {
                h0 h0Var = this.f35158a;
                if (h0Var != null) {
                    h0Var.mo34947a(0, "网络异常");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$m */
    public class m implements InterfaceC10812g {

        /* renamed from: a */
        public final /* synthetic */ h0 f35160a;

        public m(final h0 val$onSaveCallbacks) {
            this.f35160a = val$onSaveCallbacks;
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            h0 h0Var = this.f35160a;
            if (h0Var instanceof i0) {
                ((i0) h0Var).onProgress(bytesWritten, contentLength);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$n */
    public class n implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ h0 f35162a;

        public n(final h0 val$onSaveCallbacks) {
            this.f35162a = val$onSaveCallbacks;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
            h0 h0Var = this.f35162a;
            if (h0Var != null) {
                h0Var.mo34947a(0, t11.getMessage());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                C10400s.this.m39679r(response, this.f35162a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$o */
    public class o implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ h0 f35164a;

        public o(final h0 val$onSaveCallbacks) {
            this.f35164a = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            h0 h0Var;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                    if (cloudBaseResponse != null) {
                        h0 h0Var2 = this.f35164a;
                        if (h0Var2 != null) {
                            h0Var2.mo34947a(1, cloudBaseResponse.getMsg());
                            return;
                        }
                        return;
                    }
                    h0 h0Var3 = this.f35164a;
                    if (h0Var3 != null) {
                        h0Var3.mo34947a(0, "文件不存在！");
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d() && (h0Var = this.f35164a) != null) {
                    h0Var.mo34947a(0, apiResponse.f125856d.getMessage());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$p */
    public class p extends AbstractC33340c<CloudBaseResponse> {
        public p() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$q */
    public class q implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ h0 f35167a;

        public q(final h0 val$onSaveCallbacks) {
            this.f35167a = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            h0 h0Var;
            h0 h0Var2;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                    if (cloudBaseResponse != null && (h0Var2 = this.f35167a) != null) {
                        h0Var2.mo34947a(1, cloudBaseResponse.getMsg());
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d() && (h0Var = this.f35167a) != null) {
                    h0Var.mo34947a(0, apiResponse.f125856d.getMessage());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$r */
    public class r extends AbstractC33340c<CloudBaseResponse> {
        public r() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$s */
    public class s implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ h0 f35170a;

        public s(final h0 val$onSaveCallbacks) {
            this.f35170a = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            h0 h0Var;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                    if (cloudBaseResponse != null) {
                        if (cloudBaseResponse != null) {
                            h0 h0Var2 = this.f35170a;
                            if (h0Var2 != null) {
                                h0Var2.mo34947a(1, cloudBaseResponse.getMsg());
                                return;
                            }
                            return;
                        }
                        h0 h0Var3 = this.f35170a;
                        if (h0Var3 != null) {
                            h0Var3.mo34947a(0, "文件不存在！");
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d() && (h0Var = this.f35170a) != null) {
                    h0Var.mo34947a(0, apiResponse.f125856d.getMessage());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$t */
    public class t extends AbstractC33340c<CloudBaseResponse> {
        public t() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$u */
    public class u implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ h0 f35173a;

        public u(final h0 val$onSaveCallbacks) {
            this.f35173a = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            h0 h0Var;
            h0 h0Var2;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                    if (cloudBaseResponse != null && (h0Var2 = this.f35173a) != null) {
                        h0Var2.mo34947a(1, cloudBaseResponse.getMsg());
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d() && (h0Var = this.f35173a) != null) {
                    h0Var.mo34947a(0, apiResponse.f125856d.getMessage());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$v */
    public class v implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ Context f35175a;

        /* renamed from: b */
        public final /* synthetic */ CloudDiskFile1 f35176b;

        /* renamed from: c */
        public final /* synthetic */ CloudDiskFile1 f35177c;

        /* renamed from: d */
        public final /* synthetic */ h0 f35178d;

        public v(final Context val$context, final CloudDiskFile1 val$chooseFolder, final CloudDiskFile1 val$rootFolder, final h0 val$onSaveCallbacks) {
            this.f35175a = val$context;
            this.f35176b = val$chooseFolder;
            this.f35177c = val$rootFolder;
            this.f35178d = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            C10400s.this.m39671i(this.f35175a, uriFile, this.f35176b, this.f35177c, this.f35178d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$w */
    public class w extends AbstractC33340c<CloudBaseResponse> {
        public w() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$x */
    public class x implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ h0 f35181a;

        public x(final h0 val$onSaveCallbacks) {
            this.f35181a = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            h0 h0Var;
            h0 h0Var2;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                    if (cloudBaseResponse != null && (h0Var2 = this.f35181a) != null) {
                        h0Var2.mo34947a(1, cloudBaseResponse.getMsg());
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d() && (h0Var = this.f35181a) != null) {
                    h0Var.mo34947a(0, apiResponse.f125856d.getMessage());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$y */
    public class y extends AbstractC33340c<CloudBaseResponse> {
        public y() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.s$z */
    public class z implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ h0 f35184a;

        public z(final h0 val$onSaveCallbacks) {
            this.f35184a = val$onSaveCallbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            h0 h0Var;
            h0 h0Var2;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                    if (cloudBaseResponse != null && (h0Var2 = this.f35184a) != null) {
                        h0Var2.mo34947a(1, cloudBaseResponse.getMsg());
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d() && (h0Var = this.f35184a) != null) {
                    h0Var.mo34947a(0, apiResponse.f125856d.getMessage());
                }
            }
        }
    }

    /* renamed from: e */
    public void m39667e(Context context, List<Attachment> attachments, SourceData sourceData, CloudDiskFile1 saveFolder, CloudDiskFile1 rootFolder, h0 onSaveCallbacks) {
        m39668f(context, attachments, sourceData, saveFolder, onSaveCallbacks);
    }

    /* renamed from: n */
    public static C10400s m39658n(Context context) {
        if (f35119b == null) {
            synchronized (C10400s.class) {
                try {
                    if (f35119b == null) {
                        f35119b = new C10400s();
                    }
                } finally {
                }
            }
        }
        return f35119b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C */
    public final void m39661C(Context context, Account account, AttVideo attVideo, CloudDiskFile1 saveFolder, h0 onSaveCallbacks) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("fldid", saveFolder.getResid() == null ? "" : saveFolder.getResid());
        map.put("shareid", saveFolder.getShareInfo().getShareid() == null ? "" : saveFolder.getShareInfo().getShareid());
        map.put("fleid", attVideo.getResid() == null ? "" : attVideo.getResid());
        map.put("objectid", attVideo.getObjectId2() != null ? attVideo.getObjectId2() : "");
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new r()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140514J0(map).observe((LifecycleOwner) context, new q(onSaveCallbacks));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: E */
    public final void m39663E(Context context, Account account, AttVoice attVoice, CloudDiskFile1 saveFolder, h0 onSaveCallbacks) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("fldid", saveFolder.getResid() == null ? "" : saveFolder.getResid());
        map.put("shareid", saveFolder.getShareInfo().getShareid() == null ? "" : saveFolder.getShareInfo().getShareid());
        map.put("objectid", attVoice.getObjectId2() != null ? attVoice.getObjectId2() : "");
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new w()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140514J0(map).observe((LifecycleOwner) context, new u(onSaveCallbacks));
    }

    /* renamed from: G */
    public final void m39665G(Context context, UriFile saveFile, CloudDiskFile1 saveFolder, h0 onSaveCallbacks) {
        C10818m c10818m;
        try {
            c10818m = new C10818m(saveFile, new j(onSaveCallbacks));
        } catch (Exception e11) {
            e11.printStackTrace();
            c10818m = null;
        }
        if (c10818m == null) {
            if (onSaveCallbacks != null) {
                onSaveCallbacks.mo34947a(0, "文件读取异常");
            }
        } else {
            InterfaceC39530d<String> interfaceC39530dM140550b = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140550b(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", saveFile.getName(), c10818m).addFormDataPart("fldid", saveFolder.getResid()).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid()).build());
            this.f35122a = interfaceC39530dM140550b;
            interfaceC39530dM140550b.mo160392i(new l(onSaveCallbacks));
        }
    }

    /* renamed from: H */
    public final void m39666H(Context context, UriFile saveFile, CloudDiskFile1 saveFolder, h0 onSaveCallbacks) {
        C10818m c10818m;
        try {
            c10818m = new C10818m(saveFile, new m(onSaveCallbacks));
        } catch (Exception e11) {
            e11.printStackTrace();
            c10818m = null;
        }
        if (c10818m == null) {
            if (onSaveCallbacks != null) {
                onSaveCallbacks.mo34947a(0, "文件读取异常");
            }
        } else {
            InterfaceC39530d<String> interfaceC39530dM140592p = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140592p(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", saveFile.getName(), c10818m).addFormDataPart("fldid", saveFolder.getResid()).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid()).addFormDataPart("shareid", saveFolder.getShareInfo().getShareid()).build());
            this.f35122a = interfaceC39530dM140592p;
            interfaceC39530dM140592p.mo160392i(new n(onSaveCallbacks));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public final void m39668f(Context context, List<Attachment> attachments, SourceData sourceData, CloudDiskFile1 saveFolder, h0 onSaveCallbacks) {
        HashMap<String, Object> map = new HashMap<>();
        JSONArray jSONArray = new JSONArray();
        for (Attachment attachment : attachments) {
            JSONObject jSONObject = new JSONObject();
            if (attachment.getAtt_clouddisk() != null) {
                AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
                try {
                    jSONObject.put("srcPuid", att_clouddisk.getPuid());
                    if (StringUtils.isEmpty(att_clouddisk.getResid())) {
                        jSONObject.put("objectId", att_clouddisk.getObjectId());
                    } else {
                        jSONObject.put("srcResid", att_clouddisk.getResid());
                    }
                    jSONObject.put("resType", 1);
                    jSONObject.put("resName", att_clouddisk.getName());
                    jSONArray.put(jSONObject);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            } else if (attachment.getAtt_cloudFolder() != null) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C0133a.m637b(C0133a.m642g(attachment.getAtt_cloudFolder()), CloudDiskFile1.class);
                try {
                    jSONObject.put("srcPuid", cloudDiskFile1.getPuid());
                    jSONObject.put("srcResid", cloudDiskFile1.getResid());
                    jSONObject.put("resType", 2);
                    jSONObject.put("resName", cloudDiskFile1.getName());
                    jSONArray.put(jSONObject);
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
            } else if (attachment.getAtt_video() != null) {
                AttVideo att_video = attachment.getAtt_video();
                try {
                    jSONObject.put("objectId", att_video.getObjectId2());
                    jSONObject.put("resType", 1);
                    jSONObject.put("resName", att_video.getFileTitle());
                    jSONArray.put(jSONObject);
                } catch (JSONException e13) {
                    e13.printStackTrace();
                }
            } else if (attachment.getAtt_voice() != null) {
                AttVoice att_voice = attachment.getAtt_voice();
                try {
                    jSONObject.put("objectId", att_voice.getObjectId2());
                    jSONObject.put("resType", 1);
                    String type = att_voice.getType();
                    String fileTitle = att_voice.getFileTitle();
                    if (att_voice.getFileTitle().lastIndexOf(C3734b.f7400h) == -1) {
                        fileTitle = fileTitle + C3734b.f7400h + type;
                    } else if (!Objects.equals(type, fileTitle.substring(fileTitle.lastIndexOf(C3734b.f7400h) + 1))) {
                        fileTitle = fileTitle + C3734b.f7400h + type;
                    }
                    jSONObject.put("resName", fileTitle);
                    jSONArray.put(jSONObject);
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
            } else {
                Resource resourceM51629y = ForwardHeader.m51629y(attachment, sourceData);
                if (resourceM51629y != null) {
                    try {
                        jSONObject.put("resType", resourceM51629y.getCataid());
                        jSONObject.put("resName", C10851y.m41377a(resourceM51629y));
                        jSONObject.put("extInfo", C0133a.m642g(resourceM51629y));
                        jSONArray.put(jSONObject);
                    } catch (JSONException e15) {
                        e15.printStackTrace();
                    }
                }
            }
        }
        if (jSONArray.length() < 1) {
            onSaveCallbacks.mo34947a(0, "保存失败");
            return;
        }
        map.put("destPuid", saveFolder.getPuid());
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("destFolderId", saveFolder.getResid() == null ? "" : saveFolder.getResid());
        map.put("resArray", jSONArray.toString());
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new y()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140504E0(map).observe((LifecycleOwner) context, new x(onSaveCallbacks));
    }

    /* renamed from: g */
    public void m39669g() {
        InterfaceC39530d<String> interfaceC39530d = this.f35122a;
        if (interfaceC39530d == null || !interfaceC39530d.isExecuted()) {
            return;
        }
        this.f35122a.cancel();
        this.f35122a = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public final void m39670h(Context context, Account account, Attachment saveFile, CloudDiskFile1 saveFolder, CloudDiskFile1 rootFolder, h0 onSaveCallbacks) {
        String objectId;
        String str;
        String objectId2;
        if (29 == saveFile.getAttachmentType()) {
            AttVideo att_video = saveFile.getAtt_video();
            if (att_video == null) {
                return;
            }
            objectId = att_video.getObjectId();
            objectId2 = att_video.getObjectId2();
        } else {
            if (26 != saveFile.getAttachmentType()) {
                objectId = "";
                str = "";
                if ((C33960f.m137137m(str) || !Objects.equals(objectId, str)) && !C26117w.m106867s(objectId)) {
                    ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new e()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140546Z0(AccountManager.m97946E().m97969F().getPuid(), objectId).observe((LifecycleOwner) context, new d(context, saveFile, saveFolder, rootFolder, onSaveCallbacks));
                    return;
                } else {
                    m39677p(context, str, account, saveFile, saveFolder, rootFolder, onSaveCallbacks);
                }
            }
            AttVoice att_voice = saveFile.getAtt_voice();
            if (att_voice == null) {
                return;
            }
            objectId = att_voice.getObjectId();
            objectId2 = att_voice.getObjectId2();
        }
        str = objectId2;
        if (C33960f.m137137m(str)) {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new e()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140546Z0(AccountManager.m97946E().m97969F().getPuid(), objectId).observe((LifecycleOwner) context, new d(context, saveFile, saveFolder, rootFolder, onSaveCallbacks));
            return;
        } else {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new e()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140546Z0(AccountManager.m97946E().m97969F().getPuid(), objectId).observe((LifecycleOwner) context, new d(context, saveFile, saveFolder, rootFolder, onSaveCallbacks));
            return;
        }
        m39677p(context, str, account, saveFile, saveFolder, rootFolder, onSaveCallbacks);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m39675m(UriFile file) throws IOException {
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

    /* renamed from: o */
    public final Resource m39676o(MicroCourse att_micro_course) {
        ResMicroCourse resMicroCourse = new ResMicroCourse();
        resMicroCourse.setCover(att_micro_course.getCover());
        resMicroCourse.setInsertTime(att_micro_course.getInsertTime());
        resMicroCourse.setPuid(att_micro_course.getPuid());
        resMicroCourse.setTitle(att_micro_course.getTitle());
        resMicroCourse.setUrl(att_micro_course.getUrl());
        resMicroCourse.setUuid(att_micro_course.getUuid());
        Resource resource = new Resource();
        resource.setCataid("100000026");
        resource.setCataName(C21232n.f78072K.get("100000026"));
        resource.setKey(resMicroCourse.getUuid());
        resource.setContent(C41243d.m166798a().m107913D(resMicroCourse));
        return resource;
    }

    /* renamed from: p */
    public final void m39677p(Context context, String objectId, Account account, Attachment saveFile, CloudDiskFile1 saveFolder, CloudDiskFile1 rootFolder, h0 onSaveCallbacks) {
        AttVoice att_voice;
        if (29 == saveFile.getAttachmentType()) {
            AttVideo att_video = saveFile.getAtt_video();
            if (att_video == null) {
                return;
            }
            att_video.setObjectId2(objectId);
            if (C10355f0.m39497o0(saveFolder)) {
                m39660B(context, account, att_video, saveFolder, onSaveCallbacks);
                return;
            } else {
                m39661C(context, account, att_video, saveFolder, onSaveCallbacks);
                return;
            }
        }
        if (26 != saveFile.getAttachmentType() || (att_voice = saveFile.getAtt_voice()) == null) {
            return;
        }
        att_voice.setObjectId2(objectId);
        if (C10355f0.m39497o0(saveFolder)) {
            m39662D(context, account, att_voice, saveFolder, onSaveCallbacks);
        } else {
            m39663E(context, account, att_voice, saveFolder, onSaveCallbacks);
        }
    }

    /* renamed from: q */
    public final void m39678q(Context context, FileCrcResponse response, Account account, UriFile saveFile, CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder, h0 onSaveCallbacks) {
        if (saveFile != null) {
            if (response.isExist()) {
                m39672j(context, response, AccountManager.m97946E().m97969F(), saveFile, chooseFolder, rootFolder, onSaveCallbacks);
            } else {
                m39664F(context, saveFile, chooseFolder, rootFolder, onSaveCallbacks);
            }
        }
    }

    /* renamed from: r */
    public final void m39679r(C39533e0<String> data, h0 onSaveCallbacks) {
        try {
            JSONObject jSONObject = new JSONObject(data.m160413a());
            if (jSONObject.optBoolean("result")) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C0133a.m637b(jSONObject.optJSONObject("data").toString(), CloudDiskFile1.class);
                if (onSaveCallbacks != null && (onSaveCallbacks instanceof g0)) {
                    ((g0) onSaveCallbacks).mo39701b(1, cloudDiskFile1);
                }
            }
            if (((CloudBaseResponse) C41243d.m166798a().m107935r(data.m160413a(), CloudBaseResponse.class)).getResult()) {
                if (onSaveCallbacks != null) {
                    onSaveCallbacks.mo34947a(1, "保存成功");
                }
            } else if (onSaveCallbacks != null) {
                onSaveCallbacks.mo34947a(0, "保存失败");
            }
        } catch (Exception e11) {
            if (onSaveCallbacks != null) {
                onSaveCallbacks.mo34947a(0, "保存失败");
            }
            e11.printStackTrace();
        }
    }

    /* renamed from: s */
    public void m39680s(Context context, Attachment saveFile, CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder, h0 onSaveCallbacks) {
        if (18 == saveFile.getAttachmentType()) {
            AttCloudDiskFile att_clouddisk = saveFile.getAtt_clouddisk();
            if (att_clouddisk == null) {
                return;
            }
            m39681t(context, AccountManager.m97946E().m97969F(), att_clouddisk, chooseFolder, rootFolder, onSaveCallbacks);
            return;
        }
        if (38 == saveFile.getAttachmentType()) {
            CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C0133a.m637b(C0133a.m642g(saveFile.getAtt_cloudFolder()), CloudDiskFile1.class);
            if (cloudDiskFile1 == null) {
                return;
            }
            m39683v(context, AccountManager.m97946E().m97969F(), cloudDiskFile1, chooseFolder, rootFolder, onSaveCallbacks);
            return;
        }
        if (41 == saveFile.getAttachmentType()) {
            m39659A(context, saveFile, chooseFolder, onSaveCallbacks);
        } else {
            m39670h(context, AccountManager.m97946E().m97969F(), saveFile, chooseFolder, rootFolder, onSaveCallbacks);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public final void m39682u(Context context, Account account, AttCloudDiskFile attCloudDiskFile, CloudDiskFile1 saveFolder, h0 onSaveCallbacks) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("fldid", saveFolder.getResid() == null ? "" : saveFolder.getResid());
        map.put("sarepuid", attCloudDiskFile.getPuid() == null ? "" : attCloudDiskFile.getPuid());
        map.put("objectid", attCloudDiskFile.getFileId() == null ? "" : attCloudDiskFile.getFileId());
        map.put("fleid", attCloudDiskFile.getResid() == null ? "" : attCloudDiskFile.getResid());
        map.put("fn", attCloudDiskFile.getName() != null ? attCloudDiskFile.getName() : "");
        if (attCloudDiskFile.getExtinfo() != null) {
            map.put("extinfo", C10355f0.m39436B(attCloudDiskFile.getExtinfo()));
            map.put("type", Integer.valueOf(C10355f0.m39438C(attCloudDiskFile.getExtinfo())));
        }
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new e0()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140565g(map).observe((LifecycleOwner) context, new d0(onSaveCallbacks));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y */
    public final void m39686y(Context context, Account account, AttCloudDiskFile attCloudDiskFile, CloudDiskFile1 saveFolder, h0 onSaveCallbacks) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("fldid", saveFolder.getResid() == null ? "" : saveFolder.getResid());
        map.put("shareid", saveFolder.getShareInfo().getShareid() == null ? "" : saveFolder.getShareInfo().getShareid());
        map.put("fleid", attCloudDiskFile.getResid() == null ? "" : attCloudDiskFile.getResid());
        map.put("frompuid", attCloudDiskFile.getPuid() == null ? "" : attCloudDiskFile.getPuid());
        map.put("objectid", attCloudDiskFile.getFileId() != null ? attCloudDiskFile.getFileId() : "");
        if (attCloudDiskFile.getExtinfo() != null) {
            map.put("extinfo", C10355f0.m39436B(attCloudDiskFile.getExtinfo()));
            map.put("type", Integer.valueOf(C10355f0.m39438C(attCloudDiskFile.getExtinfo())));
        }
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new a()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140514J0(map).observe((LifecycleOwner) context, new f0(onSaveCallbacks));
    }

    /* renamed from: z */
    public void m39687z(Context context, Uri file, CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder, h0 onSaveCallbacks) {
        if (onSaveCallbacks instanceof i0) {
            ((i0) onSaveCallbacks).onStart();
        }
        UriFile.factory().mo22841d().mo22828a(C8104e.m30969l().m30979m(), file).observeForever(new v(context, chooseFolder, rootFolder, onSaveCallbacks));
    }

    /* renamed from: A */
    public final void m39659A(Context context, Attachment saveFile, CloudDiskFile1 chooseFolder, h0 onSaveCallbacks) {
        MicroCourse att_micro_course = saveFile.getAtt_micro_course();
        if (att_micro_course == null) {
            if (onSaveCallbacks != null) {
                onSaveCallbacks.mo34947a(0, "速课信息有误！");
                return;
            }
            return;
        }
        C10412t.m39772a(context).m39774c(context, m39676o(att_micro_course), chooseFolder, new k(onSaveCallbacks, context), 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B */
    public final void m39660B(Context context, Account account, AttVideo attVideo, CloudDiskFile1 saveFolder, h0 onSaveCallbacks) {
        String resid;
        String objectId2;
        String fileTitle = attVideo.getFileTitle();
        if (!C26117w.m106865q(fileTitle) && fileTitle.lastIndexOf(C3734b.f7400h) == -1) {
            fileTitle = fileTitle + C3734b.f7400h + attVideo.getType();
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        String resid2 = "";
        if (saveFolder.getResid() == null) {
            resid = "";
        } else {
            resid = saveFolder.getResid();
        }
        map.put("fldid", resid);
        map.put("sarepuid", "");
        if (attVideo.getObjectId2() == null) {
            objectId2 = "";
        } else {
            objectId2 = attVideo.getObjectId2();
        }
        map.put("objectid", objectId2);
        if (attVideo.getResid() != null) {
            resid2 = attVideo.getResid();
        }
        map.put("fleid", resid2);
        map.put("fn", fileTitle);
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new p()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140565g(map).observe((LifecycleOwner) context, new o(onSaveCallbacks));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D */
    public final void m39662D(Context context, Account account, AttVoice attVoice, CloudDiskFile1 saveFolder, h0 onSaveCallbacks) {
        String resid;
        String fileTitle = attVoice.getFileTitle();
        if (!C26117w.m106865q(fileTitle)) {
            if (fileTitle.lastIndexOf(C3734b.f7400h) == -1) {
                fileTitle = fileTitle + C3734b.f7400h + attVoice.getType();
            } else if (!C10355f0.m39472c(fileTitle.substring(fileTitle.lastIndexOf(C3734b.f7400h) + 1, fileTitle.length()))) {
                fileTitle = fileTitle + C3734b.f7400h + attVoice.getType();
            }
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        String objectId2 = "";
        if (saveFolder.getResid() == null) {
            resid = "";
        } else {
            resid = saveFolder.getResid();
        }
        map.put("fldid", resid);
        if (attVoice.getObjectId2() != null) {
            objectId2 = attVoice.getObjectId2();
        }
        map.put("objectid", objectId2);
        map.put("fn", fileTitle);
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new t()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140565g(map).observe((LifecycleOwner) context, new s(onSaveCallbacks));
    }

    /* renamed from: F */
    public final void m39664F(Context context, UriFile saveFile, CloudDiskFile1 saveFolder, CloudDiskFile1 rootFolder, h0 onSaveCallbacks) {
        if (!C10355f0.m39497o0(saveFolder)) {
            m39666H(context, saveFile, saveFolder, onSaveCallbacks);
        } else {
            m39665G(context, saveFile, saveFolder, onSaveCallbacks);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final void m39671i(Context context, UriFile saveFile, CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder, h0 onSaveCallbacks) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new c()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140546Z0(AccountManager.m97946E().m97969F().getPuid(), m39675m(saveFile)).observe((LifecycleOwner) context, new b(context, saveFile, chooseFolder, rootFolder, onSaveCallbacks));
    }

    /* renamed from: j */
    public final void m39672j(Context context, FileCrcResponse response, Account account, UriFile saveFile, CloudDiskFile1 saveFolder, CloudDiskFile1 rootFolder, h0 onSaveCallbacks) {
        if (!C10355f0.m39497o0(saveFolder)) {
            m39674l(context, response, saveFile, saveFolder, onSaveCallbacks);
        } else {
            m39673k(context, response, saveFile, saveFolder, onSaveCallbacks);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public final void m39673k(Context context, FileCrcResponse response, UriFile saveFile, CloudDiskFile1 saveFolder, h0 onSaveCallbacks) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new i()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140593p0(AccountManager.m97946E().m97969F().getPuid(), saveFile.length(), saveFile.getName(), saveFile.getName(), System.currentTimeMillis(), response.getData().getCrc(), saveFolder.getResid()).observe((LifecycleOwner) context, new h(onSaveCallbacks));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public final void m39674l(Context context, FileCrcResponse response, UriFile saveFile, CloudDiskFile1 saveFolder, h0 onSaveCallbacks) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new g()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140549a1(AccountManager.m97946E().m97969F().getPuid(), saveFile.length(), saveFile.getName(), saveFolder.getShareInfo().getShareid(), response.getData().getCrc(), saveFolder.getResid()).observe((LifecycleOwner) context, new f(onSaveCallbacks));
    }

    /* renamed from: t */
    public final void m39681t(Context context, Account account, AttCloudDiskFile attCloudDiskFile, CloudDiskFile1 saveFolder, CloudDiskFile1 rootFolder, h0 onSaveCallbacks) {
        if (!C10355f0.m39497o0(saveFolder)) {
            m39686y(context, account, attCloudDiskFile, saveFolder, onSaveCallbacks);
        } else {
            m39682u(context, account, attCloudDiskFile, saveFolder, onSaveCallbacks);
        }
    }

    /* renamed from: v */
    public final void m39683v(Context context, Account account, CloudDiskFile1 folder, CloudDiskFile1 saveFolder, CloudDiskFile1 rootFolder, h0 onSaveCallbacks) {
        if (!C10355f0.m39497o0(saveFolder)) {
            m39685x(context, folder, saveFolder, onSaveCallbacks);
        } else {
            m39684w(context, folder, saveFolder, onSaveCallbacks);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public void m39684w(Context context, CloudDiskFile1 shareFolder, CloudDiskFile1 saveFolder, h0 onSaveCallbacks) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new a0()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140559e(AccountManager.m97946E().m97969F().getPuid(), shareFolder.getShareInfo().getShareid(), saveFolder.getResid(), shareFolder.getResid()).observe((LifecycleOwner) context, new z(onSaveCallbacks));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public void m39685x(Context context, CloudDiskFile1 shareFolder, CloudDiskFile1 saveFolder, h0 onSaveCallbacks) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new c0()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140506F0(AccountManager.m97946E().m97969F().getPuid(), saveFolder.getShareInfo().getRw().getResid(), saveFolder.getShareInfo().getShareid(), shareFolder.getShareInfo().getShareid(), shareFolder.getResid()).observe((LifecycleOwner) context, new b0(onSaveCallbacks));
    }
}
