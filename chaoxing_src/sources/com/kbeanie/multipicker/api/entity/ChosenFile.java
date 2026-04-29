package com.kbeanie.multipicker.api.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ChosenFile implements Parcelable {
    public static final Parcelable.Creator<ChosenFile> CREATOR = new C28193a();
    private static final String STRING_FORMAT = "Type: %s, QueryUri: %s, Original Path: %s, MimeType: %s, Size: %s";
    private Date createdAt;
    private String directoryType;
    private String displayName;
    private String extension;

    /* renamed from: id */
    private long f106122id;
    private String mimeType;
    private String originalPath;
    private String queryUri;
    private int requestId;
    private long size;
    private boolean success;
    private String tempFile;
    private String type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.kbeanie.multipicker.api.entity.ChosenFile$a */
    public static class C28193a implements Parcelable.Creator<ChosenFile> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChosenFile createFromParcel(Parcel parcel) {
            return new ChosenFile(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChosenFile[] newArray(int i11) {
            return new ChosenFile[i11];
        }
    }

    public ChosenFile() {
        this.tempFile = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private String getIdString() {
        return this.queryUri + Constants.COLON_SEPARATOR + this.originalPath + Constants.COLON_SEPARATOR + this.mimeType + Constants.COLON_SEPARATOR + this.size;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ChosenFile) {
            return ((ChosenFile) obj).getIdString().equals(getIdString());
        }
        return false;
    }

    public Date getCreatedAt() {
        return this.createdAt;
    }

    public String getDirectoryType() {
        return this.directoryType;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getExtension() {
        return this.extension;
    }

    public String getFileExtensionFromMimeType() {
        String str = this.mimeType;
        if (str == null) {
            return "";
        }
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length < 2 || strArrSplit[1].equals("*")) {
            return "";
        }
        return C3734b.f7400h + strArrSplit[1];
    }

    public String getHumanReadableSize(boolean z11) {
        int i11 = z11 ? 1000 : 1024;
        long j11 = this.size;
        if (j11 < i11) {
            return this.size + " B";
        }
        double d11 = i11;
        int iLog = (int) (Math.log(j11) / Math.log(d11));
        StringBuilder sb2 = new StringBuilder();
        sb2.append((z11 ? "kMGTPE" : "KMGTPE").charAt(iLog - 1));
        sb2.append("");
        return String.format(Locale.ENGLISH, "%.1f %sB", Double.valueOf(this.size / Math.pow(d11, iLog)), sb2.toString());
    }

    public long getId() {
        return this.f106122id;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getOriginalPath() {
        return this.originalPath;
    }

    public String getQueryUri() {
        return this.queryUri;
    }

    public int getRequestId() {
        return this.requestId;
    }

    public long getSize() {
        return this.size;
    }

    public String getTempFile() {
        return this.tempFile;
    }

    public String getType() {
        return this.type;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public void setCreatedAt(Date date) {
        this.createdAt = date;
    }

    public void setDirectoryType(String str) {
        this.directoryType = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setExtension(String str) {
        this.extension = str;
    }

    public void setId(long j11) {
        this.f106122id = j11;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }

    public void setOriginalPath(String str) {
        this.originalPath = str;
    }

    public void setQueryUri(String str) {
        this.queryUri = str;
    }

    public void setRequestId(int i11) {
        this.requestId = i11;
    }

    public void setSize(long j11) {
        this.size = j11;
    }

    public void setSuccess(boolean z11) {
        this.success = z11;
    }

    public void setTempFile(String str) {
        this.tempFile = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return String.format(STRING_FORMAT, this.type, this.queryUri, this.originalPath, this.mimeType, getHumanReadableSize(false));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.f106122id);
        parcel.writeString(this.queryUri);
        parcel.writeString(this.originalPath);
        parcel.writeString(this.mimeType);
        parcel.writeLong(this.size);
        parcel.writeString(this.extension);
        parcel.writeLong(this.createdAt.getTime());
        parcel.writeString(this.type);
        parcel.writeString(this.displayName);
        parcel.writeInt(this.success ? 1 : 0);
        parcel.writeString(this.directoryType);
        parcel.writeInt(this.requestId);
        parcel.writeString(this.tempFile);
    }

    public ChosenFile(Parcel parcel) {
        this.tempFile = "";
        this.f106122id = parcel.readLong();
        this.queryUri = parcel.readString();
        this.originalPath = parcel.readString();
        this.mimeType = parcel.readString();
        this.size = parcel.readLong();
        this.extension = parcel.readString();
        this.createdAt = new Date(parcel.readLong());
        this.type = parcel.readString();
        this.displayName = parcel.readString();
        this.success = parcel.readByte() != 0;
        this.directoryType = parcel.readString();
        this.requestId = parcel.readInt();
        this.tempFile = parcel.readString();
    }

    public String getFileExtensionFromMimeTypeWithoutDot() {
        return getFileExtensionFromMimeType().replace(C3734b.f7400h, "");
    }

    public String getHumanReadableDuration(long j11) {
        Locale locale = Locale.getDefault();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(locale, "%02d:%02d:%02d", Long.valueOf(timeUnit.toHours(j11)), Long.valueOf(timeUnit.toMinutes(j11) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(j11))), Long.valueOf(timeUnit.toSeconds(j11) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j11))));
    }

    public int hashCode() {
        return getIdString().hashCode();
    }
}
