package com.chaoxing.android.file;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.documentfile.provider.DocumentFile;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.provider.columns.MediaColumns;
import java.io.File;
import p620ha.C33617e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.file.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6312b implements UriFile.InterfaceC6310d {
    @Override // com.chaoxing.android.file.UriFile.InterfaceC6310d
    @NonNull
    /* renamed from: b */
    public UriFile mo22839b(@NonNull File file) {
        return new UriFile.C6309c(file).m22830a();
    }

    @Override // com.chaoxing.android.file.UriFile.InterfaceC6310d
    @NonNull
    /* renamed from: c */
    public UriFile mo22840c(@NonNull DocumentFile file) {
        return new UriFile.C6309c(file).m22830a();
    }

    @Override // com.chaoxing.android.file.UriFile.InterfaceC6310d
    @NonNull
    /* renamed from: d */
    public UriFile.InterfaceC6308b mo22841d() {
        return new C6311a();
    }

    @Override // com.chaoxing.android.file.UriFile.InterfaceC6310d
    @NonNull
    /* renamed from: e */
    public UriFile mo22842e(@NonNull MediaColumns columns) {
        return new UriFile.C6309c(columns).m22830a();
    }

    @Nullable
    /* renamed from: f */
    public static UriFile m22845f(@NonNull Context context, @NonNull Uri uri) {
        MediaColumns mediaColumnsM135928w;
        DocumentFile documentFileFromSingleUri;
        if (UriFile.isFileUri(uri)) {
            return new UriFile.C6309c(new File(uri.getPath())).m22830a();
        }
        if (DocumentFile.isDocumentUri(context, uri)) {
            if (Build.VERSION.SDK_INT >= 24 && DocumentsContract.isTreeUri(uri)) {
                DocumentFile documentFileFromTreeUri = DocumentFile.fromTreeUri(context, uri);
                if (documentFileFromTreeUri != null) {
                    return new UriFile.C6309c(documentFileFromTreeUri).m22830a();
                }
                return null;
            }
            if (DocumentFile.isDocumentUri(context, uri) && (documentFileFromSingleUri = DocumentFile.fromSingleUri(context, uri)) != null) {
                return new UriFile.C6309c(documentFileFromSingleUri).m22830a();
            }
            return null;
        }
        if (UriFile.isMediaUri(uri) && (mediaColumnsM135928w = C33617e.m135928w(context, uri, MediaColumns.SIMPLE_PROJECTION)) != null) {
            return new UriFile.C6309c(mediaColumnsM135928w).m22830a();
        }
        return null;
    }

    @Override // com.chaoxing.android.file.UriFile.InterfaceC6310d
    @Nullable
    /* renamed from: a */
    public UriFile mo22838a(@NonNull Context context, @NonNull Uri uri) {
        return m22845f(context, uri);
    }
}
