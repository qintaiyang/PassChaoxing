package com.chaoxing.mobile.webapp.jsprotocal;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.bean.BaseTopChooseClassItem;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SpinnerMenu implements Parcelable {
    public static final Parcelable.Creator<SpinnerMenu> CREATOR = new C22897a();
    private int activeIndex;
    private String activeMenu;
    private List<SpinnerChild> children;
    private int enableSearchbar;
    private String searchbarTipMsg;
    private int show;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SpinnerChild extends BaseTopChooseClassItem implements Parcelable {
        public static final Parcelable.Creator<SpinnerChild> CREATOR = new C22896a();
        private String menu;
        private String option;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.SpinnerMenu$SpinnerChild$a */
        public class C22896a implements Parcelable.Creator<SpinnerChild> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SpinnerChild createFromParcel(Parcel source) {
                return new SpinnerChild(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SpinnerChild[] newArray(int size) {
                return new SpinnerChild[size];
            }
        }

        public SpinnerChild() {
        }

        @Override // com.chaoxing.mobile.group.bean.BaseTopChooseClassItem, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SpinnerChild(Parcel in2) {
            super(in2);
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
            setbName(menu);
        }

        public void setOption(String option) {
            this.option = option;
        }

        @Override // com.chaoxing.mobile.group.bean.BaseTopChooseClassItem, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            super.writeToParcel(dest, flags);
            dest.writeString(this.menu);
            dest.writeString(this.option);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.SpinnerMenu$a */
    public class C22897a implements Parcelable.Creator<SpinnerMenu> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpinnerMenu createFromParcel(Parcel source) {
            return new SpinnerMenu(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpinnerMenu[] newArray(int size) {
            return new SpinnerMenu[size];
        }
    }

    public SpinnerMenu() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SpinnerMenu(Parcel in2) {
        this.show = in2.readInt();
        this.activeMenu = in2.readString();
        this.searchbarTipMsg = in2.readString();
        this.activeIndex = in2.readInt();
        this.enableSearchbar = in2.readInt();
        this.children = in2.createTypedArrayList(SpinnerChild.CREATOR);
    }

    public int getActiveIndex() {
        return this.activeIndex;
    }

    public String getActiveMenu() {
        return this.activeMenu;
    }

    public List<SpinnerChild> getChildren() {
        return this.children;
    }

    public int getEnableSearchbar() {
        return this.enableSearchbar;
    }

    public String getSearchbarTipMsg() {
        return this.searchbarTipMsg;
    }

    public int getShow() {
        return this.show;
    }

    public void setActiveIndex(int activeIndex) {
        this.activeIndex = activeIndex;
    }

    public void setActiveMenu(String activeMenu) {
        this.activeMenu = activeMenu;
    }

    public void setChildren(List<SpinnerChild> children) {
        this.children = children;
    }

    public void setEnableSearchbar(int enableSearchbar) {
        this.enableSearchbar = enableSearchbar;
    }

    public void setSearchbarTipMsg(String searchbarTipMsg) {
        this.searchbarTipMsg = searchbarTipMsg;
    }

    public void setShow(int show) {
        this.show = show;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.show);
        dest.writeString(this.activeMenu);
        dest.writeString(this.searchbarTipMsg);
        dest.writeInt(this.activeIndex);
        dest.writeInt(this.enableSearchbar);
        dest.writeTypedList(this.children);
    }
}
