package com.chaoxing.mobile.webapp.jsprotocal.exam;

import ae.C0133a;
import android.app.Activity;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import ax.C2815a;
import bf.C2967t;
import com.android.common.utils.StringUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.facedetection.CollectResult;
import com.chaoxing.facedetection.FaceCollector;
import com.chaoxing.facedetection.InterfaceC6870a;
import com.chaoxing.facedetection.InterfaceC6871b;
import com.chaoxing.facedetection.UploadResult;
import com.chaoxing.facedetection.bean.CollectConfig;
import com.chaoxing.facedetection.bean.CollectFile;
import com.chaoxing.facedetection.bean.FaceInfo;
import com.chaoxing.facedetection.bean.SenseDetectResult;
import com.chaoxing.facedetection.compat.FaceDetectorCompatActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10808c;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.exam.bean.FaceData;
import com.chaoxing.mobile.exam.persistence.C12205a;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.mobile.webapp.C22889e;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import es.C32885c;
import es.InterfaceC32884b;
import es.InterfaceC32897o;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p011aa.C0117a;
import p517di.C32595c;
import p517di.C32599g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_FACE_RECOGNITION_BLINK")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FaceRecognitionExecutor extends AbstractC22898a implements LifecycleOwner {

    /* renamed from: r */
    public static InterfaceC32884b f84985r;

    /* renamed from: s */
    public static InterfaceC32897o f84986s;

    /* renamed from: k */
    public LifecycleRegistry f84987k;

    /* renamed from: l */
    public String f84988l;

    /* renamed from: m */
    public String f84989m;

    /* renamed from: n */
    public String f84990n;

    /* renamed from: o */
    public int f84991o;

    /* renamed from: p */
    public Handler f84992p;

    /* renamed from: q */
    public int f84993q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$a */
    public class C23019a implements InterfaceC6870a {
        public C23019a() {
        }

        @Override // com.chaoxing.facedetection.InterfaceC6870a
        /* renamed from: a */
        public void mo25185a(CollectResult result) {
            UploadResult uploadResult = result.getUploadResult();
            if (uploadResult != null && uploadResult.getStatus() == 1) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("objectIdStr", uploadResult.getObjectIdStr());
                    FaceRecognitionExecutor.this.m91916q(jSONObject.toString());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$b */
    public class C23020b implements Observer<C32518b<DataModel<FaceData>>> {

        /* renamed from: a */
        public final /* synthetic */ int f84995a;

        public C23020b(final int val$recogType) {
            this.f84995a = val$recogType;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<FaceData>> response) {
            DataModel<FaceData> dataModel;
            if (response.m132375f()) {
                FaceRecognitionExecutor.this.f84533d.m106529L("请稍后...");
                return;
            }
            FaceRecognitionExecutor.this.f84533d.m106547q();
            FaceInfo faceInfo = new FaceInfo();
            if (response.m132376g() && (dataModel = response.f125855c) != null && dataModel.getResult() == 1) {
                String objectId = dataModel.getData().getObjectId();
                faceInfo.setCollectedObjectStr(objectId);
                if (C33960f.m137127c(objectId)) {
                    faceInfo.setOpenUpload(1);
                }
            }
            FaceRecognitionExecutor.this.m92428U(1, false, this.f84995a, faceInfo);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$c */
    public class C23021c implements InterfaceC6870a {

        /* renamed from: a */
        public final /* synthetic */ int f84997a;

        /* renamed from: b */
        public final /* synthetic */ int f84998b;

        public C23021c(final int val$funcType, final int val$recogType) {
            this.f84997a = val$funcType;
            this.f84998b = val$recogType;
        }

        @Override // com.chaoxing.facedetection.InterfaceC6870a
        /* renamed from: a */
        public void mo25185a(CollectResult result) {
            FaceRecognitionExecutor.this.m92432Y(result, this.f84997a, this.f84998b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$d */
    public class RunnableC23022d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C32518b val$response;

        public RunnableC23022d(final C32518b val$response) {
            this.val$response = val$response;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            T t11 = this.val$response.f125855c;
            String message = "档案照片更新失败";
            if (t11 != 0 && !C0117a.m582d(((Result) t11).getMessage())) {
                message = ((Result) this.val$response.f125855c).getMessage();
            }
            C6518a.m23606k(FaceRecognitionExecutor.this.f84530a, message).m23623s();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$e */
    public class RunnableC23023e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ CollectFile val$collectFile;
        final /* synthetic */ CloudUploadConfig val$config;
        final /* synthetic */ FaceInfo val$faceInfo;
        final /* synthetic */ File val$file;
        final /* synthetic */ int val$funcType;
        final /* synthetic */ LifecycleOwner val$lifecycleOwner;
        final /* synthetic */ int val$recogType;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$e$a */
        public class a implements Observer<UploadResult> {

            /* renamed from: a */
            public final /* synthetic */ CollectFile f85000a;

            /* renamed from: b */
            public final /* synthetic */ int f85001b;

            /* renamed from: c */
            public final /* synthetic */ UploadResult f85002c;

            /* renamed from: d */
            public final /* synthetic */ int f85003d;

            public a(final CollectFile val$collectFile, final int val$recogType, final UploadResult val$uploadResult, final int val$funcType) {
                this.f85000a = val$collectFile;
                this.f85001b = val$recogType;
                this.f85002c = val$uploadResult;
                this.f85003d = val$funcType;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable UploadResult result) {
                FaceRecognitionExecutor.this.m92431X(this.f85000a, this.f85001b, this.f85002c, this.f85003d);
            }
        }

        public RunnableC23023e(final LifecycleOwner val$lifecycleOwner, final CloudUploadConfig val$config, final File val$file, final FaceInfo val$faceInfo, final int val$funcType, final int val$recogType, final CollectFile val$collectFile) {
            this.val$lifecycleOwner = val$lifecycleOwner;
            this.val$config = val$config;
            this.val$file = val$file;
            this.val$faceInfo = val$faceInfo;
            this.val$funcType = val$funcType;
            this.val$recogType = val$recogType;
            this.val$collectFile = val$collectFile;
        }

        /* renamed from: a */
        public static /* synthetic */ void m92437a(RunnableC23023e runnableC23023e, FaceInfo faceInfo, LifecycleOwner lifecycleOwner, CloudUploadConfig cloudUploadConfig, File file, int i11, int i12, CollectFile collectFile, Object obj) {
            runnableC23023e.getClass();
            UploadResult uploadResult = new UploadResult();
            uploadResult.setFaceInfo(faceInfo);
            if (obj instanceof Result) {
                Result result = (Result) obj;
                if (result.getStatus() == 1) {
                    CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                    if (cloudDiskFile1 != null) {
                        uploadResult.setStatus(1);
                        uploadResult.setObjectIdStr(cloudDiskFile1.getObjectId());
                    }
                } else {
                    C6518a.m23606k(FaceRecognitionExecutor.this.m91909j(), result.getMessage()).m23623s();
                }
            }
            if (uploadResult.getStatus() == 0) {
                uploadResult.setStatus(10002);
                FaceRecognitionExecutor.this.m92433a0(lifecycleOwner, cloudUploadConfig, file, faceInfo, i11, i12, collectFile);
                return;
            }
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            uploadResult.setFaceInfo(faceInfo);
            if ((i11 == 1 && faceInfo != null && faceInfo.getOpenUpload() == 1 && collectFile.getCollectState() == 1) || i11 == 3) {
                mediatorLiveData.addSource(FaceRecognitionExecutor.this.m92435c0(lifecycleOwner, uploadResult), runnableC23023e.new a(collectFile, i12, uploadResult, i11));
            } else {
                FaceRecognitionExecutor.this.m92431X(collectFile, i12, uploadResult, i11);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C10808c c10808cM41099q = C10808c.m41099q();
            LifecycleOwner lifecycleOwner = this.val$lifecycleOwner;
            CloudUploadConfig cloudUploadConfig = this.val$config;
            Uri uriFromFile = Uri.fromFile(this.val$file);
            final FaceInfo faceInfo = this.val$faceInfo;
            final LifecycleOwner lifecycleOwner2 = this.val$lifecycleOwner;
            final CloudUploadConfig cloudUploadConfig2 = this.val$config;
            final File file = this.val$file;
            final int i11 = this.val$funcType;
            final int i12 = this.val$recogType;
            final CollectFile collectFile = this.val$collectFile;
            c10808cM41099q.m41105F(lifecycleOwner, cloudUploadConfig, uriFromFile, new Observer() { // from class: com.chaoxing.mobile.webapp.jsprotocal.exam.m
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    FaceRecognitionExecutor.RunnableC23023e.m92437a(this.f85064a, faceInfo, lifecycleOwner2, cloudUploadConfig2, file, i11, i12, collectFile, obj);
                }
            });
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$f */
    public class C23024f implements InterfaceC6871b {

        /* renamed from: a */
        public LifecycleOwner f85005a;

        /* renamed from: b */
        public int f85006b;

        /* renamed from: c */
        public int f85007c;

        /* renamed from: d */
        public FaceInfo f85008d;

        /* renamed from: e */
        public String f85009e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$f$a */
        public class a extends C2815a<Map<String, String>> {
            public a() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$f$b */
        public class b extends C2815a<Map<String, String>> {
            public b() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$f$c */
        public class c extends C2815a<Map<String, String>> {
            public c() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$f$d */
        public class d implements Observer<Object> {

            /* renamed from: a */
            public final /* synthetic */ File f85014a;

            /* renamed from: b */
            public final /* synthetic */ CollectFile f85015b;

            /* renamed from: c */
            public final /* synthetic */ File f85016c;

            /* renamed from: d */
            public final /* synthetic */ File f85017d;

            /* renamed from: e */
            public final /* synthetic */ CloudUploadConfig f85018e;

            /* renamed from: f */
            public final /* synthetic */ MediatorLiveData f85019f;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$f$d$a */
            public class a implements Observer<UploadResult> {
                public a() {
                }

                @Override // androidx.lifecycle.Observer
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onChanged(@Nullable UploadResult result) {
                    d.this.f85019f.postValue(result);
                }
            }

            public d(final File val$finalAfile, final CollectFile val$collectFile, final File val$finalSfile, final File val$finalFile, final CloudUploadConfig val$config, final MediatorLiveData val$uploadLiveData) {
                this.f85014a = val$finalAfile;
                this.f85015b = val$collectFile;
                this.f85016c = val$finalSfile;
                this.f85017d = val$finalFile;
                this.f85018e = val$config;
                this.f85019f = val$uploadLiveData;
            }

            /* JADX WARN: Code restructure failed: missing block: B:43:0x00e2, code lost:
            
                if (r12.f85010f.f84991o == 0) goto L44;
             */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onChanged(@Nullable Object object) {
                FaceInfo faceInfo;
                UploadResult uploadResult = new UploadResult();
                uploadResult.setFaceInfo(C23024f.this.f85008d);
                if (!(object instanceof List)) {
                    if (object instanceof Result) {
                        Result result = (Result) object;
                        if (result.getStatus() != 1) {
                            C6518a.m23606k(FaceRecognitionExecutor.this.m91909j(), result.getMessage()).m23623s();
                            return;
                        }
                        return;
                    }
                    return;
                }
                try {
                    for (JSONObject jSONObject : (List) object) {
                        String strOptString = jSONObject.optString("localUri");
                        File file = this.f85014a;
                        if (file == null || !Objects.equals(Uri.fromFile(file).toString(), strOptString)) {
                            File file2 = this.f85016c;
                            if (file2 == null || !Objects.equals(Uri.fromFile(file2).toString(), strOptString)) {
                                File file3 = this.f85017d;
                                if (file3 != null && Objects.equals(Uri.fromFile(file3).toString(), strOptString)) {
                                    String strOptString2 = jSONObject.optString("objectid");
                                    if (StringUtils.isEmpty(strOptString2)) {
                                        C23024f c23024f = C23024f.this;
                                        FaceRecognitionExecutor.this.m92433a0(c23024f.f85005a, this.f85018e, this.f85017d, c23024f.f85008d, c23024f.f85006b, c23024f.f85007c, this.f85015b);
                                    } else {
                                        uploadResult.setStatus(1);
                                        uploadResult.setObjectIdStr(strOptString2);
                                    }
                                }
                            } else {
                                this.f85015b.getFaceLog().setS_objectId(jSONObject.optString("objectid"));
                            }
                        } else {
                            this.f85015b.getFaceLog().setA_objectId(jSONObject.optString("objectid"));
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (uploadResult.getStatus() == 0) {
                    uploadResult.setStatus(10002);
                    this.f85019f.postValue(uploadResult);
                    return;
                }
                C23024f c23024f2 = C23024f.this;
                if (c23024f2.f85006b != 1 || (faceInfo = c23024f2.f85008d) == null || faceInfo.getOpenUpload() != 1 || this.f85015b.getCollectState() != 1) {
                    C23024f c23024f3 = C23024f.this;
                    if (c23024f3.f85006b == 3) {
                    }
                    this.f85019f.postValue(uploadResult);
                    return;
                }
                C23024f c23024f4 = C23024f.this;
                this.f85019f.addSource(FaceRecognitionExecutor.this.m92435c0(c23024f4.f85005a, uploadResult), new a());
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$f$e */
        public class e extends C2815a<Map<String, String>> {
            public e() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$f$f */
        public class f extends C2815a<Map<String, String>> {
            public f() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$f$g */
        public class g extends C2815a<Map<String, String>> {
            public g() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$f$h */
        public class h implements Observer<UploadResult> {

            /* renamed from: a */
            public final /* synthetic */ MediatorLiveData f85025a;

            public h(final MediatorLiveData val$uploadLiveData) {
                this.f85025a = val$uploadLiveData;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable UploadResult result) {
                this.f85025a.postValue(result);
            }
        }

        public C23024f(LifecycleOwner owner, int recogType, int funcType, String uploadConfig, FaceInfo faceInfo) {
            this.f85005a = owner;
            this.f85006b = funcType;
            this.f85007c = recogType;
            this.f85008d = faceInfo;
            this.f85009e = uploadConfig;
        }

        /* renamed from: b */
        public static /* synthetic */ void m92439b(C23024f c23024f, CloudUploadConfig cloudUploadConfig, File file, CollectFile collectFile, MediatorLiveData mediatorLiveData, Object obj) {
            FaceInfo faceInfo;
            c23024f.getClass();
            UploadResult uploadResult = new UploadResult();
            uploadResult.setFaceInfo(c23024f.f85008d);
            if (obj instanceof Result) {
                Result result = (Result) obj;
                if (result.getStatus() == 1) {
                    CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                    if (cloudDiskFile1 == null || !C33960f.m137137m(cloudDiskFile1.getObjectId())) {
                        FaceRecognitionExecutor.this.m92433a0(c23024f.f85005a, cloudUploadConfig, file, c23024f.f85008d, c23024f.f85006b, c23024f.f85007c, collectFile);
                    } else {
                        uploadResult.setStatus(1);
                        uploadResult.setObjectIdStr(cloudDiskFile1.getObjectId());
                    }
                } else {
                    C6518a.m23606k(FaceRecognitionExecutor.this.m91909j(), result.getMessage()).m23623s();
                    FaceRecognitionExecutor.this.m92433a0(c23024f.f85005a, cloudUploadConfig, file, c23024f.f85008d, c23024f.f85006b, c23024f.f85007c, collectFile);
                }
            } else {
                FaceRecognitionExecutor.this.m92433a0(c23024f.f85005a, cloudUploadConfig, file, c23024f.f85008d, c23024f.f85006b, c23024f.f85007c, collectFile);
            }
            if (uploadResult.getStatus() == 0) {
                uploadResult.setStatus(10002);
                mediatorLiveData.postValue(uploadResult);
            } else if ((c23024f.f85006b == 1 && (faceInfo = c23024f.f85008d) != null && faceInfo.getOpenUpload() == 1 && collectFile.getCollectState() == 1) || (c23024f.f85006b == 3 && FaceRecognitionExecutor.this.f84991o == 0)) {
                mediatorLiveData.addSource(FaceRecognitionExecutor.this.m92435c0(c23024f.f85005a, uploadResult), c23024f.new h(mediatorLiveData));
            } else {
                mediatorLiveData.postValue(uploadResult);
            }
        }

        /* renamed from: e */
        private LiveData<UploadResult> m92440e(CollectFile collectFile) {
            return (collectFile == null || !collectFile.isUploadFaceLog()) ? m92442d(collectFile) : m92441c(collectFile);
        }

        @Override // com.chaoxing.facedetection.InterfaceC6871b
        /* renamed from: a */
        public LiveData<UploadResult> mo25186a(CollectFile collectFile) {
            LifecycleOwner lifecycleOwner = this.f85005a;
            if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                MutableLiveData mutableLiveData = new MutableLiveData();
                UploadResult uploadResult = new UploadResult();
                uploadResult.setFaceInfo(this.f85008d);
                uploadResult.setStatus(10003);
                mutableLiveData.postValue(uploadResult);
                return mutableLiveData;
            }
            if (this.f85006b != 2) {
                return m92440e(collectFile);
            }
            MutableLiveData mutableLiveData2 = new MutableLiveData();
            UploadResult uploadResult2 = new UploadResult();
            uploadResult2.setFaceInfo(this.f85008d);
            uploadResult2.setStatus(1);
            mutableLiveData2.postValue(uploadResult2);
            return mutableLiveData2;
        }

        @NonNull
        /* renamed from: c */
        public final MutableLiveData<UploadResult> m92441c(CollectFile collectFile) {
            File file;
            File file2;
            ArrayList arrayList = new ArrayList();
            File file3 = null;
            if (collectFile == null || !C33960f.m137137m(collectFile.getPath())) {
                file = null;
            } else {
                File file4 = new File(collectFile.getPath());
                arrayList.add(Uri.fromFile(file4));
                file = file4;
            }
            if (collectFile == null || StringUtils.isEmpty(collectFile.getFaceLog().getS_img())) {
                file2 = null;
            } else {
                File file5 = new File(collectFile.getFaceLog().getS_img());
                arrayList.add(Uri.fromFile(file5));
                file2 = file5;
            }
            if (collectFile != null && !StringUtils.isEmpty(collectFile.getFaceLog().getA_img())) {
                file3 = new File(collectFile.getFaceLog().getA_img());
                arrayList.add(Uri.fromFile(file3));
            }
            File file6 = file3;
            if (file == null || !file.exists() || !file.isFile()) {
                MutableLiveData<UploadResult> mutableLiveData = new MutableLiveData<>();
                UploadResult uploadResult = new UploadResult();
                uploadResult.setFaceInfo(this.f85008d);
                uploadResult.setStatus(10001);
                mutableLiveData.postValue(uploadResult);
                return mutableLiveData;
            }
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
            if (C33960f.m137137m(FaceRecognitionExecutor.this.f84988l)) {
                Map map = (Map) C0133a.m638c(FaceRecognitionExecutor.this.f84988l, new a().m2969g());
                for (String str : map.keySet()) {
                    cloudUploadConfig.putRequestParams(str, (String) map.get(str));
                }
            }
            if (C33960f.m137137m(FaceRecognitionExecutor.this.f84989m)) {
                Map map2 = (Map) C0133a.m638c(FaceRecognitionExecutor.this.f84989m, new b().m2969g());
                for (String str2 : map2.keySet()) {
                    cloudUploadConfig.putRequestParams(str2, (String) map2.get(str2));
                }
            }
            if (C33960f.m137137m(this.f85009e)) {
                Map<String, String> map3 = (Map) C0133a.m638c(this.f85009e, new c().m2969g());
                map3.put("checkCrc", "0");
                cloudUploadConfig.setUploadConfigs(map3);
            }
            cloudUploadConfig.setReadTimeOut(15000L);
            cloudUploadConfig.setWriteTimeOut(15000L);
            C10808c.m41099q().m41109m(this.f85005a, arrayList, cloudUploadConfig, new d(file6, collectFile, file2, file, cloudUploadConfig, mediatorLiveData));
            return mediatorLiveData;
        }

        @NonNull
        /* renamed from: d */
        public final MutableLiveData<UploadResult> m92442d(final CollectFile collectFile) {
            final File file = (collectFile == null || !C33960f.m137137m(collectFile.getPath())) ? null : new File(collectFile.getPath());
            if (file == null || !file.exists() || !file.isFile()) {
                MutableLiveData<UploadResult> mutableLiveData = new MutableLiveData<>();
                UploadResult uploadResult = new UploadResult();
                uploadResult.setFaceInfo(this.f85008d);
                uploadResult.setStatus(10001);
                mutableLiveData.postValue(uploadResult);
                return mutableLiveData;
            }
            final MediatorLiveData mediatorLiveData = new MediatorLiveData();
            final CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
            if (C33960f.m137137m(FaceRecognitionExecutor.this.f84988l)) {
                Map map = (Map) C0133a.m638c(FaceRecognitionExecutor.this.f84988l, new e().m2969g());
                for (String str : map.keySet()) {
                    cloudUploadConfig.putRequestParams(str, (String) map.get(str));
                }
            }
            if (C33960f.m137137m(FaceRecognitionExecutor.this.f84989m)) {
                Map map2 = (Map) C0133a.m638c(FaceRecognitionExecutor.this.f84989m, new f().m2969g());
                for (String str2 : map2.keySet()) {
                    cloudUploadConfig.putRequestParams(str2, (String) map2.get(str2));
                }
            }
            if (C33960f.m137137m(this.f85009e)) {
                Map<String, String> map3 = (Map) C0133a.m638c(this.f85009e, new g().m2969g());
                map3.put("checkCrc", "0");
                cloudUploadConfig.setUploadConfigs(map3);
            }
            cloudUploadConfig.setReadTimeOut(15000L);
            cloudUploadConfig.setWriteTimeOut(15000L);
            C10808c.m41099q().m41105F(this.f85005a, cloudUploadConfig, Uri.fromFile(file), new Observer() { // from class: com.chaoxing.mobile.webapp.jsprotocal.exam.n
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    FaceRecognitionExecutor.C23024f.m92439b(this.f85072a, cloudUploadConfig, file, collectFile, mediatorLiveData, obj);
                }
            });
            return mediatorLiveData;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$g */
    public static class C23025g implements InterfaceC6871b {

        /* renamed from: a */
        public LifecycleOwner f85027a;

        /* renamed from: b */
        public Fragment f85028b;

        /* renamed from: c */
        public String f85029c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.FaceRecognitionExecutor$g$a */
        public class a extends C2815a<Map<String, String>> {
            public a() {
            }
        }

        /* renamed from: b */
        public static /* synthetic */ void m92445b(MutableLiveData mutableLiveData, Object obj) {
            CloudDiskFile1 cloudDiskFile1;
            UploadResult uploadResult = new UploadResult();
            if (obj instanceof Result) {
                Result result = (Result) obj;
                if (result.getStatus() == 1 && (cloudDiskFile1 = (CloudDiskFile1) result.getData()) != null) {
                    uploadResult.setStatus(1);
                    uploadResult.setObjectIdStr(cloudDiskFile1.getObjectId());
                }
            }
            mutableLiveData.postValue(uploadResult);
        }

        @Override // com.chaoxing.facedetection.InterfaceC6871b
        /* renamed from: a */
        public LiveData<UploadResult> mo25186a(CollectFile collectFile) {
            final MutableLiveData mutableLiveData = new MutableLiveData();
            LifecycleOwner lifecycleOwner = this.f85027a;
            if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                UploadResult uploadResult = new UploadResult();
                uploadResult.setStatus(0);
                mutableLiveData.postValue(uploadResult);
                return mutableLiveData;
            }
            File file = (collectFile == null || !C33960f.m137137m(collectFile.getPath())) ? null : new File(collectFile.getPath());
            if (file == null || !file.exists() || !file.isFile()) {
                UploadResult uploadResult2 = new UploadResult();
                uploadResult2.setStatus(0);
                mutableLiveData.postValue(uploadResult2);
                return mutableLiveData;
            }
            CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
            if (C33960f.m137137m(this.f85029c)) {
                Map<String, String> map = (Map) C0133a.m638c(this.f85029c, new a().m2969g());
                map.put("checkCrc", "0");
                cloudUploadConfig.setUploadConfigs(map);
            }
            C10808c.m41099q().m41105F(this.f85027a, cloudUploadConfig, Uri.fromFile(file), new Observer() { // from class: com.chaoxing.mobile.webapp.jsprotocal.exam.o
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    FaceRecognitionExecutor.C23025g.m92445b(mutableLiveData, obj);
                }
            });
            return mutableLiveData;
        }

        public C23025g(Fragment fragment, String uploadConfig, LifecycleOwner owner) {
            this.f85027a = owner;
            this.f85028b = fragment;
            this.f85029c = uploadConfig;
        }
    }

    /* renamed from: U */
    public final void m92428U(int funcType, boolean forceOpenUpload, int recogType, FaceInfo faceInfo) {
        CollectConfig collectConfig = new CollectConfig();
        collectConfig.setCollectType(1);
        if (funcType == 1) {
            collectConfig.setSupportOpenUpload(faceInfo != null && faceInfo.getOpenUpload() == 1);
            collectConfig.setCollectTimeoutType(2);
        } else if (funcType == 3) {
            collectConfig.setForceOpenUpload(forceOpenUpload);
            collectConfig.setCollectTimeoutType(2);
        } else if (funcType == 4) {
            collectConfig.setSupportOpenUpload(true);
            collectConfig.setCollectTimeoutType(1);
        }
        collectConfig.setModel(recogType != 1 ? 0 : 1);
        FaceCollector.m25174g().m25176d(m91910k().getContext(), m91910k(), FaceDetectorCompatActivity.class, collectConfig, new C23021c(funcType, recogType), new C23024f(this, recogType, funcType, this.f84990n, faceInfo));
    }

    /* renamed from: V */
    public final void m92429V() {
        CollectConfig collectConfig = new CollectConfig();
        collectConfig.setModel(0);
        collectConfig.setCollectType(0);
        FaceCollector.m25174g().m25176d(m91910k().getContext(), m91910k(), FaceDetectorCompatActivity.class, collectConfig, new C23019a(), new C23025g(m91910k(), this.f84990n, this));
    }

    /* renamed from: X */
    public final void m92431X(CollectFile collectFile, int recogType, UploadResult uploadResult, int funcType) {
        CollectResult collectResult = new CollectResult();
        collectResult.setSenseDetectResult(collectFile.getSenseDetectResult());
        collectResult.setFaceLog(collectFile.getFaceLog());
        collectResult.setLiveDetectionStatus(collectFile.getCollectState());
        collectResult.setUploadResult(uploadResult);
        collectResult.setCollectType(funcType);
        collectResult.setImagePath(collectFile.getPath());
        m92432Y(collectResult, funcType, recogType);
    }

    /* renamed from: Y */
    public final void m92432Y(CollectResult result, int funcType, int recogType) {
        String objectIdStr;
        int status;
        UploadResult uploadResult = result.getUploadResult();
        int i11 = 0;
        if (uploadResult != null) {
            objectIdStr = C26117w.m106867s(uploadResult.getObjectIdStr()) ? "" : uploadResult.getObjectIdStr();
            status = uploadResult.getStatus();
        } else {
            objectIdStr = "";
            status = 0;
        }
        if (result.getLiveDetectionStatus() == -1) {
            i11 = -1;
        } else if (result.getLiveDetectionStatus() == 1) {
            i11 = 1;
        } else if (result.getLiveDetectionStatus() == -3) {
            i11 = -3;
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject();
            if (funcType == 1 || funcType == 3) {
                jSONObject.put("currentFaceId", objectIdStr);
                jSONObject.put("collectStatus", status);
                jSONObject.put("LiveDetectionStatus", i11);
                map.put("currentFaceId", objectIdStr);
                map.put("collectStatus", status + "");
                map.put("LiveDetectionStatus", i11 + "");
                if (recogType == 1) {
                    jSONObject.put("recogType", recogType);
                    map.put("recogType", recogType + "");
                    SenseDetectResult senseDetectResult = result.getSenseDetectResult();
                    if (senseDetectResult != null) {
                        map.put("SenseDetectionStatus", senseDetectResult.getResult() + "");
                        jSONObject.put("SenseDetectionStatus", senseDetectResult.getResult());
                        map.put(C2967t.f3098i, senseDetectResult.getSessionId());
                        jSONObject.put(C2967t.f3098i, senseDetectResult.getSessionId());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(ConfigurationName.Error_Code, senseDetectResult.getErrCode());
                        jSONObject2.put("errMsg", senseDetectResult.getErrMsg());
                        jSONObject.put("extraData", jSONObject2.toString());
                    }
                }
                if (result.getFaceLog() != null) {
                    jSONObject.put("extraData", C0133a.m642g(result.getFaceLog()));
                }
            } else if (funcType == 2) {
                jSONObject.put("LiveDetectionStatus", i11);
            }
            if (!map.containsKey("currentFaceId")) {
                map.put("currentFaceId", "");
            }
            if (!map.containsKey("collectStatus")) {
                map.put("collectStatus", "0");
            }
            if (!map.containsKey("LiveDetectionStatus")) {
                map.put("LiveDetectionStatus", "0");
            }
            if (recogType == 1) {
                if (!map.containsKey("recogType")) {
                    map.put("recogType", "0");
                }
                if (!jSONObject.has("recogType")) {
                    jSONObject.put("recogType", recogType);
                }
                if (!map.containsKey(C2967t.f3098i)) {
                    map.put(C2967t.f3098i, "");
                }
                if (!jSONObject.has(C2967t.f3098i)) {
                    jSONObject.put(C2967t.f3098i, "");
                }
                if (!map.containsKey("SenseDetectionStatus")) {
                    map.put("SenseDetectionStatus", "0");
                }
                if (!jSONObject.has("SenseDetectionStatus")) {
                    jSONObject.put("SenseDetectionStatus", "0");
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("signToken", C32885c.m133699a().m133700b(f84985r, f84986s, Long.toString(jCurrentTimeMillis), map));
            jSONObject.put("cxcid", f84985r.get());
            jSONObject.put("cxtime", Long.toString(jCurrentTimeMillis));
            try {
                m91916q(jSONObject.toString());
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: a0 */
    public final void m92433a0(LifecycleOwner lifecycleOwner, CloudUploadConfig config, File file, FaceInfo faceInfo, int funcType, int recogType, CollectFile collectFile) {
        int i11 = this.f84993q + 1;
        this.f84993q = i11;
        if (i11 > 3) {
            return;
        }
        long j11 = i11 == 2 ? 300000L : i11 == 3 ? 600000L : 60000L;
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
            return;
        }
        this.f84992p.postDelayed(new RunnableC23023e(lifecycleOwner, config, file, faceInfo, funcType, recogType, collectFile), j11);
    }

    /* renamed from: b0 */
    public final void m92434b0(C32518b<Result> response) {
        this.f84992p.post(new RunnableC23022d(response));
    }

    /* renamed from: c0 */
    public final LiveData<UploadResult> m92435c0(LifecycleOwner lifecycleOwner, final UploadResult uploadResult) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        C12205a.m47133d().m47138g(uploadResult.getObjectIdStr()).observe(lifecycleOwner, new Observer() { // from class: com.chaoxing.mobile.webapp.jsprotocal.exam.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FaceRecognitionExecutor.m92414G(this.f85061a, uploadResult, mutableLiveData, (C32518b) obj);
            }
        });
        return mutableLiveData;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        this.f84987k.markState(Lifecycle.State.DESTROYED);
        f84985r = null;
        f84986s = null;
        super.destory();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f84987k;
    }

    public FaceRecognitionExecutor(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84991o = 0;
        this.f84992p = new Handler(Looper.getMainLooper());
        this.f84533d = webClient;
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f84987k = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
        f84985r = C32595c.m132529a();
        f84986s = C32599g.m132533a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: G */
    public static /* synthetic */ void m92414G(FaceRecognitionExecutor faceRecognitionExecutor, UploadResult uploadResult, MutableLiveData mutableLiveData, C32518b c32518b) {
        faceRecognitionExecutor.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        FaceInfo faceInfo = uploadResult.getFaceInfo();
        int i11 = 0;
        if (c32518b.m132376g()) {
            T t11 = c32518b.f125855c;
            if (t11 != 0 && ((Result) t11).getStatus() == 1) {
                i11 = 1;
            }
            if (i11 == 0) {
                faceRecognitionExecutor.m92434b0(c32518b);
            }
        } else {
            faceRecognitionExecutor.m92434b0(c32518b);
        }
        if (i11 == 1) {
            faceInfo.setCollectedObjectStr(uploadResult.getObjectIdStr());
        }
        faceInfo.setUpdateFaceStatus(i11);
        uploadResult.setStatus(i11);
        mutableLiveData.postValue(uploadResult);
    }

    /* renamed from: H */
    public static /* synthetic */ void m92415H(FaceRecognitionExecutor faceRecognitionExecutor, CollectResult collectResult) {
        faceRecognitionExecutor.getClass();
        UploadResult uploadResult = collectResult.getUploadResult();
        if (uploadResult != null && uploadResult.getStatus() == 1) {
            C22889e.m91885a().m91887c(uploadResult.getRawData());
            faceRecognitionExecutor.m91916q(uploadResult.getRawData());
        }
    }

    /* renamed from: T */
    public final void m92427T(int recogType) {
        C12205a.m47133d().m47135c(AccountManager.m97946E().m97969F().getPuid()).observe(new LifecycleOwner() { // from class: com.chaoxing.mobile.webapp.jsprotocal.exam.j
            @Override // androidx.lifecycle.LifecycleOwner
            public final Lifecycle getLifecycle() {
                return this.f85059a.getLifecycle();
            }
        }, new C23020b(recogType));
    }

    /* renamed from: W */
    public final void m92430W(String uploadUrl, String tipMsg, int skipConfirm, int recogType) {
        C22889e.m91885a().m91888d(this.f84531b.getContext(), this, uploadUrl, tipMsg, skipConfirm, recogType, new InterfaceC6870a() { // from class: com.chaoxing.mobile.webapp.jsprotocal.exam.k
            @Override // com.chaoxing.facedetection.InterfaceC6870a
            /* renamed from: a */
            public final void mo25185a(CollectResult collectResult) {
                FaceRecognitionExecutor.m92415H(this.f85060a, collectResult);
            }
        });
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String str) {
        if (!C26117w.m106867s(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt(CreateCourseActivity.f78417G, -1);
                int iOptInt2 = 0;
                boolean z11 = false;
                int iOptInt3 = jSONObject.optInt("recogType", 0);
                this.f84988l = jSONObject.optString("uploadParams");
                this.f84989m = jSONObject.optString("faceUploadParam");
                this.f84990n = jSONObject.optString("uploadConfig");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("funData");
                if (iOptInt == 0) {
                    m92429V();
                    return;
                }
                if (iOptInt == 1) {
                    m92427T(iOptInt3);
                    return;
                }
                if (iOptInt == 2) {
                    m92428U(2, false, iOptInt3, new FaceInfo());
                    return;
                }
                if (iOptInt == 3) {
                    if (jSONObjectOptJSONObject != null) {
                        this.f84991o = jSONObjectOptJSONObject.optInt("ignoreFaceId", 0);
                    }
                    if (this.f84991o == 0) {
                        z11 = true;
                    }
                    m92428U(3, z11, iOptInt3, new FaceInfo());
                    return;
                }
                if (iOptInt == 4) {
                    String strOptString = jSONObject.optString("recInterface");
                    String strOptString2 = "";
                    if (jSONObjectOptJSONObject != null) {
                        strOptString2 = jSONObjectOptJSONObject.optString("tipMsg");
                        iOptInt2 = jSONObjectOptJSONObject.optInt("skipConfirm");
                    }
                    if (!C33960f.m137127c(strOptString)) {
                        m92430W(strOptString, strOptString2, iOptInt2, iOptInt3);
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }
}
