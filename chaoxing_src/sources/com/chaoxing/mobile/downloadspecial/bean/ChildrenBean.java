package com.chaoxing.mobile.downloadspecial.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ChildrenBean implements Parcelable {
    public static final Parcelable.Creator<ChildrenBean> CREATOR = new C12076a();
    private String chapterUrl;
    private List<ChildrenBean> children;
    private long createTime;
    private String downUrl;

    /* renamed from: id */
    private int f41583id;
    private boolean isDownload;
    private boolean isTitle;
    private String label;
    private int layer;
    private String name;
    private long packSize;
    private int parentnodeid;
    private int position;
    private DownloadTask task;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.bean.ChildrenBean$a */
    public class C12076a implements Parcelable.Creator<ChildrenBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChildrenBean createFromParcel(Parcel source) {
            return new ChildrenBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChildrenBean[] newArray(int size) {
            return new ChildrenBean[size];
        }
    }

    public ChildrenBean(String chapterUrl) {
        this.isDownload = false;
        this.chapterUrl = chapterUrl;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getChapterUrl() {
        return this.chapterUrl;
    }

    public List<ChildrenBean> getChildren() {
        return this.children;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getDownUrl() {
        return this.downUrl;
    }

    public int getId() {
        return this.f41583id;
    }

    public String getLabel() {
        return this.label;
    }

    public int getLayer() {
        return this.layer;
    }

    public String getName() {
        return this.name;
    }

    public long getPackSize() {
        return this.packSize;
    }

    public int getParentnodeid() {
        return this.parentnodeid;
    }

    public int getPosition() {
        return this.position;
    }

    public DownloadTask getTask() {
        return this.task;
    }

    public boolean isDownload() {
        return this.isDownload;
    }

    public boolean isTitle() {
        return this.isTitle;
    }

    public void setChapterUrl(String chapterUrl) {
        this.chapterUrl = chapterUrl;
    }

    public void setChildren(List<ChildrenBean> children) {
        this.children = children;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setDownUrl(String downUrl) {
        this.downUrl = downUrl;
    }

    public void setDownload(boolean download) {
        this.isDownload = download;
    }

    public void setId(int id2) {
        this.f41583id = id2;
    }

    public void setIsTitle(boolean title) {
        this.isTitle = title;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setLayer(int layer) {
        this.layer = layer;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPackSize(long packSize) {
        this.packSize = packSize;
    }

    public void setParentnodeid(int parentnodeid) {
        this.parentnodeid = parentnodeid;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setTask(DownloadTask task) {
        this.task = task;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.createTime);
        parcel.writeInt(this.f41583id);
        parcel.writeString(this.label);
        parcel.writeInt(this.layer);
        parcel.writeString(this.name);
        parcel.writeInt(this.parentnodeid);
        parcel.writeString(this.downUrl);
        parcel.writeTypedList(this.children);
        parcel.writeByte(this.isDownload ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.packSize);
        parcel.writeParcelable(this.task, i11);
        parcel.writeInt(this.position);
        parcel.writeByte(this.isTitle ? (byte) 1 : (byte) 0);
        parcel.writeString(this.chapterUrl);
    }

    public ChildrenBean() {
        this.isDownload = false;
    }

    public ChildrenBean(Parcel in2) {
        this.isDownload = false;
        this.createTime = in2.readLong();
        this.f41583id = in2.readInt();
        this.label = in2.readString();
        this.layer = in2.readInt();
        this.name = in2.readString();
        this.parentnodeid = in2.readInt();
        this.downUrl = in2.readString();
        this.children = in2.createTypedArrayList(CREATOR);
        this.isDownload = in2.readByte() != 0;
        this.packSize = in2.readLong();
        this.task = (DownloadTask) in2.readParcelable(DownloadTask.class.getClassLoader());
        this.position = in2.readInt();
        this.isTitle = in2.readByte() != 0;
        this.chapterUrl = in2.readString();
    }
}
