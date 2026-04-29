package com.chaoxing.mobile.attention.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SelfAction extends GroupAction {
    public static final Parcelable.Creator<SelfAction> CREATOR = new C8478a();
    private Note note;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.model.SelfAction$a */
    public class C8478a implements Parcelable.Creator<SelfAction> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SelfAction createFromParcel(Parcel source) {
            return new SelfAction(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SelfAction[] newArray(int size) {
            return new SelfAction[size];
        }
    }

    public Note getNote() {
        return this.note;
    }

    public int getType() {
        return this.type;
    }

    public void setNote(Note note) {
        this.note = note;
    }

    public void setType(int type) {
        this.type = type;
    }

    public SelfAction(Parcel source) {
        super(source);
        this.note = (Note) source.readParcelable(Note.class.getClassLoader());
        this.type = source.readInt();
    }

    @Override // com.chaoxing.mobile.attention.model.GroupAction, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeParcelable(this.note, flags);
        dest.writeInt(this.type);
    }
}
