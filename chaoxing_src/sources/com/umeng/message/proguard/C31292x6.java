package com.umeng.message.proguard;

import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.PushAgent;
import com.umeng.message.common.UPLog;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.x6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31292x6 {
    /* renamed from: a */
    public static void m126886a(C31292x6 c31292x6) {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        File file = new File(applicationM126914a.getFilesDir(), ".upush_log");
        File file2 = new File(file, new SimpleDateFormat("yyMMddHHmmssSSS", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis())));
        try {
            m126887a(file, file2);
            if (file2.length() < 512) {
                UPLog.m126627i("Log", "len small skipped! ", Long.valueOf(file2.length()));
                return;
            }
            if (file2.length() > 1048576) {
                UPLog.m126627i("Log", "len large skipped! ", Long.valueOf(file2.length()));
                return;
            }
            String messageAppkey = PushAgent.getInstance(applicationM126914a).getMessageAppkey();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", messageAppkey);
            jSONObject.put("utdid", AbstractC31268v4.m126857g(applicationM126914a));
            String uMId = UMUtils.getUMId(applicationM126914a);
            if (uMId == null) {
                uMId = "";
            }
            jSONObject.put("umid", uMId);
            jSONObject.put(RemoteMessageConst.DEVICE_TOKEN, PushAgent.getInstance(applicationM126914a).getRegistrationId());
            jSONObject.put("md5", UMUtils.getFileMD5(file2));
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put("app_v", UMUtils.getAppVersionName(applicationM126914a));
            jSONObject.put("sdk_v", "6.7.5");
            jSONObject.put("os_v", Build.VERSION.RELEASE);
            jSONObject.put("brand", AbstractC31268v4.m126847a());
            if (TextUtils.isEmpty(AbstractC31268v4.f120300b)) {
                AbstractC31268v4.f120300b = Build.MODEL;
            }
            jSONObject.put(Constants.KEY_MODEL, AbstractC31268v4.f120300b);
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(applicationM126914a));
            jSONObject.put(C30777bt.f117988al, UMUtils.getZid(applicationM126914a));
            jSONObject.put("os_i", Build.VERSION.SDK_INT);
            AbstractC31298y1.m126896a(jSONObject, messageAppkey, file2);
        } catch (Throwable th2) {
            try {
                UPLog.m126625e("Log", th2);
            } finally {
                AbstractC31177n1.m126790a(file2.getPath(), null);
            }
        }
    }

    /* renamed from: a */
    public static void m126887a(File file, File file2) {
        File[] fileArrListFiles;
        ZipOutputStream zipOutputStream;
        if (!file.exists() || (fileArrListFiles = file.listFiles(new C31291x5())) == null || fileArrListFiles.length == 0) {
            return;
        }
        if (fileArrListFiles.length > 8) {
            File[] fileArr = new File[8];
            System.arraycopy(fileArrListFiles, 0, fileArr, 0, 8);
            fileArrListFiles = fileArr;
        }
        try {
            zipOutputStream = new ZipOutputStream(new FileOutputStream(file2));
        } catch (Throwable th2) {
            th = th2;
            zipOutputStream = null;
        }
        try {
            for (File file3 : fileArrListFiles) {
                m126888a(file3, zipOutputStream);
                file3.delete();
            }
            zipOutputStream.finish();
        } catch (Throwable th3) {
            th = th3;
            try {
                UPLog.m126625e("Log", th);
            } finally {
                AbstractC31273v9.m126865a(zipOutputStream);
            }
        }
    }

    /* renamed from: a */
    public static void m126888a(File file, ZipOutputStream zipOutputStream) {
        FileInputStream fileInputStream;
        if (!file.exists() || file.length() < 256) {
            return;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                zipOutputStream.putNextEntry(new ZipEntry(file.getName()));
                byte[] bArr = new byte[8192];
                while (true) {
                    int i11 = fileInputStream.read(bArr);
                    if (i11 != -1) {
                        zipOutputStream.write(bArr, 0, i11);
                    } else {
                        zipOutputStream.closeEntry();
                        return;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    UPLog.m126625e("Log", th);
                } finally {
                    AbstractC31273v9.m126865a(fileInputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }
}
