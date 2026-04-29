package com.chaoxing.android.cxfile;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.documentfile.provider.DocumentFile;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.cxfile.mediastore.Media;
import com.chaoxing.mobile.C19747o;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p650i9.C33906l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxfile.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6239c {
    @Nullable
    /* renamed from: a */
    public static Bitmap.CompressFormat m22558a(String str) {
        String strM22559b;
        if (str == null || (strM22559b = m22559b(str)) == null) {
            return null;
        }
        if (strM22559b.equalsIgnoreCase(C19747o.f72588d) || strM22559b.equalsIgnoreCase(".jpeg")) {
            return Bitmap.CompressFormat.JPEG;
        }
        if (strM22559b.equalsIgnoreCase(".png")) {
            return Bitmap.CompressFormat.PNG;
        }
        if (strM22559b.equalsIgnoreCase(".webp")) {
            return Build.VERSION.SDK_INT >= 30 ? Bitmap.CompressFormat.WEBP_LOSSLESS : Bitmap.CompressFormat.WEBP;
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public static String m22559b(String str) {
        int iLastIndexOf;
        if (str == null || (iLastIndexOf = str.lastIndexOf(46)) == -1) {
            return null;
        }
        return str.substring(iLastIndexOf);
    }

    /* renamed from: e */
    public static String m22562e(@NonNull String str) {
        String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
        if (str.charAt(0) != '.') {
            str = C3734b.f7400h + str;
        }
        return str2 + str;
    }

    /* renamed from: f */
    public static String m22563f(@NonNull Bitmap.CompressFormat compressFormat) {
        if (compressFormat == Bitmap.CompressFormat.JPEG) {
            return m22564g(C19747o.f72588d);
        }
        if (compressFormat == Bitmap.CompressFormat.PNG) {
            return m22564g(".png");
        }
        if (compressFormat == Bitmap.CompressFormat.WEBP) {
            return m22564g(".webp");
        }
        if (Build.VERSION.SDK_INT >= 30 && (compressFormat == Bitmap.CompressFormat.WEBP_LOSSY || compressFormat == Bitmap.CompressFormat.WEBP_LOSSLESS)) {
            return m22564g(".webp");
        }
        throw new IllegalArgumentException("不支持的format: " + compressFormat.name());
    }

    /* renamed from: g */
    public static String m22564g(@NonNull String str) {
        String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
        if (str.charAt(0) != '.') {
            str = C3734b.f7400h + str;
        }
        return "IMG_" + str2 + str;
    }

    /* renamed from: h */
    public static String m22565h(@NonNull String str) {
        String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
        if (str.charAt(0) != '.') {
            str = C3734b.f7400h + str;
        }
        return "VID_" + str2 + str;
    }

    /* renamed from: c */
    public static String m22560c(@NonNull Context context, @NonNull Uri uri) {
        DocumentFile documentFileFromSingleUri;
        if (C6289h.m22764f(uri)) {
            String path = uri.getPath();
            if (path == null) {
                return null;
            }
            return new File(path).getName();
        }
        if (C6289h.m22766h(uri)) {
            Media mediaExecute = C33906l.m136994h(context).m137000f(uri).execute();
            if (mediaExecute == null) {
                return null;
            }
            return mediaExecute.getDisplayName();
        }
        if (!C6289h.m22761c(context, uri) || (documentFileFromSingleUri = DocumentFile.fromSingleUri(context, uri)) == null) {
            return null;
        }
        return documentFileFromSingleUri.getName();
    }

    @Nullable
    /* renamed from: d */
    public static String m22561d(@NonNull Context context, @NonNull Uri uri) {
        DocumentFile documentFileFromSingleUri;
        String name;
        if (C6289h.m22764f(uri)) {
            String path = uri.getPath();
            if (path != null) {
                name = new File(path).getName();
            } else {
                name = null;
            }
            if (name == null) {
                return null;
            }
            return MimeTypes.m22555c(name);
        }
        if (C6289h.m22766h(uri)) {
            Media mediaExecute = C33906l.m136994h(context).m137000f(uri).execute();
            if (mediaExecute != null) {
                String mimeType = mediaExecute.getMimeType();
                if (mimeType == null) {
                    if (mediaExecute.getDisplayName() == null) {
                        return null;
                    }
                    return MimeTypes.m22555c(mediaExecute.getDisplayName());
                }
                return mimeType;
            }
        } else if (C6289h.m22761c(context, uri) && (documentFileFromSingleUri = DocumentFile.fromSingleUri(context, uri)) != null) {
            String type = documentFileFromSingleUri.getType();
            if (type == null) {
                if (documentFileFromSingleUri.getName() == null) {
                    return null;
                }
                return MimeTypes.m22555c(documentFileFromSingleUri.getName());
            }
            return type;
        }
        return null;
    }
}
