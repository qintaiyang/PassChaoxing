package com.chaoxing.study.contacts;

import android.text.TextUtils;
import com.chaoxing.study.account.AccountManager;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24136a {

    /* renamed from: c */
    public static C24136a f90738c;

    /* renamed from: a */
    public String f90739a = "https://contactsyd.chaoxing.com?url=%s&error=%s&puid=%s";

    /* renamed from: b */
    public String f90740b = "https://contactsyd.chaoxing.com?table=%s&id=%s&error=%s&puid=%s";

    /* renamed from: d */
    public static C24136a m98221d() {
        if (f90738c == null) {
            f90738c = new C24136a();
        }
        return f90738c;
    }

    /* renamed from: c */
    public String m98224c(String method, String cata, String message) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method);
        sb2.append("::");
        sb2.append(cata);
        sb2.append("::");
        if (!TextUtils.isEmpty(message) && message.length() > 500) {
            message = message.substring(0, 500);
        }
        sb2.append(message);
        return sb2.toString();
    }

    /* renamed from: a */
    public void m98222a(String table, String userId, String errorCode) throws UnsupportedEncodingException {
        String strEncode;
        try {
            if (!TextUtils.isEmpty(errorCode)) {
                strEncode = URLEncoder.encode(errorCode, "utf-8");
            } else {
                strEncode = "";
            }
            C33627c.m135959g(String.format(this.f90740b, table, userId, strEncode, AccountManager.m97946E().m97969F().getPuid()));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m98223b(String url, String errorCode) throws UnsupportedEncodingException {
        String strEncode;
        try {
            if (!TextUtils.isEmpty(errorCode)) {
                strEncode = URLEncoder.encode(errorCode, "utf-8");
            } else {
                strEncode = "";
            }
            C33627c.m135959g(String.format(this.f90739a, url, strEncode, AccountManager.m97946E().m97969F().getPuid()));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
