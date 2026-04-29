package com.chaoxing.mobile.note.bean;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoFileBean extends File implements Serializable {
    private long lastUpdateTime;
    private long videoLength;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    public int compareTo(File pathname) {
        long jLastModified;
        if (this.lastUpdateTime == 0) {
            this.lastUpdateTime = lastModified();
        }
        if (pathname instanceof VideoFileBean) {
            VideoFileBean videoFileBean = (VideoFileBean) pathname;
            if (videoFileBean.lastUpdateTime == 0) {
                videoFileBean.lastUpdateTime = videoFileBean.lastModified();
            }
            jLastModified = videoFileBean.lastUpdateTime;
        } else {
            jLastModified = pathname.lastModified();
        }
        long j11 = this.lastUpdateTime;
        if (j11 == jLastModified) {
            return 0;
        }
        return j11 > jLastModified ? -1 : 1;
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public long getVideoLength() {
        return this.videoLength;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public void setVideoLength(long videoLength) {
        this.videoLength = videoLength;
    }

    public VideoFileBean(@NonNull String pathname) {
        super(pathname);
    }
}
