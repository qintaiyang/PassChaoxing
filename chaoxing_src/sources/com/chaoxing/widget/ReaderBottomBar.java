package com.chaoxing.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.TextView;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.chaoxing.reader.document.PageInfo;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReaderBottomBar extends BaseReaderLayout implements View.OnClickListener {
    public ImageButton go_category_button;
    public ImageButton go_note_button;
    public ImageButton ibtn_read_goto_page;
    public ImageButton ibtn_read_lightness;
    public ImageButton ibtn_read_pdf_orientation;
    public ImageButton ibtn_read_pdf_settings;
    public ViewGroup read_bottom_toolbtns;
    public TextView read_page_tip;
    public SeekBar read_progressepub;
    public SeekBar read_progressepub_night;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class OnSeekBarChange implements SeekBar.OnSeekBarChangeListener {
        private OnSeekBarChange() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            if (fromUser) {
                ReaderBottomBar.this.mActionListener.m94810j(EnumReaderButton.ReadProgresseSeekBar, seekBar, progress);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            ReaderBottomBar.this.mActionListener.m94810j(EnumReaderButton.ReadProgresseSeekBar, seekBar, -1);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    public ReaderBottomBar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public ReaderBottomBar(Context context) {
        super(context);
    }

    private void setBgAndIcon() {
        if (this.mBookReaderInfo.f87402S.m94681h() == 0) {
            this.read_bottom_toolbtns.setBackgroundResource(C25727R.drawable.reader_toolbar_bottom_bg);
            this.go_category_button.setImageResource(C25727R.drawable.go_category);
            this.go_note_button.setImageResource(C25727R.drawable.note_open);
            this.ibtn_read_lightness.setImageResource(C25727R.drawable.read_display);
            this.ibtn_read_goto_page.setImageResource(C25727R.drawable.read_goto_page);
            this.ibtn_read_pdf_orientation.setImageResource(C25727R.drawable.pdf_orientation_vertical);
            return;
        }
        if (this.mBookReaderInfo.f87402S.m94681h() == 1) {
            this.read_bottom_toolbtns.setBackgroundResource(C25727R.drawable.reader_toolbar_bottom_bg_night);
            this.go_category_button.setImageResource(C25727R.drawable.go_category_night);
            this.go_note_button.setImageResource(C25727R.drawable.note_open_click_night);
            this.ibtn_read_lightness.setImageResource(C25727R.drawable.read_display_night);
            this.ibtn_read_goto_page.setImageResource(C25727R.drawable.read_goto_page_night);
            this.ibtn_read_pdf_orientation.setImageResource(C25727R.drawable.pdf_orientation_vertical_night);
        }
    }

    public void updatePageNo() {
        if (this.mBookReaderInfo.m94702B()) {
            updateSeekBar();
        } else {
            updateTipText();
        }
    }

    public void updateSeekBar() {
        if (this.mBookReaderInfo.m94702B()) {
            C23512e c23512e = this.mBookReaderInfo;
            if (c23512e.f87401R == 1) {
                if (c23512e.f87402S.m94681h() == 0) {
                    this.read_progressepub.setVisibility(0);
                    this.read_progressepub_night.setVisibility(8);
                    SeekBar seekBar = this.read_progressepub;
                    C23512e c23512e2 = this.mBookReaderInfo;
                    seekBar.setMax(c23512e2.f87422t - c23512e2.f87426x);
                    SeekBar seekBar2 = this.read_progressepub;
                    C23512e c23512e3 = this.mBookReaderInfo;
                    seekBar2.setProgress(c23512e3.f87428z.pageNo - c23512e3.f87426x);
                    return;
                }
                if (this.mBookReaderInfo.f87402S.m94681h() == 1) {
                    this.read_progressepub.setVisibility(8);
                    this.read_progressepub_night.setVisibility(0);
                    SeekBar seekBar3 = this.read_progressepub_night;
                    C23512e c23512e4 = this.mBookReaderInfo;
                    seekBar3.setMax(c23512e4.f87422t - c23512e4.f87426x);
                    SeekBar seekBar4 = this.read_progressepub_night;
                    C23512e c23512e5 = this.mBookReaderInfo;
                    seekBar4.setProgress(c23512e5.f87428z.pageNo - c23512e5.f87426x);
                    return;
                }
                return;
            }
        }
        this.read_progressepub.setVisibility(8);
        this.read_progressepub_night.setVisibility(8);
    }

    public void updateTipText() {
        PageInfo pageInfo;
        String str;
        C23512e c23512e = this.mBookReaderInfo;
        if (c23512e == null || (pageInfo = c23512e.f87428z) == null) {
            return;
        }
        int i11 = pageInfo.pageType;
        if (i11 == 6) {
            str = this.mBookReaderInfo.f87428z.pageNo + "/" + this.mBookReaderInfo.f87422t;
        } else {
            str = (i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? i11 != 8 ? i11 != 9 ? "" : this.mContext.getString(C25727R.string.bac_page) : this.mContext.getString(C25727R.string.att_page) : this.mContext.getString(C25727R.string.cat_page) : this.mContext.getString(C25727R.string.fow_page) : this.mContext.getString(C25727R.string.leg_page) : this.mContext.getString(C25727R.string.bok_page) : this.mContext.getString(C25727R.string.cov_page)) + Constants.COLON_SEPARATOR + this.mContext.getString(C25727R.string.page_no_tip, Integer.valueOf(this.mBookReaderInfo.f87428z.pageNo));
        }
        this.read_page_tip.setText(str);
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void changeReadMode() {
        super.changeReadMode();
        updateSeekBar();
        if (this.mBookReaderInfo.m94702B()) {
            return;
        }
        setBgAndIcon();
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void hidden() {
        super.hidden();
        showView(this, false, 1);
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void initData() {
        super.initData();
        if (this.mBookReaderInfo.f87402S.m94685l()) {
            this.ibtn_read_pdf_orientation.setImageResource(C25727R.drawable.pdf_orientation_vertical);
        } else {
            this.ibtn_read_pdf_orientation.setImageResource(C25727R.drawable.pdf_orientation_horizontal);
        }
        if (this.mBookReaderInfo.m94702B()) {
            this.read_page_tip.setVisibility(8);
            this.read_bottom_toolbtns.setVisibility(8);
            changeReadMode();
        } else {
            this.read_page_tip.setVisibility(0);
            this.read_progressepub.setVisibility(8);
            this.read_progressepub_night.setVisibility(8);
            this.read_bottom_toolbtns.setVisibility(0);
            updateTipText();
            changeReadMode();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.go_category_button) {
            this.mActionListener.m94810j(EnumReaderButton.Catalog, v11, 0);
        } else if (v11 == this.go_note_button) {
            this.mActionListener.m94810j(EnumReaderButton.Note, v11, 0);
        } else if (v11 == this.ibtn_read_lightness) {
            this.mActionListener.m94810j(EnumReaderButton.Lightness, v11, 0);
        } else if (v11 == this.ibtn_read_goto_page) {
            this.mActionListener.m94810j(EnumReaderButton.ReadProgresse, v11, 0);
        } else if (v11 == this.ibtn_read_pdf_orientation) {
            this.mActionListener.m94810j(EnumReaderButton.Orientation, v11, 0);
        } else if (v11 == this.ibtn_read_pdf_settings) {
            this.mActionListener.m94810j(EnumReaderButton.Setting, v11, 0);
        } else if (v11 == this.read_page_tip) {
            this.mActionListener.m94810j(EnumReaderButton.PageNum, v11, 0);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.widget.BaseReaderLayout, android.view.View
    public void onFinishInflate() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.onFinishInflate();
        this.go_category_button.setOnClickListener(this);
        this.go_note_button.setOnClickListener(this);
        this.ibtn_read_lightness.setOnClickListener(this);
        this.ibtn_read_goto_page.setOnClickListener(this);
        this.ibtn_read_pdf_orientation.setOnClickListener(this);
        this.ibtn_read_pdf_settings.setOnClickListener(this);
        this.read_page_tip.setOnClickListener(this);
        OnSeekBarChange onSeekBarChange = new OnSeekBarChange();
        this.read_progressepub.setOnSeekBarChangeListener(onSeekBarChange);
        this.read_progressepub_night.setOnSeekBarChangeListener(onSeekBarChange);
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void show() {
        super.show();
        if (this.mBookReaderInfo.m94702B()) {
            updateSeekBar();
        } else {
            updateTipText();
        }
        showView(this, true, 1);
    }
}
