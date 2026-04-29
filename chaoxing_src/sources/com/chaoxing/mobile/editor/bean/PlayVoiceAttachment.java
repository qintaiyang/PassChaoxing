package com.chaoxing.mobile.editor.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PlayVoiceAttachment implements Parcelable {
    public static final Parcelable.Creator<PlayVoiceAttachment> CREATOR = new C12149a();
    private Attachment attachment;
    private ArrayList<Integer> times;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.bean.PlayVoiceAttachment$a */
    public class C12149a implements Parcelable.Creator<PlayVoiceAttachment> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlayVoiceAttachment createFromParcel(Parcel in2) {
            return new PlayVoiceAttachment(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlayVoiceAttachment[] newArray(int size) {
            return new PlayVoiceAttachment[size];
        }
    }

    public PlayVoiceAttachment() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PlayVoiceAttachment(Parcel in2) {
        this.attachment = (Attachment) in2.readParcelable(Attachment.class.getClassLoader());
        this.times = in2.readArrayList(Integer.class.getClassLoader());
    }

    public Attachment getAttachment() {
        return this.attachment;
    }

    public ArrayList<Integer> getTimes() {
        return this.times;
    }

    public void setAttachment(Attachment attachment) {
        this.attachment = attachment;
    }

    public void setTimes(ArrayList<Integer> times) {
        this.times = times;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.attachment, flags);
        dest.writeList(this.times);
    }
}
