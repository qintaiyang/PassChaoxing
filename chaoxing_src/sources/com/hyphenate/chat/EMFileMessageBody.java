package com.hyphenate.chat;

import android.net.Uri;
import com.hyphenate.chat.adapter.message.EMAFileMessageBody;
import com.hyphenate.chat.adapter.message.EMAImageMessageBody;
import com.hyphenate.chat.adapter.message.EMAVideoMessageBody;
import com.hyphenate.chat.adapter.message.EMAVoiceMessageBody;
import com.hyphenate.util.EMFileHelper;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class EMFileMessageBody extends EMMessageBody {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMDownloadStatus {
        DOWNLOADING,
        SUCCESSED,
        FAILED,
        PENDING
    }

    public EMFileMessageBody(String str) {
        this(EMFileHelper.getInstance().formatInUri(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLocalUrl(String str) {
        ((EMAFileMessageBody) this.emaObject).setLocalPath(EMFileHelper.getInstance().formatInUriToString(str));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.chat.EMFileMessageBody$1 */
    public static /* synthetic */ class C280161 {

        /* renamed from: $SwitchMap$com$hyphenate$chat$adapter$message$EMAFileMessageBody$EMADownloadStatus */
        static final /* synthetic */ int[] f105496x9f8487ba;

        static {
            int[] iArr = new int[EMAFileMessageBody.EMADownloadStatus.values().length];
            f105496x9f8487ba = iArr;
            try {
                iArr[EMAFileMessageBody.EMADownloadStatus.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f105496x9f8487ba[EMAFileMessageBody.EMADownloadStatus.SUCCESSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f105496x9f8487ba[EMAFileMessageBody.EMADownloadStatus.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f105496x9f8487ba[EMAFileMessageBody.EMADownloadStatus.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public EMFileMessageBody(Uri uri) {
        this(uri, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String displayName() {
        return ((EMAFileMessageBody) this.emaObject).displayName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMDownloadStatus downloadStatus() {
        int i11 = C280161.f105496x9f8487ba[((EMAFileMessageBody) this.emaObject).downloadStatus().ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? EMDownloadStatus.SUCCESSED : EMDownloadStatus.PENDING : EMDownloadStatus.FAILED : EMDownloadStatus.SUCCESSED : EMDownloadStatus.DOWNLOADING;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getFileName() {
        return ((EMAFileMessageBody) this.emaObject).displayName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getRemoteUrl() {
        return ((EMAFileMessageBody) this.emaObject).getRemoteUrl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getSecret() {
        return ((EMAFileMessageBody) this.emaObject).getSecret();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDownloadStatus(EMDownloadStatus eMDownloadStatus) {
        ((EMAFileMessageBody) this.emaObject).setDownloadStatus(EMAFileMessageBody.EMADownloadStatus.valueOf(eMDownloadStatus.name()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setFileLength(long j11) {
        ((EMAFileMessageBody) this.emaObject).setFileLength(j11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setFileName(String str) {
        ((EMAFileMessageBody) this.emaObject).setDisplayName(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLocalUrl(Uri uri) {
        ((EMAFileMessageBody) this.emaObject).setLocalPath(EMFileHelper.getInstance().formatInUriToString(uri));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRemoteUrl(String str) {
        ((EMAFileMessageBody) this.emaObject).setRemotePath(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSecret(String str) {
        ((EMAFileMessageBody) this.emaObject).setSecretKey(str);
    }

    public EMFileMessageBody(String str, int i11) {
        this(Uri.fromFile(new File(str)), i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Uri getLocalUri() {
        return EMFileHelper.getInstance().formatOutUri(((EMAFileMessageBody) this.emaObject).getLocalUrl());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getLocalUrl() {
        return EMFileHelper.getInstance().formatOutLocalUrl(((EMAFileMessageBody) this.emaObject).getLocalUrl());
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.hyphenate.chat.adapter.message.EMAFileMessageBody] */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.hyphenate.chat.adapter.message.EMAImageMessageBody] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, com.hyphenate.chat.adapter.message.EMAVideoMessageBody] */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, com.hyphenate.chat.adapter.message.EMAVoiceMessageBody] */
    public EMFileMessageBody(Uri uri, int i11) {
        if (i11 == 1) {
            this.emaObject = new EMAImageMessageBody(uri, (Uri) null);
            setFileLength(EMFileHelper.getInstance().getFileLength(uri));
            return;
        }
        if (i11 == 2) {
            this.emaObject = new EMAVideoMessageBody(uri, (Uri) null);
            setFileLength(EMFileHelper.getInstance().getFileLength(uri));
        } else if (i11 == 4) {
            this.emaObject = new EMAVoiceMessageBody(uri, 0);
            setFileLength(EMFileHelper.getInstance().getFileLength(uri));
        } else {
            if (i11 != 5) {
                return;
            }
            this.emaObject = new EMAFileMessageBody(uri, i11);
            setFileLength(EMFileHelper.getInstance().getFileLength(uri));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMFileMessageBody(EMAFileMessageBody eMAFileMessageBody) {
        this.emaObject = eMAFileMessageBody;
    }
}
