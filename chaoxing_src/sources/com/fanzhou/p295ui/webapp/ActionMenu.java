package com.fanzhou.p295ui.webapp;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ActionMenu implements Parcelable {
    public static final Parcelable.Creator<ActionMenu> CREATOR = new C26091a();
    private String menu;
    private String option;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.ui.webapp.ActionMenu$a */
    public class C26091a implements Parcelable.Creator<ActionMenu> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActionMenu createFromParcel(Parcel in2) {
            return new ActionMenu(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActionMenu[] newArray(int size) {
            return new ActionMenu[size];
        }
    }

    public ActionMenu() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ActionMenu(Parcel in2) {
        this.menu = in2.readString();
        this.option = in2.readString();
    }

    public String getMenu() {
        return this.menu;
    }

    public String getOption() {
        return this.option;
    }

    public void setMenu(String menu) {
        this.menu = menu;
    }

    public void setOption(String option) {
        this.option = option;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.menu);
        dest.writeString(this.option);
    }
}
