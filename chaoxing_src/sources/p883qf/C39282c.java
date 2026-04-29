package p883qf;

import ae.C0133a;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.clouddisk.C10362m;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.bean.CloudDetailsResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import de.C32518b;
import de.C32522f;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import okhttp3.ResponseBody;
import org.apache.http.HttpHeaders;
import p047bk.C2986a;
import p1063wv.C41243d;
import p639hz.AbstractC33723a;
import p667iz.C34992a;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qf.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39282c {

    /* renamed from: a */
    public static C39282c f142785a;

    /* renamed from: b */
    public static String f142786b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qf.c$a */
    public class a implements Observer<C32518b<CloudDiskFile1>> {

        /* renamed from: a */
        public final /* synthetic */ Context f142787a;

        /* renamed from: b */
        public final /* synthetic */ CloudDiskFile1 f142788b;

        /* renamed from: c */
        public final /* synthetic */ j f142789c;

        public a(final Context val$context, final CloudDiskFile1 val$cloudFile, final j val$callbacks) {
            this.f142787a = val$context;
            this.f142788b = val$cloudFile;
            this.f142789c = val$callbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDiskFile1> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    if (apiResponse.f125855c != null) {
                        C39282c.this.m159867e(this.f142787a, this.f142788b, this.f142789c);
                        return;
                    } else {
                        this.f142789c.onError("获取下载地址出错");
                        return;
                    }
                }
                if (apiResponse.m132373d()) {
                    this.f142789c.onError("获取下载地址出错");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qf.c$b */
    public class b extends AbstractC33340c<CloudDiskFile1> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f142791a;

        public b(final CloudDiskFile1 val$cloudFile) {
            this.f142791a = val$cloudFile;
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudDiskFile1 mo879a(ResponseBody responseBody) throws IOException {
            return C39282c.this.m159874m(responseBody.string(), this.f142791a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qf.c$c */
    public class c implements Observer<C32518b<CloudDetailsResponse>> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f142793a;

        /* renamed from: b */
        public final /* synthetic */ Context f142794b;

        /* renamed from: c */
        public final /* synthetic */ j f142795c;

        public c(final CloudDiskFile1 val$cloudFile, final Context val$context, final j val$callbacks) {
            this.f142793a = val$cloudFile;
            this.f142794b = val$context;
            this.f142795c = val$callbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDetailsResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudDetailsResponse cloudDetailsResponse = apiResponse.f125855c;
                    if (cloudDetailsResponse != null) {
                        if (cloudDetailsResponse.getResult() && C33960f.m137137m(apiResponse.f125855c.getUrl())) {
                            this.f142793a.setDownUrl(apiResponse.f125855c.getUrl());
                        }
                        C39282c.this.m159867e(this.f142794b, this.f142793a, this.f142795c);
                        return;
                    }
                    this.f142795c.onError("获取下载地址出错");
                    return;
                }
                if (apiResponse.m132373d()) {
                    this.f142795c.onError("获取下载地址出错");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qf.c$d */
    public class d extends AbstractC33340c<CloudDetailsResponse> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudDetailsResponse mo879a(ResponseBody responseBody) throws IOException {
            return C39282c.this.m159873l(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qf.c$e */
    public class e implements Observer<C32518b<CloudDetailsResponse>> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f142798a;

        /* renamed from: b */
        public final /* synthetic */ Context f142799b;

        /* renamed from: c */
        public final /* synthetic */ j f142800c;

        public e(final CloudDiskFile1 val$cloudFile, final Context val$context, final j val$callbacks) {
            this.f142798a = val$cloudFile;
            this.f142799b = val$context;
            this.f142800c = val$callbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDetailsResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudDetailsResponse cloudDetailsResponse = apiResponse.f125855c;
                    if (cloudDetailsResponse != null) {
                        if (cloudDetailsResponse.getResult() && C33960f.m137137m(apiResponse.f125855c.getUrl())) {
                            this.f142798a.setDownUrl(apiResponse.f125855c.getUrl());
                        }
                        C39282c.this.m159867e(this.f142799b, this.f142798a, this.f142800c);
                        return;
                    }
                    this.f142800c.onError("获取下载地址出错");
                    return;
                }
                if (apiResponse.m132373d()) {
                    this.f142800c.onError("获取下载地址出错");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qf.c$f */
    public class f extends AbstractC33340c<CloudDetailsResponse> {
        public f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudDetailsResponse mo879a(ResponseBody responseBody) throws IOException {
            return C39282c.this.m159873l(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qf.c$g */
    public class g implements Observer<C32518b<CloudDetailsResponse>> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f142803a;

        /* renamed from: b */
        public final /* synthetic */ Context f142804b;

        /* renamed from: c */
        public final /* synthetic */ j f142805c;

        public g(final CloudDiskFile1 val$cloudFile, final Context val$context, final j val$callbacks) {
            this.f142803a = val$cloudFile;
            this.f142804b = val$context;
            this.f142805c = val$callbacks;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDetailsResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudDetailsResponse cloudDetailsResponse = apiResponse.f125855c;
                    if (cloudDetailsResponse != null) {
                        if (cloudDetailsResponse.getResult() && C33960f.m137137m(apiResponse.f125855c.getUrl())) {
                            this.f142803a.setDownUrl(apiResponse.f125855c.getUrl());
                        }
                        C39282c.this.m159867e(this.f142804b, this.f142803a, this.f142805c);
                        return;
                    }
                    this.f142805c.onError("获取下载地址出错");
                    return;
                }
                if (apiResponse.m132373d()) {
                    this.f142805c.onError("获取下载地址出错");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qf.c$h */
    public class h extends AbstractC33340c<CloudDetailsResponse> {
        public h() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudDetailsResponse mo879a(ResponseBody responseBody) throws IOException {
            return C39282c.this.m159873l(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qf.c$i */
    public class i extends AbstractC33723a {

        /* renamed from: b */
        public final /* synthetic */ j f142808b;

        /* renamed from: c */
        public final /* synthetic */ File f142809c;

        public i(final j val$callbacks, final File val$downFile) {
            this.f142808b = val$callbacks;
            this.f142809c = val$downFile;
        }

        @Override // p667iz.C34992a.a
        /* renamed from: a */
        public void mo85607a(@NonNull C28854g task, @NonNull EndCause cause, @Nullable Exception realCause, @NonNull C34992a.b model) {
            if (cause != EndCause.COMPLETED) {
                this.f142808b.onError(realCause.getMessage());
                return;
            }
            File file = this.f142809c;
            if (file == null || !file.exists()) {
                return;
            }
            this.f142808b.m159883a(this.f142809c);
        }

        @Override // p667iz.C34992a.a
        /* renamed from: f */
        public void mo85611f(@NonNull C28854g task, long currentOffset, long totalLength) {
            this.f142808b.onProgress(currentOffset, totalLength);
        }

        @Override // p667iz.C34992a.a
        /* renamed from: c */
        public void mo85609c(@NonNull C28854g task, @NonNull ResumeFailedCause cause) {
        }

        @Override // p667iz.C34992a.a
        /* renamed from: e */
        public void mo85610e(@NonNull C28854g task, @NonNull C34992a.b model) {
        }

        @Override // p667iz.C34992a.a
        /* renamed from: b */
        public void mo85608b(@NonNull C28854g task, int blockCount, long currentOffset, long totalLength) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qf.c$j */
    public interface j {
        /* renamed from: a */
        void m159883a(File downFile);

        /* renamed from: d */
        void m159884d(String message);

        void onError(String msg);

        void onProgress(long currentOffset, long totalLength);
    }

    /* renamed from: k */
    public static C39282c m159865k() {
        if (f142785a == null) {
            synchronized (C39282c.class) {
                try {
                    if (f142785a == null) {
                        f142785a = new C39282c();
                    }
                } finally {
                }
            }
        }
        return f142785a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public final void m159870h(Context context, CloudDiskFile1 cloudFile, j callbacks) {
        try {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new b(cloudFile)).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140517L(C21883s.m87170n4(f142786b, URLEncoder.encode(cloudFile.getParentPath(), "utf-8"))).observe((LifecycleOwner) context, new a(context, cloudFile, callbacks));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: l */
    public final CloudDetailsResponse m159873l(String raw) {
        return (CloudDetailsResponse) C0133a.m637b(raw, CloudDetailsResponse.class);
    }

    /* renamed from: d */
    public void m159866d(Context context, CloudDiskFile1 cloudFile, j callbacks) {
        m159868f(context, cloudFile, callbacks);
    }

    /* renamed from: e */
    public final void m159867e(Context context, CloudDiskFile1 cloudFile, j callbacks) {
        File directory = C10362m.m39539b(context, cloudFile.getObjectId()).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
            if (!C26117w.m106867s(cloudFile.getName())) {
                File file = new File(directory, cloudFile.getName());
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                arrayList.add(C26107m.f100226a);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(C32522f.m132397d());
                map.put("User-Agent", arrayList);
                map.put(HttpHeaders.ACCEPT_LANGUAGE, arrayList2);
                new C28854g.a(cloudFile.getDownUrl(), file).m115309e(cloudFile.getName()).m115312h(map).m115313i(30).m115314j(false).m115306b().m115295p(new i(callbacks, file));
            }
        }
    }

    /* renamed from: f */
    public void m159868f(Context context, CloudDiskFile1 cloudFile, j callbacks) {
        if (!C26117w.m106865q(AccountManager.m97946E().m97969F().getPuid()) && C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), cloudFile.getPuid())) {
            if (!C26117w.m106865q(cloudFile.getResid())) {
                m159871i(context, cloudFile, callbacks);
                return;
            } else if (!C26117w.m106865q(cloudFile.getObjectId())) {
                m159869g(context, cloudFile, callbacks);
                return;
            } else {
                if (!C26117w.m106865q(cloudFile.getParentPath())) {
                    m159870h(context, cloudFile, callbacks);
                    return;
                }
                return;
            }
        }
        String resid = cloudFile.getResid();
        if (C26117w.m106865q(resid)) {
            resid = "";
        }
        if (C26117w.m106865q(resid) && C26117w.m106865q(cloudFile.getObjectId())) {
            if (!C26117w.m106865q(cloudFile.getParentPath())) {
                m159870h(context, cloudFile, callbacks);
                return;
            }
            return;
        }
        m159872j(context, resid, cloudFile, callbacks);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final void m159869g(Context context, CloudDiskFile1 cloudFile, j callbacks) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new f()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140589o(cloudFile.getPuid(), cloudFile.getObjectId()).observe((LifecycleOwner) context, new e(cloudFile, context, callbacks));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final void m159871i(Context context, CloudDiskFile1 cloudFile, j callbacks) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new h()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140558d1(cloudFile.getPuid(), cloudFile.getResid()).observe((LifecycleOwner) context, new g(cloudFile, context, callbacks));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public final void m159872j(Context context, String resId, CloudDiskFile1 cloudFile, j callbacks) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new d()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140513J(AccountManager.m97946E().m97969F().getPuid(), cloudFile.getPuid(), cloudFile.getObjectId(), resId).observe((LifecycleOwner) context, new c(cloudFile, context, callbacks));
    }

    /* renamed from: m */
    public final CloudDiskFile1 m159874m(String ss2, CloudDiskFile1 cloudFile) {
        CloudObject cloudObject;
        if (!C26117w.m106865q(ss2) && (cloudObject = (CloudObject) C41243d.m166798a().m107935r(ss2, CloudObject.class)) != null) {
            cloudFile.setDownUrl(cloudObject.getDownload());
        }
        return cloudFile;
    }
}
