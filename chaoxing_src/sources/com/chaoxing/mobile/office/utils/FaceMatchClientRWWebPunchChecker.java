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
import com.chaoxing.mobile.office.InterfaceC20019i0;
import com.chaoxing.mobile.office.apiresponse.CommonResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.util.C22762d;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import java.io.File;
import okio.BufferedSource;
import okio.C38239s0;
import p1063wv.C41243d;
import p584ft.C33154n;
import pk.C39002a2;
import sk.C40070i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FaceMatchClientRWWebPunchChecker implements LifecycleOwner {

    /* renamed from: g */
    public static final String f73691g = "FaceMatchClientRWWebPunchChecker";

    /* renamed from: h */
    public static final int f73692h = 200;

    /* renamed from: a */
    public final LifecycleRegistry f73693a;

    /* renamed from: b */
    public InterfaceC20019i0 f73694b;

    /* renamed from: c */
    public String f73695c;

    /* renamed from: d */
    public int f73696d;

    /* renamed from: e */
    public C20090f f73697e;

    /* renamed from: f */
    public final Handler f73698f;

    /* renamed from: b */
    public static /* synthetic */ void m79173b(FaceMatchClientRWWebPunchChecker faceMatchClientRWWebPunchChecker, String str, File file) {
        if (C20086d1.m79259b(faceMatchClientRWWebPunchChecker.f73694b)) {
            faceMatchClientRWWebPunchChecker.f73694b.mo79077f(false, str);
        }
        faceMatchClientRWWebPunchChecker.m79188o(file, str);
        faceMatchClientRWWebPunchChecker.f73693a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: e */
    public static /* synthetic */ void m79176e(FaceMatchClientRWWebPunchChecker faceMatchClientRWWebPunchChecker, String str) {
        if (C20086d1.m79259b(faceMatchClientRWWebPunchChecker.f73694b)) {
            faceMatchClientRWWebPunchChecker.f73694b.mo79078g(str);
        }
        faceMatchClientRWWebPunchChecker.m79189p(null, str);
        faceMatchClientRWWebPunchChecker.f73693a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: i */
    private void m79179i(Context context, String text, final String response, final File file) {
        this.f73698f.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.utils.k0
            @Override // java.lang.Runnable
            public final void run() {
                FaceMatchClientRWWebPunchChecker.m79173b(this.f73826a, response, file);
            }
        }, 200L);
    }

    /* renamed from: n */
    private ASQueryParams m79181n(String image) {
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
        sb2.append(!C26115u.m106829l(this.f73695c) ? "[remoteImage=" : "");
        sb2.append(!C26115u.m106829l(this.f73695c) ? this.f73695c : "");
        sb2.append(C26115u.m106829l(this.f73695c) ? "" : "]");
        sb2.append("[sign=officeApp]");
        sb2.append("[uid=");
        sb2.append(aSQueryParams.getUid());
        sb2.append("]");
        sb2.append(C20077a2.m79228a());
        aSQueryParams.setEnc(C33154n.m134641f(sb2.toString()));
        return aSQueryParams;
    }

    /* renamed from: r */
    private void m79182r(final Context context, String remoteImage, FaceInfo faceInfo) {
        CollectConfig collectConfig = new CollectConfig();
        collectConfig.setCollectType(2);
        collectConfig.setCollectTimeoutType(1);
        collectConfig.setSupportOpenUpload(false);
        C6335d.m22919d().m23008u().mo22952m("openFaceImageCollector mFaceMatchActionNum=" + this.f73696d);
        if (this.f73696d <= 0) {
            this.f73696d = 2;
        }
        if (this.f73696d > 4) {
            this.f73696d = 4;
        }
        collectConfig.setCollectStep(this.f73696d);
        collectConfig.setModel(0);
        FaceCollector.m25174g().m25176d(context, this, FaceDetectorCompatActivity.class, collectConfig, new InterfaceC6870a() { // from class: com.chaoxing.mobile.office.utils.h0
            @Override // com.chaoxing.facedetection.InterfaceC6870a
            /* renamed from: a */
            public final void mo25185a(CollectResult collectResult) throws Resources.NotFoundException {
                FaceMatchClientRWWebPunchChecker.m79174c(this.f73787a, context, collectResult);
            }
        }, new FaceMatchImageUploader(2, remoteImage, faceInfo));
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f73693a;
    }

    /* renamed from: h */
    public void m79184h(final Context context) {
        this.f73693a.markState(Lifecycle.State.RESUMED);
        C12205a.m47133d().m47135c(AccountManager.m97946E().m97969F().getPuid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.office.utils.n0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                FaceMatchClientRWWebPunchChecker.m79172a(this.f73863a, context, (C32518b) obj);
            }
        });
    }

    /* renamed from: j */
    public final void m79185j(final String msg) {
        this.f73698f.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.utils.m0
            @Override // java.lang.Runnable
            public final void run() {
                FaceMatchClientRWWebPunchChecker.m79176e(this.f73845a, msg);
            }
        }, 200L);
    }

    /* renamed from: m */
    public void m79187m() {
        this.f73693a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: o */
    public void m79188o(File file, String response) {
        if (C20086d1.m79259b(this.f73694b)) {
            this.f73694b.mo79077f(false, response);
        }
        if (C20086d1.m79259b(file) && file.exists()) {
            file.delete();
        }
        if (C20086d1.m79259b(this.f73697e)) {
            this.f73697e.m79304e();
        }
        this.f73693a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: p */
    public void m79189p(File file, String msg) {
        if (C20086d1.m79259b(this.f73694b)) {
            this.f73694b.mo79078g(msg);
        }
        if (C20086d1.m79259b(file) && file.exists()) {
            file.delete();
        }
        if (C20086d1.m79259b(this.f73697e)) {
            this.f73697e.m79304e();
        }
        this.f73693a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: q */
    public void m79190q(File file, String response) {
        if (C20086d1.m79259b(this.f73694b)) {
            this.f73694b.mo79076d(false, response);
        }
        if (C20086d1.m79259b(file) && file.exists()) {
            file.delete();
        }
        if (C20086d1.m79259b(this.f73697e)) {
            this.f73697e.m79304e();
        }
        this.f73693a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: s */
    public FaceMatchClientRWWebPunchChecker m79191s(int faceMatchActionNum) {
        this.f73696d = faceMatchActionNum;
        return this;
    }

    /* renamed from: t */
    public void m79192t(InterfaceC20019i0 faceRecognitionCallBack) {
        this.f73694b = faceRecognitionCallBack;
    }

    /* renamed from: u */
    public FaceMatchClientRWWebPunchChecker m79193u(C20090f faceCameraTools) {
        this.f73697e = faceCameraTools;
        return this;
    }

    public FaceMatchClientRWWebPunchChecker() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f73693a = lifecycleRegistry;
        this.f73698f = new Handler(Looper.getMainLooper());
        lifecycleRegistry.markState(Lifecycle.State.CREATED);
        lifecycleRegistry.addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.office.utils.FaceMatchClientRWWebPunchChecker.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    source.getLifecycle().removeObserver(this);
                    FaceMatchClientRWWebPunchChecker.this.m79186k();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m79172a(FaceMatchClientRWWebPunchChecker faceMatchClientRWWebPunchChecker, Context context, C32518b c32518b) throws Resources.NotFoundException {
        String errorMsg;
        faceMatchClientRWWebPunchChecker.getClass();
        if (!C20086d1.m79259b(c32518b) || !c32518b.m132375f()) {
            if (C20086d1.m79259b(c32518b) && c32518b.m132376g()) {
                DataModel dataModel = (DataModel) c32518b.f125855c;
                if (C20086d1.m79259b(dataModel) && dataModel.getResult() == 1) {
                    String objectId = ((FaceData) dataModel.getData()).getObjectId();
                    faceMatchClientRWWebPunchChecker.f73695c = ((FaceData) dataModel.getData()).getHttp();
                    if (C33960f.m137127c(objectId)) {
                        faceMatchClientRWWebPunchChecker.m79183v(context);
                    } else {
                        FaceInfo faceInfo = new FaceInfo();
                        faceInfo.setOpenUpload(0);
                        faceMatchClientRWWebPunchChecker.m79182r(context, faceMatchClientRWWebPunchChecker.f73695c, faceInfo);
                    }
                } else if (C20086d1.m79259b(dataModel)) {
                    if (C26115u.m106829l(dataModel.getErrorMsg())) {
                        errorMsg = context.getResources().getString(C8207R.string.not_face_data_and_retry);
                    } else {
                        errorMsg = dataModel.getErrorMsg();
                    }
                    faceMatchClientRWWebPunchChecker.m79185j(errorMsg);
                }
                C6335d.m22919d().m23008u().mo22952m("checkServerFaceId remoteImage=" + faceMatchClientRWWebPunchChecker.f73695c);
                return;
            }
            if (C20086d1.m79259b(c32518b) && c32518b.m132373d()) {
                faceMatchClientRWWebPunchChecker.m79185j(context.getResources().getString(C8207R.string.request_server_error, c32518b.f125856d));
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m79174c(FaceMatchClientRWWebPunchChecker faceMatchClientRWWebPunchChecker, Context context, CollectResult collectResult) throws Resources.NotFoundException {
        File file;
        String str;
        faceMatchClientRWWebPunchChecker.getClass();
        if (collectResult.getLiveDetectionStatus() == -3) {
            if (C26115u.m106829l(faceMatchClientRWWebPunchChecker.f73695c)) {
                str = "用户未进行录入人脸";
            } else {
                str = "用户取消人脸识别";
            }
            faceMatchClientRWWebPunchChecker.m79189p(null, str);
            return;
        }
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
            faceMatchClientRWWebPunchChecker.m79189p(null, string);
        }
        if (C20086d1.m79259b(collectResult.getUploadResult()) && collectResult.getUploadResult().getStatus() == 1) {
            faceMatchClientRWWebPunchChecker.m79180l(context, file);
            return;
        }
        String string2 = context.getResources().getString(C8207R.string.face_match_failed);
        if (C20086d1.m79259b(collectResult.getUploadResult())) {
            string2 = collectResult.getUploadResult().getRawData();
        }
        faceMatchClientRWWebPunchChecker.m79189p(null, string2);
    }

    /* renamed from: d */
    public static /* synthetic */ void m79175d(FaceMatchClientRWWebPunchChecker faceMatchClientRWWebPunchChecker, View view) {
        String str;
        faceMatchClientRWWebPunchChecker.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.cancelTv) {
            if (C26117w.m106865q(faceMatchClientRWWebPunchChecker.f73695c)) {
                str = "用户未进行录入人脸";
            } else {
                str = "用户取消人脸识别";
            }
            faceMatchClientRWWebPunchChecker.m79189p(null, str);
            C20152z1.m79534c().m79536b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static /* synthetic */ void m79177f(FaceMatchClientRWWebPunchChecker faceMatchClientRWWebPunchChecker, File file, Context context, C32518b c32518b) throws Resources.NotFoundException {
        String msg;
        String msg2;
        faceMatchClientRWWebPunchChecker.getClass();
        if (C20086d1.m79259b(c32518b) && c32518b.m132375f()) {
            return;
        }
        if (C20086d1.m79259b(c32518b) && C20086d1.m79259b(c32518b.f125855c) && C20086d1.m79259b(((CommonResponse) c32518b.f125855c).getData())) {
            if (((CommonResponse) c32518b.f125855c).getData().getErrorCode() == 0) {
                if (((CommonResponse) c32518b.f125855c).getData().getVerifyResult() == 1) {
                    if (((CommonResponse) c32518b.f125855c).getData().getResult() == 1) {
                        faceMatchClientRWWebPunchChecker.m79190q(file, C41243d.m166798a().m107913D(c32518b.f125855c));
                        return;
                    }
                    if (C26115u.m106829l(((CommonResponse) c32518b.f125855c).getMsg())) {
                        msg2 = context.getResources().getString(C8207R.string.face_match_failed);
                    } else {
                        msg2 = ((CommonResponse) c32518b.f125855c).getMsg();
                    }
                    faceMatchClientRWWebPunchChecker.m79179i(context, msg2, C41243d.m166798a().m107913D(c32518b.f125855c), file);
                    return;
                }
                faceMatchClientRWWebPunchChecker.m79179i(context, context.getResources().getString(C8207R.string.live_detect_failed), C41243d.m166798a().m107913D(c32518b.f125855c), file);
                return;
            }
            if (C26115u.m106829l(((CommonResponse) c32518b.f125855c).getMsg())) {
                msg = context.getResources().getString(C8207R.string.face_match_failed) + ",请重试";
            } else {
                msg = ((CommonResponse) c32518b.f125855c).getMsg();
            }
            faceMatchClientRWWebPunchChecker.m79189p(null, msg);
            return;
        }
        faceMatchClientRWWebPunchChecker.m79189p(null, context.getResources().getString(C8207R.string.face_match_failed) + "请重试!");
    }

    /* renamed from: g */
    public static /* synthetic */ void m79178g(FaceMatchClientRWWebPunchChecker faceMatchClientRWWebPunchChecker, View view) {
        faceMatchClientRWWebPunchChecker.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.textTv) {
            C20152z1.m79534c().m79536b();
            if (C20086d1.m79259b(faceMatchClientRWWebPunchChecker.f73697e)) {
                faceMatchClientRWWebPunchChecker.f73697e.m79312m();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: l */
    private void m79180l(final Context context, final File file) {
        try {
            BufferedSource bufferedSourceM157770e = C38239s0.m157770e(C38239s0.m157785t(file));
            try {
                String strM91317b = C22762d.m91317b(bufferedSourceM157770e.mo157136B());
                C40070i.m162848d().m162851c(m79181n(strM91317b), this.f73695c, strM91317b).observe(this, new Observer() { // from class: com.chaoxing.mobile.office.utils.l0
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) throws Resources.NotFoundException {
                        FaceMatchClientRWWebPunchChecker.m79177f(this.f73841a, file, context, (C32518b) obj);
                    }
                });
                bufferedSourceM157770e.close();
            } finally {
            }
        } catch (Throwable th2) {
            m79189p(null, context.getResources().getString(C8207R.string.face_match_error) + "," + th2.getLocalizedMessage());
            C6335d.m22919d().mo22908e(f73691g, (String) null, th2);
        }
    }

    /* renamed from: v */
    private void m79183v(Context context) {
        C20152z1.m79534c().m79541h(context, context.getResources().getString(C8207R.string.collect_face_hint), true, new View.OnClickListener() { // from class: com.chaoxing.mobile.office.utils.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaceMatchClientRWWebPunchChecker.m79178g(this.f73806a, view);
            }
        }, new View.OnClickListener() { // from class: com.chaoxing.mobile.office.utils.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaceMatchClientRWWebPunchChecker.m79175d(this.f73822a, view);
            }
        });
    }

    /* renamed from: k */
    public void m79186k() {
        C20152z1.m79534c().m79536b();
        this.f73695c = null;
        this.f73698f.removeCallbacksAndMessages(null);
    }
}
