package lb;

import android.content.Context;
import android.graphics.RectF;
import android.hardware.Camera;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.facedetection.CollectResult;
import com.chaoxing.facedetection.FaceCollector;
import com.chaoxing.facedetection.InterfaceC6871b;
import com.chaoxing.facedetection.UploadResult;
import com.chaoxing.facedetection.bean.CollectFile;
import com.chaoxing.facedetection.sensetime.bean.SenseCaptureResult;
import com.chaoxing.facedetection.sensetime.bean.SenseSDKConfig;
import com.chaoxing.facedetection.sensetime.bean.SenseSession;
import com.chaoxing.facedetection.sensetime.view.SenseFaceOverlay;
import com.chaoxing.facedetection.widget.CameraView;
import com.chaoxing.library.data.DataModel;
import com.sensetime.senseid.Area2d;
import com.sensetime.senseid.Frame;
import com.sensetime.senseid.Orientation;
import com.sensetime.senseid.VideoFormat;
import p652ib.C33948h;
import p652ib.InterfaceC33943c;
import p713kb.C35296a;
import p713kb.C35297b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lb.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37424d {

    /* renamed from: e */
    public final Context f138128e;

    /* renamed from: f */
    public CameraView f138129f;

    /* renamed from: g */
    public SenseFaceOverlay f138130g;

    /* renamed from: h */
    public SenseSession f138131h;

    /* renamed from: i */
    public boolean f138132i;

    /* renamed from: k */
    public final InterfaceC33943c f138134k;

    /* renamed from: a */
    public final MutableLiveData<Integer> f138124a = new MutableLiveData<>();

    /* renamed from: b */
    public final MutableLiveData<C35297b> f138125b = new MutableLiveData<>();

    /* renamed from: c */
    public final MutableLiveData<C35297b> f138126c = new MutableLiveData<>();

    /* renamed from: d */
    public final MediatorLiveData<CollectFile> f138127d = new MediatorLiveData<>();

    /* renamed from: j */
    public final CameraView.AbstractC6911b f138133j = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lb.d$a */
    public class a extends CameraView.AbstractC6911b {
        public a() {
        }

        /* renamed from: i */
        public final C35296a m153748i(byte[] bArr, Camera.Size size, int i11, boolean z11) {
            C35296a c35296a = new C35296a();
            c35296a.f133294a = bArr;
            c35296a.f133295b = size.width;
            c35296a.f133296c = size.height;
            c35296a.f133297d = i11;
            c35296a.f133298e = z11;
            return c35296a;
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: f */
        public void mo25302f(CameraView cameraView, byte[] bArr) {
            if (cameraView.m25484c() && cameraView.getCamera() != null) {
                Camera.Size previewSize = cameraView.getCamera().getParameters().getPreviewSize();
                Frame.Builder builder = new Frame.Builder(VideoFormat.NV21, bArr, previewSize.width, previewSize.height);
                int cameraDisplayOrientation = (360 - cameraView.getCameraDisplayOrientation()) % 360;
                int i11 = 270;
                if (cameraDisplayOrientation == 90) {
                    builder.setOrientation(Orientation.CLOCKWISE_270);
                } else if (cameraDisplayOrientation == 180) {
                    builder.setOrientation(Orientation.CLOCKWISE_180);
                    i11 = 180;
                } else if (cameraDisplayOrientation == 270) {
                    builder.setOrientation(Orientation.CLOCKWISE_90);
                    i11 = 90;
                } else {
                    i11 = 0;
                }
                boolean z11 = true;
                builder.setIsMirror(true);
                RectF rectFM25473j = C37424d.this.f138130g.m25473j(i11, cameraView.getWidth(), cameraView.getHeight(), previewSize);
                builder.setTargetRestrictArea(new Area2d((int) rectFM25473j.left, (int) rectFM25473j.top, (int) rectFM25473j.width(), (int) rectFM25473j.height()));
                C37424d.this.m153743s(builder.build());
                if (C37424d.this.f138132i) {
                    if (cameraView.getFacing() != 1) {
                        z11 = false;
                    }
                    C37424d.this.m153735k(m153748i(bArr, previewSize, cameraDisplayOrientation, z11));
                    C37424d.this.f138132i = false;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lb.d$b */
    public class b implements InterfaceC33943c {
        public b() {
        }

        @Override // p652ib.InterfaceC33943c
        /* renamed from: a */
        public void mo137076a(C35297b c35297b) {
            C37424d.this.f138126c.postValue(c35297b);
        }

        @Override // p652ib.InterfaceC33943c
        /* renamed from: b */
        public void mo137077b(int i11) {
            C37424d.this.f138124a.postValue(Integer.valueOf(i11));
        }

        @Override // p652ib.InterfaceC33943c
        /* renamed from: c */
        public void mo137078c(C35297b c35297b) {
            C37424d.this.f138125b.postValue(c35297b);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m153727c(C37424d c37424d, LiveData liveData, CollectFile collectFile) {
        c37424d.f138127d.removeSource(liveData);
        c37424d.f138127d.postValue(collectFile);
    }

    /* renamed from: k */
    public final void m153735k(C35296a c35296a) {
        final LiveData<CollectFile> liveDataM153753e = C37431k.m153753e(this.f138128e, c35296a);
        this.f138127d.addSource(liveDataM153753e, new Observer() { // from class: lb.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C37424d.m153727c(this.f138116a, liveDataM153753e, (CollectFile) obj);
            }
        });
    }

    /* renamed from: l */
    public LiveData<DataModel<SenseSession>> m153736l() {
        SenseSDKConfig senseSDKConfig = new SenseSDKConfig();
        senseSDKConfig.setActionCount(1);
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final LiveData<DataModel<SenseSession>> liveDataM153755g = C37431k.m153755g(senseSDKConfig);
        mediatorLiveData.addSource(liveDataM153755g, new Observer() { // from class: lb.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C37424d.m153726b(this.f138121a, mediatorLiveData, liveDataM153755g, (DataModel) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: m */
    public LiveData<CollectFile> m153737m() {
        return this.f138127d;
    }

    /* renamed from: n */
    public MutableLiveData<C35297b> m153738n() {
        return this.f138126c;
    }

    /* renamed from: o */
    public MutableLiveData<C35297b> m153739o() {
        return this.f138125b;
    }

    /* renamed from: p */
    public MutableLiveData<Integer> m153740p() {
        return this.f138124a;
    }

    /* renamed from: q */
    public LiveData<SenseCaptureResult> m153741q() {
        return C37431k.m153756h(this.f138128e, this.f138131h);
    }

    /* renamed from: t */
    public void m153744t(CameraView cameraView, SenseFaceOverlay senseFaceOverlay) {
        this.f138129f = cameraView;
        this.f138130g = senseFaceOverlay;
        cameraView.mo25482a(this.f138133j);
    }

    /* renamed from: v */
    public void m153746v(boolean z11) {
        this.f138132i = z11;
    }

    /* renamed from: w */
    public LiveData<CollectResult> m153747w(final CollectFile collectFile) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        InterfaceC6871b interfaceC6871bM25179h = FaceCollector.m25174g().m25179h();
        if (interfaceC6871bM25179h != null) {
            final LiveData<UploadResult> liveDataMo25186a = interfaceC6871bM25179h.mo25186a(collectFile);
            mediatorLiveData.addSource(liveDataMo25186a, new Observer() { // from class: lb.b
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C37424d.m153725a(mediatorLiveData, liveDataMo25186a, collectFile, (UploadResult) obj);
                }
            });
            return mediatorLiveData;
        }
        CollectResult collectResult = new CollectResult();
        collectResult.setCollectType(1);
        collectResult.setLiveDetectionStatus(-2);
        collectResult.setSenseDetectResult(collectResult.getSenseDetectResult());
        mediatorLiveData.postValue(collectResult);
        return mediatorLiveData;
    }

    public C37424d(Context context) {
        b bVar = new b();
        this.f138134k = bVar;
        this.f138128e = context.getApplicationContext();
        C33948h.m137086m().m137087h(bVar);
    }

    /* renamed from: a */
    public static /* synthetic */ void m153725a(MediatorLiveData mediatorLiveData, LiveData liveData, CollectFile collectFile, UploadResult uploadResult) {
        mediatorLiveData.removeSource(liveData);
        CollectResult collectResult = new CollectResult();
        int i11 = 1;
        collectResult.setResult(1);
        collectResult.setCollectType(1);
        if (collectFile.getCollectState() != 1) {
            i11 = 0;
        }
        collectResult.setLiveDetectionStatus(i11);
        collectResult.setImagePath(collectFile.getPath());
        collectResult.setUploadResult(uploadResult);
        collectResult.setSenseDetectResult(collectFile.getSenseDetectResult());
        mediatorLiveData.postValue(collectResult);
    }

    /* renamed from: b */
    public static /* synthetic */ void m153726b(C37424d c37424d, MediatorLiveData mediatorLiveData, LiveData liveData, DataModel dataModel) {
        c37424d.getClass();
        mediatorLiveData.removeSource(liveData);
        c37424d.f138131h = (SenseSession) dataModel.getData();
        mediatorLiveData.postValue(dataModel);
    }

    /* renamed from: r */
    public void m153742r(SenseSession senseSession) {
        C33948h.m137086m().m137088i(senseSession);
    }

    /* renamed from: s */
    public void m153743s(Frame frame) {
        C33948h.m137086m().m137089j(frame);
    }

    /* renamed from: u */
    public void m153745u() {
        C33948h.m137086m().m137095q(this.f138134k);
        C33948h.m137086m().m137090k();
    }
}
