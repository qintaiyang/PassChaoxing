package com.baidu.speech.utils.auth;

import android.content.Context;
import com.baidu.speech.utils.LogUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class GetLicenseHandler extends JsonResponseHandler {
    private static final String TAG = "GetLicenseHandler";
    private String mAuthSN;
    private Context mContext;
    private String mLicenseFile;
    private int statusCode = -2;
    private String suffix = "_new";

    @Override // com.baidu.speech.utils.auth.JsonResponseHandler
    public void onFailure(int i11, Map<String, List<String>> map, String str, Throwable th2) {
        super.onFailure(i11, map, str, th2);
        LogUtil.m16921d(TAG, " statusCode: " + i11 + " responseString: " + str);
    }

    public boolean writeStringToFile(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        if (str2 == null) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists()) {
                    new File(file.getParent()).mkdirs();
                    file.createNewFile();
                }
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fileOutputStream.write(str2.getBytes("utf-8"));
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e12) {
                e12.printStackTrace();
                return true;
            }
        } catch (Exception e13) {
            fileOutputStream2 = fileOutputStream;
            e = e13;
            LogUtil.m16921d(TAG, "download license success, write file failed");
            this.statusCode = -1010;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            fileOutputStream2 = fileOutputStream;
            th = th3;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
            }
            throw th;
        }
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    @Override // com.baidu.speech.utils.auth.JsonResponseHandler
    public void onFailure(int i11, Map<String, List<String>> map, Throwable th2, JSONObject jSONObject) {
        super.onFailure(i11, map, th2, jSONObject);
        LogUtil.m16921d(TAG, "getLicense statusCode: " + i11);
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public GetLicenseHandler(String str, String str2) {
        this.mLicenseFile = str;
        this.mAuthSN = str2;
    }

    @Override // com.baidu.speech.utils.auth.JsonResponseHandler
    public void onSuccess(int i11, Map<String, List<String>> map, JSONObject jSONObject) throws Throwable {
        super.onSuccess(i11, map, jSONObject);
        LogUtil.m16921d(TAG, "getLicense resopse=" + jSONObject.toString());
        int iOptInt = jSONObject.optInt("err_no");
        this.statusCode = iOptInt;
        LogUtil.m16921d(TAG, " onSuccess statusCode: " + i11 + " errNo: " + iOptInt);
        String strOptString = jSONObject.optString("err_msg");
        long jOptLong = jSONObject.optLong("expires");
        long jOptLong2 = jSONObject.optLong("time");
        SharedPreferencesUtils.putLong(this.mContext, "getLicense_expires", jOptLong);
        SharedPreferencesUtils.putInt(this.mContext, "getLicense_err_no", iOptInt);
        SharedPreferencesUtils.putString(this.mContext, "SN", this.mAuthSN);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = jCurrentTimeMillis - jOptLong2;
        if (j11 < 60000 && j11 > 0) {
            SharedPreferencesUtils.putLong(this.mContext, "getLicense_time", jOptLong2);
        } else {
            SharedPreferencesUtils.putLong(this.mContext, "getLicense_time", jCurrentTimeMillis);
        }
        String strReplaceAll = jSONObject.optString("license").replaceAll("license_begin|license_end", "");
        if (iOptInt == 0 && !strReplaceAll.isEmpty()) {
            SharedPreferencesUtils.putBoolean(this.mContext, "isRegister", true);
            File file = new File(this.mLicenseFile);
            if (file.exists()) {
                File file2 = new File(this.mLicenseFile + this.suffix);
                LogUtil.m16921d(TAG, "isSave=" + writeStringToFile(this.mLicenseFile + this.suffix, strReplaceAll));
                LogUtil.m16921d(TAG, "isDelete=" + file.delete());
                LogUtil.m16921d(TAG, "isRename=" + file2.renameTo(file));
            } else {
                LogUtil.m16921d(TAG, "isSave=" + writeStringToFile(this.mLicenseFile, strReplaceAll));
            }
        }
        LogUtil.m16921d(TAG, "getLicense statusCode: " + i11 + " err_msg: " + strOptString + " err_no: " + iOptInt);
    }
}
