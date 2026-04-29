package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class JieLongBean implements Parcelable {
    public static final Parcelable.Creator<JieLongBean> CREATOR = new C8586a();
    private String description;
    private String dragonPreviewUrl;
    private int endNum;
    private String example;
    private List<Items> items;
    private String messageDragonId;
    private int startNum;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Items implements Parcelable {
        public static final Parcelable.Creator<Items> CREATOR = new C8585a();
        private String content;
        private int index;
        private String messageDragonItemId;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.bean.JieLongBean$Items$a */
        public class C8585a implements Parcelable.Creator<Items> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Items createFromParcel(Parcel in2) {
                return new Items(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Items[] newArray(int size) {
                return new Items[size];
            }
        }

        public Items() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Items(Parcel in2) {
            this.content = in2.readString();
            this.messageDragonItemId = in2.readString();
            this.index = in2.readInt();
        }

        public String getContent() {
            return this.content;
        }

        public int getIndex() {
            return this.index;
        }

        public String getMessageDragonItemId() {
            return this.messageDragonItemId;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public void setIndex(int index) {
            this.index = index;
        }

        public void setMessageDragonItemId(String messageDragonItemId) {
            this.messageDragonItemId = messageDragonItemId;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.content);
            dest.writeString(this.messageDragonItemId);
            dest.writeInt(this.index);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.JieLongBean$a */
    public class C8586a implements Parcelable.Creator<JieLongBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JieLongBean createFromParcel(Parcel in2) {
            return new JieLongBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public JieLongBean[] newArray(int size) {
            return new JieLongBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDragonPreviewUrl() {
        return this.dragonPreviewUrl;
    }

    public int getEndNum() {
        return this.endNum;
    }

    public String getExample() {
        return this.example;
    }

    public List<Items> getItems() {
        return this.items;
    }

    public String getMessageDragonId() {
        return this.messageDragonId;
    }

    public int getStartNum() {
        return this.startNum;
    }

    public String getTitle() {
        return this.title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDragonPreviewUrl(String dragonPreviewUrl) {
        this.dragonPreviewUrl = dragonPreviewUrl;
    }

    public void setEndNum(int endNum) {
        this.endNum = endNum;
    }

    public void setExample(String example) {
        this.example = example;
    }

    public void setItems(List<Items> items) {
        this.items = items;
    }

    public void setMessageDragonId(String messageDragonId) {
        this.messageDragonId = messageDragonId;
    }

    public void setStartNum(int startNum) {
        this.startNum = startNum;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.messageDragonId);
        dest.writeString(this.dragonPreviewUrl);
        dest.writeString(this.description);
        dest.writeString(this.example);
        dest.writeInt(this.startNum);
        dest.writeInt(this.endNum);
        dest.writeTypedList(this.items);
    }

    public JieLongBean(Parcel in2) {
        this.title = in2.readString();
        this.messageDragonId = in2.readString();
        this.dragonPreviewUrl = in2.readString();
        this.description = in2.readString();
        this.example = in2.readString();
        this.startNum = in2.readInt();
        this.endNum = in2.readInt();
        this.items = in2.createTypedArrayList(Items.CREATOR);
    }
}
