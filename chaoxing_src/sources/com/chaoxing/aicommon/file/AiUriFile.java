package com.chaoxing.aicommon.file;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.DocumentsContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.documentfile.provider.DocumentFile;
import androidx.lifecycle.LiveData;
import com.chaoxing.aicommon.provider.columns.MediaColumns;
import com.hyphenate.util.PathUtil;
import com.umeng.socialize.common.SocializeConstants;
import java.io.File;
import java.util.List;
import p941s4.C39982d;
import p941s4.C39983e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiUriFile implements Parcelable {
    public static final Parcelable.Creator<AiUriFile> CREATOR = new C5645a();
    private final boolean isDirectory;
    private final boolean isFile;
    private final long lastModified;
    private final long length;
    private final String mimeType;
    private final String name;
    private final Uri uri;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.file.AiUriFile$a */
    public class C5645a implements Parcelable.Creator<AiUriFile> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiUriFile createFromParcel(Parcel in2) {
            return new AiUriFile(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiUriFile[] newArray(int size) {
            return new AiUriFile[size];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.file.AiUriFile$b */
    public interface InterfaceC5646b {
        /* renamed from: a */
        LiveData<AiUriFile> mo18750a(@NonNull Context context, @NonNull Uri uri);

        /* renamed from: b */
        LiveData<List<AiUriFile>> mo18751b(@NonNull Context context, @NonNull List<Uri> uriList);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.file.AiUriFile$c */
    public static class C5647c {

        /* renamed from: a */
        public Uri f16800a;

        /* renamed from: b */
        public String f16801b;

        /* renamed from: c */
        public long f16802c;

        /* renamed from: d */
        public long f16803d;

        /* renamed from: e */
        public String f16804e;

        /* renamed from: f */
        public boolean f16805f;

        /* renamed from: g */
        public boolean f16806g;

        public C5647c() {
        }

        public C5647c(@NonNull File file) {
            this.f16800a = Uri.fromFile(file);
            this.f16801b = file.getName();
            this.f16802c = file.lastModified();
            this.f16803d = file.length();
            this.f16804e = C39983e.m162612e(C39982d.m162593b(file));
            this.f16805f = file.isDirectory();
            this.f16806g = file.isFile();
        }

        /* renamed from: a */
        public AiUriFile m18752a() {
            return new AiUriFile(this, null);
        }

        /* renamed from: b */
        public C5647c m18753b(boolean isDirectory) {
            this.f16805f = isDirectory;
            return this;
        }

        /* renamed from: c */
        public C5647c m18754c(boolean isFile) {
            this.f16806g = isFile;
            return this;
        }

        /* renamed from: d */
        public C5647c m18755d(long lastModified) {
            this.f16802c = lastModified;
            return this;
        }

        /* renamed from: e */
        public C5647c m18756e(long length) {
            this.f16803d = length;
            return this;
        }

        /* renamed from: f */
        public C5647c m18757f(String mimeType) {
            this.f16804e = mimeType;
            return this;
        }

        /* renamed from: g */
        public C5647c m18758g(String name) {
            this.f16801b = name;
            return this;
        }

        /* renamed from: h */
        public C5647c m18759h(Uri uri) {
            this.f16800a = uri;
            return this;
        }

        public C5647c(@NonNull DocumentFile file) {
            this.f16800a = file.getUri();
            this.f16801b = file.getName();
            this.f16802c = file.lastModified();
            this.f16803d = file.length();
            this.f16804e = C39983e.m162612e(C39982d.m162594c(file.getName()));
            this.f16805f = file.isDirectory();
            this.f16806g = file.isFile();
        }

        public C5647c(@NonNull MediaColumns columns) {
            this.f16800a = columns.getUri();
            this.f16801b = columns.getDisplay_name();
            this.f16802c = columns.getDate_modified();
            this.f16803d = columns.getSize();
            this.f16804e = columns.getMime_type() != null ? columns.getMime_type() : C39983e.m162612e(columns.getDisplay_name());
            this.f16805f = false;
            this.f16806g = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.file.AiUriFile$d */
    public interface InterfaceC5648d {
        @Nullable
        /* renamed from: a */
        AiUriFile mo18760a(@NonNull Context context, @NonNull Uri uri);

        @NonNull
        /* renamed from: b */
        AiUriFile mo18761b(@NonNull File file);

        @NonNull
        /* renamed from: c */
        AiUriFile mo18762c(@NonNull DocumentFile file);

        @NonNull
        /* renamed from: d */
        InterfaceC5646b mo18763d();

        @NonNull
        /* renamed from: e */
        AiUriFile mo18764e(@NonNull MediaColumns columns);
    }

    public /* synthetic */ AiUriFile(C5647c c5647c, C5645a c5645a) {
        this(c5647c);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @RequiresApi(api = 24)
    public boolean isDocumentTreeUri() {
        return isDocumentTreeUri(this.uri);
    }

    public boolean isDocumentUri(@NonNull Context context) {
        return isDocumentUri(context, this.uri);
    }

    public boolean isFileUri() {
        return isFileUri(this.uri);
    }

    public boolean isMediaAudioUri() {
        return isMediaAudioUri(this.uri);
    }

    public boolean isMediaFileUri() {
        return isMediaFileUri(this.uri);
    }

    public boolean isMediaImageUri() {
        return isMediaImageUri(this.uri);
    }

    public boolean isMediaUri() {
        return isMediaUri(this.uri);
    }

    public boolean isMediaVideoUri() {
        return isMediaVideoUri(this.uri);
    }

    public boolean isResourceUri() {
        return isResourceUri(this.uri);
    }

    private AiUriFile(C5647c creator) {
        this.uri = creator.f16800a;
        this.name = creator.f16801b;
        this.lastModified = creator.f16802c;
        this.length = creator.f16803d;
        this.mimeType = creator.f16804e;
        this.isDirectory = creator.f16805f;
        this.isFile = creator.f16806g;
    }

    public static InterfaceC5648d factory() {
        return new C5650b();
    }

    @RequiresApi(api = 24)
    public static boolean isDocumentTreeUri(@NonNull Uri uri) {
        return DocumentsContract.isTreeUri(uri);
    }

    public static boolean isDocumentUri(@NonNull Context context, @NonNull Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri);
    }

    public static boolean isFileUri(@NonNull Uri uri) {
        return uri != null && "file".equals(uri.getScheme());
    }

    public static boolean isMediaAudioUri(@NonNull Uri uri) {
        return isMediaUri(uri) && uri.toString().indexOf("/audio/media/") > 0;
    }

    public static boolean isMediaFileUri(@NonNull Uri uri) {
        return isMediaUri(uri) && uri.toString().indexOf(PathUtil.filePathName) > 0;
    }

    public static boolean isMediaImageUri(@NonNull Uri uri) {
        return isMediaUri(uri) && uri.toString().indexOf("/images/media/") > 0;
    }

    public static boolean isMediaUri(@NonNull Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && SocializeConstants.KEY_PLATFORM.equals(uri.getAuthority());
    }

    public static boolean isMediaVideoUri(@NonNull Uri uri) {
        return isMediaUri(uri) && uri.toString().indexOf("/video/media/") > 0;
    }

    public static boolean isResourceUri(@NonNull Uri uri) {
        return uri != null && "android.resource".equals(uri.getScheme());
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getName() {
        return this.name;
    }

    public Uri getUri() {
        return this.uri;
    }

    public boolean isDirectory() {
        return this.isDirectory;
    }

    public boolean isFile() {
        return this.isFile;
    }

    public long lastModified() {
        return this.lastModified;
    }

    public long length() {
        return this.length;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.uri, i11);
        parcel.writeString(this.name);
        parcel.writeLong(this.lastModified);
        parcel.writeLong(this.length);
        parcel.writeString(this.mimeType);
        parcel.writeByte(this.isDirectory ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFile ? (byte) 1 : (byte) 0);
    }

    public AiUriFile(Parcel in2) {
        this.uri = (Uri) in2.readParcelable(Uri.class.getClassLoader());
        this.name = in2.readString();
        this.lastModified = in2.readLong();
        this.length = in2.readLong();
        this.mimeType = in2.readString();
        this.isDirectory = in2.readByte() != 0;
        this.isFile = in2.readByte() != 0;
    }
}
