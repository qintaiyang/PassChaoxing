package com.chaoxing.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.reader.bookreader.C23511d;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.chaoxing.widget.LightNessSettingFragment;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubReaderBottomBar extends BaseReaderLayout implements View.OnClickListener {
    public LinearLayout epub_tool_bar_bottom;
    public ImageView fontSetIv;
    private FontSettingFragment fontSettingFragment;
    private FragmentActivity fragmentActivity;
    public ImageView goToPageIv;
    public ImageView ivShadow;
    private LightNessSettingFragment lightNessSettingFragment;
    public ImageView lightnessIv;
    private LightNessSettingFragment.onColorSelectChanged onColorSelectChanged;
    public ImageView openMenuIv;
    public LinearLayout read_bottom_toolbtns;
    private ReaderProgressFragment readerProgressFragment;
    private int tabIndex;

    public EpubReaderBottomBar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void changeReadMode(int color) {
        changeTheme();
    }

    public EpubReaderBottomBar(Context context) {
        super(context);
    }

    private void initFontSettingFragment() {
        C23511d c23511d;
        C23512e c23512e = this.mBookReaderInfo;
        if (c23512e == null || (c23511d = c23512e.f87402S) == null) {
            return;
        }
        FontSettingFragment fontSettingFragment = FontSettingFragment.getInstance(c23511d.m94678e(), this.mBookReaderInfo.f87402S.m94680g());
        this.fontSettingFragment = fontSettingFragment;
        fontSettingFragment.setActionListener(this.mActionListener);
        this.fontSettingFragment.setBookReaderInfo(this.mBookReaderInfo);
        this.fragmentActivity.getSupportFragmentManager().beginTransaction().replace(C25727R.id.frameLayout, this.fontSettingFragment).commit();
    }

    private void initLightNessFragment() {
        if (this.mBookReaderInfo != null) {
            LightNessSettingFragment lightNessSettingFragment = new LightNessSettingFragment();
            this.lightNessSettingFragment = lightNessSettingFragment;
            lightNessSettingFragment.setActionListener(this.mActionListener);
            this.lightNessSettingFragment.setBookReaderInfo(this.mBookReaderInfo);
            this.lightNessSettingFragment.setOnColorSelectChanged(this.onColorSelectChanged);
            this.fragmentActivity.getSupportFragmentManager().beginTransaction().replace(C25727R.id.frameLayout, this.lightNessSettingFragment).commit();
        }
    }

    private void initReaderProgressFragment() {
        if (this.mBookReaderInfo != null) {
            ReaderProgressFragment readerProgressFragment = new ReaderProgressFragment();
            this.readerProgressFragment = readerProgressFragment;
            readerProgressFragment.setBookReaderInfo(this.mBookReaderInfo);
            this.readerProgressFragment.setActionListener(this.mActionListener);
            this.fragmentActivity.getSupportFragmentManager().beginTransaction().replace(C25727R.id.frameLayout, this.readerProgressFragment).commit();
        }
    }

    private void setDarkTheme() {
        this.openMenuIv.setImageResource(C25727R.drawable.epub_bottom_menu_selector);
        this.goToPageIv.setImageResource(C25727R.drawable.epub_bottom_progress_selector);
        this.fontSetIv.setImageResource(C25727R.drawable.epub_bottom_fontset_selector);
        this.lightnessIv.setImageResource(C25727R.drawable.epub_bottom_lightness_selector);
    }

    private void setWhiteTheme() {
        this.openMenuIv.setImageResource(C25727R.drawable.epub_bottom_white_menu_selector);
        this.goToPageIv.setImageResource(C25727R.drawable.epub_bottom_white_progress_selector);
        this.fontSetIv.setImageResource(C25727R.drawable.epub_bottom_white_fontset_selector);
        this.lightnessIv.setImageResource(C25727R.drawable.epub_bottom_white_lightness_selector);
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void changeReadMode() {
        super.changeReadMode();
        changeTheme();
    }

    public void changeSelect(boolean openMenu, boolean goToPage, boolean lightNess, boolean fontSet) {
        this.openMenuIv.setSelected(openMenu);
        this.goToPageIv.setSelected(goToPage);
        this.lightnessIv.setSelected(lightNess);
        this.fontSetIv.setSelected(fontSet);
    }

    public void changeTheme() {
        C23512e c23512e = this.mBookReaderInfo;
        if (c23512e == null || c23512e.f87402S == null) {
            return;
        }
        if (this.mContext.getResources().getColor(C25727R.color.color_f5f6f8) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.read_bottom_toolbtns.setBackgroundColor(getContext().getResources().getColor(C25727R.color.white));
            setDarkTheme();
            return;
        }
        if (this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.read_bottom_toolbtns.setBackgroundColor(getContext().getResources().getColor(C25727R.color.epub_black_title_bar_bg_color));
            setWhiteTheme();
        } else if (this.mContext.getResources().getColor(C25727R.color.color_faf3e3) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.read_bottom_toolbtns.setBackgroundColor(getContext().getResources().getColor(C25727R.color.yellow_f8f4ec));
            setDarkTheme();
        } else if (this.mContext.getResources().getColor(C25727R.color.color_add0b2) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.read_bottom_toolbtns.setBackgroundColor(getContext().getResources().getColor(C25727R.color.green_cbe9cf));
            setDarkTheme();
        } else {
            this.read_bottom_toolbtns.setBackgroundColor(getContext().getResources().getColor(C25727R.color.white));
            setDarkTheme();
        }
    }

    public int getBottomBarHeight() {
        return this.read_bottom_toolbtns.getHeight();
    }

    public void setOnColorSelectChanged(LightNessSettingFragment.onColorSelectChanged onColorSelectChanged) {
        this.onColorSelectChanged = onColorSelectChanged;
    }

    public void setTabIndex(int tabIndex) {
        this.tabIndex = tabIndex;
    }

    public void showDividerLine(boolean show) {
        this.ivShadow.setVisibility(show ? 0 : 8);
    }

    private int dip2px(Context context, float dpValue) {
        return (int) ((dpValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void hidden() {
        super.hidden();
        showView(this, false, 1);
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void initData() {
        super.initData();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.openMenuIv) {
            this.tabIndex = 0;
            changeSelect(false, false, false, false);
            this.mActionListener.m94810j(EnumReaderButton.EpubCatalog, v11, 0);
        } else if (v11 == this.goToPageIv) {
            this.tabIndex = 1;
            changeSelect(false, true, false, false);
            initReaderProgressFragment();
        } else if (v11 == this.lightnessIv) {
            this.tabIndex = 2;
            changeSelect(false, false, true, false);
            initLightNessFragment();
        } else if (v11 == this.fontSetIv) {
            this.tabIndex = 3;
            changeSelect(false, false, false, true);
            initFontSettingFragment();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.widget.BaseReaderLayout, android.view.View
    public void onFinishInflate() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.onFinishInflate();
        this.openMenuIv.setOnClickListener(this);
        this.goToPageIv.setOnClickListener(this);
        this.lightnessIv.setOnClickListener(this);
        this.fontSetIv.setOnClickListener(this);
        this.fragmentActivity = (FragmentActivity) this.mContext;
    }

    public void setBookTitle(String title) {
        if (!C26117w.m106867s(title)) {
            this.readerProgressFragment.setBookIndex(title);
        }
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void show() {
        super.show();
        showView(this, true, 1);
        if (this.tabIndex == 0) {
            changeSelect(true, false, false, false);
        }
        if (this.tabIndex == 1) {
            changeSelect(false, true, false, false);
            initReaderProgressFragment();
        }
    }
}
