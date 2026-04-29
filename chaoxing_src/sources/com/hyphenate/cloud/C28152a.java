package com.hyphenate.cloud;

import android.content.Context;
import android.text.TextUtils;
import com.hyphenate.chat.EMClient;
import com.hyphenate.cloud.HttpClientManager;
import com.hyphenate.util.EMLog;
import java.io.File;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hyphenate.cloud.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class C28152a extends CloudFileManager {

    /* renamed from: b */
    private static final int f105674b = 20;

    /* renamed from: a */
    private Context f105675a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.cloud.a$a */
    public class a implements HttpCallback {

        /* renamed from: a */
        final /* synthetic */ CloudOperationCallback f105676a;

        public a(CloudOperationCallback cloudOperationCallback) {
            this.f105676a = cloudOperationCallback;
        }

        @Override // com.hyphenate.cloud.HttpCallback
        public void onError(int i11, String str) {
            CloudOperationCallback cloudOperationCallback = this.f105676a;
            if (cloudOperationCallback != null) {
                cloudOperationCallback.onError(str);
            }
        }

        @Override // com.hyphenate.cloud.HttpCallback
        public void onProgress(long j11, long j12) {
            CloudOperationCallback cloudOperationCallback = this.f105676a;
            if (cloudOperationCallback != null) {
                cloudOperationCallback.onProgress((int) ((j12 * 100) / j11));
            }
        }

        @Override // com.hyphenate.cloud.HttpCallback
        public void onSuccess(String str) {
            CloudOperationCallback cloudOperationCallback = this.f105676a;
            if (cloudOperationCallback != null) {
                cloudOperationCallback.onSuccess(str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.cloud.a$b */
    public class b extends Thread {

        /* renamed from: a */
        final /* synthetic */ String f105678a;

        /* renamed from: b */
        final /* synthetic */ String f105679b;

        /* renamed from: c */
        final /* synthetic */ String f105680c;

        /* renamed from: d */
        final /* synthetic */ String f105681d;

        /* renamed from: e */
        final /* synthetic */ Map f105682e;

        /* renamed from: f */
        final /* synthetic */ CloudOperationCallback f105683f;

        public b(String str, String str2, String str3, String str4, Map map, CloudOperationCallback cloudOperationCallback) {
            this.f105678a = str;
            this.f105679b = str2;
            this.f105680c = str3;
            this.f105681d = str4;
            this.f105682e = map;
            this.f105683f = cloudOperationCallback;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                C28152a.this.m113108a(this.f105678a, this.f105679b, this.f105680c, this.f105681d, this.f105682e, this.f105683f);
            } catch (Exception e11) {
                if (e11.toString() != null) {
                    EMLog.m113211e("CloudFileManager", e11.toString());
                    this.f105683f.onError(e11.toString());
                    return;
                }
                this.f105683f.onError("failed to upload the file : " + this.f105678a + " remote path : " + this.f105679b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.cloud.a$c */
    public class c implements HttpCallback {

        /* renamed from: a */
        final /* synthetic */ CloudOperationCallback f105685a;

        public c(CloudOperationCallback cloudOperationCallback) {
            this.f105685a = cloudOperationCallback;
        }

        @Override // com.hyphenate.cloud.HttpCallback
        public void onError(int i11, String str) {
            CloudOperationCallback cloudOperationCallback = this.f105685a;
            if (cloudOperationCallback != null) {
                cloudOperationCallback.onError(str);
            }
        }

        @Override // com.hyphenate.cloud.HttpCallback
        public void onProgress(long j11, long j12) {
            CloudOperationCallback cloudOperationCallback = this.f105685a;
            if (cloudOperationCallback != null) {
                cloudOperationCallback.onProgress((int) ((j12 * 100) / j11));
            }
        }

        @Override // com.hyphenate.cloud.HttpCallback
        public void onSuccess(String str) {
            CloudOperationCallback cloudOperationCallback = this.f105685a;
            if (cloudOperationCallback != null) {
                cloudOperationCallback.onSuccess(str);
            }
        }
    }

    public C28152a() {
        this.f105675a = EMClient.getInstance().getContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113108a(String str, String str2, String str3, String str4, Map<String, String> map, CloudOperationCallback cloudOperationCallback) {
        m113109a(str, str2, str3, str4, map, cloudOperationCallback, -1, false);
    }

    @Override // com.hyphenate.cloud.CloudFileManager
    public void uploadFileInBackground(String str, String str2, String str3, String str4, Map<String, String> map, CloudOperationCallback cloudOperationCallback) {
        new b(str, str2, str3, str4, map, cloudOperationCallback).start();
    }

    public C28152a(Context context, String str) {
        this.f105675a = context.getApplicationContext();
    }

    /* renamed from: a */
    private void m113109a(String str, String str2, String str3, String str4, Map<String, String> map, CloudOperationCallback cloudOperationCallback, int i11, boolean z11) {
        EMLog.m113210d("CloudFileManager", "sendFileToServerHttpWithCountDown .....");
        if (!new File(str).isFile()) {
            EMLog.m113211e("CloudFileManager", "Source file doesn't exist");
            cloudOperationCallback.onError("Source file doesn't exist");
        } else {
            new HttpClientManager.Builder(this.f105675a).uploadFile(str).setUrl(str2).setConnectTimeout(HttpClientConfig.getTimeout(map)).setParam("app", str3).setParam("id", str4).setHeaders(map).setRetryTimes(i11).execute(new a(cloudOperationCallback));
        }
    }

    /* renamed from: b */
    public void m113112b(String str, String str2, String str3, String str4, Map<String, String> map, CloudOperationCallback cloudOperationCallback) {
        try {
            m113108a(str, str2, str3, str4, map, cloudOperationCallback);
        } catch (Exception e11) {
            EMLog.m113211e("CloudFileManager", "uploadFile error:" + e11.toString());
            cloudOperationCallback.onError(e11.toString());
        }
    }

    @Override // com.hyphenate.cloud.CloudFileManager
    public void downloadFile(String str, String str2, String str3, Map<String, String> map, CloudOperationCallback cloudOperationCallback) {
        if (TextUtils.isEmpty(str)) {
            if (cloudOperationCallback != null) {
                cloudOperationCallback.onError("remote file path is null or empty");
            }
            EMLog.m113211e("CloudFileManager", "remote file path is null or empty");
            return;
        }
        m113111a(HttpClientConfig.getFileRemoteUrl(str), str2, map, cloudOperationCallback);
    }

    public C28152a(Context context) {
        this.f105675a = context.getApplicationContext();
    }

    /* renamed from: a */
    public void m113111a(String str, String str2, Map<String, String> map, CloudOperationCallback cloudOperationCallback) {
        try {
            m113110a(str, str2, map, cloudOperationCallback, 20);
        } catch (Exception e11) {
            String string = "failed to download file : " + str;
            if (e11.toString() != null) {
                string = e11.toString();
            }
            if (cloudOperationCallback != null) {
                cloudOperationCallback.onError(string);
            }
        }
    }

    /* renamed from: a */
    private void m113110a(String str, String str2, Map<String, String> map, CloudOperationCallback cloudOperationCallback, int i11) {
        if (str != null && str.length() > 0) {
            int timeout = HttpClientConfig.getTimeout(map);
            String fileRemoteUrl = HttpClientConfig.getFileRemoteUrl(str);
            EMLog.m113210d("CloudFileManager", "remoteUrl:" + fileRemoteUrl + " localFilePath:" + str2);
            new HttpClientManager.Builder(this.f105675a).downloadFile(str2).setUrl(fileRemoteUrl).setConnectTimeout(timeout).setHeaders(map).setRetryTimes(i11).execute(new c(cloudOperationCallback));
            return;
        }
        cloudOperationCallback.onError("invalid remoteUrl");
    }
}
