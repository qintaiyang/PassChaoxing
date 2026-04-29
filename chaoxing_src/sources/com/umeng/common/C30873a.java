package com.umeng.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.utils.UMUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.common.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30873a {

    /* renamed from: a */
    private static String f118831a = null;

    /* renamed from: b */
    private static final String f118832b = "umeng+";

    /* renamed from: c */
    private static final String f118833c = "ek__id";

    /* renamed from: d */
    private static final String f118834d = "ek_key";

    /* renamed from: e */
    private static String f118835e = "";

    /* renamed from: f */
    private static final String f118836f = C30761bd.m125244b().m125247b(C30761bd.f117875n);

    /* renamed from: g */
    private static String f118837g = "";

    /* renamed from: h */
    private static C30873a f118838h;

    /* renamed from: a */
    public static C30873a m125895a() {
        if (f118838h == null) {
            synchronized (C30873a.class) {
                try {
                    if (f118838h == null) {
                        f118838h = new C30873a();
                    }
                } finally {
                }
            }
        }
        return f118838h;
    }

    /* renamed from: b */
    public String m125899b(String str) {
        String str2;
        try {
            return TextUtils.isEmpty(f118831a) ? str : new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f118831a.getBytes()));
        } catch (Exception unused) {
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败!");
            String str3 = null;
            if (TextUtils.isEmpty(f118835e)) {
                return null;
            }
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试");
            try {
                str2 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f118835e.getBytes()));
            } catch (Exception unused2) {
            }
            try {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试成功。");
                return str2;
            } catch (Exception unused3) {
                str3 = str2;
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试失败。换子进程备份key重试。");
                try {
                    String str4 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f118837g.getBytes()));
                    try {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试成功。");
                        return str4;
                    } catch (Throwable unused4) {
                        str3 = str4;
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试失败。");
                        return str3;
                    }
                } catch (Throwable unused5) {
                }
            }
        }
    }

    /* renamed from: c */
    private String m125896c(String str) {
        String string = "";
        try {
            String strSubstring = str.substring(1, 9);
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < strSubstring.length(); i11++) {
                char cCharAt = strSubstring.charAt(i11);
                if (!Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                } else if (Integer.parseInt(Character.toString(cCharAt)) == 0) {
                    sb2.append(0);
                } else {
                    sb2.append(10 - Integer.parseInt(Character.toString(cCharAt)));
                }
            }
            string = sb2.toString();
            return string + new StringBuilder(string).reverse().toString();
        } catch (Throwable unused) {
            return string;
        }
    }

    private C30873a() {
    }

    /* renamed from: a */
    public void m125898a(Context context) {
        try {
            if (TextUtils.isEmpty(f118831a)) {
                String multiProcessSP = UMUtils.getMultiProcessSP(context, f118833c);
                if (!TextUtils.isEmpty(multiProcessSP)) {
                    f118835e = m125896c(multiProcessSP);
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>>> primaryKey: " + f118835e);
                }
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f118836f, 0);
                if (sharedPreferences != null) {
                    f118837g = sharedPreferences.getString(f118833c, null);
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 子进程备份秘钥：主进程key: " + f118837g);
                }
                f118831a = m125896c(UMUtils.genId());
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>>> 正式秘钥：key: " + f118831a);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public String m125897a(String str) {
        try {
            return TextUtils.isEmpty(f118831a) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), f118831a.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }
}
