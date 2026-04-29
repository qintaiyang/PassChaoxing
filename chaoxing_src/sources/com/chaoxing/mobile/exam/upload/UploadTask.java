package com.chaoxing.mobile.exam.upload;

import ae.C0133a;
import android.os.Handler;
import android.os.Looper;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse;
import com.chaoxing.mobile.clouddisk.upload.C10816k;
import com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g;
import com.chaoxing.mobile.webapp.bean.CollectData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import p047bk.C2986a;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UploadTask implements Runnable {
    private List<CollectData> collectDataList;
    private int errorUploadCount;
    private final String faceUploadParams;
    private Handler handler;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private InterfaceC12214g uploadCallback;
    private final String uploadConfig;
    private final String uploadParams;
    private UploadSate uploadSate;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum UploadSate {
        INIT,
        LOADING,
        COMPLETE,
        ERROR
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.upload.UploadTask$a */
    public class RunnableC12208a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Result val$result;

        public RunnableC12208a(final Result val$result) {
            this.val$result = val$result;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (UploadTask.this.uploadCallback != null) {
                UploadTask.this.uploadCallback.mo47150a(this.val$result);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.upload.UploadTask$b */
    public class RunnableC12209b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Result val$result;

        public RunnableC12209b(final Result val$result) {
            this.val$result = val$result;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (UploadTask.this.uploadCallback != null) {
                UploadTask.this.uploadCallback.mo47150a(this.val$result);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.upload.UploadTask$c */
    public class C12210c implements InterfaceC10812g {
        public C12210c() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.upload.UploadTask$d */
    public class C12211d extends AbstractC33340c<CloudUploadResponse> {
        public C12211d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudUploadResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudUploadResponse) C0133a.m637b(responseBody.string(), CloudUploadResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.upload.UploadTask$e */
    public class C12212e implements InterfaceC10812g {
        public C12212e() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.upload.UploadTask$f */
    public class C12213f extends AbstractC33340c<CloudUploadResponse> {
        public C12213f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudUploadResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudUploadResponse) C0133a.m637b(responseBody.string(), CloudUploadResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.upload.UploadTask$g */
    public interface InterfaceC12214g {
        /* renamed from: a */
        void mo47150a(Result<List<CollectData>> data);
    }

    public UploadTask(String uploadConfig, String uploadParams, String faceUploadParams, List<CollectData> collectData) {
        ArrayList arrayList = new ArrayList();
        this.collectDataList = arrayList;
        this.errorUploadCount = 0;
        this.uploadParams = uploadParams;
        this.faceUploadParams = faceUploadParams;
        this.uploadConfig = uploadConfig;
        arrayList.clear();
        this.collectDataList.addAll(collectData);
        this.uploadSate = UploadSate.INIT;
        this.handler = new Handler(Looper.getMainLooper());
    }

    private String replaceUrl(String uploadUrl, HashMap<String, String> mapParams) {
        if (uploadUrl != null && !uploadUrl.isEmpty() && mapParams != null && !mapParams.isEmpty()) {
            try {
                String[] strArrSplit = uploadUrl.split("\\?");
                String str = strArrSplit[0];
                String str2 = strArrSplit.length > 1 ? strArrSplit[1] : "";
                HashMap map = new HashMap();
                if (!str2.isEmpty()) {
                    for (String str3 : str2.split("&")) {
                        String[] strArrSplit2 = str3.split("=");
                        if (strArrSplit2.length > 0) {
                            map.put(strArrSplit2[0], strArrSplit2.length > 1 ? strArrSplit2[1] : "");
                        }
                    }
                }
                for (String str4 : mapParams.keySet()) {
                    if (map.containsKey(str4)) {
                        map.put(str4, mapParams.remove(str4));
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                for (Map.Entry entry : map.entrySet()) {
                    if (sb2.length() > 0) {
                        sb2.append("&");
                    }
                    sb2.append((String) entry.getKey());
                    sb2.append("=");
                    sb2.append((String) entry.getValue());
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append(sb2.length() > 0 ? "?" + sb2.toString() : "");
                return sb3.toString();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return uploadUrl;
    }

    private void uploadFile(CollectData collectData, File file) throws IOException {
        if (!C33960f.m137137m(this.uploadConfig)) {
            uploadYunPanCenter(collectData, file);
            return;
        }
        HashMap<String, String> map = (HashMap) C0133a.m637b(this.uploadConfig, HashMap.class);
        if (map == null || map.isEmpty()) {
            uploadYunPanCenter(collectData, file);
            return;
        }
        String str = map.get("uploadUrl");
        if (C33960f.m137137m(str)) {
            uploadMooc(collectData, map, file, str);
        } else {
            uploadYunPanCenter(collectData, file);
        }
    }

    private void uploadMooc(CollectData collectData, HashMap<String, String> config, File file, String uploadUrl) throws IOException {
        C10816k c10816k = new C10816k(file, new C12210c());
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        HashMap<String, String> map = new HashMap<>();
        if (C33960f.m137137m(this.uploadParams)) {
            Map map2 = (Map) C0133a.m637b(this.uploadParams, Map.class);
            for (String str : map2.keySet()) {
                map.put(str, (String) map2.get(str));
            }
        }
        if (collectData.getCaptureType() == CollectData.CaptureType.FRONT_CAMERA.ordinal() && C33960f.m137137m(this.faceUploadParams)) {
            Map map3 = (Map) C0133a.m637b(this.faceUploadParams, Map.class);
            for (String str2 : map3.keySet()) {
                map.put(str2, (String) map3.get(str2));
            }
        }
        String strReplaceUrl = replaceUrl(uploadUrl, map);
        type.addFormDataPart("file", file.getName(), c10816k).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid());
        C33346i c33346iM132429a = C32535s.m132429a();
        if (config != null) {
            try {
                if (!config.isEmpty() && config.containsKey("isYunPan") && Integer.parseInt(config.get("isYunPan")) == 1) {
                    if (config.containsKey("isMirror")) {
                        c33346iM132429a.m135166a(new C35308d(config.get("fid"), Integer.parseInt(config.get("isMirror"))));
                    } else {
                        c33346iM132429a.m135166a(new C35308d());
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        C39533e0<CloudUploadResponse> c39533e0Execute = ((InterfaceC35306b) c33346iM132429a.m135176k(new C12211d()).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140553c(strReplaceUrl, map, type.build()).execute();
        if (c39533e0Execute == null || !c39533e0Execute.m160417g()) {
            collectData.setUploadStatus(0);
            collectData.setCollectStatusCode(300);
            return;
        }
        collectData.setUploadStatus(1);
        if (c39533e0Execute.m160413a() == null) {
            collectData.setCollectStatusCode(300);
            return;
        }
        CloudDiskFile1 data = c39533e0Execute.m160413a().getData();
        if (data == null) {
            collectData.setCollectStatusCode(301);
        } else {
            collectData.setObjectId(data.getObjectId());
            collectData.setCollectStatusCode(1);
        }
    }

    private void uploadYunPanCenter(CollectData collectData, File file) throws IOException {
        C10816k c10816k = new C10816k(file, new C12212e());
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        HashMap map = new HashMap();
        if (C33960f.m137137m(this.uploadParams)) {
            Map map2 = (Map) C0133a.m637b(this.uploadParams, Map.class);
            for (String str : map2.keySet()) {
                map.put(str, (String) map2.get(str));
            }
        }
        if (collectData.getCaptureType() == CollectData.CaptureType.FRONT_CAMERA.ordinal() && C33960f.m137137m(this.faceUploadParams)) {
            Map map3 = (Map) C0133a.m637b(this.faceUploadParams, Map.class);
            for (String str2 : map3.keySet()) {
                map.put(str2, (String) map3.get(str2));
            }
        }
        type.addFormDataPart("file", file.getName(), c10816k).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid());
        C39533e0<CloudUploadResponse> c39533e0Execute = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new C12213f()).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140554c0(map, type.build()).execute();
        if (c39533e0Execute == null || !c39533e0Execute.m160417g()) {
            collectData.setUploadStatus(0);
            collectData.setCollectStatusCode(300);
            return;
        }
        collectData.setUploadStatus(1);
        if (c39533e0Execute.m160413a() == null) {
            collectData.setCollectStatusCode(301);
            return;
        }
        CloudDiskFile1 data = c39533e0Execute.m160413a().getData();
        if (data == null) {
            collectData.setCollectStatusCode(301);
        } else {
            collectData.setObjectId(data.getObjectId());
            collectData.setCollectStatusCode(1);
        }
    }

    public List<CollectData> getData() {
        return this.collectDataList;
    }

    public int getErrorUploadCount() {
        return this.errorUploadCount;
    }

    public String getUniqueId() {
        return C12218d.m47180b(this.collectDataList);
    }

    public boolean needLoad() {
        return this.uploadSate == UploadSate.INIT;
    }

    public void resetStatus() {
        this.uploadSate = UploadSate.INIT;
    }

    public void setUploadCallback(InterfaceC12214g uploadCallback) {
        this.uploadCallback = uploadCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Result result = new Result();
        if (this.uploadSate == UploadSate.COMPLETE) {
            List<CollectData> list = this.collectDataList;
            if (list != null) {
                result.setData(list);
            }
            this.handler.post(new RunnableC12208a(result));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        this.uploadSate = UploadSate.LOADING;
        if (C33960f.m137141q(this.collectDataList)) {
            boolean z11 = false;
            for (CollectData collectData : this.collectDataList) {
                if (collectData != null) {
                    try {
                        if (collectData.getUploadStatus() == 0) {
                            File file = new File(collectData.getLocalPath());
                            if (file.exists() && file.isFile()) {
                                uploadFile(collectData, file);
                                if (collectData.getUploadStatus() == 1) {
                                    z11 = true;
                                }
                            } else {
                                collectData.setUploadStatus(2);
                                collectData.setCollectStatusCode(201);
                            }
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        collectData.setUploadStatus(0);
                        collectData.setCollectStatusCode(300);
                    }
                }
            }
            if (z11) {
                result.setStatus(1);
                this.uploadSate = UploadSate.COMPLETE;
            } else {
                this.uploadSate = UploadSate.ERROR;
                this.errorUploadCount++;
                result.setStatus(0);
            }
            result.setData(this.collectDataList);
            this.handler.post(new RunnableC12209b(result));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public void setTask(UploadTask oldTask) {
        List<CollectData> data = oldTask.getData();
        if (C33960f.m137141q(data)) {
            this.collectDataList.clear();
            this.collectDataList.addAll(data);
            this.uploadSate = UploadSate.INIT;
        }
    }
}
