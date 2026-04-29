package com.chaoxing.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.reader.C23722j;
import com.chaoxing.reader.C23724l;
import com.chaoxing.reader.C23725m;
import com.chaoxing.reader.C23772p;
import com.chaoxing.reader.C23872t;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.util.C23894s;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import p584ft.C33161u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReadSettingsPopupWindow extends C23772p {
    private InterfaceC23517j actionListener;
    protected C23512e mBookReaderInfo;
    private Context mContext;
    private C23722j mEpubBookZoom;
    private ImageButton mEpubZoomInBtn;
    private ImageButton mEpubZoomOutBtn;
    private ImageView mIvPageModeIcon;
    private ImageView mIvScreenCloseIcon;
    private LinearLayout mLayoutLightAdjuestViewBack;
    private LinearLayout mLayoutPageModeSubView;
    private LinearLayout mLayoutPageModeTitleView;
    private LinearLayout mLayoutPageModeView;
    private LinearLayout mLayoutReadModeView;
    private LinearLayout mLayoutScreenCloseSubView;
    private LinearLayout mLayoutScreenCloseTitleView;
    private LinearLayout mLayoutScreenCloseView;
    private LinearLayout mLayoutZoom;
    private SeekBar.OnSeekBarChangeListener mLightnessSBListener;
    private AdapterView.OnItemClickListener mOnPageModeItemClickListener;
    private AdapterView.OnItemClickListener mOnSCModeItemClickListener;
    private C23725m mPageModeAdapter;
    private ListView mPageModeLv;
    private View.OnClickListener mPageModeSubListener;
    private Button mReadModeNightBtn;
    private View.OnClickListener mReadModeNightListener;
    private View mReadModeNightView;
    private Button mReadModeNormalBtn;
    private View.OnClickListener mReadModeNormalListener;
    private View mReadModeNormalView;
    private C23872t mSCModeAdapter;
    private ListView mScreenCloseModeLv;
    private LinearLayout mScreenCloseSub;
    private View.OnClickListener mScreenCloseSubListener;
    private SeekBar mSeekBarLightness;
    private SeekBar mSeekBarLightnessNight;
    private View.OnTouchListener mTouchListener;
    private TextView mTvPageMode;
    private TextView mTvScreenClose;
    private View.OnClickListener mZoomInListener;
    private View.OnClickListener mZoomOutListener;
    private View mZoomSplit;

    private void adjustViews() throws Resources.NotFoundException {
        int color;
        int color2;
        int i11;
        int color3;
        if (this.mBookReaderInfo.f87402S.m94681h() == 1) {
            this.mEpubZoomInBtn.setBackgroundResource(C25727R.drawable.btn_night);
            this.mEpubZoomOutBtn.setBackgroundResource(C25727R.drawable.btn_night);
            this.mSeekBarLightnessNight.setVisibility(0);
            this.mSeekBarLightness.setVisibility(8);
            this.mIvPageModeIcon.setImageResource(C25727R.drawable.site_arrow_down_night);
            this.mIvScreenCloseIcon.setImageResource(C25727R.drawable.site_arrow_down_night);
            color = this.mContext.getResources().getColor(C25727R.color.night_mode_text_color);
            color2 = this.mContext.getResources().getColor(C25727R.color.read_set_line_color_night);
            int color4 = this.mContext.getResources().getColor(C25727R.color.read_set_fill_color_night);
            i11 = C25727R.drawable.epub_lum_back_nightmode;
            this.mReadModeNormalView.setBackgroundColor(color4);
            this.mReadModeNightView.setBackgroundColor(Color.rgb(26, 26, 26));
            color3 = this.mContext.getResources().getColor(C25727R.color.list_selector_night);
        } else {
            this.mEpubZoomInBtn.setBackgroundResource(C25727R.drawable.btn_normal);
            this.mEpubZoomOutBtn.setBackgroundResource(C25727R.drawable.btn_normal);
            this.mSeekBarLightnessNight.setVisibility(8);
            this.mSeekBarLightness.setVisibility(0);
            this.mIvPageModeIcon.setImageResource(C25727R.drawable.arrow_expand);
            this.mIvScreenCloseIcon.setImageResource(C25727R.drawable.arrow_expand);
            color = this.mContext.getResources().getColor(C25727R.color.read_set_text_color);
            color2 = this.mContext.getResources().getColor(C25727R.color.read_set_line_color);
            int color5 = this.mContext.getResources().getColor(C25727R.color.read_set_fill_color);
            i11 = C25727R.drawable.epub_lum_back;
            this.mReadModeNormalView.setBackgroundColor(Color.rgb(204, 204, 204));
            this.mReadModeNightView.setBackgroundColor(color5);
            color3 = this.mContext.getResources().getColor(C25727R.color.list_selector);
        }
        this.mLayoutLightAdjuestViewBack.setBackgroundResource(i11);
        this.mLayoutPageModeView.setBackgroundResource(i11);
        this.mLayoutScreenCloseView.setBackgroundResource(i11);
        this.mLayoutZoom.setBackgroundResource(i11);
        this.mLayoutReadModeView.setBackgroundResource(i11);
        this.mTvPageMode.setTextColor(color);
        this.mTvScreenClose.setTextColor(color);
        this.mReadModeNormalBtn.setTextColor(color);
        this.mReadModeNightBtn.setTextColor(color);
        this.mZoomSplit.setBackgroundColor(color2);
        this.mPageModeLv.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (C6514d.m23592a(this.mContext, 90.0f) + 1.0f)));
        this.mPageModeLv.setDivider(new ColorDrawable(color2));
        this.mPageModeLv.setDividerHeight(1);
        this.mScreenCloseModeLv.setDivider(new ColorDrawable(color2));
        this.mScreenCloseModeLv.setDividerHeight(1);
        this.mPageModeLv.setSelector(new ColorDrawable(color3));
        this.mScreenCloseModeLv.setSelector(new ColorDrawable(color3));
    }

    private void injectViews() {
        this.mEpubZoomInBtn = (ImageButton) this.mPopubView.findViewById(C25727R.id.btn_zoom_in);
        this.mEpubZoomOutBtn = (ImageButton) this.mPopubView.findViewById(C25727R.id.btn_zoom_out);
        this.mReadModeNormalBtn = (Button) this.mPopubView.findViewById(C25727R.id.btn_rm_normal);
        this.mReadModeNightBtn = (Button) this.mPopubView.findViewById(C25727R.id.btn_rm_night);
        this.mReadModeNormalView = this.mPopubView.findViewById(C25727R.id.ll_rm_normal);
        this.mReadModeNightView = this.mPopubView.findViewById(C25727R.id.ll_rm_night);
        this.mPageModeLv = (ListView) this.mPopubView.findViewById(C25727R.id.page_mode);
        this.mScreenCloseModeLv = (ListView) this.mPopubView.findViewById(C25727R.id.screen_close_mode);
        this.mLayoutPageModeTitleView = (LinearLayout) this.mPopubView.findViewById(C25727R.id.pm_title);
        this.mScreenCloseSub = (LinearLayout) this.mPopubView.findViewById(C25727R.id.sc_title);
        this.mLayoutLightAdjuestViewBack = (LinearLayout) this.mPopubView.findViewById(C25727R.id.light_adjust_view_back);
        this.mLayoutReadModeView = (LinearLayout) this.mPopubView.findViewById(C25727R.id.read_mode_view);
        this.mLayoutPageModeTitleView = (LinearLayout) this.mPopubView.findViewById(C25727R.id.pm_title);
        this.mLayoutPageModeSubView = (LinearLayout) this.mPopubView.findViewById(C25727R.id.pm_sub);
        this.mLayoutPageModeView = (LinearLayout) this.mPopubView.findViewById(C25727R.id.page_mode_view);
        this.mLayoutScreenCloseTitleView = (LinearLayout) this.mPopubView.findViewById(C25727R.id.sc_title);
        this.mLayoutScreenCloseSubView = (LinearLayout) this.mPopubView.findViewById(C25727R.id.sc_sub);
        this.mLayoutScreenCloseView = (LinearLayout) this.mPopubView.findViewById(C25727R.id.screen_close_view);
        this.mSeekBarLightness = (SeekBar) this.mPopubView.findViewById(C25727R.id.sb_light_adjust);
        this.mSeekBarLightnessNight = (SeekBar) this.mPopubView.findViewById(C25727R.id.sb_light_adjust_night);
        this.mIvPageModeIcon = (ImageView) this.mPopubView.findViewById(C25727R.id.pm_down_icon);
        this.mIvScreenCloseIcon = (ImageView) this.mPopubView.findViewById(C25727R.id.sc_down_icon);
        this.mTvPageMode = (TextView) this.mPopubView.findViewById(C25727R.id.tv_page_mode);
        this.mTvScreenClose = (TextView) this.mPopubView.findViewById(C25727R.id.tv_screen_close);
        this.mLayoutZoom = (LinearLayout) this.mPopubView.findViewById(C25727R.id.ll_zoom);
        this.mZoomSplit = this.mPopubView.findViewById(C25727R.id.v_zoom_split);
    }

    public void initZoomBtnEnable() {
        if (this.mEpubZoomOutBtn != null) {
            if (this.mEpubBookZoom.m95849b()) {
                this.mEpubZoomOutBtn.setEnabled(true);
                this.mEpubZoomOutBtn.setClickable(true);
            } else {
                this.mEpubZoomOutBtn.setEnabled(false);
            }
        }
        if (this.mEpubZoomInBtn != null) {
            if (!this.mEpubBookZoom.m95848a()) {
                this.mEpubZoomInBtn.setEnabled(false);
            } else {
                this.mEpubZoomInBtn.setEnabled(true);
                this.mEpubZoomInBtn.setClickable(true);
            }
        }
    }

    public void setEpubBookZoom(C23722j mEpubBookZoom) {
        this.mEpubBookZoom = mEpubBookZoom;
    }

    public void setReaderListener(InterfaceC23517j listener) {
        this.actionListener = listener;
        this.mBookReaderInfo = listener.m94802b();
    }

    public ReadSettingsPopupWindow(Context context, View anchor, View popupView) {
        super(anchor, popupView);
        this.mZoomInListener = new View.OnClickListener() { // from class: com.chaoxing.widget.ReadSettingsPopupWindow.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                v11.setEnabled(false);
                ReadSettingsPopupWindow.this.mEpubZoomOutBtn.setClickable(false);
                ReadSettingsPopupWindow.this.mEpubZoomInBtn.setClickable(false);
                ReadSettingsPopupWindow.this.actionListener.m94810j(EnumReaderButton.EpubZoom, v11, 1);
                NBSActionInstrumentation.onClickEventExit();
            }
        };
        this.mZoomOutListener = new View.OnClickListener() { // from class: com.chaoxing.widget.ReadSettingsPopupWindow.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                v11.setEnabled(false);
                ReadSettingsPopupWindow.this.mEpubZoomOutBtn.setClickable(false);
                ReadSettingsPopupWindow.this.mEpubZoomInBtn.setClickable(false);
                ReadSettingsPopupWindow.this.actionListener.m94810j(EnumReaderButton.EpubZoom, v11, -1);
                NBSActionInstrumentation.onClickEventExit();
            }
        };
        this.mPageModeSubListener = new View.OnClickListener() { // from class: com.chaoxing.widget.ReadSettingsPopupWindow.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ReadSettingsPopupWindow.this.mLayoutPageModeTitleView.setVisibility(8);
                ReadSettingsPopupWindow.this.mLayoutPageModeSubView.setVisibility(0);
                ReadSettingsPopupWindow.this.mLayoutScreenCloseSubView.setVisibility(8);
                ReadSettingsPopupWindow.this.mLayoutScreenCloseTitleView.setVisibility(0);
                NBSActionInstrumentation.onClickEventExit();
            }
        };
        this.mScreenCloseSubListener = new View.OnClickListener() { // from class: com.chaoxing.widget.ReadSettingsPopupWindow.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ReadSettingsPopupWindow.this.mLayoutScreenCloseTitleView.setVisibility(8);
                ReadSettingsPopupWindow.this.mLayoutScreenCloseSubView.setVisibility(0);
                ReadSettingsPopupWindow.this.mLayoutPageModeSubView.setVisibility(8);
                ReadSettingsPopupWindow.this.mLayoutPageModeTitleView.setVisibility(0);
                NBSActionInstrumentation.onClickEventExit();
            }
        };
        this.mReadModeNormalListener = new View.OnClickListener() { // from class: com.chaoxing.widget.ReadSettingsPopupWindow.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ReadSettingsPopupWindow.this.actionListener.m94810j(EnumReaderButton.ReadMode, v11, 0);
                ReadSettingsPopupWindow.this.dismiss();
                NBSActionInstrumentation.onClickEventExit();
            }
        };
        this.mReadModeNightListener = new View.OnClickListener() { // from class: com.chaoxing.widget.ReadSettingsPopupWindow.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ReadSettingsPopupWindow.this.actionListener.m94810j(EnumReaderButton.ReadMode, v11, 1);
                ReadSettingsPopupWindow.this.dismiss();
                NBSActionInstrumentation.onClickEventExit();
            }
        };
        this.mTouchListener = new View.OnTouchListener() { // from class: com.chaoxing.widget.ReadSettingsPopupWindow.7
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v11, MotionEvent event) {
                if (v11 == null) {
                    return false;
                }
                if (event.getAction() == 0) {
                    v11.setBackgroundDrawable(C33161u.m134715D(v11.getBackground()));
                    if (!(v11 instanceof ImageButton)) {
                        return false;
                    }
                    ImageButton imageButton = (ImageButton) v11;
                    imageButton.setImageDrawable(C33161u.m134715D(imageButton.getDrawable()));
                    return false;
                }
                if (event.getAction() != 1 && event.getAction() != 3) {
                    return false;
                }
                v11.setBackgroundDrawable(C33161u.m134718G(v11.getBackground()));
                if (!(v11 instanceof ImageButton)) {
                    return false;
                }
                ImageButton imageButton2 = (ImageButton) v11;
                imageButton2.setImageDrawable(C33161u.m134718G(imageButton2.getDrawable()));
                return false;
            }
        };
        this.mOnPageModeItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.chaoxing.widget.ReadSettingsPopupWindow.8
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View v11, int position, long arg3) {
                NBSActionInstrumentation.onItemClickEnter(v11, position);
                ReadSettingsPopupWindow.this.dismiss();
                ReadSettingsPopupWindow.this.mPageModeAdapter.m95875d(position);
                ReadSettingsPopupWindow.this.mPageModeAdapter.notifyDataSetInvalidated();
                C23724l c23724lM95873b = ReadSettingsPopupWindow.this.mPageModeAdapter.m95873b(position);
                if (ReadSettingsPopupWindow.this.mBookReaderInfo.f87402S.m94680g() != c23724lM95873b.m95863c()) {
                    ReadSettingsPopupWindow.this.actionListener.m94810j(EnumReaderButton.PageMode, v11, c23724lM95873b.m95863c());
                }
                NBSActionInstrumentation.onItemClickExit();
            }
        };
        this.mOnSCModeItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.chaoxing.widget.ReadSettingsPopupWindow.9
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View v11, int position, long arg3) {
                NBSActionInstrumentation.onItemClickEnter(v11, position);
                ReadSettingsPopupWindow.this.mSCModeAdapter.m96831c(position);
                ReadSettingsPopupWindow.this.mSCModeAdapter.notifyDataSetInvalidated();
                ReadSettingsPopupWindow.this.dismiss();
                if (position != 0) {
                    if (position != 1) {
                        if (position != 2) {
                            if (position != 3) {
                                if (position == 4) {
                                    ReadSettingsPopupWindow.this.actionListener.m94810j(EnumReaderButton.ScreenCloseMode, v11, 100);
                                }
                            } else {
                                ReadSettingsPopupWindow.this.actionListener.m94810j(EnumReaderButton.ScreenCloseMode, v11, 3);
                            }
                        } else {
                            ReadSettingsPopupWindow.this.actionListener.m94810j(EnumReaderButton.ScreenCloseMode, v11, 2);
                        }
                    } else {
                        ReadSettingsPopupWindow.this.actionListener.m94810j(EnumReaderButton.ScreenCloseMode, v11, 1);
                    }
                } else {
                    ReadSettingsPopupWindow.this.actionListener.m94810j(EnumReaderButton.ScreenCloseMode, v11, 0);
                }
                NBSActionInstrumentation.onItemClickExit();
            }
        };
        this.mLightnessSBListener = new SeekBar.OnSeekBarChangeListener() { // from class: com.chaoxing.widget.ReadSettingsPopupWindow.10
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                ReadSettingsPopupWindow.this.actionListener.m94810j(EnumReaderButton.LightnessSeekBar, seekBar, progress);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        };
        this.mContext = context;
        setMode(1);
        setOffsetY(20);
        this.mPageModeAdapter = new C23725m(this.mContext);
        this.mSCModeAdapter = new C23872t(this.mContext);
    }

    @Override // com.chaoxing.reader.C23772p
    public void initViews() throws Resources.NotFoundException {
        super.initViews();
        injectViews();
        this.mEpubZoomInBtn.setOnTouchListener(this.mTouchListener);
        this.mEpubZoomInBtn.setOnClickListener(this.mZoomInListener);
        this.mEpubZoomOutBtn.setOnTouchListener(this.mTouchListener);
        this.mEpubZoomOutBtn.setOnClickListener(this.mZoomOutListener);
        this.mReadModeNormalBtn.setOnClickListener(this.mReadModeNormalListener);
        this.mReadModeNightBtn.setOnClickListener(this.mReadModeNightListener);
        this.mReadModeNormalView.setOnClickListener(this.mReadModeNormalListener);
        this.mReadModeNightView.setOnClickListener(this.mReadModeNightListener);
        this.mPageModeLv.setAdapter((ListAdapter) this.mPageModeAdapter);
        this.mPageModeLv.setOnItemClickListener(this.mOnPageModeItemClickListener);
        this.mScreenCloseModeLv.setAdapter((ListAdapter) this.mSCModeAdapter);
        this.mScreenCloseModeLv.setOnItemClickListener(this.mOnSCModeItemClickListener);
        if (this.mBookReaderInfo.f87402S.m94683j() == 100) {
            this.mSCModeAdapter.m96831c(4);
        } else {
            this.mSCModeAdapter.m96831c(this.mBookReaderInfo.f87402S.m94683j());
        }
        this.mLayoutPageModeTitleView.setOnClickListener(this.mPageModeSubListener);
        this.mScreenCloseSub.setOnClickListener(this.mScreenCloseSubListener);
        adjustViews();
        this.mPageModeAdapter.m95874c(this.mBookReaderInfo.f87402S.m94681h());
        this.mSCModeAdapter.m96830b(this.mBookReaderInfo.f87402S.m94681h());
        this.mPageModeAdapter.m95875d(C23894s.m97232b(this.mBookReaderInfo.f87402S.m94680g()));
        this.mSeekBarLightness.setMax(255);
        this.mSeekBarLightness.setProgress(this.mBookReaderInfo.f87402S.m94674a());
        this.mSeekBarLightness.setOnSeekBarChangeListener(this.mLightnessSBListener);
        this.mSeekBarLightnessNight.setMax(255);
        this.mSeekBarLightnessNight.setProgress(this.mBookReaderInfo.f87402S.m94674a());
        this.mSeekBarLightnessNight.setOnSeekBarChangeListener(this.mLightnessSBListener);
        initZoomBtnEnable();
    }
}
