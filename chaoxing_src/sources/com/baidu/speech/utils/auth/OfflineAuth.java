package com.baidu.speech.utils.auth;

import android.content.Context;
import com.baidu.speech.core.BDSSDKLoader;
import com.baidu.speech.utils.AsrError;
import com.baidu.speech.utils.LogUtil;
import com.baidu.speech.utils.Policy;
import com.baidu.speech.utils.Utility;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class OfflineAuth implements IMemorizable<OfflineAuth, OfflineResult> {
    private static final String TAG = "OfflineAuth";
    private Context context;
    private String mAppCode;
    private String mAuthSN;
    private String mLicenseFilePath;
    private final int downloadLicenseFailureInvalidSN = 100017;
    private final int offlineEngineDownloadLicenseFailure = 100019;

    public static class OfflineResult implements IMResult {
        private static final int CODE_TEMP_LICENSE_MIN = 10000;
        private static final int CODE_VERIFY_OK_MIN = 0;
        private static final int CUID_UNMATCH = -4;
        private static final int INVALID_LICENSE = -8;
        private static final int OFFICIAL_LICENSE_EXPIRED = -5;
        private static final int PACKAGE_NAME_UNMATCH = -2;
        private static final int PLATFORM_UNMATCH = -7;
        private static final int SIGN_OR_CODE_UNMATCH = -3;
        private static final int TEMP_LICENSE_EXPIRED = -10;
        private static final int WILL_EXPIRED_AFTER_A_MONTH = -6;
        private Context context;
        private String mAppId;
        private String mAuthSN;
        private int mError;
        private String mLicenseFilePath;
        private int mVerifyResult = -1;
        private int mDownloadLicenseResult = -1;

        public String getAppId() {
            return this.mAppId;
        }

        public String getAuthSN() {
            return this.mAuthSN;
        }

        public int getDownloadLicenseResult() {
            return this.mDownloadLicenseResult;
        }

        public int getError() {
            return this.mError;
        }

        public int getLeftValidDays() {
            int i11 = this.mVerifyResult;
            if (i11 >= 10000) {
                return i11 - 10000;
            }
            return 0;
        }

        public String getLicenseFilePath() {
            return this.mLicenseFilePath;
        }

        public int getVerifyResult() {
            return this.mVerifyResult;
        }

        public boolean isOfficialExpired() {
            int i11 = this.mVerifyResult;
            return i11 == -5 || i11 == -6;
        }

        @Override // com.baidu.speech.utils.auth.IMResult
        public boolean isValid() {
            LogUtil.m16921d(OfflineAuth.TAG, "isValid begin");
            if (StringTool.isEmpty(this.mLicenseFilePath) || !new File(this.mLicenseFilePath).exists()) {
                return false;
            }
            String strUid = Policy.uid(this.context);
            String packageName = Utility.getPackageName(this.context);
            byte[] bArr = new byte[128];
            LogUtil.m16921d(OfflineAuth.TAG, "verify license before ");
            this.mVerifyResult = BDSSDKLoader.bdVerifyLicense(this.context, this.mAppId, strUid, this.mAuthSN, packageName, this.mLicenseFilePath, bArr);
            LogUtil.m16921d(OfflineAuth.TAG, "verify result=" + this.mVerifyResult);
            LogUtil.m16921d(OfflineAuth.TAG, "get appIdStr=" + new String(bArr));
            return this.mVerifyResult >= 0;
        }

        public boolean isValidOfficial() {
            int i11 = this.mVerifyResult;
            return i11 >= 0 && i11 < 10000;
        }

        public boolean isValidTemp() {
            return this.mVerifyResult >= 10000;
        }

        public void setAppId(String str) {
            this.mAppId = str;
        }

        public void setAuthSN(String str) {
            this.mAuthSN = str;
        }

        public void setContext(Context context) {
            this.context = context;
        }

        public void setDownloadLicenseResult(int i11) {
            this.mDownloadLicenseResult = i11;
        }

        public void setError(int i11) {
            LogUtil.m16921d(OfflineAuth.TAG, "this=" + this + "--error=" + AsrError.getDescFromCode(this.mError));
            this.mError = i11;
        }

        public void setLicenseFilePath(String str) {
            this.mLicenseFilePath = str;
        }

        public void setVerifyResult(int i11) {
            this.mVerifyResult = i11;
        }

        public String getNotifyMessage() {
            if (isValidOfficial()) {
                return "valid official";
            }
            if (isValidTemp()) {
                return "valid temp";
            }
            switch (this.mVerifyResult) {
                case -10:
                    return "temp license expired";
                case -9:
                default:
                    return "not a valid result";
                case -8:
                    return "license not exist or invalid license";
                case -7:
                    return "platform unmatched";
                case -6:
                    return "will expire after a month";
                case -5:
                    return "official license expired";
                case -4:
                    return "cuid unmatched";
                case -3:
                    return "sign or appcode unmatched";
                case -2:
                    return "package name unmatched";
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public OfflineResult call() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        OfflineResult offlineResult = new OfflineResult();
        offlineResult.setContext(this.context);
        offlineResult.setLicenseFilePath(this.mLicenseFilePath);
        offlineResult.setAppId(this.mAppCode);
        offlineResult.setAuthSN(this.mAuthSN);
        if (!offlineResult.isValid()) {
            long j11 = SharedPreferencesUtils.getLong(this.context, "getLicense_expires", 0L);
            long j12 = SharedPreferencesUtils.getLong(this.context, "getLicense_time", 0L);
            int iIntValue = -1;
            int i11 = SharedPreferencesUtils.getInt(this.context, "getLicense_err_no", -1);
            String string = SharedPreferencesUtils.getString(this.context, "SN", "");
            long jCurrentTimeMillis = System.currentTimeMillis() - j12;
            if (string.equals(this.mAuthSN) && ((i11 == -1006 || i11 == -1007 || i11 == -1008 || i11 == -1011) && jCurrentTimeMillis <= 86400000)) {
                offlineResult.setError(100017);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return offlineResult;
            }
            if (jCurrentTimeMillis > j11) {
                try {
                    FutureTask futureTask = new FutureTask(new GetTtsLicenseWork(this.context, this.mAppCode, this.mLicenseFilePath, this.mAuthSN));
                    new Thread(futureTask).start();
                    iIntValue = ((Integer) futureTask.get(C23470c.f86893b, TimeUnit.MILLISECONDS)).intValue();
                } catch (InterruptedException e11) {
                    LogUtil.m16921d(TAG, e11.toString());
                } catch (ExecutionException e12) {
                    LogUtil.m16921d(TAG, e12.getCause().toString());
                } catch (TimeoutException e13) {
                    LogUtil.m16921d(TAG, e13.toString());
                }
            }
            LogUtil.m16921d(TAG, "- downloadLicense ret = " + iIntValue);
            offlineResult.setDownloadLicenseResult(iIntValue);
            if (iIntValue < 0) {
                offlineResult.setError(100019);
            } else {
                offlineResult.isValid();
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return offlineResult;
    }

    @Override // java.lang.Comparable
    public int compareTo(OfflineAuth offlineAuth) {
        return (StringTool.isEqual(this.mAppCode, offlineAuth.getAppCode()) && StringTool.isEqual(this.mLicenseFilePath, offlineAuth.getLicenseFilePath())) ? 0 : 1;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        OfflineResult offlineResultCall = call();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return offlineResultCall;
    }

    public String getAppCode() {
        return this.mAppCode;
    }

    public String getAuthSN() {
        return this.mAuthSN;
    }

    public String getLicenseFilePath() {
        return this.mLicenseFilePath;
    }

    public void setAppCode(String str) {
        this.mAppCode = str;
    }

    public void setAuthSN(String str) {
        this.mAuthSN = str;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public void setLicenseFilePath(String str) {
        this.mLicenseFilePath = str;
    }
}
