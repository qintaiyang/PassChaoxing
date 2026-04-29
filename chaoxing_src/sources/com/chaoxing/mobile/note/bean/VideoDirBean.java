package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoDirBean implements Parcelable, Comparable<VideoDirBean> {
    public static final Parcelable.Creator<VideoDirBean> CREATOR = new C17325a();
    private File dir;
    private long lastUpdateTime;
    private List<VideoFileBean> videoList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.VideoDirBean$a */
    public class C17325a implements Parcelable.Creator<VideoDirBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoDirBean createFromParcel(Parcel source) {
            return new VideoDirBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoDirBean[] newArray(int size) {
            return new VideoDirBean[size];
        }
    }

    public VideoDirBean(File dir) {
        this.videoList = new ArrayList();
        this.dir = dir;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private static void initLastUpdateTime(VideoDirBean videoDirBean) {
        if (videoDirBean.lastUpdateTime == 0) {
            Collections.sort(videoDirBean.getVideoList());
            videoDirBean.setLastUpdateTime(videoDirBean.getVideoList().get(0).getLastUpdateTime());
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull VideoDirBean o11) {
        initLastUpdateTime(this);
        initLastUpdateTime(o11);
        long j11 = this.lastUpdateTime;
        long j12 = o11.lastUpdateTime;
        if (j11 == j12) {
            return 0;
        }
        return j11 > j12 ? -1 : 1;
    }

    public File getDir() {
        return this.dir;
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public List<VideoFileBean> getVideoList() {
        return this.videoList;
    }

    public void setDir(File dir) {
        this.dir = dir;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public void setVideoList(List<VideoFileBean> videoList) {
        this.videoList = videoList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeSerializable(this.dir);
        dest.writeLong(this.lastUpdateTime);
        dest.writeList(this.videoList);
    }

    public VideoDirBean() {
        this.videoList = new ArrayList();
    }

    public VideoDirBean(Parcel in2) {
        this.videoList = new ArrayList();
        this.dir = (File) in2.readSerializable();
        this.lastUpdateTime = in2.readLong();
        ArrayList arrayList = new ArrayList();
        this.videoList = arrayList;
        in2.readList(arrayList, VideoFileBean.class.getClassLoader());
    }
}
