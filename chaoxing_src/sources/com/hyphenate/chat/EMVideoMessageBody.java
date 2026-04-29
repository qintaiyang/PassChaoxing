package com.hyphenate.chat;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.hyphenate.chat.EMFileMessageBody;
import com.hyphenate.chat.adapter.message.EMAFileMessageBody;
import com.hyphenate.chat.adapter.message.EMAVideoMessageBody;
import com.hyphenate.util.EMFileHelper;
import com.hyphenate.util.EMLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMVideoMessageBody extends EMFileMessageBody implements Parcelable {
    public static final Parcelable.Creator<EMVideoMessageBody> CREATOR = new Parcelable.Creator<EMVideoMessageBody>() { // from class: com.hyphenate.chat.EMVideoMessageBody.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMVideoMessageBody createFromParcel(Parcel parcel) {
            return new EMVideoMessageBody(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMVideoMessageBody[] newArray(int i11) {
            return new EMVideoMessageBody[i11];
        }
    };
    private static final String TAG = "EMVideoMessageBody";

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLocalThumb(String str) {
        ((EMAVideoMessageBody) this.emaObject).setThumbnailLocalPath(EMFileHelper.getInstance().formatInUriToString(str));
        ((EMAVideoMessageBody) this.emaObject).setThumbnailFileLength(EMFileHelper.getInstance().getFileLength(str));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.chat.EMVideoMessageBody$2 */
    public static /* synthetic */ class C281132 {

        /* renamed from: $SwitchMap$com$hyphenate$chat$adapter$message$EMAFileMessageBody$EMADownloadStatus */
        static final /* synthetic */ int[] f105499x9f8487ba;

        static {
            int[] iArr = new int[EMAFileMessageBody.EMADownloadStatus.values().length];
            f105499x9f8487ba = iArr;
            try {
                iArr[EMAFileMessageBody.EMADownloadStatus.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f105499x9f8487ba[EMAFileMessageBody.EMADownloadStatus.SUCCESSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f105499x9f8487ba[EMAFileMessageBody.EMADownloadStatus.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f105499x9f8487ba[EMAFileMessageBody.EMADownloadStatus.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public EMVideoMessageBody() {
        super("", 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getDuration() {
        return ((EMAVideoMessageBody) this.emaObject).duration();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getThumbnailHeight() {
        return ((EMAVideoMessageBody) this.emaObject).height();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getThumbnailSecret() {
        return ((EMAVideoMessageBody) this.emaObject).thumbnailSecretKey();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getThumbnailUrl() {
        return ((EMAVideoMessageBody) this.emaObject).thumbnailRemotePath();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getThumbnailWidth() {
        return ((EMAVideoMessageBody) this.emaObject).width();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long getVideoFileLength() {
        return ((EMAVideoMessageBody) this.emaObject).fileLength();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setThumbnailDownloadStatus(EMFileMessageBody.EMDownloadStatus eMDownloadStatus) {
        ((EMAVideoMessageBody) this.emaObject).setThumbnailDownloadStatus(EMAFileMessageBody.EMADownloadStatus.valueOf(eMDownloadStatus.name()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setThumbnailSecret(String str) {
        ((EMAVideoMessageBody) this.emaObject).setThumbnailSecretKey(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setThumbnailSize(int i11, int i12) {
        ((EMAVideoMessageBody) this.emaObject).setSize(i11, i12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setThumbnailUrl(String str) {
        ((EMAVideoMessageBody) this.emaObject).setThumbnailRemotePath(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setVideoFileLength(long j11) {
        ((EMAVideoMessageBody) this.emaObject).setFileLength(j11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMFileMessageBody.EMDownloadStatus thumbnailDownloadStatus() {
        int i11 = C281132.f105499x9f8487ba[((EMAVideoMessageBody) this.emaObject).thumbnailDownloadStatus().ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? EMFileMessageBody.EMDownloadStatus.SUCCESSED : EMFileMessageBody.EMDownloadStatus.PENDING : EMFileMessageBody.EMDownloadStatus.FAILED : EMFileMessageBody.EMDownloadStatus.SUCCESSED : EMFileMessageBody.EMDownloadStatus.DOWNLOADING;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        return "video: " + ((EMAVideoMessageBody) this.emaObject).displayName() + ", localUrl: " + ((EMAVideoMessageBody) this.emaObject).getLocalUrl() + ", remoteUrl: " + ((EMAVideoMessageBody) this.emaObject).getRemoteUrl() + ", thumbnailUrl: " + ((EMAVideoMessageBody) this.emaObject).thumbnailLocalPath() + ", length: " + ((EMAVideoMessageBody) this.emaObject).fileLength();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(((EMAVideoMessageBody) this.emaObject).displayName());
        parcel.writeString(((EMAVideoMessageBody) this.emaObject).getLocalUrl());
        parcel.writeString(((EMAVideoMessageBody) this.emaObject).getRemoteUrl());
        parcel.writeString(((EMAVideoMessageBody) this.emaObject).thumbnailLocalPath());
        parcel.writeString(((EMAVideoMessageBody) this.emaObject).thumbnailLocalPath());
        parcel.writeInt(((EMAVideoMessageBody) this.emaObject).duration());
        parcel.writeLong(((EMAVideoMessageBody) this.emaObject).fileLength());
        parcel.writeInt(((EMAVideoMessageBody) this.emaObject).width());
        parcel.writeInt(((EMAVideoMessageBody) this.emaObject).height());
        parcel.writeLong(((EMAVideoMessageBody) this.emaObject).thumbnailFileLength());
    }

    public EMVideoMessageBody(EMAVideoMessageBody eMAVideoMessageBody) {
        super(eMAVideoMessageBody);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getLocalThumb() {
        return EMFileHelper.getInstance().formatOutLocalUrl(((EMAVideoMessageBody) this.emaObject).thumbnailLocalPath());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Uri getLocalThumbUri() {
        return EMFileHelper.getInstance().formatOutUri(((EMAVideoMessageBody) this.emaObject).thumbnailLocalPath());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLocalThumb(Uri uri) {
        ((EMAVideoMessageBody) this.emaObject).setThumbnailLocalPath(EMFileHelper.getInstance().formatInUriToString(uri));
        ((EMAVideoMessageBody) this.emaObject).setThumbnailFileLength(EMFileHelper.getInstance().getFileLength(uri));
    }

    public EMVideoMessageBody(String str, String str2, int i11, long j11) {
        this(EMFileHelper.getInstance().formatInUri(str), EMFileHelper.getInstance().formatInUri(str2), i11, j11);
        EMLog.m113210d(EMClient.TAG, "EMVideoMessageBody thumbPath = " + str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMVideoMessageBody(Uri uri, Uri uri2, int i11, long j11) {
        super(uri, 2);
        ((EMAVideoMessageBody) this.emaObject).setThumbnailLocalPath(EMFileHelper.getInstance().formatInUriToString(uri2));
        ((EMAVideoMessageBody) this.emaObject).setDuration(i11);
        ((EMAVideoMessageBody) this.emaObject).setDisplayName(EMFileHelper.getInstance().getFilename(uri));
        ((EMAVideoMessageBody) this.emaObject).setFileLength(j11);
        ((EMAVideoMessageBody) this.emaObject).setThumbnailFileLength(EMFileHelper.getInstance().getFileLength(uri2));
        EMLog.m113210d("videomsg", "create video, message body for:" + uri + " filename = " + EMFileHelper.getInstance().getFilename(uri));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("EMVideoMessageBody thumbPath = ");
        sb2.append(uri2);
        EMLog.m113210d(EMClient.TAG, sb2.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMVideoMessageBody(String str, String str2, String str3, int i11) {
        super(str, 2);
        ((EMAVideoMessageBody) this.emaObject).setThumbnailLocalPath(str3);
        ((EMAVideoMessageBody) this.emaObject).setLocalPath(str);
        ((EMAVideoMessageBody) this.emaObject).setRemotePath(str2);
        ((EMAVideoMessageBody) this.emaObject).setThumbnailRemotePath(str3);
        ((EMAVideoMessageBody) this.emaObject).setFileLength(i11);
        ((EMAVideoMessageBody) this.emaObject).setThumbnailFileLength(EMFileHelper.getInstance().getFileLength(str3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private EMVideoMessageBody(Parcel parcel) {
        super("", 2);
        ((EMAVideoMessageBody) this.emaObject).setDisplayName(parcel.readString());
        ((EMAVideoMessageBody) this.emaObject).setLocalPath(parcel.readString());
        ((EMAVideoMessageBody) this.emaObject).setRemotePath(parcel.readString());
        ((EMAVideoMessageBody) this.emaObject).setThumbnailRemotePath(parcel.readString());
        ((EMAVideoMessageBody) this.emaObject).setThumbnailLocalPath(parcel.readString());
        ((EMAVideoMessageBody) this.emaObject).setDuration(parcel.readInt());
        ((EMAVideoMessageBody) this.emaObject).setFileLength(parcel.readLong());
        ((EMAVideoMessageBody) this.emaObject).setSize(parcel.readInt(), parcel.readInt());
        ((EMAVideoMessageBody) this.emaObject).setThumbnailFileLength(parcel.readLong());
    }
}
