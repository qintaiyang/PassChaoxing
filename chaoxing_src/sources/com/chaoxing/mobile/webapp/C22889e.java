package com.chaoxing.mobile.webapp;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.facedetection.FaceCollector;
import com.chaoxing.facedetection.InterfaceC6870a;
import com.chaoxing.facedetection.InterfaceC6871b;
import com.chaoxing.facedetection.UploadResult;
import com.chaoxing.facedetection.bean.CollectConfig;
import com.chaoxing.facedetection.bean.CollectFile;
import com.chaoxing.facedetection.compat.FaceDetectorCompatActivity;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.webapp.C22889e;
import ie.C33960f;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
import p744lj.C37469c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22889e {

    /* renamed from: a */
    public c f84515a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.e$b */
    public static class b {

        /* renamed from: a */
        public static final C22889e f84516a = new C22889e();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.e$c */
    public interface c {
        /* renamed from: a */
        void mo91891a(ResponseResult result);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.e$d */
    public static class d implements InterfaceC6871b {

        /* renamed from: a */
        public LifecycleOwner f84517a;

        /* renamed from: b */
        public String f84518b;

        /* renamed from: b */
        public static /* synthetic */ void m91892b(MutableLiveData mutableLiveData, String str) {
            UploadResult uploadResult = new UploadResult();
            if (!C33960f.m137127c(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    int iOptInt = jSONObject.optInt("result");
                    jSONObject.optString("url");
                    String strOptString = jSONObject.optString("objectId");
                    jSONObject.optString("msg");
                    if (iOptInt == 1) {
                        uploadResult.setStatus(iOptInt);
                        uploadResult.setObjectIdStr(strOptString);
                        uploadResult.setRawData(str);
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
            mutableLiveData.postValue(uploadResult);
        }

        @Override // com.chaoxing.facedetection.InterfaceC6871b
        /* renamed from: a */
        public LiveData<UploadResult> mo25186a(CollectFile collectFile) {
            final MutableLiveData mutableLiveData = new MutableLiveData();
            LifecycleOwner lifecycleOwner = this.f84517a;
            if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                UploadResult uploadResult = new UploadResult();
                uploadResult.setStatus(0);
                mutableLiveData.postValue(uploadResult);
                return mutableLiveData;
            }
            File file = (collectFile == null || !C33960f.m137137m(collectFile.getPath())) ? null : new File(collectFile.getPath());
            if (file != null && file.exists() && file.isFile()) {
                new C37469c().m153979o(this.f84518b, file).observe(this.f84517a, new Observer() { // from class: com.chaoxing.mobile.webapp.f
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C22889e.d.m91892b(mutableLiveData, (String) obj);
                    }
                });
                return mutableLiveData;
            }
            UploadResult uploadResult2 = new UploadResult();
            uploadResult2.setStatus(0);
            mutableLiveData.postValue(uploadResult2);
            return mutableLiveData;
        }

        public d(LifecycleOwner owner, String uploadUrl) {
            this.f84517a = owner;
            this.f84518b = uploadUrl;
        }
    }

    /* renamed from: d */
    public void m91888d(Context context, LifecycleOwner owner, String uploadUrl, String tipMsg, int skipConfirm, int recogType, InterfaceC6870a callback) {
        CollectConfig collectConfig = new CollectConfig();
        collectConfig.setCollectType(1);
        collectConfig.setSupportOpenUpload(skipConfirm == 0);
        collectConfig.setUploadTips(tipMsg);
        collectConfig.setCollectTimeoutType(1);
        collectConfig.setModel(recogType != 1 ? 0 : 1);
        FaceCollector.m25174g().m25176d(context, owner, FaceDetectorCompatActivity.class, collectConfig, callback, new d(owner, uploadUrl));
    }

    /* renamed from: f */
    public void m91890f(c onUploadListener) {
        this.f84515a = null;
    }

    public C22889e() {
    }

    /* renamed from: a */
    public static C22889e m91885a() {
        return b.f84516a;
    }

    /* renamed from: b */
    public void m91886b(ResponseResult result) {
        c cVar = this.f84515a;
        if (cVar != null) {
            cVar.mo91891a(result);
        }
    }

    /* renamed from: c */
    public void m91887c(String rawData) {
        try {
            String strOptString = new JSONObject(rawData).optString("url");
            ResponseResult responseResult = new ResponseResult();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", strOptString);
            jSONObject.put("result", 2);
            responseResult.setRawData(jSONObject.toString());
            m91886b(responseResult);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    public void m91889e(c onUploadListener) {
        this.f84515a = onUploadListener;
    }
}
