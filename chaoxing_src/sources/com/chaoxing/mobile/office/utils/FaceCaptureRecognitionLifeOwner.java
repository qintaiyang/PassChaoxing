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
import com.chaoxing.mobile.office.InterfaceC20015h0;
import com.chaoxing.mobile.office.apiresponse.CommonResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.FaceDataUploadResult;
import com.chaoxing.mobile.office.viewmodel.PunchViewModel;
import com.chaoxing.mobile.util.C22762d;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import java.io.File;
import java.util.List;
import java.util.Objects;
import okio.BufferedSource;
import okio.C38239s0;
import p584ft.C33154n;
import pk.C39002a2;
import sk.C40070i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FaceCaptureRecognitionLifeOwner implements LifecycleOwner {

    /* renamed from: g */
    public static final String f73664g = "FaceCaptureRecognitionLifeOwner";

    /* renamed from: h */
    public static final int f73665h = 200;

    /* renamed from: a */
    public final LifecycleRegistry f73666a;

    /* renamed from: b */
    public C20090f f73667b;

    /* renamed from: c */
    public boolean f73668c;

    /* renamed from: d */
    public String f73669d;

    /* renamed from: e */
    public final Handler f73670e;

    /* renamed from: f */
    public InterfaceC20015h0 f73671f;

    /* renamed from: o */
    private ASQueryParams m79110o(String image) {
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
        sb2.append(!C26115u.m106829l(this.f73669d) ? "[remoteImage=" : "");
        sb2.append(!C26115u.m106829l(this.f73669d) ? this.f73669d : "");
        sb2.append(C26115u.m106829l(this.f73669d) ? "" : "]");
        sb2.append("[sign=officeApp]");
        sb2.append("[uid=");
        sb2.append(aSQueryParams.getUid());
        sb2.append("]");
        sb2.append(C20077a2.m79228a());
        aSQueryParams.setEnc(C33154n.m134641f(sb2.toString()));
        return aSQueryParams;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f73666a;
    }

    /* renamed from: i */
    public void m79111i(final Context context) {
        this.f73666a.markState(Lifecycle.State.RESUMED);
        C12205a.m47133d().m47135c(AccountManager.m97946E().m97969F().getPuid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.office.utils.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                FaceCaptureRecognitionLifeOwner.m79108g(this.f73824a, context, (C32518b) obj);
            }
        });
    }

    /* renamed from: j */
    public final void m79112j(final Context context, final String text, final File file) {
        this.f73670e.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.utils.o
            @Override // java.lang.Runnable
            public final void run() {
                FaceCaptureRecognitionLifeOwner.m79107f(this.f73867a, context, text, file);
            }
        }, 200L);
    }

    /* renamed from: k */
    public void m79113k() {
        this.f73670e.removeCallbacksAndMessages(null);
        this.f73669d = null;
        m79123v(false);
    }

    /* renamed from: n */
    public void m79116n() {
        this.f73666a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: p */
    public void m79117p(Intent data, Context context, PunchViewModel model) throws IllegalArgumentException {
        File fileM79307h;
        JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
        if (C20086d1.m79259b(jCameraResult) && jCameraResult.getOptMode() == 1) {
            List<Uri> imageUris = jCameraResult.getImageUris();
            if (C20086d1.m79258a(imageUris) || imageUris.isEmpty()) {
                return;
            } else {
                fileM79307h = this.f73667b.m79307h(context, imageUris.get(0).toString());
            }
        } else {
            fileM79307h = null;
        }
        model.m79603y(false);
        if (C20086d1.m79259b(fileM79307h) && fileM79307h.exists()) {
            model.m79603y(true);
            this.f73666a.markState(Lifecycle.State.RESUMED);
            C6335d.m22919d().m23008u().mo22952m("handlerFile remoteImage=" + this.f73669d);
            if (C26115u.m106829l(this.f73669d)) {
                m79114l(context, fileM79307h);
            } else {
                m79115m(context, fileM79307h);
            }
        }
    }

    /* renamed from: q */
    public void m79118q(File file) {
        if (C20086d1.m79259b(this.f73671f)) {
            this.f73671f.mo78059i4(false, this.f73668c);
        }
        if (C20086d1.m79259b(file) && file.exists()) {
            file.delete();
        }
        if (C20086d1.m79259b(this.f73667b)) {
            this.f73667b.m79304e();
        }
        this.f73666a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: r */
    public void m79119r(File file, String base64Image) {
        if (C20086d1.m79259b(this.f73671f)) {
            this.f73671f.mo78073x2(false, this.f73668c, base64Image);
        }
        if (C20086d1.m79259b(file) && file.exists()) {
            file.delete();
        }
        if (C20086d1.m79259b(this.f73667b)) {
            this.f73667b.m79304e();
        }
        this.f73666a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: s */
    public void m79120s(File file, String base64Image) {
        if (C20086d1.m79259b(this.f73671f)) {
            this.f73671f.mo78073x2(true, this.f73668c, base64Image);
        }
        if (C20086d1.m79259b(file) && file.exists()) {
            file.delete();
        }
        if (C20086d1.m79259b(this.f73667b)) {
            this.f73667b.m79304e();
        }
        this.f73666a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: t */
    public FaceCaptureRecognitionLifeOwner m79121t(C20090f faceCameraTools) {
        this.f73667b = faceCameraTools;
        return this;
    }

    /* renamed from: u */
    public void m79122u(InterfaceC20015h0 faceRecognitionCallBack) {
        this.f73671f = faceRecognitionCallBack;
    }

    /* renamed from: v */
    public FaceCaptureRecognitionLifeOwner m79123v(boolean isUpdatePunch) {
        this.f73668c = isUpdatePunch;
        return this;
    }

    /* renamed from: x */
    public final LiveData<FaceDataUploadResult> m79125x(final Context context, LifecycleOwner lifecycleOwner, final FaceDataUploadResult uploadResult) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        C12205a.m47133d().m47138g(uploadResult.getObjectId()).observe(lifecycleOwner, new Observer() { // from class: com.chaoxing.mobile.office.utils.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                FaceCaptureRecognitionLifeOwner.m79105d(context, uploadResult, mutableLiveData, (C32518b) obj);
            }
        });
        return mutableLiveData;
    }

    /* renamed from: y */
    public final LiveData<FaceDataUploadResult> m79126y(final Context context, File faceFile) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C10808c.m41099q().m41102C(this, Uri.fromFile(faceFile), new Observer() { // from class: com.chaoxing.mobile.office.utils.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                FaceCaptureRecognitionLifeOwner.m79109h(this.f73860a, context, mediatorLiveData, obj);
            }
        });
        return mediatorLiveData;
    }

    @SuppressLint({"RestrictedApi"})
    public FaceCaptureRecognitionLifeOwner() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f73666a = lifecycleRegistry;
        this.f73670e = new Handler(Looper.getMainLooper());
        lifecycleRegistry.markState(Lifecycle.State.CREATED);
        lifecycleRegistry.addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.office.utils.FaceCaptureRecognitionLifeOwner.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    source.getLifecycle().removeObserver(this);
                    FaceCaptureRecognitionLifeOwner.this.m79113k();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m79102a(FaceCaptureRecognitionLifeOwner faceCaptureRecognitionLifeOwner, File file, String str, Context context, C32518b c32518b) throws Resources.NotFoundException {
        String msg;
        String msg2;
        faceCaptureRecognitionLifeOwner.getClass();
        if (C20086d1.m79259b(c32518b) && c32518b.m132375f()) {
            return;
        }
        if (C20086d1.m79259b(c32518b) && C20086d1.m79259b(c32518b.f125855c) && C20086d1.m79259b(((CommonResponse) c32518b.f125855c).getData())) {
            if (((CommonResponse) c32518b.f125855c).getData().getErrorCode() == 0) {
                if (((CommonResponse) c32518b.f125855c).getData().getVerifyResult() == 1) {
                    if (((CommonResponse) c32518b.f125855c).getData().getResult() == 1) {
                        faceCaptureRecognitionLifeOwner.m79119r(file, str);
                        return;
                    }
                    if (C26115u.m106829l(((CommonResponse) c32518b.f125855c).getMsg())) {
                        msg2 = context.getResources().getString(C8207R.string.face_match_failed);
                    } else {
                        msg2 = ((CommonResponse) c32518b.f125855c).getMsg();
                    }
                    faceCaptureRecognitionLifeOwner.m79112j(context, msg2, file);
                    return;
                }
                faceCaptureRecognitionLifeOwner.m79112j(context, context.getResources().getString(C8207R.string.live_detect_failed), file);
                return;
            }
            if (C26115u.m106829l(((CommonResponse) c32518b.f125855c).getMsg())) {
                msg = context.getResources().getString(C8207R.string.face_match_failed) + ",请重试";
            } else {
                msg = ((CommonResponse) c32518b.f125855c).getMsg();
            }
            faceCaptureRecognitionLifeOwner.m79112j(context, msg, file);
            return;
        }
        faceCaptureRecognitionLifeOwner.m79112j(context, context.getResources().getString(C8207R.string.face_match_failed) + "请重试!", file);
    }

    /* renamed from: b */
    public static /* synthetic */ void m79103b(FaceCaptureRecognitionLifeOwner faceCaptureRecognitionLifeOwner, File file, String str, Context context, FaceDataUploadResult faceDataUploadResult) throws Resources.NotFoundException {
        String msg;
        faceCaptureRecognitionLifeOwner.getClass();
        if (C20086d1.m79259b(faceDataUploadResult)) {
            if (faceDataUploadResult.getUploadStatus() == 1) {
                faceCaptureRecognitionLifeOwner.m79120s(file, str);
                return;
            }
            if (C26115u.m106829l(faceDataUploadResult.getMsg())) {
                msg = context.getResources().getString(C8207R.string.upload_face_failed);
            } else {
                msg = faceDataUploadResult.getMsg();
            }
            faceCaptureRecognitionLifeOwner.m79112j(context, msg, file);
            return;
        }
        faceCaptureRecognitionLifeOwner.m79112j(context, context.getResources().getString(C8207R.string.upload_face_failed) + ",请重试", file);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m79104c(final FaceCaptureRecognitionLifeOwner faceCaptureRecognitionLifeOwner, final Context context, final File file, final String str, C32518b c32518b) throws Resources.NotFoundException {
        String msg;
        String msg2;
        faceCaptureRecognitionLifeOwner.getClass();
        if (C20086d1.m79259b(c32518b) && c32518b.m132375f()) {
            return;
        }
        if (C20086d1.m79259b(c32518b) && c32518b.m132376g() && C20086d1.m79259b(c32518b.f125855c) && C20086d1.m79259b(((CommonResponse) c32518b.f125855c).getData())) {
            if (((CommonResponse) c32518b.f125855c).getData().getErrorCode() == 0) {
                if (((CommonResponse) c32518b.f125855c).getData().getVerifyResult() == 1) {
                    faceCaptureRecognitionLifeOwner.m79126y(context, file).observe(faceCaptureRecognitionLifeOwner, new Observer() { // from class: com.chaoxing.mobile.office.utils.p
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) throws Resources.NotFoundException {
                            FaceCaptureRecognitionLifeOwner.m79103b(this.f73879a, file, str, context, (FaceDataUploadResult) obj);
                        }
                    });
                    return;
                }
                if (C26115u.m106829l(((CommonResponse) c32518b.f125855c).getMsg())) {
                    msg2 = context.getResources().getString(C8207R.string.live_detect_failed);
                } else {
                    msg2 = ((CommonResponse) c32518b.f125855c).getMsg();
                }
                faceCaptureRecognitionLifeOwner.m79112j(context, msg2, file);
                return;
            }
            if (C26115u.m106829l(((CommonResponse) c32518b.f125855c).getMsg())) {
                msg = context.getResources().getString(C8207R.string.live_detect_failed) + ",请重试";
            } else {
                msg = ((CommonResponse) c32518b.f125855c).getMsg();
            }
            faceCaptureRecognitionLifeOwner.m79112j(context, msg, file);
            return;
        }
        faceCaptureRecognitionLifeOwner.m79112j(context, context.getResources().getString(C8207R.string.live_detect_failed) + "请重试!", file);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m79105d(Context context, FaceDataUploadResult faceDataUploadResult, MutableLiveData mutableLiveData, C32518b c32518b) throws Resources.NotFoundException {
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

    /* renamed from: e */
    public static /* synthetic */ void m79106e(FaceCaptureRecognitionLifeOwner faceCaptureRecognitionLifeOwner, View view) {
        faceCaptureRecognitionLifeOwner.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.textTv) {
            C20152z1.m79534c().m79536b();
            if (C20086d1.m79259b(faceCaptureRecognitionLifeOwner.f73667b)) {
                faceCaptureRecognitionLifeOwner.f73667b.m79312m();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: f */
    public static /* synthetic */ void m79107f(FaceCaptureRecognitionLifeOwner faceCaptureRecognitionLifeOwner, Context context, String str, File file) {
        faceCaptureRecognitionLifeOwner.getClass();
        C20152z1.m79534c().m79543j(context, str);
        faceCaptureRecognitionLifeOwner.m79118q(file);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static /* synthetic */ void m79108g(FaceCaptureRecognitionLifeOwner faceCaptureRecognitionLifeOwner, Context context, C32518b c32518b) throws Resources.NotFoundException {
        String errorMsg;
        faceCaptureRecognitionLifeOwner.getClass();
        if (!C20086d1.m79259b(c32518b) || !c32518b.m132375f()) {
            if (C20086d1.m79259b(c32518b) && c32518b.m132376g()) {
                DataModel dataModel = (DataModel) c32518b.f125855c;
                if (C20086d1.m79259b(dataModel) && dataModel.getResult() == 1) {
                    String objectId = ((FaceData) dataModel.getData()).getObjectId();
                    faceCaptureRecognitionLifeOwner.f73669d = ((FaceData) dataModel.getData()).getHttp();
                    if (C33960f.m137127c(objectId)) {
                        faceCaptureRecognitionLifeOwner.m79124w(context);
                    } else if (C20086d1.m79259b(faceCaptureRecognitionLifeOwner.f73667b)) {
                        faceCaptureRecognitionLifeOwner.f73667b.m79312m();
                    }
                } else if (C20086d1.m79259b(dataModel)) {
                    if (C26115u.m106829l(dataModel.getErrorMsg())) {
                        errorMsg = context.getResources().getString(C8207R.string.not_face_data_and_retry);
                    } else {
                        errorMsg = dataModel.getErrorMsg();
                    }
                    faceCaptureRecognitionLifeOwner.m79112j(context, errorMsg, null);
                }
                C6335d.m22919d().m23008u().mo22952m("checkServerFaceId remoteImage=" + faceCaptureRecognitionLifeOwner.f73669d);
                return;
            }
            if (C20086d1.m79259b(c32518b) && c32518b.m132373d()) {
                faceCaptureRecognitionLifeOwner.m79112j(context, context.getResources().getString(C8207R.string.request_server_error, c32518b.f125856d), null);
            }
        }
    }

    /* renamed from: h */
    public static /* synthetic */ void m79109h(FaceCaptureRecognitionLifeOwner faceCaptureRecognitionLifeOwner, Context context, MediatorLiveData mediatorLiveData, Object obj) throws Resources.NotFoundException {
        String msg;
        faceCaptureRecognitionLifeOwner.getClass();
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
        LiveData<FaceDataUploadResult> liveDataM79125x = faceCaptureRecognitionLifeOwner.m79125x(context, faceCaptureRecognitionLifeOwner, faceDataUploadResult);
        Objects.requireNonNull(mediatorLiveData);
        mediatorLiveData.addSource(liveDataM79125x, new C20102j(mediatorLiveData));
    }

    /* renamed from: l */
    public final void m79114l(final Context context, final File file) {
        try {
            BufferedSource bufferedSourceM157770e = C38239s0.m157770e(C38239s0.m157785t(file));
            try {
                final String strM91317b = C22762d.m91317b(bufferedSourceM157770e.mo157136B());
                C40070i.m162848d().m162850b(m79110o(strM91317b), strM91317b).observe(this, new Observer() { // from class: com.chaoxing.mobile.office.utils.i
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) throws Resources.NotFoundException {
                        FaceCaptureRecognitionLifeOwner.m79104c(this.f73802a, context, file, strM91317b, (C32518b) obj);
                    }
                });
                bufferedSourceM157770e.close();
            } finally {
            }
        } catch (Throwable th2) {
            m79112j(context, context.getResources().getString(C8207R.string.face_verify_error) + "," + th2.getLocalizedMessage(), file);
            C6335d.m22919d().mo22908e(f73664g, (String) null, th2);
        }
    }

    /* renamed from: m */
    public final void m79115m(final Context context, final File file) {
        try {
            BufferedSource bufferedSourceM157770e = C38239s0.m157770e(C38239s0.m157785t(file));
            try {
                final String strM91317b = C22762d.m91317b(bufferedSourceM157770e.mo157136B());
                C40070i.m162848d().m162851c(m79110o(strM91317b), this.f73669d, strM91317b).observe(this, new Observer() { // from class: com.chaoxing.mobile.office.utils.h
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) throws Resources.NotFoundException {
                        FaceCaptureRecognitionLifeOwner.m79102a(this.f73783a, file, strM91317b, context, (C32518b) obj);
                    }
                });
                bufferedSourceM157770e.close();
            } finally {
            }
        } catch (Throwable th2) {
            m79112j(context, context.getResources().getString(C8207R.string.face_match_error) + "," + th2.getLocalizedMessage(), file);
            C6335d.m22919d().mo22908e(f73664g, (String) null, th2);
        }
    }

    /* renamed from: w */
    public final void m79124w(Context context) {
        C20152z1.m79534c().m79539f(context, context.getResources().getString(C8207R.string.collect_face_hint), new View.OnClickListener() { // from class: com.chaoxing.mobile.office.utils.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaceCaptureRecognitionLifeOwner.m79106e(this.f73844a, view);
            }
        });
    }
}
