package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.TopicReplyOrder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteReplyOrder extends TopicReplyOrder {
    public static final Parcelable.Creator<NoteReplyOrder> CREATOR = new C17294a();
    private String cid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.NoteReplyOrder$a */
    public class C17294a implements Parcelable.Creator<NoteReplyOrder> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoteReplyOrder createFromParcel(Parcel source) {
            return new NoteReplyOrder(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoteReplyOrder[] newArray(int size) {
            return new NoteReplyOrder[size];
        }
    }

    public NoteReplyOrder() {
    }

    public NoteReplyOrder(Parcel source) {
        super(source);
        this.cid = source.readString();
    }

    public String getCid() {
        return this.cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    @Override // com.chaoxing.mobile.group.TopicReplyOrder, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flag) {
        super.writeToParcel(dest, flag);
        dest.writeString(this.cid);
    }
}
