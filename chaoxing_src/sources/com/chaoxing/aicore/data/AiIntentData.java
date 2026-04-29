package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.chat.p217ui.search.ChatSearchBean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiIntentData implements Parcelable {
    public static final Parcelable.Creator<AiIntentData> CREATOR = new C5726a();
    private String answer;
    private int dataType;
    private String extraData;
    private String logoUrl;
    private String subtitle;
    private String title;
    private String type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DataType {
        CONTACTPERSONINFO,
        MULTIPLEUNITSINFO,
        CONTACTSDEPARTMENTINFO,
        GROUP
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiIntentData$a */
    public class C5726a implements Parcelable.Creator<AiIntentData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiIntentData createFromParcel(Parcel in2) {
            return new AiIntentData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiIntentData[] newArray(int size) {
            return new AiIntentData[size];
        }
    }

    public AiIntentData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiIntentData(Parcel in2) {
        this.answer = in2.readString();
        this.logoUrl = in2.readString();
        this.title = in2.readString();
        this.subtitle = in2.readString();
        this.type = in2.readString();
        this.dataType = in2.readInt();
        this.extraData = in2.readString();
    }

    public String getAnswer() {
        return this.answer;
    }

    public int getDataType() {
        return this.dataType;
    }

    public String getExtraData() {
        return this.extraData;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getTag() {
        return "100001".equals(this.type) ? ChatSearchBean.SOURCE_NAME_MESSAGE : "";
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public void setDataType(int dataType) {
        this.dataType = dataType;
    }

    public void setExtraData(String extraData) {
        this.extraData = extraData;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.answer);
        dest.writeString(this.logoUrl);
        dest.writeString(this.title);
        dest.writeString(this.subtitle);
        dest.writeString(this.type);
        dest.writeInt(this.dataType);
        dest.writeString(this.extraData);
    }
}
