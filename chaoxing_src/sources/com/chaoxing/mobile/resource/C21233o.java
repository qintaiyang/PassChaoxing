package com.chaoxing.mobile.resource;

import android.net.Uri;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.webapp.C23296s;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21233o {
    /* renamed from: a */
    public static String m83840a(String url) {
        if (url == null || url.contains("cxs_toolbar")) {
            return null;
        }
        try {
            if (url.contains("?")) {
                String encodedQuery = Uri.parse(url).getEncodedQuery();
                if (!C33960f.m137137m(encodedQuery)) {
                    return url.replaceFirst("\\?", "?cxs_toolbar=1");
                }
                return url.replace(encodedQuery, encodedQuery + "&cxs_toolbar=1");
            }
            if (!url.contains(C23296s.f85914c)) {
                return url + "?cxs_toolbar=1";
            }
            int iIndexOf = url.indexOf("#");
            return url.substring(0, iIndexOf) + "?cxs_toolbar=1" + url.substring(iIndexOf);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m83841b(Attachment attachment, String url) {
        if (attachment == null || attachment.getAttachmentType() != 3) {
            return null;
        }
        return m83840a(url);
    }

    /* renamed from: c */
    public static String m83842c(ResWeb resWeb) {
        if (resWeb == null || !"300000001".equals(resWeb.get_source_())) {
            return null;
        }
        return m83840a(resWeb.getResUrl());
    }

    /* renamed from: d */
    public static String m83843d(String subjectUrl) {
        return m83840a(subjectUrl);
    }
}
