package com.chaoxing.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubReaderTopBar extends BaseReaderLayout implements View.OnClickListener {
    public RelativeLayout epub_top_bg;
    public ImageView ivShadow;
    public ImageView iv_back;
    public ImageView iv_more_menu;
    public ImageView iv_share;
    public View top_status_view;

    public EpubReaderTopBar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void changeReadMode(int color) {
        changeTheme();
    }

    public EpubReaderTopBar(Context context) {
        super(context);
    }

    private void changeTheme() {
        if (this.mContext.getResources().getColor(C25727R.color.color_f5f6f8) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.epub_top_bg.setBackgroundColor(getContext().getResources().getColor(C25727R.color.white));
            setDarkIcon();
            return;
        }
        if (this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.epub_top_bg.setBackgroundColor(getContext().getResources().getColor(C25727R.color.epub_black_title_bar_bg_color));
            setWhiteIcon();
        } else if (this.mContext.getResources().getColor(C25727R.color.color_faf3e3) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.epub_top_bg.setBackgroundColor(getContext().getResources().getColor(C25727R.color.yellow_f8f4ec));
            setDarkIcon();
        } else if (this.mContext.getResources().getColor(C25727R.color.color_add0b2) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.epub_top_bg.setBackgroundColor(getContext().getResources().getColor(C25727R.color.green_cbe9cf));
            setDarkIcon();
        }
    }

    private void setDarkIcon() {
        this.iv_back.setImageResource(C25727R.drawable.epub_arrow_left);
        this.iv_more_menu.setImageResource(C25727R.drawable.epub_more);
    }

    private void setWhiteIcon() {
        this.iv_back.setImageResource(C25727R.drawable.epub_arrow_left_white);
        this.iv_more_menu.setImageResource(C25727R.drawable.epub_more_white);
    }

    public void changeBelowAndroidOS6StatusBarColor() {
        if (this.mContext.getResources().getColor(C25727R.color.color_f5f6f8) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.top_status_view.setBackgroundColor(-3355444);
            return;
        }
        if (this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.top_status_view.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.epub_black_title_bar_bg_color));
        } else if (this.mContext.getResources().getColor(C25727R.color.color_faf3e3) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.top_status_view.setBackgroundColor(-3355444);
        } else if (this.mContext.getResources().getColor(C25727R.color.color_add0b2) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.top_status_view.setBackgroundColor(-3355444);
        }
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void changeReadMode() {
        super.changeReadMode();
        changeTheme();
        changeStatusAboveAndroidOS6BarColor();
    }

    public void changeStatusAboveAndroidOS6BarColor() {
        if (this.mContext.getResources().getColor(C25727R.color.color_f5f6f8) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.top_status_view.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.white));
            return;
        }
        if (this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.top_status_view.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.epub_black_title_bar_bg_color));
        } else if (this.mContext.getResources().getColor(C25727R.color.color_faf3e3) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.top_status_view.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.yellow_f8f4ec));
        } else if (this.mContext.getResources().getColor(C25727R.color.color_add0b2) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.top_status_view.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.green_cbe9cf));
        }
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void hidden() {
        super.hidden();
        showView(this, false, -1);
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void initData() {
        super.initData();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.iv_back) {
            this.mActionListener.m94805e();
        } else if (v11 == this.iv_more_menu) {
            this.mActionListener.m94810j(EnumReaderButton.Epub_Menu_More, v11, 0);
        } else if (v11 == this.iv_share) {
            this.mActionListener.m94810j(EnumReaderButton.Epub_Share, v11, 0);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.widget.BaseReaderLayout, android.view.View
    public void onFinishInflate() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.onFinishInflate();
        this.iv_back.setOnClickListener(this);
        this.iv_share.setOnClickListener(this);
        this.iv_more_menu.setOnClickListener(this);
        this.epub_top_bg.setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.widget.EpubReaderTopBar.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v11, MotionEvent event) {
                return true;
            }
        });
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void show() {
        super.show();
        showView(this, true, -1);
    }
}
