package p1086xh;

import android.net.Uri;
import android.text.TextUtils;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.clouddisk.C10295a;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse;
import com.chaoxing.mobile.clouddisk.bean.FileCrcResponse;
import com.chaoxing.mobile.clouddisk.upload.C10811f;
import com.chaoxing.mobile.clouddisk.upload.C10816k;
import com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g;
import com.chaoxing.mobile.util.C22800w;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xh.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41407b {

    /* renamed from: d */
    public static C41407b f150626d;

    /* renamed from: a */
    public List<AlbumItem> f150627a = new ArrayList();

    /* renamed from: b */
    public boolean f150628b = false;

    /* renamed from: c */
    public boolean f150629c = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xh.b$a */
    public class a implements InterfaceC40499d<File> {

        /* renamed from: a */
        public final /* synthetic */ h f150630a;

        /* renamed from: b */
        public final /* synthetic */ AlbumItem f150631b;

        public a(final h val$listener, final AlbumItem val$image) {
            this.f150630a = val$listener;
            this.f150631b = val$image;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(File file) {
            if (file != null) {
                C41407b c41407b = C41407b.this;
                c41407b.m167703p(this.f150631b, file, c41407b.f150629c, null, this.f150630a);
                return;
            }
            C41407b.this.f150628b = false;
            h hVar = this.f150630a;
            if (hVar != null) {
                hVar.mo42914c(this.f150631b);
            }
            if (C41407b.this.f150627a.isEmpty()) {
                return;
            }
            C41407b c41407b2 = C41407b.this;
            c41407b2.m167707t((AlbumItem) c41407b2.f150627a.remove(0), this.f150630a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: xh.b$b */
    public class b implements InterfaceC40498c<File> {

        /* renamed from: a */
        public final /* synthetic */ AlbumItem f150633a;

        public b(final AlbumItem val$image) {
            this.f150633a = val$image;
        }

        /* renamed from: a */
        public File m167709a() {
            Uri uriFromFile;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f150633a.getMediaType() != AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            if (!this.f150633a.isFromServer() && C26117w.m106867s(this.f150633a.getMediaUrl())) {
                if (C26117w.m106867s(this.f150633a.getMediaPath())) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                File file = new File(this.f150633a.getMediaPath());
                if (file.exists()) {
                    uriFromFile = Uri.fromFile(file);
                } else {
                    uriFromFile = Uri.parse(this.f150633a.getMediaPath());
                }
                if (uriFromFile == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                String strM167704q = C41407b.this.m167704q(this.f150633a, UriFile.factory().mo22838a(C8104e.m30969l().m30979m(), uriFromFile));
                if (C26117w.m106867s(strM167704q)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                File file2 = new File(strM167704q);
                if (file2.isFile()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return file2;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ File doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            File fileM167709a = m167709a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM167709a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xh.b$c */
    public class c implements InterfaceC39534f<FileCrcResponse> {

        /* renamed from: a */
        public final /* synthetic */ AlbumItem f150635a;

        /* renamed from: b */
        public final /* synthetic */ File f150636b;

        /* renamed from: c */
        public final /* synthetic */ boolean f150637c;

        /* renamed from: d */
        public final /* synthetic */ h f150638d;

        public c(final AlbumItem val$albumItem, final File val$file, final boolean val$is_Copy, final h val$listener) {
            this.f150635a = val$albumItem;
            this.f150636b = val$file;
            this.f150637c = val$is_Copy;
            this.f150638d = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<FileCrcResponse> call, Throwable t11) {
            File file;
            if (this.f150637c && (file = this.f150636b) != null) {
                file.delete();
            }
            C41407b.this.f150628b = false;
            h hVar = this.f150638d;
            if (hVar != null) {
                hVar.mo42915d(this.f150635a);
            }
            if (C41407b.this.f150627a.isEmpty()) {
                return;
            }
            C41407b c41407b = C41407b.this;
            c41407b.m167707t((AlbumItem) c41407b.f150627a.remove(0), this.f150638d);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<FileCrcResponse> call, C39533e0<FileCrcResponse> response) {
            File file;
            if (response.m160417g() && response.m160413a() != null) {
                C41407b.this.m167705r(this.f150635a, this.f150636b, this.f150637c, null, response.m160413a(), this.f150638d);
                return;
            }
            if (this.f150637c && (file = this.f150636b) != null) {
                file.delete();
            }
            C41407b.this.f150628b = false;
            h hVar = this.f150638d;
            if (hVar != null) {
                hVar.mo42915d(this.f150635a);
            }
            if (!C41407b.this.f150627a.isEmpty()) {
                C41407b c41407b = C41407b.this;
                c41407b.m167707t((AlbumItem) c41407b.f150627a.remove(0), this.f150638d);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xh.b$d */
    public class d extends AbstractC33340c<FileCrcResponse> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public FileCrcResponse mo879a(ResponseBody responseBody) throws IOException {
            return (FileCrcResponse) C41243d.m166798a().m107935r(responseBody.string(), FileCrcResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xh.b$e */
    public class e implements InterfaceC10812g {

        /* renamed from: a */
        public final /* synthetic */ h f150641a;

        /* renamed from: b */
        public final /* synthetic */ AlbumItem f150642b;

        public e(final h val$listener, final AlbumItem val$albumItem) {
            this.f150641a = val$listener;
            this.f150642b = val$albumItem;
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            h hVar = this.f150641a;
            if (hVar != null) {
                hVar.mo42916e(this.f150642b, (int) bytesWritten, (int) contentLength);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xh.b$f */
    public class f implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ File f150644a;

        /* renamed from: b */
        public final /* synthetic */ AlbumItem f150645b;

        /* renamed from: c */
        public final /* synthetic */ h f150646c;

        /* renamed from: d */
        public final /* synthetic */ boolean f150647d;

        public f(final File val$file, final AlbumItem val$albumItem, final h val$listener, final boolean val$is_Copy) {
            this.f150644a = val$file;
            this.f150645b = val$albumItem;
            this.f150646c = val$listener;
            this.f150647d = val$is_Copy;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
            File file;
            if (this.f150647d && (file = this.f150644a) != null) {
                file.delete();
            }
            C41407b.this.f150628b = false;
            h hVar = this.f150646c;
            if (hVar != null) {
                hVar.mo42915d(this.f150645b);
            }
            if (C41407b.this.f150627a.isEmpty()) {
                return;
            }
            C41407b c41407b = C41407b.this;
            c41407b.m167707t((AlbumItem) c41407b.f150627a.remove(0), this.f150646c);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            File file;
            File file2;
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                C41407b.this.m167702o(response, this.f150644a, this.f150645b, this.f150646c);
                if (this.f150647d && (file2 = this.f150644a) != null) {
                    file2.delete();
                }
                C41407b.this.f150628b = false;
                if (!C41407b.this.f150627a.isEmpty()) {
                    C41407b c41407b = C41407b.this;
                    c41407b.m167707t((AlbumItem) c41407b.f150627a.remove(0), this.f150646c);
                    return;
                }
                return;
            }
            if (this.f150647d && (file = this.f150644a) != null) {
                file.delete();
            }
            C41407b.this.f150628b = false;
            h hVar = this.f150646c;
            if (hVar != null) {
                hVar.mo42915d(this.f150645b);
            }
            if (!C41407b.this.f150627a.isEmpty()) {
                C41407b c41407b2 = C41407b.this;
                c41407b2.m167707t((AlbumItem) c41407b2.f150627a.remove(0), this.f150646c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xh.b$g */
    public class g implements InterfaceC39534f<CloudUploadResponse> {

        /* renamed from: a */
        public final /* synthetic */ File f150649a;

        /* renamed from: b */
        public final /* synthetic */ AlbumItem f150650b;

        /* renamed from: c */
        public final /* synthetic */ h f150651c;

        public g(final File val$file, final AlbumItem val$albumItem, final h val$listener) {
            this.f150649a = val$file;
            this.f150650b = val$albumItem;
            this.f150651c = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CloudUploadResponse> call, Throwable t11) {
            h hVar = this.f150651c;
            if (hVar != null) {
                hVar.mo42915d(this.f150650b);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CloudUploadResponse> call, C39533e0<CloudUploadResponse> response) {
            if (response.m160417g() && response.m160413a() != null) {
                C41407b.this.m167700m(response.m160413a(), this.f150649a, this.f150650b, this.f150651c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xh.b$h */
    public interface h {
        /* renamed from: a */
        void mo42912a(AlbumItem albumItem, String url);

        /* renamed from: b */
        void mo42913b(AlbumItem albumItem);

        /* renamed from: c */
        void mo42914c(AlbumItem albumItem);

        /* renamed from: d */
        void mo42915d(AlbumItem albumItem);

        /* renamed from: e */
        void mo42916e(AlbumItem albumItem, long bytes, long total);
    }

    /* renamed from: i */
    public final int m167697i(AlbumItem albumItem, h listener) {
        if (albumItem == null) {
            if (listener != null) {
                listener.mo42914c(albumItem);
            }
            return -1;
        }
        if (albumItem.isFromServer() || !C26117w.m106867s(albumItem.getMediaUrl())) {
            if (listener == null) {
                return 0;
            }
            listener.mo42912a(albumItem, albumItem.getMediaUrl());
            return 0;
        }
        String mediaPath = albumItem.getMediaPath();
        if (C26117w.m106867s(mediaPath)) {
            if (listener != null) {
                listener.mo42914c(albumItem);
            }
            return -1;
        }
        if (new File(mediaPath).isFile()) {
            return 1;
        }
        if (UriFile.factory().mo22838a(C8104e.m30969l().m30979m(), Uri.parse(mediaPath)) != null) {
            return 1;
        }
        if (listener != null) {
            listener.mo42914c(albumItem);
        }
        return -1;
    }

    /* renamed from: t */
    public final void m167707t(AlbumItem image, h listener) {
        this.f150628b = true;
        if (!image.isFromServer() || C26117w.m106867s(image.getMediaUrl())) {
            if (listener != null) {
                listener.mo42913b(image);
            }
            this.f150629c = false;
            C40496a.m164887c().mo31222a(new b(image)).mo31205b(new a(listener, image));
            return;
        }
        if (listener != null) {
            listener.mo42912a(image, image.getMediaUrl());
        }
        this.f150628b = false;
        if (this.f150627a.isEmpty()) {
            return;
        }
        m167707t(this.f150627a.remove(0), listener);
    }

    /* renamed from: l */
    public static C41407b m167696l() {
        if (f150626d == null) {
            f150626d = new C41407b();
        }
        return f150626d;
    }

    /* renamed from: j */
    public final List<AlbumItem> m167698j(List<AlbumItem> selectedImages, h listener) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        arrayList.addAll(selectedImages);
        int i11 = 0;
        while (i11 < arrayList.size()) {
            AlbumItem albumItem = (AlbumItem) arrayList.get(i11);
            if (m167697i(albumItem, listener) <= 0) {
                arrayList.remove(albumItem);
            } else {
                if (!this.f150627a.isEmpty()) {
                    for (int i12 = 0; i12 < this.f150627a.size(); i12++) {
                        AlbumItem albumItem2 = this.f150627a.get(i12);
                        if (C26117w.m106852d(albumItem.getMediaPath(), albumItem2.getMediaPath()) && albumItem.isUploadOriginal() == albumItem2.isUploadOriginal()) {
                            arrayList.remove(albumItem);
                        }
                    }
                }
                i11++;
            }
            i11--;
            i11++;
        }
        for (int i13 = 0; i13 < arrayList.size() - 1; i13++) {
            AlbumItem albumItem3 = (AlbumItem) arrayList.get(i13);
            for (int size = arrayList.size() - 1; size > i13; size--) {
                if (i13 != size) {
                    AlbumItem albumItem4 = (AlbumItem) arrayList.get(size);
                    if (albumItem4.getMediaPath().equals(albumItem3.getMediaPath()) && albumItem4.isUploadOriginal() == albumItem3.isUploadOriginal()) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public final String m167699k(File file) throws IOException {
        String strM39293b;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            strM39293b = C10295a.m39293b(fileInputStream);
            try {
                fileInputStream.close();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            strM39293b = "";
        }
        return C26117w.m106865q(strM39293b) ? "" : strM39293b;
    }

    /* renamed from: m */
    public final void m167700m(CloudUploadResponse cloudUploadResponse, File file, AlbumItem albumItem, h hVar) {
        CloudDiskFile1 data;
        Result result = new Result();
        result.setMessage(cloudUploadResponse.getMsg());
        result.setStatus(cloudUploadResponse.getResult() ? 1 : 0);
        if (!cloudUploadResponse.getResult() || (data = cloudUploadResponse.getData()) == null || TextUtils.isEmpty(data.getObjectId())) {
            if (hVar != null) {
                hVar.mo42915d(albumItem);
                return;
            }
            return;
        }
        int[] iArrM91549n = C22802x.m91549n(file.getPath());
        int i11 = iArrM91549n[0];
        int i12 = iArrM91549n[1];
        if (!C33960f.m137137m(data.getPreviewUrl())) {
            if (hVar != null) {
                hVar.mo42915d(albumItem);
                return;
            }
            return;
        }
        String str = String.format(data.getPreviewUrl() + "?rw=%d&rh=%d&_fileSize=%d&_orientation=1", Integer.valueOf(i11), Integer.valueOf(i12), Long.valueOf(file.length()));
        if (hVar != null) {
            hVar.mo42912a(albumItem, str);
        }
    }

    /* renamed from: o */
    public final void m167702o(C39533e0<String> c39533e0, File file, AlbumItem albumItem, h hVar) {
        CloudDiskFile1 cloudDiskFile1;
        try {
            JSONObject jSONObject = new JSONObject(c39533e0.m160413a());
            Result result = new Result();
            boolean zOptBoolean = jSONObject.optBoolean("result");
            result.setMessage(jSONObject.optString("msg"));
            result.setStatus(zOptBoolean ? 1 : 0);
            if (zOptBoolean && (cloudDiskFile1 = (CloudDiskFile1) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), CloudDiskFile1.class)) != null && !TextUtils.isEmpty(cloudDiskFile1.getObjectId())) {
                int[] iArrM91549n = C22802x.m91549n(file.getPath());
                int i11 = iArrM91549n[0];
                int i12 = iArrM91549n[1];
                if (!C33960f.m137137m(cloudDiskFile1.getPreviewUrl())) {
                    if (hVar != null) {
                        hVar.mo42915d(albumItem);
                        return;
                    }
                    return;
                }
                String str = String.format(cloudDiskFile1.getPreviewUrl() + "?rw=%d&rh=%d&_fileSize=%d&_orientation=1", Integer.valueOf(i11), Integer.valueOf(i12), Long.valueOf(file.length()));
                if (hVar != null) {
                    hVar.mo42912a(albumItem, str);
                    return;
                }
                return;
            }
        } catch (JSONException unused) {
        }
        if (hVar != null) {
            hVar.mo42915d(albumItem);
        }
    }

    /* renamed from: q */
    public final String m167704q(AlbumItem albumItem, UriFile uriFile) {
        if (uriFile != null) {
            return !albumItem.isUploadOriginal() ? uriFile.length() < 204800 ? C22800w.m91531f(C8104e.m30969l().m30979m(), uriFile) : C22800w.m91527b(C8104e.m30969l().m30979m(), uriFile) : C22800w.m91531f(C8104e.m30969l().m30979m(), uriFile);
        }
        return null;
    }

    /* renamed from: n */
    public final void m167701n(FileCrcResponse data, File file, AlbumItem albumItem, h listener) {
        try {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140539W(AccountManager.m97946E().m97969F().getPuid(), file.length(), file.getName(), System.currentTimeMillis(), data.getData().getCrc()).mo160392i(new g(file, albumItem, listener));
        } catch (Exception unused) {
        }
    }

    /* renamed from: p */
    public final void m167703p(AlbumItem albumItem, File file, boolean is_Copy, Map<String, String> params, h listener) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new d()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140614z0(AccountManager.m97946E().m97969F().getPuid(), m167699k(file)).mo160392i(new c(albumItem, file, is_Copy, listener));
    }

    /* renamed from: r */
    public final void m167705r(AlbumItem albumItem, File file, boolean is_Copy, Map<String, String> params, FileCrcResponse data, h listener) {
        if (!data.isExist()) {
            C10811f.m41167b(new HashMap(), "puid", AccountManager.m97946E().m97969F().getPuid());
            C10816k c10816k = new C10816k(file, new e(listener, albumItem));
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            if (params != null && !params.isEmpty()) {
                for (String str : params.keySet()) {
                    type.addFormDataPart(str, params.get(str));
                }
            }
            type.addFormDataPart("file", file.getName(), c10816k).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid());
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140511I(type.build()).mo160392i(new f(file, albumItem, listener, is_Copy));
            return;
        }
        m167701n(data, file, albumItem, listener);
        if (is_Copy && file != null) {
            file.delete();
        }
        this.f150628b = false;
        if (!this.f150627a.isEmpty()) {
            m167707t(this.f150627a.remove(0), listener);
        }
    }

    /* renamed from: s */
    public void m167706s(List<AlbumItem> selectedImages, h listener) {
        List<AlbumItem> listM167698j = m167698j(selectedImages, listener);
        if (listM167698j != null && listM167698j.size() > 0) {
            this.f150627a.addAll(listM167698j);
            if (!this.f150628b && !this.f150627a.isEmpty()) {
                m167707t(this.f150627a.remove(0), listener);
            }
        }
    }
}
