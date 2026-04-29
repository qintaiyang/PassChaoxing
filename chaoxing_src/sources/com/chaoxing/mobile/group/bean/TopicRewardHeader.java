package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.TopicBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicRewardHeader implements Parcelable {
    public static final Parcelable.Creator<TopicRewardHeader> CREATOR = new C13727a();
    private TopicBody topicBody;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.TopicRewardHeader$a */
    public class C13727a implements Parcelable.Creator<TopicRewardHeader> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicRewardHeader createFromParcel(Parcel in2) {
            return new TopicRewardHeader(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicRewardHeader[] newArray(int size) {
            return new TopicRewardHeader[size];
        }
    }

    public TopicRewardHeader() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicRewardHeader(Parcel in2) {
    }

    public TopicBody getTopicBody() {
        return this.topicBody;
    }

    public void setTopicBody(TopicBody topicBody) {
        this.topicBody = topicBody;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
    }
}
