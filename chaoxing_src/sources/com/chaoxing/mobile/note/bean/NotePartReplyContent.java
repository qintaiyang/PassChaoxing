package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NotePartReplyContent implements Parcelable {
    public static final Parcelable.Creator<NotePartReplyContent> CREATOR = new C17314a();
    private String content;

    /* renamed from: id */
    private String f61854id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.NotePartReplyContent$a */
    public class C17314a implements Parcelable.Creator<NotePartReplyContent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NotePartReplyContent createFromParcel(Parcel in2) {
            return new NotePartReplyContent(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NotePartReplyContent[] newArray(int size) {
            return new NotePartReplyContent[size];
        }
    }

    public NotePartReplyContent(Parcel in2) {
        this.f61854id = in2.readString();
        this.content = in2.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return Objects.equals(this.f61854id, ((NotePartReplyContent) o11).f61854id);
    }

    public String getContent() {
        return this.content;
    }

    public String getId() {
        return this.f61854id;
    }

    public int hashCode() {
        return Objects.hash(this.f61854id);
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setId(String id2) {
        this.f61854id = id2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f61854id);
        dest.writeString(this.content);
    }

    public NotePartReplyContent(String id2, String content) {
        this.f61854id = id2;
        this.content = content;
    }

    public NotePartReplyContent() {
    }
}
