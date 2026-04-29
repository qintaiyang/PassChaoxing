package com.chaoxing.reader.p262db;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "Preference")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Preference implements Parcelable {
    public static final Parcelable.Creator<Preference> CREATOR = new C23527a();
    private int brightness;
    private String fontId_EN;
    private String fontId_ZH;
    private int pageStyle;
    private int style;
    private int textLevel;

    @NonNull
    @PrimaryKey
    private String userId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.db.Preference$a */
    public class C23527a implements Parcelable.Creator<Preference> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Preference createFromParcel(Parcel in2) {
            return new Preference(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Preference[] newArray(int size) {
            return new Preference[size];
        }
    }

    public Preference() {
        this.pageStyle = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getBrightness() {
        return this.brightness;
    }

    public String getFontId_EN() {
        return this.fontId_EN;
    }

    public String getFontId_ZH() {
        return this.fontId_ZH;
    }

    public int getPageStyle() {
        return this.pageStyle;
    }

    public int getStyle() {
        return this.style;
    }

    public int getTextLevel() {
        return this.textLevel;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
    }

    public void setFontId_EN(String fontId_EN) {
        this.fontId_EN = fontId_EN;
    }

    public void setFontId_ZH(String fontId_ZH) {
        this.fontId_ZH = fontId_ZH;
    }

    public void setPageStyle(int pageStyle) {
        this.pageStyle = pageStyle;
    }

    public void setStyle(int style) {
        this.style = style;
    }

    public void setTextLevel(int textLevel) {
        this.textLevel = textLevel;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String toString() {
        return "Preference{userId='" + this.userId + "', style=" + this.style + ", textLevel=" + this.textLevel + ", brightness=" + this.brightness + ", fontId_ZH='" + this.fontId_ZH + "', fontId_EN='" + this.fontId_EN + "', pageStyle='" + this.pageStyle + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.userId);
        dest.writeInt(this.style);
        dest.writeInt(this.textLevel);
        dest.writeInt(this.brightness);
        dest.writeString(this.fontId_ZH);
        dest.writeString(this.fontId_EN);
        dest.writeInt(this.pageStyle);
    }

    @Ignore
    public Preference(@NonNull String userId, int style, int textLevel, int brightness, String fontId_ZH, String fontId_EN, int pageStyle) {
        this.userId = userId;
        this.style = style;
        this.textLevel = textLevel;
        this.brightness = brightness;
        this.fontId_ZH = fontId_ZH;
        this.fontId_EN = fontId_EN;
        this.pageStyle = pageStyle;
    }

    @Ignore
    public Preference(Parcel in2) {
        this.pageStyle = 0;
        this.userId = in2.readString();
        this.style = in2.readInt();
        this.textLevel = in2.readInt();
        this.brightness = in2.readInt();
        this.fontId_ZH = in2.readString();
        this.fontId_EN = in2.readString();
        this.pageStyle = in2.readInt();
    }
}
