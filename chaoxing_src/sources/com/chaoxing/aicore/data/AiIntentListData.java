package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.chat.p217ui.search.ChatSearchBean;
import java.util.List;
import p874q5.C39198a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiIntentListData implements Parcelable {
    public static final Parcelable.Creator<AiIntentListData> CREATOR = new C5728a();
    private String answer;
    private List<AiIntentData> data;
    private AiIntentExtra extra;
    private String type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiIntentListData$a */
    public class C5728a implements Parcelable.Creator<AiIntentListData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiIntentListData createFromParcel(Parcel in2) {
            return new AiIntentListData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiIntentListData[] newArray(int size) {
            return new AiIntentListData[size];
        }
    }

    public AiIntentListData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiIntentListData(Parcel in2) {
        this.answer = in2.readString();
        this.type = in2.readString();
        this.data = in2.createTypedArrayList(AiIntentData.CREATOR);
        this.extra = (AiIntentExtra) in2.readParcelable(AiIntentExtra.class.getClassLoader());
    }

    public String getAnswer() {
        return this.answer;
    }

    public List<AiIntentData> getData() {
        return this.data;
    }

    public AiIntentExtra getExtra() {
        return this.extra;
    }

    public String getTag() {
        return C39198a.f142503a.equals(this.type) ? "电话" : "100001".equals(this.type) ? ChatSearchBean.SOURCE_NAME_MESSAGE : "100002".equals(this.type) ? "通知" : "100003".equals(this.type) ? "站内信" : "";
    }

    public String getType() {
        return this.type;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public void setData(List<AiIntentData> data) {
        this.data = data;
    }

    public void setExtra(AiIntentExtra extra) {
        this.extra = extra;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.answer);
        dest.writeString(this.type);
        dest.writeTypedList(this.data);
        dest.writeParcelable(this.extra, flags);
    }
}
