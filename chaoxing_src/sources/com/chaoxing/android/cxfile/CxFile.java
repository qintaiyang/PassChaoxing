package com.chaoxing.android.cxfile;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.documentfile.provider.DocumentFile;
import com.chaoxing.android.cxfile.mediastore.Media;
import java.io.File;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CxFile implements Parcelable {
    public static final Parcelable.Creator<CxFile> CREATOR = new C6228a();
    private final boolean isDirectory;
    private final long lastModified;
    private final long length;
    private final String mimeType;
    private final String name;
    private final Uri uri;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.CxFile$a */
    public class C6228a implements Parcelable.Creator<CxFile> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CxFile createFromParcel(Parcel parcel) {
            return new CxFile(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CxFile[] newArray(int i11) {
            return new CxFile[i11];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.CxFile$b */
    public static class C6229b {

        /* renamed from: a */
        public final Uri f19175a;

        /* renamed from: b */
        public String f19176b;

        /* renamed from: c */
        public long f19177c;

        /* renamed from: d */
        public long f19178d;

        /* renamed from: e */
        public boolean f19179e;

        /* renamed from: f */
        public String f19180f;

        /* renamed from: g */
        public CxFile m22547g() {
            return new CxFile(this, null);
        }

        /* renamed from: h */
        public C6229b m22548h(boolean z11) {
            this.f19179e = z11;
            return this;
        }

        /* renamed from: i */
        public C6229b m22549i(long j11) {
            this.f19177c = j11;
            return this;
        }

        /* renamed from: j */
        public C6229b m22550j(long j11) {
            this.f19178d = j11;
            return this;
        }

        /* renamed from: k */
        public C6229b m22551k(String str) {
            this.f19180f = str;
            return this;
        }

        /* renamed from: l */
        public C6229b m22552l(String str) {
            this.f19176b = str;
            return this;
        }

        public C6229b(@NonNull Uri uri) {
            this.f19175a = uri;
        }
    }

    public /* synthetic */ CxFile(C6229b c6229b, C6228a c6228a) {
        this(c6229b);
    }

    public static CxFile fromFile(@NonNull File file) {
        return new C6229b(Uri.fromFile(file)).m22552l(file.getName()).m22549i(file.lastModified()).m22550j(file.length()).m22548h(file.isDirectory()).m22551k(MimeTypes.m22555c(file.getName())).m22547g();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            CxFile cxFile = (CxFile) obj;
            if (this.lastModified == cxFile.lastModified && this.length == cxFile.length && this.isDirectory == cxFile.isDirectory && Objects.equals(this.uri, cxFile.uri) && Objects.equals(this.name, cxFile.name) && Objects.equals(this.mimeType, cxFile.mimeType)) {
                return true;
            }
        }
        return false;
    }

    private CxFile(C6229b c6229b) {
        this.uri = c6229b.f19175a;
        this.name = c6229b.f19176b;
        this.lastModified = c6229b.f19177c;
        this.length = c6229b.f19178d;
        this.isDirectory = c6229b.f19179e;
        this.mimeType = c6229b.f19180f;
    }

    public static C6288g factory(@NonNull Context context, @NonNull Uri uri) {
        return new C6288g(context, uri);
    }

    public static CxFile fromMedia(@NonNull Media media) {
        return new C6229b(media.toUri()).m22552l(media.getDisplayName()).m22549i(media.getDateModified()).m22550j(media.getSize()).m22548h(false).m22551k(media.getMimeType()).m22547g();
    }

    public int hashCode() {
        return Objects.hash(this.uri, this.name, Long.valueOf(this.lastModified), Long.valueOf(this.length), Boolean.valueOf(this.isDirectory), this.mimeType);
    }

    public boolean isDirectory() {
        return this.isDirectory;
    }

    public long lastModified() {
        return this.lastModified;
    }

    public long length() {
        return this.length;
    }

    public String mimeType() {
        return this.mimeType;
    }

    public String name() {
        return this.name;
    }

    public Uri uri() {
        return this.uri;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.uri, i11);
        parcel.writeString(this.name);
        parcel.writeLong(this.lastModified);
        parcel.writeLong(this.length);
        parcel.writeByte(this.isDirectory ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mimeType);
    }

    public static CxFile fromFile(@NonNull DocumentFile documentFile) {
        return new C6229b(documentFile.getUri()).m22552l(documentFile.getName()).m22549i(documentFile.lastModified()).m22550j(documentFile.length()).m22548h(documentFile.isDirectory()).m22551k(documentFile.getType()).m22547g();
    }

    public CxFile(Parcel parcel) {
        this.uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.name = parcel.readString();
        this.lastModified = parcel.readLong();
        this.length = parcel.readLong();
        this.isDirectory = parcel.readByte() != 0;
        this.mimeType = parcel.readString();
    }
}
