package com.vivo.push;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.vivo.push.listener.IPushQueryActionListener;
import com.vivo.push.p481b.C31625f;
import com.vivo.push.p483d.C31660d;
import com.vivo.push.p483d.InterfaceC31654a;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.ContextDelegate;
import com.vivo.push.util.VivoPushException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PushClient extends C31615a implements InterfaceC31654a {
    public static final String DEFAULT_REQUEST_ID = "1";
    private static volatile PushClient sPushClient;
    private Context mContext;
    private boolean mIsInitSdk;
    private boolean mIsSdkInited = true;
    private InterfaceC31654a mSyncProfileInfo;

    private void inidSdk(Context context) {
        synchronized (this) {
            try {
                if (!this.mIsInitSdk) {
                    C31715m.m127857a().m127871a(context);
                    this.mIsInitSdk = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void initialize(PushConfig pushConfig) throws PackageManager.NameNotFoundException, VivoPushException {
        if (pushConfig == null) {
            throw new VivoPushException("initialize error config is null");
        }
        C31723a.m127910a().m127915e().mo127955a(pushConfig);
        initialize();
    }

    private void checkParam(String str) {
        if (str == null) {
            throw new IllegalArgumentException("PushManager String param should not be ".concat(String.valueOf(str)));
        }
    }

    public static synchronized PushClient getInstance(Context context) {
        try {
            if (sPushClient == null) {
                sPushClient = new PushClient(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sPushClient;
    }

    private boolean isSdkInited() {
        return this.mIsSdkInited;
    }

    private PushClient(Context context) {
        this.mContext = ContextDelegate.getContext(context);
        C31723a.m127910a().m127911a(context);
        C31715m.m127857a().m127871a(context);
        this.mSyncProfileInfo = new C31660d();
    }

    private boolean checkAgreePrivacyStatementAndInitSdk() {
        if (!C31723a.m127910a().m127915e().mo127971l().isAgreePrivacyStatement()) {
            return false;
        }
        inidSdk(this.mContext);
        return true;
    }

    private String getAppId(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return C31723a.m127910a().m127915e().mo127953a();
    }

    private String getAppKey(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return C31723a.m127910a().m127915e().mo127959c();
    }

    @Override // com.vivo.push.p483d.InterfaceC31654a
    public void addProfileId(String str, IPushRequestCallback<Integer> iPushRequestCallback) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(104);
            }
        } else if (!isSdkInited()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(8011);
            }
        } else {
            InterfaceC31654a interfaceC31654a = this.mSyncProfileInfo;
            if (interfaceC31654a != null) {
                interfaceC31654a.addProfileId(str, iPushRequestCallback);
            }
        }
    }

    public void bindAlias(String str, IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else if (!isSdkInited()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(8011);
            }
        } else {
            checkParam(str);
            C31715m.m127857a().m127877a(str, getAppId(""), getAppKey(""), iPushActionListener);
        }
    }

    public void checkManifest() throws PackageManager.NameNotFoundException, VivoPushException {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return;
        }
        C31715m.m127857a().m127880b();
    }

    public void delTopic(String str, IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else if (!isSdkInited()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(8011);
            }
        } else {
            ArrayList<String> arrayList = new ArrayList<>(1);
            arrayList.add(str);
            C31715m.m127857a().m127883b(arrayList, getAppId(""), getAppKey(""), iPushActionListener);
        }
    }

    @Override // com.vivo.push.p483d.InterfaceC31654a
    public void deleteAllProfileId(IPushRequestCallback<Integer> iPushRequestCallback) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(104);
            }
        } else if (!isSdkInited()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(8011);
            }
        } else {
            InterfaceC31654a interfaceC31654a = this.mSyncProfileInfo;
            if (interfaceC31654a != null) {
                interfaceC31654a.deleteAllProfileId(iPushRequestCallback);
            }
        }
    }

    @Override // com.vivo.push.p483d.InterfaceC31654a
    public void deleteProfileId(String str, IPushRequestCallback<Integer> iPushRequestCallback) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(104);
            }
        } else if (!isSdkInited()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(8011);
            }
        } else {
            InterfaceC31654a interfaceC31654a = this.mSyncProfileInfo;
            if (interfaceC31654a != null) {
                interfaceC31654a.deleteProfileId(str, iPushRequestCallback);
            }
        }
    }

    public void deleteRegid(IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else {
            if (!isSdkInited()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(8011);
                    return;
                }
                return;
            }
            super.deleteRegid(iPushActionListener, getAppId(""), getAppKey(""));
        }
    }

    public String getAlias() {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return null;
        }
        return C31715m.m127857a().m127891i();
    }

    @Override // com.vivo.push.C31615a
    public void getRegId(IPushQueryActionListener iPushQueryActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushQueryActionListener != null) {
                iPushQueryActionListener.onFail(104);
            }
        } else {
            if (!isSdkInited()) {
                if (iPushQueryActionListener != null) {
                    iPushQueryActionListener.onFail(8011);
                    return;
                }
                return;
            }
            super.getRegId(iPushQueryActionListener);
        }
    }

    public List<String> getTopics() {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            return new ArrayList();
        }
        if (!isSdkInited()) {
            return new ArrayList();
        }
        C31715m.m127857a();
        return C31715m.m127867c();
    }

    public String getVersion() {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return null;
        }
        return "3.4.0.0";
    }

    public boolean isSupport() {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return false;
        }
        return C31715m.m127857a().m127886d();
    }

    public int isSupportNewControlStrategies() {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return -1;
        }
        return C31723a.m127910a().m127917g().m127732a();
    }

    public int isSupportSyncProfileInfo() {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return -1;
        }
        return C31723a.m127910a().m127917g().m127733b();
    }

    @Override // com.vivo.push.p483d.InterfaceC31654a
    public void queryProfileIds(IPushRequestCallback<List<String>> iPushRequestCallback) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(104);
            }
        } else if (!isSdkInited()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(8011);
            }
        } else {
            InterfaceC31654a interfaceC31654a = this.mSyncProfileInfo;
            if (interfaceC31654a != null) {
                interfaceC31654a.queryProfileIds(iPushRequestCallback);
            }
        }
    }

    @Override // com.vivo.push.C31615a
    public void querySubscribeState(IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk() && iPushActionListener != null) {
            iPushActionListener.onStateChanged(104);
        }
        if (!isSdkInited() && iPushActionListener != null) {
            iPushActionListener.onStateChanged(8011);
        }
        super.querySubscribeState(iPushActionListener);
    }

    public void setSystemModel(boolean z11) {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return;
        }
        C31715m.m127857a().m127879a(z11);
    }

    public void setTopic(String str, IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else if (!isSdkInited()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(8011);
            }
        } else {
            ArrayList<String> arrayList = new ArrayList<>(1);
            arrayList.add(str);
            C31715m.m127857a().m127878a(arrayList, getAppId(""), getAppKey(""), iPushActionListener);
        }
    }

    public void turnOffPush(IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else {
            if (!isSdkInited()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(8011);
                    return;
                }
                return;
            }
            C31715m.m127857a().m127884c(iPushActionListener, getAppId(""), getAppKey(""));
        }
    }

    public void turnOnPush(IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else {
            if (!isSdkInited()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(8011);
                    return;
                }
                return;
            }
            C31715m.m127857a().m127872a(iPushActionListener, getAppId(""), getAppKey(""));
        }
    }

    public void unBindAlias(String str, IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else if (!isSdkInited()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(8011);
            }
        } else {
            checkParam(str);
            C31715m.m127857a().m127882b(str, getAppId(""), getAppKey(""), iPushActionListener);
        }
    }

    private void initialize() throws PackageManager.NameNotFoundException, VivoPushException {
        if (checkAgreePrivacyStatementAndInitSdk()) {
            checkManifest();
            C31715m c31715mM127857a = C31715m.m127857a();
            C31625f c31625f = new C31625f();
            C31723a.m127910a();
            c31625f.m127686d();
            c31715mM127857a.m127873a(c31625f);
            if (this.mIsSdkInited) {
                return;
            }
            this.mIsSdkInited = true;
        }
    }
}
