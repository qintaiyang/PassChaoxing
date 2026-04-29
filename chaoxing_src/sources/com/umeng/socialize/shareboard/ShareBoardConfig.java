package com.umeng.socialize.shareboard;

import android.graphics.Color;
import android.text.TextUtils;
import android.widget.PopupWindow;
import com.p434rd.animation.type.C29916b;
import com.umeng.socialize.utils.ShareBoardlistener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ShareBoardConfig {
    public static int BG_SHAPE_CIRCULAR = 1;
    public static int BG_SHAPE_NONE = 0;
    public static int BG_SHAPE_ROUNDED_SQUARE = 2;
    static final int CANCEL_BTN_HEIGHT = 50;
    static final int CANCEL_BTN_TEXT_SIZE_IN_SP = 15;
    static final int CENTER_MENU_LEFT_PADDING = 36;
    static final int INDICATOR_BOTTOM_MARGIN = 20;
    static final int INDICATOR_SIZE = 3;
    static final int INDICATOR_SPACE = 5;
    private static final int MENU_COLUMN_NUM = 4;
    private static final int MENU_COLUMN_NUM_CENTER = 3;
    private static final int MENU_COLUMN_NUM_HORIZONTAL = 6;
    private static final int MENU_COLUMN_NUM_HORIZONTAL_CENTER = 5;
    static final int MENU_ROW_MARGIN = 20;
    static final int MENU_ROW_NUM = 2;
    static final int MENU_TOP_MARGIN = 20;
    public static int SHAREBOARD_POSITION_BOTTOM = 3;
    public static int SHAREBOARD_POSITION_CENTER = 2;
    static int SHAREBOARD_POSITION_TOP = 1;
    static final int TITLE_TEXT_SIZE_IN_SP = 16;
    static final int TITLE_TOP_MARGIN = 20;
    static final int VIEW_PAGER_LEFT_MARGIN = 10;
    int mCancelBtnBgColor;
    int mCancelBtnBgPressedColor;
    int mCancelBtnColor;
    String mCancelBtnText;
    boolean mCancelBtnVisibility;
    int mIndicatorNormalColor;
    int mIndicatorSelectedColor;
    boolean mIndicatorVisibility;
    int mMenuBgColor;
    int mMenuBgPressedColor;
    int mMenuBgShape;
    int mMenuBgShapeAngle;
    int mMenuColumnNum;
    int mMenuIconPressedColor;
    int mMenuTextColor;
    private PopupWindow.OnDismissListener mOnDismissListener;
    private ShareBoardlistener mShareBoardlistener;
    int mShareboardBgColor;
    int mShareboardPosition;
    String mTitleText;
    int mTitleTextColor;
    boolean mTitleVisibility;
    int mTopMargin;

    public ShareBoardConfig setCancelButtonBackground(int i11) {
        setCancelButtonBackground(i11, 0);
        return this;
    }

    public ShareBoardConfig setIndicatorColor(int i11) {
        setIndicatorColor(i11, 0);
        return this;
    }

    public ShareBoardConfig setMenuItemBackgroundColor(int i11) {
        setMenuItemBackgroundColor(i11, 0);
        return this;
    }

    public ShareBoardConfig setMenuItemBackgroundShape(int i11) {
        setMenuItemBackgroundShape(i11, 0);
        return this;
    }

    private void setDefaultValue() {
        int color = Color.parseColor("#575A5C");
        setShareboardBackgroundColor(Color.parseColor("#E9EFF2"));
        setShareboardPostion(SHAREBOARD_POSITION_BOTTOM);
        setTitleText("选择要分享到的平台");
        setTitleTextColor(color);
        setMenuItemBackgroundShape(BG_SHAPE_ROUNDED_SQUARE, 5);
        setMenuItemBackgroundColor(Color.parseColor(C29916b.f113391i), Color.parseColor("#22000000"));
        setMenuItemIconPressedColor(Color.parseColor("#22000000"));
        setMenuItemTextColor(color);
        setCancelButtonText("取消分享");
        setCancelButtonTextColor(color);
        setCancelButtonBackground(Color.parseColor(C29916b.f113391i), Color.parseColor("#22000000"));
        setIndicatorColor(Color.parseColor("#C2C9CC"), Color.parseColor("#0086DC"));
    }

    public int calculateMenuHeightInDp(int i11) {
        int i12 = i11 <= this.mMenuColumnNum ? 1 : 2;
        return (i12 * 75) + ((i12 - 1) * 20) + 20;
    }

    public PopupWindow.OnDismissListener getOnDismissListener() {
        return this.mOnDismissListener;
    }

    public ShareBoardlistener getShareBoardlistener() {
        return this.mShareBoardlistener;
    }

    public ShareBoardConfig setCancelButtonBackground(int i11, int i12) {
        this.mCancelBtnBgColor = i11;
        this.mCancelBtnBgPressedColor = i12;
        return this;
    }

    public ShareBoardConfig setCancelButtonTextColor(int i11) {
        this.mCancelBtnColor = i11;
        return this;
    }

    public ShareBoardConfig setCancelButtonVisibility(boolean z11) {
        this.mCancelBtnVisibility = z11;
        return this;
    }

    public ShareBoardConfig setIndicatorColor(int i11, int i12) {
        if (i11 != 0) {
            this.mIndicatorNormalColor = i11;
        }
        if (i12 != 0) {
            this.mIndicatorSelectedColor = i12;
        }
        setIndicatorVisibility(true);
        return this;
    }

    public ShareBoardConfig setIndicatorVisibility(boolean z11) {
        this.mIndicatorVisibility = z11;
        return this;
    }

    public ShareBoardConfig setMenuItemBackgroundColor(int i11, int i12) {
        this.mMenuBgColor = i11;
        this.mMenuBgPressedColor = i12;
        return this;
    }

    public ShareBoardConfig setMenuItemBackgroundShape(int i11, int i12) {
        if (i11 != BG_SHAPE_CIRCULAR && i11 != BG_SHAPE_ROUNDED_SQUARE) {
            i11 = BG_SHAPE_NONE;
        }
        this.mMenuBgShape = i11;
        this.mMenuBgShapeAngle = i12;
        return this;
    }

    public ShareBoardConfig setMenuItemIconPressedColor(int i11) {
        this.mMenuIconPressedColor = i11;
        return this;
    }

    public ShareBoardConfig setMenuItemTextColor(int i11) {
        this.mMenuTextColor = i11;
        return this;
    }

    public ShareBoardConfig setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
        return this;
    }

    public void setOrientation(boolean z11) {
        if (z11) {
            int i11 = this.mShareboardPosition;
            if (i11 == SHAREBOARD_POSITION_BOTTOM) {
                this.mMenuColumnNum = 6;
                return;
            } else {
                if (i11 == SHAREBOARD_POSITION_CENTER) {
                    this.mMenuColumnNum = 5;
                    return;
                }
                return;
            }
        }
        int i12 = this.mShareboardPosition;
        if (i12 == SHAREBOARD_POSITION_BOTTOM) {
            this.mMenuColumnNum = 4;
        } else if (i12 == SHAREBOARD_POSITION_CENTER) {
            this.mMenuColumnNum = 3;
        }
    }

    public void setShareBoardlistener(ShareBoardlistener shareBoardlistener) {
        this.mShareBoardlistener = shareBoardlistener;
    }

    public ShareBoardConfig setShareboardBackgroundColor(int i11) {
        this.mShareboardBgColor = i11;
        return this;
    }

    public ShareBoardConfig setShareboardPostion(int i11) {
        int i12 = SHAREBOARD_POSITION_BOTTOM;
        if (i11 != i12 && i11 != SHAREBOARD_POSITION_CENTER && i11 != SHAREBOARD_POSITION_TOP) {
            i11 = i12;
        }
        this.mShareboardPosition = i11;
        return this;
    }

    public ShareBoardConfig setStatusBarHeight(int i11) {
        this.mTopMargin = i11;
        return this;
    }

    public ShareBoardConfig setTitleTextColor(int i11) {
        this.mTitleTextColor = i11;
        return this;
    }

    public ShareBoardConfig setTitleVisibility(boolean z11) {
        this.mTitleVisibility = z11;
        return this;
    }

    public ShareBoardConfig() {
        setDefaultValue();
    }

    public ShareBoardConfig setCancelButtonText(String str) {
        if (TextUtils.isEmpty(str)) {
            setCancelButtonVisibility(false);
            return this;
        }
        setCancelButtonVisibility(true);
        this.mCancelBtnText = str;
        return this;
    }

    public ShareBoardConfig setTitleText(String str) {
        if (TextUtils.isEmpty(str)) {
            setTitleVisibility(false);
            return this;
        }
        setTitleVisibility(true);
        this.mTitleText = str;
        return this;
    }
}
