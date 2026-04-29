package com.chaoxing.android.cxfile;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.hyphenate.util.PathUtil;
import com.umeng.socialize.common.SocializeConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxfile.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6289h {
    /* renamed from: f */
    public static boolean m22764f(@NonNull Uri uri) {
        return "file".equals(uri.getScheme());
    }

    /* renamed from: h */
    public static boolean m22766h(@NonNull Uri uri) {
        return "content".equals(uri.getScheme()) && SocializeConstants.KEY_PLATFORM.equals(uri.getAuthority());
    }

    /* renamed from: i */
    public static boolean m22767i(@NonNull Uri uri) {
        return "android.resource".equals(uri.getScheme());
    }

    /* renamed from: a */
    public static boolean m22759a(@NonNull Uri uri) {
        if (m22766h(uri) && uri.getPath() != null && uri.getPath().contains("/audio/media/")) {
            return true;
        }
        return false;
    }

    @RequiresApi(api = 24)
    /* renamed from: b */
    public static boolean m22760b(@NonNull Uri uri) {
        return DocumentsContract.isTreeUri(uri);
    }

    /* renamed from: c */
    public static boolean m22761c(@NonNull Context context, @NonNull Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri);
    }

    @RequiresApi(api = 29)
    /* renamed from: d */
    public static boolean m22762d(@NonNull Uri uri) {
        if (m22766h(uri) && uri.getPath() != null && uri.getPath().contains("/downloads/")) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m22763e(@NonNull Uri uri) {
        if (m22766h(uri) && uri.getPath() != null && uri.getPath().contains(PathUtil.filePathName)) {
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m22765g(@NonNull Uri uri) {
        if (m22766h(uri) && uri.getPath() != null && uri.getPath().contains("/images/media/")) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public static boolean m22768j(@NonNull Uri uri) {
        if (m22766h(uri) && uri.getPath() != null && uri.getPath().contains("/video/media/")) {
            return true;
        }
        return false;
    }
}
