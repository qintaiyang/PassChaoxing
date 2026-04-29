package com.hyphenate.cloud;

import android.util.Pair;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.core.EMChatConfigPrivate;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMHttpClient {
    public static String DELETE = "DELETE";
    public static String GET = "GET";
    public static String POST = "POST";
    public static String PUT = "PUT";
    private static final String TAG = "EMHttpClient";
    private static EMHttpClient instance;
    private EMChatConfigPrivate configPrivate = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.cloud.EMHttpClient$a */
    public class C28147a extends Thread {

        /* renamed from: a */
        final /* synthetic */ String f105645a;

        /* renamed from: b */
        final /* synthetic */ String f105646b;

        /* renamed from: c */
        final /* synthetic */ Map f105647c;

        /* renamed from: d */
        final /* synthetic */ EMCloudOperationCallback f105648d;

        public C28147a(String str, String str2, Map map, EMCloudOperationCallback eMCloudOperationCallback) {
            this.f105645a = str;
            this.f105646b = str2;
            this.f105647c = map;
            this.f105648d = eMCloudOperationCallback;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String message;
            try {
                new C28152a().m113111a(this.f105645a, this.f105646b, this.f105647c, this.f105648d);
            } catch (Exception e11) {
                EMCloudOperationCallback eMCloudOperationCallback = this.f105648d;
                if (eMCloudOperationCallback != null) {
                    if (e11.getMessage() != null) {
                        message = e11.getMessage();
                    } else {
                        message = "failed to download the file : " + this.f105645a;
                    }
                    eMCloudOperationCallback.onError(message);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.cloud.EMHttpClient$b */
    public class C28148b extends Thread {

        /* renamed from: a */
        final /* synthetic */ String f105650a;

        /* renamed from: b */
        final /* synthetic */ String f105651b;

        /* renamed from: c */
        final /* synthetic */ Map f105652c;

        /* renamed from: d */
        final /* synthetic */ EMCloudOperationCallback f105653d;

        public C28148b(String str, String str2, Map map, EMCloudOperationCallback eMCloudOperationCallback) {
            this.f105650a = str;
            this.f105651b = str2;
            this.f105652c = map;
            this.f105653d = eMCloudOperationCallback;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String message;
            try {
                EMLog.m113210d(EMHttpClient.TAG, "run HttpFileManager().uploadFile");
                new C28152a().m113112b(this.f105650a, this.f105651b, EMClient.getInstance().getOptions().getAppKey(), EMClient.getInstance().getCurrentUser(), this.f105652c, this.f105653d);
            } catch (Exception e11) {
                EMCloudOperationCallback eMCloudOperationCallback = this.f105653d;
                if (eMCloudOperationCallback != null) {
                    if (e11.getMessage() != null) {
                        message = e11.getMessage();
                    } else {
                        message = "failed to upload the file : " + this.f105651b;
                    }
                    eMCloudOperationCallback.onError(message);
                }
            }
        }
    }

    public static synchronized EMHttpClient getInstance() {
        try {
            if (instance == null) {
                instance = new EMHttpClient();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return instance;
    }

    public EMChatConfigPrivate chatConfig() {
        return this.configPrivate;
    }

    public void downloadFile(String str, String str2, Map<String, String> map, EMCloudOperationCallback eMCloudOperationCallback) {
        new C28147a(str, str2, map, eMCloudOperationCallback).start();
    }

    public void onInit(EMChatConfigPrivate eMChatConfigPrivate) {
        this.configPrivate = eMChatConfigPrivate;
    }

    public void uploadFile(String str, String str2, Map<String, String> map, EMCloudOperationCallback eMCloudOperationCallback) {
        EMLog.m113210d(TAG, "upload file :  localFilePath : " + str + " remoteUrl : " + str2);
        new C28148b(str, str2, map, eMCloudOperationCallback).start();
    }

    private EMHttpClient() {
    }

    public HttpResponse httpExecute(String str, Map<String, String> map, String str2, String str3) throws IOException {
        return HttpClientManager.httpExecute(str, map, str2, str3);
    }

    public Pair<Integer, String> sendRequest(String str, Map<String, String> map, String str2, String str3) throws HyphenateException, IOException {
        return HttpClientManager.sendRequest(str, map, str2, str3);
    }

    public Pair<Integer, String> sendRequestWithToken(String str, String str2, String str3) throws HyphenateException {
        return HttpClientManager.sendRequestWithToken(str, str2, str3);
    }
}
