package com.chaoxing.aicommon.file;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.documentfile.provider.DocumentFile;
import com.chaoxing.aicommon.file.AiUriFile;
import com.chaoxing.aicommon.provider.columns.MediaColumns;
import java.io.File;
import p1038w4.C41127j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.file.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5650b implements AiUriFile.InterfaceC5648d {
    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5648d
    @NonNull
    /* renamed from: b */
    public AiUriFile mo18761b(@NonNull File file) {
        return new AiUriFile.C5647c(file).m18752a();
    }

    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5648d
    @NonNull
    /* renamed from: c */
    public AiUriFile mo18762c(@NonNull DocumentFile file) {
        return new AiUriFile.C5647c(file).m18752a();
    }

    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5648d
    @NonNull
    /* renamed from: d */
    public AiUriFile.InterfaceC5646b mo18763d() {
        return new C5649a();
    }

    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5648d
    @NonNull
    /* renamed from: e */
    public AiUriFile mo18764e(@NonNull MediaColumns columns) {
        return new AiUriFile.C5647c(columns).m18752a();
    }

    @Nullable
    /* renamed from: f */
    public static AiUriFile m18767f(@NonNull Context context, @NonNull Uri uri) {
        MediaColumns mediaColumnsM166286B;
        DocumentFile documentFileFromSingleUri;
        if (AiUriFile.isFileUri(uri)) {
            return new AiUriFile.C5647c(new File(uri.getPath())).m18752a();
        }
        if (DocumentFile.isDocumentUri(context, uri)) {
            if (Build.VERSION.SDK_INT >= 24 && DocumentsContract.isTreeUri(uri)) {
                DocumentFile documentFileFromTreeUri = DocumentFile.fromTreeUri(context, uri);
                if (documentFileFromTreeUri != null) {
                    return new AiUriFile.C5647c(documentFileFromTreeUri).m18752a();
                }
                return null;
            }
            if (DocumentFile.isDocumentUri(context, uri) && (documentFileFromSingleUri = DocumentFile.fromSingleUri(context, uri)) != null) {
                return new AiUriFile.C5647c(documentFileFromSingleUri).m18752a();
            }
            return null;
        }
        if (AiUriFile.isMediaUri(uri) && (mediaColumnsM166286B = C41127j.m166286B(context, uri, MediaColumns.SIMPLE_PROJECTION)) != null) {
            return new AiUriFile.C5647c(mediaColumnsM166286B).m18752a();
        }
        return null;
    }

    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5648d
    @Nullable
    /* renamed from: a */
    public AiUriFile mo18760a(@NonNull Context context, @NonNull Uri uri) {
        return m18767f(context, uri);
    }
}
