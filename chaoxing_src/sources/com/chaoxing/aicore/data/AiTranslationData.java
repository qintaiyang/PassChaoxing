package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiTranslationData implements Parcelable {
    public static final Parcelable.Creator<AiTranslationData> CREATOR = new C5745a();
    private int def_checked;
    private String hint;
    private List<String> trans_from;
    private List<String> trans_to;
    private transient int fromPos = -1;
    private transient int toPos = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiTranslationData$a */
    public class C5745a implements Parcelable.Creator<AiTranslationData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiTranslationData createFromParcel(Parcel in2) {
            return new AiTranslationData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiTranslationData[] newArray(int size) {
            return new AiTranslationData[size];
        }
    }

    public AiTranslationData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDef_checked() {
        return this.def_checked;
    }

    public int getFromPos() {
        return this.fromPos;
    }

    public String getHint() {
        return this.hint;
    }

    public int getToPos() {
        return this.toPos;
    }

    public List<String> getTrans_from() {
        return this.trans_from;
    }

    public List<String> getTrans_to() {
        return this.trans_to;
    }

    public void setDef_checked(int def_checked) {
        this.def_checked = def_checked;
    }

    public void setFromPos(int fromPos) {
        this.fromPos = fromPos;
    }

    public void setHint(String hint) {
        this.hint = hint;
    }

    public void setToPos(int toPos) {
        this.toPos = toPos;
    }

    public void setTrans_from(List<String> trans_from) {
        this.trans_from = trans_from;
    }

    public void setTrans_to(List<String> trans_to) {
        this.trans_to = trans_to;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeStringList(this.trans_from);
        dest.writeStringList(this.trans_to);
        dest.writeString(this.hint);
        dest.writeInt(this.def_checked);
    }

    public AiTranslationData(Parcel in2) {
        this.trans_from = in2.createStringArrayList();
        this.trans_to = in2.createStringArrayList();
        this.hint = in2.readString();
        this.def_checked = in2.readInt();
    }
}
