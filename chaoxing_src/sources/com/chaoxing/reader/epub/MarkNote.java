package com.chaoxing.reader.epub;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MarkNote implements Parcelable {
    public static final Parcelable.Creator<MarkNote> CREATOR = new C23605a();
    private String content;

    /* renamed from: id */
    private String f87838id;
    private String markId;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.MarkNote$a */
    public class C23605a implements Parcelable.Creator<MarkNote> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MarkNote createFromParcel(Parcel in2) {
            return new MarkNote(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MarkNote[] newArray(int size) {
            return new MarkNote[size];
        }
    }

    public MarkNote() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MarkNote(Parcel in2) {
        this.markId = in2.readString();
        this.f87838id = in2.readString();
        this.title = in2.readString();
        this.content = in2.readString();
    }

    public String getContent() {
        return this.content;
    }

    public String getId() {
        return this.f87838id;
    }

    public String getMarkId() {
        return this.markId;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setId(String id2) {
        this.f87838id = id2;
    }

    public void setMarkId(String markId) {
        this.markId = markId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.markId);
        dest.writeString(this.f87838id);
        dest.writeString(this.title);
        dest.writeString(this.content);
    }
}
