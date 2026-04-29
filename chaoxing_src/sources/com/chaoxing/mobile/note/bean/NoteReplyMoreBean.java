package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.TopicReply;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteReplyMoreBean implements Parcelable {
    public static final Parcelable.Creator<NoteReplyMoreBean> CREATOR = new C17316a();
    private TopicReply topicReply;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.NoteReplyMoreBean$a */
    public class C17316a implements Parcelable.Creator<NoteReplyMoreBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteReplyMoreBean createFromParcel(Parcel in2) {
            return new NoteReplyMoreBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteReplyMoreBean[] newArray(int size) {
            return new NoteReplyMoreBean[size];
        }
    }

    public NoteReplyMoreBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoteReplyMoreBean(Parcel in2) {
        this.topicReply = (TopicReply) in2.readParcelable(TopicReply.class.getClassLoader());
    }

    public TopicReply getTopicReply() {
        return this.topicReply;
    }

    public void setTopicReply(TopicReply topicReply) {
        this.topicReply = topicReply;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.topicReply, flags);
    }
}
