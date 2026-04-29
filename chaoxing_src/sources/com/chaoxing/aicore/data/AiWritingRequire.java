package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiWritingRequire implements Parcelable {
    public static final Parcelable.Creator<AiWritingRequire> CREATOR = new C5746a();
    private int def_checked;
    private String name;
    private List<String> options;
    private transient int selectedPos = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiWritingRequire$a */
    public class C5746a implements Parcelable.Creator<AiWritingRequire> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiWritingRequire createFromParcel(Parcel in2) {
            return new AiWritingRequire(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiWritingRequire[] newArray(int size) {
            return new AiWritingRequire[size];
        }
    }

    public AiWritingRequire() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDef_checked() {
        return this.def_checked;
    }

    public String getName() {
        return this.name;
    }

    public List<String> getOptions() {
        return this.options;
    }

    public int getSelectedPos() {
        return this.selectedPos;
    }

    public void setDef_checked(int def_checked) {
        this.def_checked = def_checked;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOptions(List<String> options) {
        this.options = options;
    }

    public void setSelectedPos(int selectedPos) {
        this.selectedPos = selectedPos;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeInt(this.def_checked);
        dest.writeStringList(this.options);
    }

    public AiWritingRequire(Parcel in2) {
        this.name = in2.readString();
        this.def_checked = in2.readInt();
        this.options = in2.createStringArrayList();
    }
}
