package com.chaoxing.mobile.office.utils;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.facedetection.CollectResult;
import com.chaoxing.facedetection.FaceCollector;
import com.chaoxing.facedetection.InterfaceC6870a;
import com.chaoxing.facedetection.bean.CollectConfig;
import com.chaoxing.facedetection.bean.FaceInfo;
import com.chaoxing.facedetection.compat.FaceDetectorCompatActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.exam.bean.FaceData;
import com.chaoxing.mobile.exam.persistence.C12205a;
import com.chaoxing.mobile.office.FaceMatchImageUploader;
import com.chaoxing.mobile.office.InterfaceC20015h0;
import com.chaoxing.mobile.office.apiresponse.CommonResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.util.C22762d;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import java.io.File;
import okio.BufferedSource;
import okio.C38239s0;
import p584ft.C33154n;
import pk.C39002a2;
import sk.C40070i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FaceMatchClientRWChecker implements LifecycleOwner {

    /* renamed from: h */
    public static final String f73681h = "FaceMatchClientRWChecker";

    /* renamed from: i */
    public static final int f73682i = 200;

    /* renamed from: a */
    public final LifecycleRegistry f73683a;

    /* renamed from: b */
    public InterfaceC20015h0 f73684b;

    /* renamed from: c */
    public boolean f73685c;

    /* renamed from: d */
    public String f73686d;

    /* renamed from: e */
    public int f73687e;

    /* renamed from: f */
    public C20090f f73688f;

    /* renamed from: g */
    public final Handler f73689g;

    /* renamed from: g */
    private void m79158g(final Context context, final String text, final File file) {
        this.f73689g.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.utils.c0
            @Override // java.lang.Runnable
            public final void run() {
                FaceMatchClientRWChecker.m79155c(this.f73731a, context, text, file);
            }
        }, 200L);
    }

    /* renamed from: k */
    private ASQueryParams m79160k(String image) {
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
        sb2.append(!C26115u.m106829l(this.f73686d) ? "[remoteImage=" : "");
        sb2.append(!C26115u.m106829l(this.f73686d) ? this.f73686d : "");
        sb2.append(C26115u.m106829l(this.f73686d) ? "" : "]");
        sb2.append("[sign=officeApp]");
        sb2.append("[uid=");
        sb2.append(aSQueryParams.getUid());
        sb2.append("]");
        sb2.append(C20077a2.m79228a());
        aSQueryParams.setEnc(C33154n.m134641f(sb2.toString()));
        return aSQueryParams;
    }

    /* renamed from: f */
    public void m79162f(final Context context) {
        this.f73683a.markState(Lifecycle.State.RESUMED);
        C12205a.m47133d().m47135c(AccountManager.m97946E().m97969F().getPuid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.office.utils.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                FaceMatchClientRWChecker.m79157e(this.f73737a, context, (C32518b) obj);
            }
        });
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f73683a;
    }

    /* renamed from: j */
    public void m79164j() {
        this.f73683a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: l */
    public void m79165l(File file) {
        if (C20086d1.m79259b(this.f73684b)) {
            this.f73684b.mo78059i4(false, this.f73685c);
        }
        if (C20086d1.m79259b(file) && file.exists()) {
            file.delete();
        }
        if (C20086d1.m79259b(this.f73688f)) {
            this.f73688f.m79304e();
        }
        this.f73683a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: m */
    public void m79166m(File file, String base64Image) {
        if (C20086d1.m79259b(this.f73684b)) {
            this.f73684b.mo78073x2(false, this.f73685c, base64Image);
        }
        if (C20086d1.m79259b(file) && file.exists()) {
            file.delete();
        }
        if (C20086d1.m79259b(this.f73688f)) {
            this.f73688f.m79304e();
        }
        this.f73683a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: n */
    public final void m79167n(final Context context, String remoteImage, FaceInfo faceInfo) {
        CollectConfig collectConfig = new CollectConfig();
        collectConfig.setCollectType(2);
        collectConfig.setCollectTimeoutType(1);
        collectConfig.setSupportOpenUpload(false);
        C6335d.m22919d().m23008u().mo22952m("openFaceImageCollector mFaceMatchActionNum=" + this.f73687e);
        if (this.f73687e <= 0) {
            this.f73687e = 2;
        }
        if (this.f73687e > 4) {
            this.f73687e = 4;
        }
        collectConfig.setCollectStep(this.f73687e);
        collectConfig.setModel(0);
        FaceCollector.m25174g().m25176d(context, this, FaceDetectorCompatActivity.class, collectConfig, new InterfaceC6870a() { // from class: com.chaoxing.mobile.office.utils.f0
            @Override // com.chaoxing.facedetection.InterfaceC6870a
            /* renamed from: a */
            public final void mo25185a(CollectResult collectResult) throws Resources.NotFoundException {
                FaceMatchClientRWChecker.m79153a(this.f73769a, context, collectResult);
            }
        }, new FaceMatchImageUploader(2, remoteImage, faceInfo));
    }

    /* renamed from: o */
    public FaceMatchClientRWChecker m79168o(int faceMatchActionNum) {
        this.f73687e = faceMatchActionNum;
        return this;
    }

    /* renamed from: p */
    public void m79169p(InterfaceC20015h0 faceRecognitionCallBack) {
        this.f73684b = faceRecognitionCallBack;
    }

    /* renamed from: q */
    public FaceMatchClientRWChecker m79170q(C20090f faceCameraTools) {
        this.f73688f = faceCameraTools;
        return this;
    }

    /* renamed from: r */
    public FaceMatchClientRWChecker m79171r(boolean isUpdatePunch) {
        this.f73685c = isUpdatePunch;
        return this;
    }

    public FaceMatchClientRWChecker() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f73683a = lifecycleRegistry;
        this.f73689g = new Handler(Looper.getMainLooper());
        lifecycleRegistry.markState(Lifecycle.State.CREATED);
        lifecycleRegistry.addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.office.utils.FaceMatchClientRWChecker.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    source.getLifecycle().removeObserver(this);
                    FaceMatchClientRWChecker.this.m79163h();
                }
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m79153a(FaceMatchClientRWChecker faceMatchClientRWChecker, Context context, CollectResult collectResult) throws Resources.NotFoundException {
        File file;
        faceMatchClientRWChecker.getClass();
        if (!C26115u.m106829l(collectResult.getImagePath())) {
            file = new File(collectResult.getImagePath());
        } else {
            file = null;
        }
        if (file == null) {
            String string = context.getResources().getString(C8207R.string.rw_face_collect_failed);
            if (C20086d1.m79259b(collectResult.getUploadResult())) {
                string = collectResult.getUploadResult().getRawData();
            }
            faceMatchClientRWChecker.m79158g(context, string, file);
        }
        if (C20086d1.m79259b(collectResult.getUploadResult()) && collectResult.getUploadResult().getStatus() == 1) {
            faceMatchClientRWChecker.m79159i(context, file);
            return;
        }
        String string2 = context.getResources().getString(C8207R.string.face_match_failed);
        if (C20086d1.m79259b(collectResult.getUploadResult())) {
            string2 = collectResult.getUploadResult().getRawData();
        }
        faceMatchClientRWChecker.m79158g(context, string2, file);
    }

    /* renamed from: b */
    public static /* synthetic */ void m79154b(FaceMatchClientRWChecker faceMatchClientRWChecker, View view) {
        faceMatchClientRWChecker.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.textTv) {
            C20152z1.m79534c().m79536b();
            if (C20086d1.m79259b(faceMatchClientRWChecker.f73688f)) {
                faceMatchClientRWChecker.f73688f.m79312m();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public static /* synthetic */ void m79155c(FaceMatchClientRWChecker faceMatchClientRWChecker, Context context, String str, File file) {
        faceMatchClientRWChecker.getClass();
        C20152z1.m79534c().m79543j(context, str);
        if (C20086d1.m79259b(faceMatchClientRWChecker.f73684b)) {
            faceMatchClientRWChecker.f73684b.mo78059i4(false, faceMatchClientRWChecker.f73685c);
        }
        faceMatchClientRWChecker.m79165l(file);
        faceMatchClientRWChecker.f73683a.markState(Lifecycle.State.DESTROYED);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m79156d(FaceMatchClientRWChecker faceMatchClientRWChecker, File file, String str, Context context, C32518b c32518b) throws Resources.NotFoundException {
        String msg;
        String msg2;
        faceMatchClientRWChecker.getClass();
        if (C20086d1.m79259b(c32518b) && c32518b.m132375f()) {
            return;
        }
        if (C20086d1.m79259b(c32518b) && C20086d1.m79259b(c32518b.f125855c) && C20086d1.m79259b(((CommonResponse) c32518b.f125855c).getData())) {
            if (((CommonResponse) c32518b.f125855c).getData().getErrorCode() == 0) {
                if (((CommonResponse) c32518b.f125855c).getData().getVerifyResult() == 1) {
                    if (((CommonResponse) c32518b.f125855c).getData().getResult() == 1) {
                        faceMatchClientRWChecker.m79166m(file, str);
                        return;
                    }
                    if (C26115u.m106829l(((CommonResponse) c32518b.f125855c).getMsg())) {
                        msg2 = context.getResources().getString(C8207R.string.face_match_failed);
                    } else {
                        msg2 = ((CommonResponse) c32518b.f125855c).getMsg();
                    }
                    faceMatchClientRWChecker.m79158g(context, msg2, file);
                    return;
                }
                faceMatchClientRWChecker.m79158g(context, context.getResources().getString(C8207R.string.live_detect_failed), file);
                return;
            }
            if (C26115u.m106829l(((CommonResponse) c32518b.f125855c).getMsg())) {
                msg = context.getResources().getString(C8207R.string.face_match_failed) + ",请重试";
            } else {
                msg = ((CommonResponse) c32518b.f125855c).getMsg();
            }
            faceMatchClientRWChecker.m79158g(context, msg, file);
            return;
        }
        faceMatchClientRWChecker.m79158g(context, context.getResources().getString(C8207R.string.face_match_failed) + "请重试!", file);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static /* synthetic */ void m79157e(FaceMatchClientRWChecker faceMatchClientRWChecker, Context context, C32518b c32518b) throws Resources.NotFoundException {
        String errorMsg;
        faceMatchClientRWChecker.getClass();
        if (!C20086d1.m79259b(c32518b) || !c32518b.m132375f()) {
            if (C20086d1.m79259b(c32518b) && c32518b.m132376g()) {
                DataModel dataModel = (DataModel) c32518b.f125855c;
                if (C20086d1.m79259b(dataModel) && dataModel.getResult() == 1) {
                    String objectId = ((FaceData) dataModel.getData()).getObjectId();
                    faceMatchClientRWChecker.f73686d = ((FaceData) dataModel.getData()).getHttp();
                    if (C33960f.m137127c(objectId)) {
                        faceMatchClientRWChecker.m79161s(context);
                    } else {
                        FaceInfo faceInfo = new FaceInfo();
                        faceInfo.setOpenUpload(0);
                        faceMatchClientRWChecker.m79167n(context, faceMatchClientRWChecker.f73686d, faceInfo);
                    }
                } else if (C20086d1.m79259b(dataModel)) {
                    if (C26115u.m106829l(dataModel.getErrorMsg())) {
                        errorMsg = context.getResources().getString(C8207R.string.not_face_data_and_retry);
                    } else {
                        errorMsg = dataModel.getErrorMsg();
                    }
                    faceMatchClientRWChecker.m79158g(context, errorMsg, null);
                }
                C6335d.m22919d().m23008u().mo22952m("checkServerFaceId remoteImage=" + faceMatchClientRWChecker.f73686d);
                return;
            }
            if (C20086d1.m79259b(c32518b) && c32518b.m132373d()) {
                faceMatchClientRWChecker.m79158g(context, context.getResources().getString(C8207R.string.request_server_error, c32518b.f125856d), null);
            }
        }
    }

    /* renamed from: i */
    private void m79159i(final Context context, final File file) {
        try {
            BufferedSource bufferedSourceM157770e = C38239s0.m157770e(C38239s0.m157785t(file));
            try {
                final String strM91317b = C22762d.m91317b(bufferedSourceM157770e.mo157136B());
                C40070i.m162848d().m162851c(m79160k(strM91317b), this.f73686d, strM91317b).observe(this, new Observer() { // from class: com.chaoxing.mobile.office.utils.e0
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) throws Resources.NotFoundException {
                        FaceMatchClientRWChecker.m79156d(this.f73741a, file, strM91317b, context, (C32518b) obj);
                    }
                });
                bufferedSourceM157770e.close();
            } finally {
            }
        } catch (Throwable th2) {
            m79158g(context, context.getResources().getString(C8207R.string.face_match_error) + "," + th2.getLocalizedMessage(), file);
            C6335d.m22919d().mo22908e(f73681h, (String) null, th2);
        }
    }

    /* renamed from: s */
    private void m79161s(Context context) {
        C20152z1.m79534c().m79539f(context, context.getResources().getString(C8207R.string.collect_face_hint), new View.OnClickListener() { // from class: com.chaoxing.mobile.office.utils.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaceMatchClientRWChecker.m79154b(this.f73727a, view);
            }
        });
    }

    /* renamed from: h */
    public void m79163h() {
        C20152z1.m79534c().m79536b();
        this.f73685c = false;
        this.f73686d = null;
        this.f73689g.removeCallbacksAndMessages(null);
    }
}
