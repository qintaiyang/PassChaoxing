package com.chaoxing.mobile.clouddisk;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import bi.C2977b;
import com.chaoxing.mobile.C21883s;
import com.fanzhou.loader.Result;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import okhttp3.MultipartBody;
import org.json.JSONObject;
import p678j9.C35095f;
import p678j9.C35096g;
import p878q9.C39260c;
import p878q9.C39262e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.clouddisk.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AsyncTaskC10296a0 extends AsyncTask<String, Integer, Result> {
    private Context mContext;
    private List<String> mFilePaths;
    private a mUploadFileListener;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.a0$a */
    public interface a {
        /* renamed from: a */
        void mo39294a(Result result);

        /* renamed from: b */
        void mo39295b(int upload, int total);

        void onStart();
    }

    private ThirdCloudData parseResultData(File file, String rawData) {
        ThirdCloudData thirdCloudData = null;
        try {
            if (!new JSONObject(rawData).optBoolean("succ")) {
                return null;
            }
            ThirdCloudData thirdCloudData2 = new ThirdCloudData();
            try {
                thirdCloudData = (ThirdCloudData) C2977b.m4394a(rawData, ThirdCloudData.class);
                thirdCloudData.setSize(file.length());
                return thirdCloudData;
            } catch (Exception unused) {
                return thirdCloudData2;
            }
        } catch (Exception unused2) {
            return thirdCloudData;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Result doInBackground(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Result resultDoInBackground2 = doInBackground2(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return resultDoInBackground2;
    }

    public AsyncTaskC10296a0(Context context, List<String> filePaths) {
        this.mContext = context.getApplicationContext();
        this.mFilePaths = filePaths;
    }

    /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public Result doInBackground2(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Result result = new Result();
        result.setStatus(0);
        ArrayList arrayList = new ArrayList();
        try {
            int size = this.mFilePaths.size();
            for (int i11 = 0; i11 < size; i11++) {
                File file = new File(this.mFilePaths.get(i11));
                if (file.exists()) {
                    ThirdCloudData resultData = parseResultData(file, C35095f.m139230l(C21883s.m87279u8()).m139280q(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("bucketName", "smallfiles").addFormDataPart("source", "SOOC").addFormDataPart("qqfile", file.getName(), new C35096g(this.mContext, Uri.fromFile(file), C39262e.m159743e(C39260c.m159709b(file)))).build()).m139277n().m139179k());
                    if (resultData != null) {
                        arrayList.add(resultData);
                    }
                    if (i11 < size) {
                        publishProgress(Integer.valueOf(i11), Integer.valueOf(size));
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        result.setStatus(1);
        result.setData(arrayList);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return result;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Result result) {
        a aVar = this.mUploadFileListener;
        if (aVar != null) {
            aVar.mo39294a(result);
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        a aVar = this.mUploadFileListener;
        if (aVar != null) {
            aVar.onStart();
        }
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(Integer... values) {
        int iIntValue = values[0].intValue();
        int iIntValue2 = values[1].intValue();
        a aVar = this.mUploadFileListener;
        if (aVar != null) {
            aVar.mo39295b(iIntValue, iIntValue2);
        }
    }

    public void setUploadFileListener(a uploadFileListener) {
        this.mUploadFileListener = uploadFileListener;
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
        if (this.mUploadFileListener != null) {
            this.mUploadFileListener = null;
        }
        cancel(true);
    }
}
