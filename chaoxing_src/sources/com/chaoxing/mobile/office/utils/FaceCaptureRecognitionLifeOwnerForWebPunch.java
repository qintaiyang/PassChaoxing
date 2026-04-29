package com.chaoxing.mobile.office.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10808c;
import com.chaoxing.mobile.exam.bean.FaceData;
import com.chaoxing.mobile.exam.persistence.C12205a;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.office.InterfaceC20019i0;
import com.chaoxing.mobile.office.apiresponse.CommonResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.FaceDataUploadResult;
import com.chaoxing.mobile.util.C22762d;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import java.io.File;
import java.util.List;
import java.util.Objects;
import okio.BufferedSource;
import okio.C38239s0;
import p1063wv.C41243d;
import p584ft.C33154n;
import pk.C39002a2;
import sk.C40070i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FaceCaptureRecognitionLifeOwnerForWebPunch implements LifecycleOwner {

    /* renamed from: f */
    public static final String f73673f = "FaceCaptureRecognitionLifeOwnerForWebPunch";

    /* renamed from: g */
    public static final int f73674g = 200;

    /* renamed from: a */
    public final LifecycleRegistry f73675a;

    /* renamed from: b */
    public C20090f f73676b;

    /* renamed from: c */
    public String f73677c;

    /* renamed from: d */
    public final Handler f73678d;

    /* renamed from: e */
    public InterfaceC20019i0 f73679e;

    /* renamed from: p */
    private ASQueryParams m79138p(String image) {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[datetime=");
        sb2.append(aSQueryParams.getDateTime());
        sb2.append("]");
        sb2.append("[deptId=");
        sb2.append(aSQueryParams.getDeptId());
        sb2.append("]");
        sb2.append("[image=");
        sb2.append(image);
        sb2.append("]");
        sb2.append(!C26115u.m106829l(this.f73677c) ? "[remoteImage=" : "");
        sb2.append(!C26115u.m106829l(this.f73677c) ? this.f73677c : "");
        sb2.append(C26115u.m106829l(this.f73677c) ? "" : "]");
        sb2.append("[sign=officeApp]");
        sb2.append("[uid=");
        sb2.append(aSQueryParams.getUid());
        sb2.append("]");
        sb2.append(C20077a2.m79228a());
        aSQueryParams.setEnc(C33154n.m134641f(sb2.toString()));
        return aSQueryParams;
    }

    /* renamed from: y */
    private LiveData<FaceDataUploadResult> m79140y(final Context context, LifecycleOwner lifecycleOwner, final FaceDataUploadResult uploadResult) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        C12205a.m47133d().m47138g(uploadResult.getObjectId()).observe(lifecycleOwner, new Observer() { // from class: com.chaoxing.mobile.office.utils.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                FaceCaptureRecognitionLifeOwnerForWebPunch.m79135i(context, uploadResult, mutableLiveData, (C32518b) obj);
            }
        });
        return mutableLiveData;
    }

    /* renamed from: z */
    private LiveData<FaceDataUploadResult> m79141z(final Context context, File faceFile) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C10808c.m41099q().m41102C(this, Uri.fromFile(faceFile), new Observer() { // from class: com.chaoxing.mobile.office.utils.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                FaceCaptureRecognitionLifeOwnerForWebPunch.m79132f(this.f73899a, context, mediatorLiveData, obj);
            }
        });
        return mediatorLiveData;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f73675a;
    }

    /* renamed from: j */
    public void m79142j(final Context context) {
        this.f73675a.markState(Lifecycle.State.RESUMED);
        C12205a.m47133d().m47135c(AccountManager.m97946E().m97969F().getPuid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.office.utils.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                FaceCaptureRecognitionLifeOwnerForWebPunch.m79130d(this.f73974a, context, (C32518b) obj);
            }
        });
    }

    /* renamed from: k */
    public final void m79143k(Context context, String text, final String response, final File file) {
        this.f73678d.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.utils.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f73908a.m79147r(file, response);
            }
        }, 200L);
    }

    /* renamed from: l */
    public void m79144l() {
        this.f73678d.removeCallbacksAndMessages(null);
        this.f73677c = null;
    }

    /* renamed from: o */
    public void m79145o() {
        this.f73675a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: q */
    public void m79146q(Intent data, Context context) throws IllegalArgumentException {
        File fileM79307h;
        JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
        if (C20086d1.m79259b(jCameraResult) && jCameraResult.getOptMode() == 1) {
            List<Uri> imageUris = jCameraResult.getImageUris();
            if (C20086d1.m79258a(imageUris) || imageUris.isEmpty()) {
                return;
            } else {
                fileM79307h = this.f73676b.m79307h(context, imageUris.get(0).toString());
            }
        } else {
            fileM79307h = null;
        }
        if (C20086d1.m79259b(fileM79307h) && fileM79307h.exists()) {
            this.f73675a.markState(Lifecycle.State.RESUMED);
            C6335d.m22919d().m23008u().mo22952m("handlerFile remoteImage=" + this.f73677c);
            if (C26115u.m106829l(this.f73677c)) {
                m79136m(context, fileM79307h);
            } else {
                m79137n(context, fileM79307h);
            }
        }
    }

    /* renamed from: r */
    public void m79147r(File file, String response) {
        if (C20086d1.m79259b(this.f73679e)) {
            this.f73679e.mo79077f(false, response);
        }
        if (C20086d1.m79259b(file) && file.exists()) {
            file.delete();
        }
        if (C20086d1.m79259b(this.f73676b)) {
            this.f73676b.m79304e();
        }
        this.f73675a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: s */
    public void m79148s(File file, String msg) {
        if (C20086d1.m79259b(this.f73679e)) {
            this.f73679e.mo79078g(msg);
        }
        if (C20086d1.m79259b(file) && file.exists()) {
            file.delete();
        }
        if (C20086d1.m79259b(this.f73676b)) {
            this.f73676b.m79304e();
        }
        this.f73675a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: t */
    public void m79149t(File file, String response) {
        if (C20086d1.m79259b(this.f73679e)) {
            this.f73679e.mo79076d(false, response);
        }
        if (C20086d1.m79259b(file) && file.exists()) {
            file.delete();
        }
        if (C20086d1.m79259b(this.f73676b)) {
            this.f73676b.m79304e();
        }
        this.f73675a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: u */
    public void m79150u(File file) {
        if (C20086d1.m79259b(this.f73679e)) {
            this.f73679e.mo79076d(true, "第一次上传人脸成功");
        }
        if (C20086d1.m79259b(file) && file.exists()) {
            file.delete();
        }
        if (C20086d1.m79259b(this.f73676b)) {
            this.f73676b.m79304e();
        }
        this.f73675a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: v */
    public FaceCaptureRecognitionLifeOwnerForWebPunch m79151v(C20090f faceCameraTools) {
        this.f73676b = faceCameraTools;
        return this;
    }

    /* renamed from: w */
    public void m79152w(InterfaceC20019i0 faceRecognitionCallBack) {
        this.f73679e = faceRecognitionCallBack;
    }

    @SuppressLint({"RestrictedApi"})
    public FaceCaptureRecognitionLifeOwnerForWebPunch() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f73675a = lifecycleRegistry;
        this.f73678d = new Handler(Looper.getMainLooper());
        lifecycleRegistry.markState(Lifecycle.State.CREATED);
        lifecycleRegistry.addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.office.utils.FaceCaptureRecognitionLifeOwnerForWebPunch.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    source.getLifecycle().removeObserver(this);
                    FaceCaptureRecognitionLifeOwnerForWebPunch.this.m79144l();
                }
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m79127a(FaceCaptureRecognitionLifeOwnerForWebPunch faceCaptureRecognitionLifeOwnerForWebPunch, View view) {
        String str;
        faceCaptureRecognitionLifeOwnerForWebPunch.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.cancelTv) {
            if (C26117w.m106865q(faceCaptureRecognitionLifeOwnerForWebPunch.f73677c)) {
                str = "用户未进行录入人脸";
            } else {
                str = "用户取消人脸识别";
            }
            faceCaptureRecognitionLifeOwnerForWebPunch.m79148s(null, str);
            C20152z1.m79534c().m79536b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public static /* synthetic */ void m79129c(FaceCaptureRecognitionLifeOwnerForWebPunch faceCaptureRecognitionLifeOwnerForWebPunch, File file, Context context, FaceDataUploadResult faceDataUploadResult) {
        faceCaptureRecognitionLifeOwnerForWebPunch.getClass();
        if (C20086d1.m79259b(faceDataUploadResult)) {
            if (faceDataUploadResult.getUploadStatus() == 1) {
                faceCaptureRecognitionLifeOwnerForWebPunch.m79150u(file);
                return;
            }
            C6335d.m22919d().mo22905d(f73673f + "0", C41243d.m166798a().m107913D(faceDataUploadResult));
            faceCaptureRecognitionLifeOwnerForWebPunch.m79148s(file, context.getResources().getString(C8207R.string.collect_face_failed));
            return;
        }
        C6335d.m22919d().mo22905d(f73673f + "1", "uploadResult is null");
        faceCaptureRecognitionLifeOwnerForWebPunch.m79148s(file, context.getResources().getString(C8207R.string.collect_face_failed));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m79130d(FaceCaptureRecognitionLifeOwnerForWebPunch faceCaptureRecognitionLifeOwnerForWebPunch, Context context, C32518b c32518b) throws Resources.NotFoundException {
        String errorMsg;
        faceCaptureRecognitionLifeOwnerForWebPunch.getClass();
        if (!C20086d1.m79259b(c32518b) || !c32518b.m132375f()) {
            if (C20086d1.m79259b(c32518b) && c32518b.m132376g()) {
                DataModel dataModel = (DataModel) c32518b.f125855c;
                if (C20086d1.m79259b(dataModel) && dataModel.getResult() == 1) {
                    C6335d.m22919d().m23008u().mo22952m("checkServerFaceId result=" + C41243d.m166798a().m107913D(dataModel));
                    String objectId = ((FaceData) dataModel.getData()).getObjectId();
                    faceCaptureRecognitionLifeOwnerForWebPunch.f73677c = ((FaceData) dataModel.getData()).getHttp();
                    if (C33960f.m137127c(objectId)) {
                        faceCaptureRecognitionLifeOwnerForWebPunch.m79139x(context);
                    } else if (C20086d1.m79259b(faceCaptureRecognitionLifeOwnerForWebPunch.f73676b)) {
                        faceCaptureRecognitionLifeOwnerForWebPunch.f73676b.m79313n(!C26117w.m106865q(faceCaptureRecognitionLifeOwnerForWebPunch.f73677c));
                    }
                } else if (C20086d1.m79259b(dataModel)) {
                    if (C26115u.m106829l(dataModel.getErrorMsg())) {
                        errorMsg = context.getResources().getString(C8207R.string.not_face_data_and_retry);
                    } else {
                        errorMsg = dataModel.getErrorMsg();
                    }
                    faceCaptureRecognitionLifeOwnerForWebPunch.m79148s(null, errorMsg);
                }
                C6335d.m22919d().m23008u().mo22952m("checkServerFaceId remoteImage=" + faceCaptureRecognitionLifeOwnerForWebPunch.f73677c);
                return;
            }
            if (C20086d1.m79259b(c32518b) && c32518b.m132373d()) {
                C6335d.m22919d().m23008u().mo22952m("checkServerFaceId error" + C41243d.m166798a().m107913D(c32518b));
                faceCaptureRecognitionLifeOwnerForWebPunch.m79148s(null, context.getResources().getString(C8207R.string.acquire_face_data_error_and_retry));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static /* synthetic */ void m79131e(final FaceCaptureRecognitionLifeOwnerForWebPunch faceCaptureRecognitionLifeOwnerForWebPunch, final Context context, final File file, C32518b c32518b) {
        faceCaptureRecognitionLifeOwnerForWebPunch.getClass();
        if (C20086d1.m79259b(c32518b) && c32518b.m132375f()) {
            return;
        }
        if (C20086d1.m79259b(c32518b) && c32518b.m132376g() && C20086d1.m79259b(c32518b.f125855c) && C20086d1.m79259b(((CommonResponse) c32518b.f125855c).getData())) {
            if (((CommonResponse) c32518b.f125855c).getData().getErrorCode() == 0) {
                if (((CommonResponse) c32518b.f125855c).getData().getVerifyResult() == 1) {
                    faceCaptureRecognitionLifeOwnerForWebPunch.m79141z(context, file).observe(faceCaptureRecognitionLifeOwnerForWebPunch, new Observer() { // from class: com.chaoxing.mobile.office.utils.q
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            FaceCaptureRecognitionLifeOwnerForWebPunch.m79129c(this.f73889a, file, context, (FaceDataUploadResult) obj);
                        }
                    });
                    return;
                }
                C6335d.m22919d().mo22905d(f73673f + "2", C41243d.m166798a().m107913D(c32518b));
                faceCaptureRecognitionLifeOwnerForWebPunch.m79148s(file, context.getResources().getString(C8207R.string.collect_face_failed));
                return;
            }
            C6335d.m22919d().mo22905d(f73673f + "3", C41243d.m166798a().m107913D(c32518b));
            faceCaptureRecognitionLifeOwnerForWebPunch.m79148s(file, context.getResources().getString(C8207R.string.collect_face_failed));
            return;
        }
        C6335d.m22919d().mo22905d(f73673f + "4", C41243d.m166798a().m107913D(c32518b));
        faceCaptureRecognitionLifeOwnerForWebPunch.m79148s(file, context.getResources().getString(C8207R.string.collect_face_failed));
    }

    /* renamed from: f */
    public static /* synthetic */ void m79132f(FaceCaptureRecognitionLifeOwnerForWebPunch faceCaptureRecognitionLifeOwnerForWebPunch, Context context, MediatorLiveData mediatorLiveData, Object obj) throws Resources.NotFoundException {
        String msg;
        faceCaptureRecognitionLifeOwnerForWebPunch.getClass();
        FaceDataUploadResult faceDataUploadResult = new FaceDataUploadResult();
        if (obj instanceof Result) {
            Result result = (Result) obj;
            if (result.getStatus() == 1) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                if (C20086d1.m79259b(cloudDiskFile1)) {
                    faceDataUploadResult.setStatus(1);
                    faceDataUploadResult.setObjectId(cloudDiskFile1.getObjectId());
                }
            }
            faceDataUploadResult.setMsg(result.getMessage());
            C6335d.m22919d().m23008u().mo22952m("uploadFaceData success status=" + faceDataUploadResult.getStatus() + "objectId=" + faceDataUploadResult.getObjectId());
        }
        if (faceDataUploadResult.getStatus() == 0) {
            C6335d.m22919d().m23008u().mo22952m("uploadFaceData failed status=" + faceDataUploadResult.getStatus() + "msg=" + faceDataUploadResult.getMsg());
            faceDataUploadResult.setStatus(0);
            if (C26115u.m106829l(faceDataUploadResult.getMsg())) {
                msg = context.getResources().getString(C8207R.string.collect_face_failed_and_retry);
            } else {
                msg = faceDataUploadResult.getMsg();
            }
            faceDataUploadResult.setMsg(msg);
            return;
        }
        LiveData<FaceDataUploadResult> liveDataM79140y = faceCaptureRecognitionLifeOwnerForWebPunch.m79140y(context, faceCaptureRecognitionLifeOwnerForWebPunch, faceDataUploadResult);
        Objects.requireNonNull(mediatorLiveData);
        mediatorLiveData.addSource(liveDataM79140y, new C20102j(mediatorLiveData));
    }

    /* renamed from: g */
    public static /* synthetic */ void m79133g(FaceCaptureRecognitionLifeOwnerForWebPunch faceCaptureRecognitionLifeOwnerForWebPunch, View view) {
        faceCaptureRecognitionLifeOwnerForWebPunch.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.textTv) {
            C20152z1.m79534c().m79536b();
            if (C20086d1.m79259b(faceCaptureRecognitionLifeOwnerForWebPunch.f73676b)) {
                faceCaptureRecognitionLifeOwnerForWebPunch.f73676b.m79312m();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static /* synthetic */ void m79134h(FaceCaptureRecognitionLifeOwnerForWebPunch faceCaptureRecognitionLifeOwnerForWebPunch, File file, Context context, C32518b c32518b) throws Resources.NotFoundException {
        String msg;
        String msg2;
        faceCaptureRecognitionLifeOwnerForWebPunch.getClass();
        if (C20086d1.m79259b(c32518b) && c32518b.m132375f()) {
            return;
        }
        if (C20086d1.m79259b(c32518b) && C20086d1.m79259b(c32518b.f125855c) && C20086d1.m79259b(((CommonResponse) c32518b.f125855c).getData())) {
            if (((CommonResponse) c32518b.f125855c).getData().getErrorCode() == 0) {
                if (((CommonResponse) c32518b.f125855c).getData().getVerifyResult() == 1) {
                    if (((CommonResponse) c32518b.f125855c).getData().getResult() == 1) {
                        faceCaptureRecognitionLifeOwnerForWebPunch.m79149t(file, C41243d.m166798a().m107913D(c32518b.f125855c));
                        return;
                    }
                    if (C26115u.m106829l(((CommonResponse) c32518b.f125855c).getMsg())) {
                        msg2 = context.getResources().getString(C8207R.string.face_match_failed);
                    } else {
                        msg2 = ((CommonResponse) c32518b.f125855c).getMsg();
                    }
                    faceCaptureRecognitionLifeOwnerForWebPunch.m79148s(file, msg2);
                    C6335d.m22919d().mo22905d(f73673f + "0", C41243d.m166798a().m107913D(c32518b.f125855c));
                    return;
                }
                faceCaptureRecognitionLifeOwnerForWebPunch.m79148s(file, context.getResources().getString(C8207R.string.live_detect_failed));
                C6335d.m22919d().mo22905d(f73673f + "1", C41243d.m166798a().m107913D(c32518b.f125855c));
                return;
            }
            if (C26115u.m106829l(((CommonResponse) c32518b.f125855c).getMsg())) {
                msg = context.getResources().getString(C8207R.string.face_match_failed) + ",请重试";
            } else {
                msg = ((CommonResponse) c32518b.f125855c).getMsg();
            }
            faceCaptureRecognitionLifeOwnerForWebPunch.m79148s(null, msg);
            C6335d.m22919d().mo22905d(f73673f + "2", C41243d.m166798a().m107913D(c32518b.f125855c));
            return;
        }
        faceCaptureRecognitionLifeOwnerForWebPunch.m79148s(null, context.getResources().getString(C8207R.string.face_match_failed) + "请重试!");
        C6335d.m22919d().mo22905d(f73673f + "3", C41243d.m166798a().m107913D(c32518b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static /* synthetic */ void m79135i(Context context, FaceDataUploadResult faceDataUploadResult, MutableLiveData mutableLiveData, C32518b c32518b) throws Resources.NotFoundException {
        if (C20086d1.m79259b(c32518b) && c32518b.m132375f()) {
            return;
        }
        String string = context.getResources().getString(C8207R.string.collect_face_failed_and_retry);
        int i11 = 0;
        if (C20086d1.m79259b(c32518b) && c32518b.m132376g()) {
            if (C20086d1.m79259b(c32518b.f125855c) && ((Result) c32518b.f125855c).getStatus() == 1) {
                i11 = 1;
            }
            if (C20086d1.m79259b(c32518b.f125855c) && !C26115u.m106829l(((Result) c32518b.f125855c).getMessage())) {
                string = ((Result) c32518b.f125855c).getMessage();
            }
        }
        faceDataUploadResult.setUploadStatus(i11);
        if (i11 != 1) {
            faceDataUploadResult.setMsg(string);
        }
        C6335d.m22919d().m23008u().mo22952m("updateFace status=" + i11 + "msg=" + string);
        mutableLiveData.postValue(faceDataUploadResult);
    }

    /* renamed from: m */
    private void m79136m(final Context context, final File file) {
        try {
            BufferedSource bufferedSourceM157770e = C38239s0.m157770e(C38239s0.m157785t(file));
            try {
                String strM91317b = C22762d.m91317b(bufferedSourceM157770e.mo157136B());
                C40070i.m162848d().m162850b(m79138p(strM91317b), strM91317b).observe(this, new Observer() { // from class: com.chaoxing.mobile.office.utils.x
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FaceCaptureRecognitionLifeOwnerForWebPunch.m79131e(this.f73969a, context, file, (C32518b) obj);
                    }
                });
                bufferedSourceM157770e.close();
            } finally {
            }
        } catch (Throwable th2) {
            m79148s(file, context.getResources().getString(C8207R.string.collect_face_failed));
            C6335d.m22919d().mo22908e(f73673f + "e", (String) null, th2);
        }
    }

    /* renamed from: n */
    private void m79137n(final Context context, final File file) {
        try {
            BufferedSource bufferedSourceM157770e = C38239s0.m157770e(C38239s0.m157785t(file));
            try {
                String strM91317b = C22762d.m91317b(bufferedSourceM157770e.mo157136B());
                C40070i.m162848d().m162851c(m79138p(strM91317b), this.f73677c, strM91317b).observe(this, new Observer() { // from class: com.chaoxing.mobile.office.utils.w
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) throws Resources.NotFoundException {
                        FaceCaptureRecognitionLifeOwnerForWebPunch.m79134h(this.f73966a, file, context, (C32518b) obj);
                    }
                });
                bufferedSourceM157770e.close();
            } finally {
            }
        } catch (Throwable th2) {
            C6335d.m22919d().mo22908e(f73673f + "e", (String) null, th2);
            m79148s(null, context.getResources().getString(C8207R.string.face_match_error));
        }
    }

    /* renamed from: x */
    private void m79139x(Context context) {
        C20152z1.m79534c().m79541h(context, context.getResources().getString(C8207R.string.collect_face_hint), true, new View.OnClickListener() { // from class: com.chaoxing.mobile.office.utils.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaceCaptureRecognitionLifeOwnerForWebPunch.m79133g(this.f73932a, view);
            }
        }, new View.OnClickListener() { // from class: com.chaoxing.mobile.office.utils.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaceCaptureRecognitionLifeOwnerForWebPunch.m79127a(this.f73965a, view);
            }
        });
    }
}
