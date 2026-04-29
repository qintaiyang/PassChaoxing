package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.webapp.ToolInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TaskItem implements Parcelable {
    public static final Parcelable.Creator<TaskItem> CREATOR = new C12298a();
    private int icon;
    private ToolInfo info;
    private String title;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        ITEM_LABEL_1,
        ITEM_LABEL_MORE,
        ITEM_LABEL_2,
        ITEM_TASK,
        ITEM_COMMON_PANEL
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.TaskItem$a */
    public class C12298a implements Parcelable.Creator<TaskItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TaskItem createFromParcel(Parcel source) {
            return new TaskItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TaskItem[] newArray(int size) {
            return new TaskItem[size];
        }
    }

    public TaskItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TaskItem(String title, int type, int icon) {
        this.title = title;
        this.type = type;
        this.icon = icon;
    }

    public int getIcon() {
        return this.icon;
    }

    public ToolInfo getInfo() {
        return this.info;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public void setIcon(int icon) {
        this.icon = icon;
    }

    public void setInfo(ToolInfo info) {
        this.info = info;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeInt(this.type);
        dest.writeInt(this.icon);
        dest.writeParcelable(this.info, flags);
    }

    public TaskItem(String title, int type, ToolInfo toolInfo) {
        this.title = title;
        this.type = type;
        this.info = toolInfo;
    }

    public TaskItem(Parcel in2) {
        this.title = in2.readString();
        this.type = in2.readInt();
        this.icon = in2.readInt();
        this.info = (ToolInfo) in2.readParcelable(ToolInfo.class.getClassLoader());
    }
}
