package com.chaoxing.aicore.persistent.guide;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiGuideCategory implements Parcelable {
    public static final Parcelable.Creator<AiGuideCategory> CREATOR = new C5773a();
    private String channelId;
    private transient boolean isSelected;
    private String itemType;
    private String selectIcon;
    private String title;
    private String unSelectIcon;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.guide.AiGuideCategory$a */
    public class C5773a implements Parcelable.Creator<AiGuideCategory> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiGuideCategory createFromParcel(Parcel in2) {
            return new AiGuideCategory(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiGuideCategory[] newArray(int size) {
            return new AiGuideCategory[size];
        }
    }

    public AiGuideCategory() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiGuideCategory(Parcel in2) {
        this.channelId = in2.readString();
        this.title = in2.readString();
        this.selectIcon = in2.readString();
        this.unSelectIcon = in2.readString();
        this.itemType = in2.readString();
        this.url = in2.readString();
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getItemType() {
        return this.itemType;
    }

    public String getSelectIcon() {
        return this.selectIcon;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUnSelectIcon() {
        return this.unSelectIcon;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setChannelId(String id2) {
        this.channelId = id2;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public void setSelectIcon(String selectIcon) {
        this.selectIcon = selectIcon;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUnSelectIcon(String unSelectIcon) {
        this.unSelectIcon = unSelectIcon;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.channelId);
        dest.writeString(this.title);
        dest.writeString(this.selectIcon);
        dest.writeString(this.unSelectIcon);
        dest.writeString(this.itemType);
        dest.writeString(this.url);
    }
}
