package com.chaoxing.libhtmleditor.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EditingItemStatus implements Parcelable {
    public static final Parcelable.Creator<EditingItemStatus> CREATOR = new C7667a();
    private boolean bold;
    private int fontsize;
    private boolean hasRedo;
    private boolean hasUndo;
    private boolean isHighlight;
    private boolean italic;
    private int justifyType;
    private int orderedListType;
    private boolean strikeThrough;
    private int textcolor;
    private int titleSize;
    private boolean underline;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.bean.EditingItemStatus$a */
    public class C7667a implements Parcelable.Creator<EditingItemStatus> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EditingItemStatus createFromParcel(Parcel parcel) {
            return new EditingItemStatus(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public EditingItemStatus[] newArray(int i11) {
            return new EditingItemStatus[i11];
        }
    }

    public EditingItemStatus() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EditingItemStatus(Parcel parcel) {
        this.bold = parcel.readByte() != 0;
        this.italic = parcel.readByte() != 0;
        this.strikeThrough = parcel.readByte() != 0;
        this.underline = parcel.readByte() != 0;
        this.orderedListType = parcel.readInt();
        this.justifyType = parcel.readInt();
        this.isHighlight = parcel.readByte() != 0;
        this.textcolor = parcel.readInt();
        this.fontsize = parcel.readInt();
        this.titleSize = parcel.readInt();
        this.hasRedo = parcel.readByte() != 0;
        this.hasUndo = parcel.readByte() != 0;
    }

    public int getFontsize() {
        return this.fontsize;
    }

    public int getJustifyType() {
        return this.justifyType;
    }

    public int getOrderedListType() {
        return this.orderedListType;
    }

    public int getTextcolor() {
        return this.textcolor;
    }

    public int getTitleSize() {
        return this.titleSize;
    }

    public boolean isBold() {
        return this.bold;
    }

    public boolean isHasRedo() {
        return this.hasRedo;
    }

    public boolean isHasUndo() {
        return this.hasUndo;
    }

    public boolean isHighlight() {
        return this.isHighlight;
    }

    public boolean isItalic() {
        return this.italic;
    }

    public boolean isStrikeThrough() {
        return this.strikeThrough;
    }

    public boolean isUnderline() {
        return this.underline;
    }

    public void setBold(boolean z11) {
        this.bold = z11;
    }

    public void setFontsize(int i11) {
        this.fontsize = i11;
    }

    public void setHasRedo(boolean z11) {
        this.hasRedo = z11;
    }

    public void setHasUndo(boolean z11) {
        this.hasUndo = z11;
    }

    public void setHighlight(boolean z11) {
        this.isHighlight = z11;
    }

    public void setItalic(boolean z11) {
        this.italic = z11;
    }

    public void setJustifyType(int i11) {
        this.justifyType = i11;
    }

    public void setOrderedListType(int i11) {
        this.orderedListType = i11;
    }

    public void setStrikeThrough(boolean z11) {
        this.strikeThrough = z11;
    }

    public void setTextcolor(int i11) {
        this.textcolor = i11;
    }

    public void setTitleSize(int i11) {
        this.titleSize = i11;
    }

    public void setUnderline(boolean z11) {
        this.underline = z11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.bold ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.italic ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.strikeThrough ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.underline ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.orderedListType);
        parcel.writeInt(this.justifyType);
        parcel.writeByte(this.isHighlight ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.textcolor);
        parcel.writeInt(this.fontsize);
        parcel.writeInt(this.titleSize);
        parcel.writeByte(this.hasRedo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasUndo ? (byte) 1 : (byte) 0);
    }

    public static EditingItemStatus createFromJsValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            EditingItemStatus editingItemStatus = new EditingItemStatus();
            editingItemStatus.setBold(jSONObject.optBoolean("bold"));
            editingItemStatus.setItalic(jSONObject.optBoolean("italic"));
            editingItemStatus.setUnderline(jSONObject.optBoolean("underline"));
            editingItemStatus.setStrikeThrough(jSONObject.optBoolean("strikeThrough"));
            editingItemStatus.setTextcolor(jSONObject.optInt("textcolor"));
            editingItemStatus.setFontsize(jSONObject.optInt("fontsize"));
            editingItemStatus.setTitleSize(jSONObject.optInt("title"));
            editingItemStatus.setHighlight(jSONObject.optBoolean("backgroundcolor"));
            editingItemStatus.setHasRedo(jSONObject.optBoolean("hasRedo"));
            editingItemStatus.setHasUndo(jSONObject.optBoolean("hasUndo"));
            if (jSONObject.optBoolean("justifyLeft")) {
                editingItemStatus.setJustifyType(0);
            } else if (jSONObject.optBoolean("justifyCenter")) {
                editingItemStatus.setJustifyType(1);
            } else if (jSONObject.optBoolean("justifyRight")) {
                editingItemStatus.setJustifyType(2);
            }
            if (jSONObject.optBoolean("orderedList")) {
                editingItemStatus.setOrderedListType(1);
                return editingItemStatus;
            }
            if (jSONObject.optBoolean("unorderedList")) {
                editingItemStatus.setOrderedListType(2);
            }
            return editingItemStatus;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
