package com.chaoxing.android.file;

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
import com.chaoxing.android.provider.columns.MediaColumns;
import com.hyphenate.util.PathUtil;
import com.umeng.socialize.common.SocializeConstants;
import java.io.File;
import java.util.List;
import p878q9.C39260c;
import p878q9.C39262e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UriFile implements Parcelable {
    public static final Parcelable.Creator<UriFile> CREATOR = new C6307a();
    private final boolean isDirectory;
    private final boolean isFile;
    private final long lastModified;
    private final long length;
    private final String mimeType;
    private final String name;
    private final Uri uri;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.file.UriFile$a */
    public class C6307a implements Parcelable.Creator<UriFile> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UriFile createFromParcel(Parcel in2) {
            return new UriFile(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UriFile[] newArray(int size) {
            return new UriFile[size];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.file.UriFile$b */
    public interface InterfaceC6308b {
        /* renamed from: a */
        LiveData<UriFile> mo22828a(@NonNull Context context, @NonNull Uri uri);

        /* renamed from: b */
        LiveData<List<UriFile>> mo22829b(@NonNull Context context, @NonNull List<Uri> uriList);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.file.UriFile$c */
    public static class C6309c {

        /* renamed from: a */
        public Uri f19419a;

        /* renamed from: b */
        public String f19420b;

        /* renamed from: c */
        public long f19421c;

        /* renamed from: d */
        public long f19422d;

        /* renamed from: e */
        public String f19423e;

        /* renamed from: f */
        public boolean f19424f;

        /* renamed from: g */
        public boolean f19425g;

        public C6309c() {
        }

        public C6309c(@NonNull File file) {
            this.f19419a = Uri.fromFile(file);
            this.f19420b = file.getName();
            this.f19421c = file.lastModified();
            this.f19422d = file.length();
            this.f19423e = C39262e.m159743e(C39260c.m159709b(file));
            this.f19424f = file.isDirectory();
            this.f19425g = file.isFile();
        }

        /* renamed from: a */
        public UriFile m22830a() {
            return new UriFile(this, null);
        }

        /* renamed from: b */
        public C6309c m22831b(boolean isDirectory) {
            this.f19424f = isDirectory;
            return this;
        }

        /* renamed from: c */
        public C6309c m22832c(boolean isFile) {
            this.f19425g = isFile;
            return this;
        }

        /* renamed from: d */
        public C6309c m22833d(long lastModified) {
            this.f19421c = lastModified;
            return this;
        }

        /* renamed from: e */
        public C6309c m22834e(long length) {
            this.f19422d = length;
            return this;
        }

        /* renamed from: f */
        public C6309c m22835f(String mimeType) {
            this.f19423e = mimeType;
            return this;
        }

        /* renamed from: g */
        public C6309c m22836g(String name) {
            this.f19420b = name;
            return this;
        }

        /* renamed from: h */
        public C6309c m22837h(Uri uri) {
            this.f19419a = uri;
            return this;
        }

        public C6309c(@NonNull DocumentFile file) {
            this.f19419a = file.getUri();
            this.f19420b = file.getName();
            this.f19421c = file.lastModified();
            this.f19422d = file.length();
            this.f19423e = C39262e.m159743e(C39260c.m159710c(file.getName()));
            this.f19424f = file.isDirectory();
            this.f19425g = file.isFile();
        }

        public C6309c(@NonNull MediaColumns columns) {
            this.f19419a = columns.getUri();
            this.f19420b = columns.getDisplay_name();
            this.f19421c = columns.getDate_modified();
            this.f19422d = columns.getSize();
            this.f19423e = columns.getMime_type() != null ? columns.getMime_type() : C39262e.m159743e(columns.getDisplay_name());
            this.f19424f = false;
            this.f19425g = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.file.UriFile$d */
    public interface InterfaceC6310d {
        @Nullable
        /* renamed from: a */
        UriFile mo22838a(@NonNull Context context, @NonNull Uri uri);

        @NonNull
        /* renamed from: b */
        UriFile mo22839b(@NonNull File file);

        @NonNull
        /* renamed from: c */
        UriFile mo22840c(@NonNull DocumentFile file);

        @NonNull
        /* renamed from: d */
        InterfaceC6308b mo22841d();

        @NonNull
        /* renamed from: e */
        UriFile mo22842e(@NonNull MediaColumns columns);
    }

    public /* synthetic */ UriFile(C6309c c6309c, C6307a c6307a) {
        this(c6309c);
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

    private UriFile(C6309c creator) {
        this.uri = creator.f19419a;
        this.name = creator.f19420b;
        this.lastModified = creator.f19421c;
        this.length = creator.f19422d;
        this.mimeType = creator.f19423e;
        this.isDirectory = creator.f19424f;
        this.isFile = creator.f19425g;
    }

    public static InterfaceC6310d factory() {
        return new C6312b();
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

    public UriFile(Parcel in2) {
        this.uri = (Uri) in2.readParcelable(Uri.class.getClassLoader());
        this.name = in2.readString();
        this.lastModified = in2.readLong();
        this.length = in2.readLong();
        this.mimeType = in2.readString();
        this.isDirectory = in2.readByte() != 0;
        this.isFile = in2.readByte() != 0;
    }
}
