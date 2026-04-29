package p1086xh;

import android.net.Uri;
import android.text.TextUtils;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.log.C6338g;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.clouddisk.C10295a;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse;
import com.chaoxing.mobile.clouddisk.bean.FileCrcResponse;
import com.chaoxing.mobile.clouddisk.upload.C10811f;
import com.chaoxing.mobile.clouddisk.upload.C10816k;
import com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.util.C22800w;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.study.account.AccountManager;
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
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ne.InterfaceC37920p;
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
/* renamed from: xh.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41406a {

    /* renamed from: e */
    public static C41406a f150602e;

    /* renamed from: f */
    public static Set<InterfaceC37920p> f150603f = new HashSet();

    /* renamed from: a */
    public List<NoteImage> f150604a = new ArrayList();

    /* renamed from: b */
    public List<NoteImage> f150605b = new ArrayList();

    /* renamed from: c */
    public boolean f150606c = false;

    /* renamed from: d */
    public boolean f150607d = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xh.a$a */
    public class a implements InterfaceC40499d<File> {

        /* renamed from: a */
        public final /* synthetic */ NoteImage f150608a;

        public a(final NoteImage val$image) {
            this.f150608a = val$image;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(File file) {
            if (file != null) {
                C6335d.m22917b().m22960c("NoteImageUploadImgHelper--upload--" + file.getPath());
                C41406a c41406a = C41406a.this;
                c41406a.m167678t(this.f150608a, file, c41406a.f150607d, null);
                return;
            }
            C6335d.m22917b().m22960c("NoteImageUploadImgHelper--upload--file == null");
            C41406a.this.f150606c = false;
            for (InterfaceC37920p interfaceC37920p : C41406a.f150603f) {
                if (interfaceC37920p != null) {
                    interfaceC37920p.mo29557Z1(this.f150608a);
                }
            }
            if (!C41406a.this.f150604a.isEmpty()) {
                C41406a c41406a2 = C41406a.this;
                c41406a2.m167669A((NoteImage) c41406a2.f150604a.remove(0));
            }
            if (C41406a.this.f150605b.isEmpty()) {
                return;
            }
            C41406a.this.f150605b.remove(this.f150608a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: xh.a$b */
    public class b implements InterfaceC40498c<File> {

        /* renamed from: a */
        public final /* synthetic */ NoteImage f150610a;

        public b(final NoteImage val$image) {
            this.f150610a = val$image;
        }

        /* renamed from: a */
        public File m167686a() {
            Uri uriFromFile;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C26117w.m106867s(this.f150610a.getImgUrl())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            String localPath = this.f150610a.getLocalPath();
            if (C26117w.m106867s(localPath)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            File file = new File(localPath);
            if (file.exists()) {
                uriFromFile = Uri.fromFile(file);
            } else {
                uriFromFile = Uri.parse(localPath);
            }
            if (uriFromFile == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            String strM167679u = C41406a.this.m167679u(this.f150610a, UriFile.factory().mo22838a(C8104e.m30969l().m30979m(), uriFromFile));
            if (C26117w.m106867s(strM167679u)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            File file2 = new File(strM167679u);
            if (file2.isFile()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return file2;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ File doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            File fileM167686a = m167686a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM167686a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xh.a$c */
    public class c implements InterfaceC39534f<FileCrcResponse> {

        /* renamed from: a */
        public final /* synthetic */ NoteImage f150612a;

        /* renamed from: b */
        public final /* synthetic */ File f150613b;

        /* renamed from: c */
        public final /* synthetic */ boolean f150614c;

        public c(final NoteImage val$albumItem, final File val$file, final boolean val$is_Copy) {
            this.f150612a = val$albumItem;
            this.f150613b = val$file;
            this.f150614c = val$is_Copy;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<FileCrcResponse> call, Throwable t11) {
            File file;
            C6335d.m22917b().m22960c("NoteImageUploadImgHelper--loadFileCrc--" + t11.getMessage());
            if (this.f150614c && (file = this.f150613b) != null) {
                file.delete();
            }
            C41406a.this.f150606c = false;
            for (InterfaceC37920p interfaceC37920p : C41406a.f150603f) {
                if (interfaceC37920p != null) {
                    interfaceC37920p.mo29479G6(this.f150612a);
                }
            }
            if (!C41406a.this.f150605b.contains(this.f150612a)) {
                C41406a.this.f150605b.add(this.f150612a);
            }
            if (!C41406a.this.f150604a.isEmpty()) {
                C41406a c41406a = C41406a.this;
                c41406a.m167669A((NoteImage) c41406a.f150604a.remove(0));
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<FileCrcResponse> call, C39533e0<FileCrcResponse> response) {
            String strM107913D;
            File file;
            C6338g.b bVarM22917b = C6335d.m22917b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NoteImageUploadImgHelper--loadFileCrc--");
            if (response.m160413a() == null) {
                strM107913D = "";
            } else {
                strM107913D = C41243d.m166798a().m107913D(response.m160413a());
            }
            sb2.append(strM107913D);
            bVarM22917b.m22960c(sb2.toString());
            if (response.m160417g() && response.m160413a() != null) {
                C41406a.this.m167682x(this.f150612a, this.f150613b, this.f150614c, null, response.m160413a());
                return;
            }
            if (this.f150614c && (file = this.f150613b) != null) {
                file.delete();
            }
            C41406a.this.f150606c = false;
            for (InterfaceC37920p interfaceC37920p : C41406a.f150603f) {
                if (interfaceC37920p != null) {
                    interfaceC37920p.mo29479G6(this.f150612a);
                }
            }
            if (!C41406a.this.f150605b.contains(this.f150612a)) {
                C41406a.this.f150605b.add(this.f150612a);
            }
            if (!C41406a.this.f150604a.isEmpty()) {
                C41406a c41406a = C41406a.this;
                c41406a.m167669A((NoteImage) c41406a.f150604a.remove(0));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xh.a$d */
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
    /* renamed from: xh.a$e */
    public class e implements InterfaceC10812g {

        /* renamed from: a */
        public final /* synthetic */ NoteImage f150617a;

        public e(final NoteImage val$albumItem) {
            this.f150617a = val$albumItem;
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            for (InterfaceC37920p interfaceC37920p : C41406a.f150603f) {
                if (interfaceC37920p != null) {
                    interfaceC37920p.mo29514P2(this.f150617a, (int) bytesWritten, (int) contentLength);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xh.a$f */
    public class f implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ File f150619a;

        /* renamed from: b */
        public final /* synthetic */ NoteImage f150620b;

        /* renamed from: c */
        public final /* synthetic */ boolean f150621c;

        public f(final File val$file, final NoteImage val$albumItem, final boolean val$is_Copy) {
            this.f150619a = val$file;
            this.f150620b = val$albumItem;
            this.f150621c = val$is_Copy;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
            File file;
            C6335d.m22917b().m22960c("NoteImageUploadImgHelper--startUpload--" + t11.getMessage());
            if (this.f150621c && (file = this.f150619a) != null) {
                file.delete();
            }
            C41406a.this.f150606c = false;
            for (InterfaceC37920p interfaceC37920p : C41406a.f150603f) {
                if (interfaceC37920p != null) {
                    interfaceC37920p.mo29479G6(this.f150620b);
                }
            }
            if (!C41406a.this.f150605b.contains(this.f150620b)) {
                C41406a.this.f150605b.add(this.f150620b);
            }
            if (!C41406a.this.f150604a.isEmpty()) {
                C41406a c41406a = C41406a.this;
                c41406a.m167669A((NoteImage) c41406a.f150604a.remove(0));
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            File file;
            File file2;
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                C41406a.this.m167676r(response, this.f150619a, this.f150620b);
                if (this.f150621c && (file2 = this.f150619a) != null) {
                    file2.delete();
                }
                C41406a.this.f150606c = false;
                if (!C41406a.this.f150604a.isEmpty()) {
                    C41406a c41406a = C41406a.this;
                    c41406a.m167669A((NoteImage) c41406a.f150604a.remove(0));
                    return;
                }
                return;
            }
            C6335d.m22917b().m22960c("NoteImageUploadImgHelper--startUpload--isError==" + response.m160413a());
            if (this.f150621c && (file = this.f150619a) != null) {
                file.delete();
            }
            C41406a.this.f150606c = false;
            for (InterfaceC37920p interfaceC37920p : C41406a.f150603f) {
                if (interfaceC37920p != null) {
                    interfaceC37920p.mo29479G6(this.f150620b);
                }
            }
            if (!C41406a.this.f150605b.contains(this.f150620b)) {
                C41406a.this.f150605b.add(this.f150620b);
            }
            if (!C41406a.this.f150604a.isEmpty()) {
                C41406a c41406a2 = C41406a.this;
                c41406a2.m167669A((NoteImage) c41406a2.f150604a.remove(0));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xh.a$g */
    public class g implements InterfaceC39534f<CloudUploadResponse> {

        /* renamed from: a */
        public final /* synthetic */ File f150623a;

        /* renamed from: b */
        public final /* synthetic */ NoteImage f150624b;

        public g(final File val$file, final NoteImage val$albumItem) {
            this.f150623a = val$file;
            this.f150624b = val$albumItem;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CloudUploadResponse> call, Throwable t11) {
            C6335d.m22917b().m22960c("NoteImageUploadImgHelper--handleExistFile--" + t11.getMessage());
            for (InterfaceC37920p interfaceC37920p : C41406a.f150603f) {
                if (interfaceC37920p != null) {
                    interfaceC37920p.mo29479G6(this.f150624b);
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CloudUploadResponse> call, C39533e0<CloudUploadResponse> response) {
            if (response.m160417g() && response.m160413a() != null) {
                C41406a.this.m167674p(response.m160413a(), this.f150623a, this.f150624b);
            }
        }
    }

    /* renamed from: A */
    public final void m167669A(NoteImage image) {
        this.f150606c = true;
        if (C26117w.m106867s(image.getImgUrl())) {
            for (InterfaceC37920p interfaceC37920p : f150603f) {
                if (interfaceC37920p != null) {
                    interfaceC37920p.mo29532T6(image);
                }
            }
            this.f150607d = false;
            C40496a.m164887c().mo31222a(new b(image)).mo31205b(new a(image));
            return;
        }
        C6335d.m22917b().m22960c("NoteImageUploadImgHelper--upload--file == null");
        for (InterfaceC37920p interfaceC37920p2 : f150603f) {
            if (interfaceC37920p2 != null) {
                interfaceC37920p2.mo29468D6(image, image.getImgUrl());
            }
        }
        this.f150606c = false;
        if (!this.f150604a.isEmpty()) {
            m167669A(this.f150604a.remove(0));
        }
        if (this.f150605b.isEmpty()) {
            return;
        }
        this.f150605b.remove(image);
    }

    /* renamed from: l */
    public final int m167671l(NoteImage albumItem) {
        if (albumItem == null) {
            for (InterfaceC37920p interfaceC37920p : f150603f) {
                if (interfaceC37920p != null) {
                    interfaceC37920p.mo29557Z1(albumItem);
                }
            }
            return -1;
        }
        if (!C26117w.m106867s(albumItem.getImgUrl())) {
            for (InterfaceC37920p interfaceC37920p2 : f150603f) {
                if (interfaceC37920p2 != null) {
                    interfaceC37920p2.mo29468D6(albumItem, albumItem.getImgUrl());
                }
            }
            if (this.f150605b.isEmpty()) {
                return 0;
            }
            this.f150605b.remove(albumItem);
            return 0;
        }
        String localPath = albumItem.getLocalPath();
        if (C26117w.m106867s(localPath)) {
            for (InterfaceC37920p interfaceC37920p3 : f150603f) {
                if (interfaceC37920p3 != null) {
                    interfaceC37920p3.mo29557Z1(albumItem);
                }
            }
            return -1;
        }
        if (new File(localPath).isFile()) {
            return 1;
        }
        if (UriFile.factory().mo22838a(C8104e.m30969l().m30979m(), Uri.parse(localPath)) != null) {
            return 1;
        }
        for (InterfaceC37920p interfaceC37920p4 : f150603f) {
            if (interfaceC37920p4 != null) {
                interfaceC37920p4.mo29557Z1(albumItem);
            }
        }
        return -1;
    }

    /* renamed from: o */
    public static synchronized C41406a m167668o() {
        try {
            if (f150602e == null) {
                f150602e = new C41406a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f150602e;
    }

    /* renamed from: k */
    public void m167670k(InterfaceC37920p listener) {
        if (listener != null) {
            f150603f.add(listener);
        }
    }

    /* renamed from: m */
    public final List<NoteImage> m167672m(List<NoteImage> selectedImages) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        arrayList.addAll(selectedImages);
        int i11 = 0;
        while (i11 < arrayList.size()) {
            NoteImage noteImage = (NoteImage) arrayList.get(i11);
            if (m167671l(noteImage) <= 0) {
                arrayList.remove(noteImage);
            } else {
                if (!this.f150604a.isEmpty()) {
                    for (int i12 = 0; i12 < this.f150604a.size(); i12++) {
                        NoteImage noteImage2 = this.f150604a.get(i12);
                        if (C26117w.m106852d(noteImage.getLocalPath(), noteImage2.getLocalPath()) && noteImage.isUploadOriginal() == noteImage2.isUploadOriginal()) {
                            arrayList.remove(noteImage);
                        }
                    }
                }
                i11++;
            }
            i11--;
            i11++;
        }
        for (int i13 = 0; i13 < arrayList.size() - 1; i13++) {
            NoteImage noteImage3 = (NoteImage) arrayList.get(i13);
            for (int size = arrayList.size() - 1; size > i13; size--) {
                if (i13 != size) {
                    NoteImage noteImage4 = (NoteImage) arrayList.get(size);
                    if (noteImage4.getLocalPath().equals(noteImage3.getLocalPath()) && noteImage4.isUploadOriginal() == noteImage3.isUploadOriginal()) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public final String m167673n(File file) throws IOException {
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

    /* renamed from: p */
    public final void m167674p(CloudUploadResponse cloudUploadResponse, File file, NoteImage noteImage) {
        CloudDiskFile1 data;
        Result result = new Result();
        result.setMessage(cloudUploadResponse.getMsg());
        result.setStatus(cloudUploadResponse.getResult() ? 1 : 0);
        C6335d.m22917b().m22960c("NoteImageUploadImgHelper--handleCopyFile--" + C41243d.m166798a().m107913D(cloudUploadResponse));
        if (!cloudUploadResponse.getResult() || (data = cloudUploadResponse.getData()) == null || TextUtils.isEmpty(data.getObjectId())) {
            for (InterfaceC37920p interfaceC37920p : f150603f) {
                if (interfaceC37920p != null) {
                    interfaceC37920p.mo29479G6(noteImage);
                }
            }
            if (this.f150605b.contains(noteImage)) {
                return;
            }
            this.f150605b.add(noteImage);
            return;
        }
        int[] iArrM91549n = C22802x.m91549n(file.getPath());
        int i11 = iArrM91549n[0];
        int i12 = iArrM91549n[1];
        if (!C33960f.m137137m(data.getPreviewUrl())) {
            for (InterfaceC37920p interfaceC37920p2 : f150603f) {
                if (interfaceC37920p2 != null) {
                    interfaceC37920p2.mo29479G6(noteImage);
                }
            }
            if (this.f150605b.contains(noteImage)) {
                return;
            }
            this.f150605b.add(noteImage);
            return;
        }
        String str = String.format(data.getPreviewUrl() + "?rw=%d&rh=%d&_fileSize=%d&_orientation=1", Integer.valueOf(i11), Integer.valueOf(i12), Long.valueOf(file.length()));
        for (InterfaceC37920p interfaceC37920p3 : f150603f) {
            if (interfaceC37920p3 != null) {
                interfaceC37920p3.mo29468D6(noteImage, str);
            }
        }
        if (this.f150605b.isEmpty()) {
            return;
        }
        this.f150605b.remove(noteImage);
    }

    /* renamed from: r */
    public final void m167676r(C39533e0<String> c39533e0, File file, NoteImage noteImage) {
        CloudDiskFile1 cloudDiskFile1;
        try {
            JSONObject jSONObject = new JSONObject(c39533e0.m160413a());
            C6335d.m22917b().m22960c("NoteImageUploadImgHelper--handleUpload--" + c39533e0.m160413a());
            Result result = new Result();
            boolean zOptBoolean = jSONObject.optBoolean("result");
            result.setMessage(jSONObject.optString("msg"));
            result.setStatus(zOptBoolean ? 1 : 0);
            if (zOptBoolean && (cloudDiskFile1 = (CloudDiskFile1) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), CloudDiskFile1.class)) != null && !TextUtils.isEmpty(cloudDiskFile1.getObjectId())) {
                int[] iArrM91549n = C22802x.m91549n(file.getPath());
                int i11 = iArrM91549n[0];
                int i12 = iArrM91549n[1];
                if (!C33960f.m137137m(cloudDiskFile1.getPreviewUrl())) {
                    for (InterfaceC37920p interfaceC37920p : f150603f) {
                        if (interfaceC37920p != null) {
                            interfaceC37920p.mo29479G6(noteImage);
                        }
                    }
                    if (this.f150605b.contains(noteImage)) {
                        return;
                    }
                    this.f150605b.add(noteImage);
                    return;
                }
                String str = String.format(cloudDiskFile1.getPreviewUrl() + "?rw=%d&rh=%d&_fileSize=%d&_orientation=1", Integer.valueOf(i11), Integer.valueOf(i12), Long.valueOf(file.length()));
                for (InterfaceC37920p interfaceC37920p2 : f150603f) {
                    if (interfaceC37920p2 != null) {
                        interfaceC37920p2.mo29468D6(noteImage, str);
                    }
                }
                if (this.f150605b.isEmpty()) {
                    return;
                }
                this.f150605b.remove(noteImage);
                return;
            }
        } catch (JSONException unused) {
        }
        for (InterfaceC37920p interfaceC37920p3 : f150603f) {
            if (interfaceC37920p3 != null) {
                interfaceC37920p3.mo29479G6(noteImage);
            }
        }
        if (this.f150605b.contains(noteImage)) {
            return;
        }
        this.f150605b.add(noteImage);
    }

    /* renamed from: s */
    public boolean m167677s() {
        return (this.f150604a.isEmpty() && !this.f150606c && this.f150605b.isEmpty()) ? false : true;
    }

    /* renamed from: u */
    public final String m167679u(NoteImage albumItem, UriFile uriFile) {
        if (uriFile != null) {
            return !albumItem.isUploadOriginal() ? uriFile.length() < 204800 ? C22800w.m91531f(C8104e.m30969l().m30979m(), uriFile) : C22800w.m91527b(C8104e.m30969l().m30979m(), uriFile) : C22800w.m91531f(C8104e.m30969l().m30979m(), uriFile);
        }
        return null;
    }

    /* renamed from: v */
    public void m167680v() {
        f150603f.clear();
        this.f150604a.clear();
        this.f150605b.clear();
        this.f150606c = false;
        f150602e = null;
    }

    /* renamed from: w */
    public void m167681w(InterfaceC37920p listener) {
        f150603f.remove(listener);
    }

    /* renamed from: y */
    public void m167683y(NoteImage noteImage) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(noteImage);
        m167684z(arrayList);
    }

    /* renamed from: q */
    public final void m167675q(FileCrcResponse data, File file, NoteImage albumItem) {
        try {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140539W(AccountManager.m97946E().m97969F().getPuid(), file.length(), file.getName(), System.currentTimeMillis(), data.getData().getCrc()).mo160392i(new g(file, albumItem));
        } catch (Exception unused) {
        }
    }

    /* renamed from: t */
    public final void m167678t(NoteImage albumItem, File file, boolean is_Copy, Map<String, String> params) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new d()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140614z0(AccountManager.m97946E().m97969F().getPuid(), m167673n(file)).mo160392i(new c(albumItem, file, is_Copy));
    }

    /* renamed from: x */
    public final void m167682x(NoteImage albumItem, File file, boolean is_Copy, Map<String, String> params, FileCrcResponse data) {
        if (!data.isExist()) {
            C10811f.m41167b(new HashMap(), "puid", AccountManager.m97946E().m97969F().getPuid());
            C10816k c10816k = new C10816k(file, new e(albumItem));
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            if (params != null && !params.isEmpty()) {
                for (String str : params.keySet()) {
                    type.addFormDataPart(str, params.get(str));
                }
            }
            type.addFormDataPart("file", file.getName(), c10816k).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid());
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140511I(type.build()).mo160392i(new f(file, albumItem, is_Copy));
            return;
        }
        m167675q(data, file, albumItem);
        if (is_Copy && file != null) {
            file.delete();
        }
        this.f150606c = false;
        if (!this.f150604a.isEmpty()) {
            m167669A(this.f150604a.remove(0));
        }
    }

    /* renamed from: z */
    public void m167684z(List<NoteImage> selectedImages) {
        List<NoteImage> listM167672m = m167672m(selectedImages);
        if (listM167672m != null && listM167672m.size() > 0) {
            this.f150604a.addAll(listM167672m);
            if (!this.f150606c && !this.f150604a.isEmpty()) {
                m167669A(this.f150604a.remove(0));
            }
        }
    }
}
