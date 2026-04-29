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
import p382w4.C7687j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.file.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5124b implements AiUriFile.InterfaceC5122d {
    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5122d
    @NonNull
    /* renamed from: b */
    public AiUriFile mo15491b(@NonNull File file) {
        return new AiUriFile.C5121c(file).m15482a();
    }

    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5122d
    @NonNull
    /* renamed from: c */
    public AiUriFile mo15492c(@NonNull DocumentFile file) {
        return new AiUriFile.C5121c(file).m15482a();
    }

    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5122d
    @NonNull
    /* renamed from: d */
    public AiUriFile.InterfaceC5120b mo15493d() {
        return new C5123a();
    }

    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5122d
    @NonNull
    /* renamed from: e */
    public AiUriFile mo15494e(@NonNull MediaColumns columns) {
        return new AiUriFile.C5121c(columns).m15482a();
    }

    @Nullable
    /* renamed from: f */
    public static AiUriFile m15497f(@NonNull Context context, @NonNull Uri uri) {
        MediaColumns mediaColumnsM25143B;
        DocumentFile documentFileFromSingleUri;
        if (AiUriFile.isFileUri(uri)) {
            return new AiUriFile.C5121c(new File(uri.getPath())).m15482a();
        }
        if (DocumentFile.isDocumentUri(context, uri)) {
            if (Build.VERSION.SDK_INT >= 24 && DocumentsContract.isTreeUri(uri)) {
                DocumentFile documentFileFromTreeUri = DocumentFile.fromTreeUri(context, uri);
                if (documentFileFromTreeUri != null) {
                    return new AiUriFile.C5121c(documentFileFromTreeUri).m15482a();
                }
                return null;
            }
            if (DocumentFile.isDocumentUri(context, uri) && (documentFileFromSingleUri = DocumentFile.fromSingleUri(context, uri)) != null) {
                return new AiUriFile.C5121c(documentFileFromSingleUri).m15482a();
            }
            return null;
        }
        if (AiUriFile.isMediaUri(uri) && (mediaColumnsM25143B = C7687j.m25143B(context, uri, MediaColumns.SIMPLE_PROJECTION)) != null) {
            return new AiUriFile.C5121c(mediaColumnsM25143B).m15482a();
        }
        return null;
    }

    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5122d
    @Nullable
    /* renamed from: a */
    public AiUriFile mo15490a(@NonNull Context context, @NonNull Uri uri) {
        return m15497f(context, uri);
    }
}
