package com.fanzhou.loader;

import android.content.Context;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.Map;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DataLoadThread {
    public static final String ARGS_API_URL = "apiUrl";
    public static final String ARGS_PARAMETERS = "parameters";
    private Map<String, File> fileMap;
    private Context mAppContext;
    private int mLoaderId;
    private String mUrl;
    private Map<String, String> map;
    private OnCompleteListener onCompleteListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnCompleteListener {
        void onCompleteInBackground(Context applicationContext, boolean loadStatus, int loaderId, Result result);
    }

    public DataLoadThread(Context context, int loaderId, String url) {
        this(context, loaderId, url, null, null);
    }

    public DataLoadThread(Context context, int loaderId, String url, Map<String, String> map) {
        this(context, loaderId, url, map, null);
    }

    public void setOnCompleteListener(OnCompleteListener onCompleteListener) {
        this.onCompleteListener = onCompleteListener;
    }

    public DataLoadThread(Context context, int loaderId, String url, Map<String, String> map, Map<String, File> fileMap) {
        this.mAppContext = context.getApplicationContext();
        this.mLoaderId = loaderId;
        this.mUrl = url;
        this.map = map;
        this.fileMap = fileMap;
    }

    public void loadData() {
        C40496a.m164887c().mo31222a(new InterfaceC40498c<Result>() { // from class: com.fanzhou.loader.DataLoadThread.2
            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ Result doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Result resultDoInBackground = doInBackground();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return resultDoInBackground;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00a3 A[PHI: r0 r1
  0x00a3: PHI (r0v3 com.fanzhou.loader.Result) = (r0v1 com.fanzhou.loader.Result), (r0v5 com.fanzhou.loader.Result) binds: [B:28:0x00cc, B:24:0x00a1] A[DONT_GENERATE, DONT_INLINE]
  0x00a3: PHI (r1v2 boolean) = (r1v0 boolean), (r1v3 boolean) binds: [B:28:0x00cc, B:24:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // p985ud.InterfaceC40498c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Result doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Result result = new Result();
                boolean z11 = false;
                result.setStatus(0);
                try {
                    try {
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        result = DataParser.processError(DataLoadThread.this.mAppContext, result, e11, null);
                        if (DataLoadThread.this.onCompleteListener != null) {
                        }
                    }
                    if (C26117w.m106865q(DataLoadThread.this.mUrl)) {
                        result = DataParser.processError(DataLoadThread.this.mAppContext, result, null, DataLoadThread.this.mAppContext.getString(C25727R.string.exception_url_is_empty));
                    } else {
                        String strM135963k = DataLoadThread.this.fileMap != null ? C33627c.m135963k(DataLoadThread.this.mUrl, DataLoadThread.this.map, DataLoadThread.this.fileMap) : DataLoadThread.this.map != null ? C33627c.m135960h(DataLoadThread.this.mUrl, DataLoadThread.this.map) : C33627c.m135959g(DataLoadThread.this.mUrl);
                        if (C26117w.m106865q(strM135963k)) {
                            result = DataParser.processError(DataLoadThread.this.mAppContext, result, null, DataLoadThread.this.mAppContext.getString(C25727R.string.exception_data_get_error));
                            if (DataLoadThread.this.onCompleteListener != null) {
                                DataLoadThread.this.onCompleteListener.onCompleteInBackground(DataLoadThread.this.mAppContext, z11, DataLoadThread.this.mLoaderId, result);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return result;
                        }
                        result.setRawData(strM135963k);
                    }
                    z11 = true;
                    if (DataLoadThread.this.onCompleteListener != null) {
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return result;
                } catch (Throwable th2) {
                    if (DataLoadThread.this.onCompleteListener != null) {
                        DataLoadThread.this.onCompleteListener.onCompleteInBackground(DataLoadThread.this.mAppContext, true, DataLoadThread.this.mLoaderId, result);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
        }).mo31205b(new InterfaceC40499d<Result>() { // from class: com.fanzhou.loader.DataLoadThread.1
            @Override // p985ud.InterfaceC40499d
            public void onComplete(Result result) {
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
            }
        });
    }
}
