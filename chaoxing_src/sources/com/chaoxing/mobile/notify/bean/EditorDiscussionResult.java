package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class EditorDiscussionResult implements Parcelable {
    public static final Parcelable.Creator<EditorDiscussionResult> CREATOR = new C19025a();
    public String detail;
    public List<String> images;
    public String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.EditorDiscussionResult$a */
    public class C19025a implements Parcelable.Creator<EditorDiscussionResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EditorDiscussionResult createFromParcel(Parcel source) {
            return new EditorDiscussionResult(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public EditorDiscussionResult[] newArray(int size) {
            return new EditorDiscussionResult[size];
        }
    }

    public EditorDiscussionResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EditorDiscussionResult(Parcel in2) {
        this.title = in2.readString();
        this.detail = in2.readString();
        this.images = in2.createStringArrayList();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.detail);
        dest.writeStringList(this.images);
    }
}
