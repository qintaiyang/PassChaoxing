package com.chaoxing.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LightnessPopupWindow extends PopupWindow {
    private InterfaceC23517j actionListener;
    private ImageButton ibtnReadMode;
    private boolean isNightMode;
    private View light_adjust_view;
    private C23512e mBookReaderInfo;
    private Context mContext;
    private SeekBar.OnSeekBarChangeListener mLightnessSBListener;
    private View.OnClickListener mReadModeListener;
    private SeekBar sbLightness;

    /* JADX INFO: Access modifiers changed from: private */
    public void setNightMode(boolean isNightMode) {
        this.isNightMode = isNightMode;
        if (isNightMode) {
            this.light_adjust_view.setBackgroundResource(C25727R.drawable.reader_toolbar_bottom_bg_night);
            this.ibtnReadMode.setImageResource(C25727R.drawable.read_mode_day);
            this.sbLightness.setThumb(this.mContext.getResources().getDrawable(C25727R.drawable.progress_swipe_point_night));
            Rect bounds = this.sbLightness.getProgressDrawable().getBounds();
            this.sbLightness.setProgressDrawable(this.mContext.getResources().getDrawable(C25727R.drawable.seekbar_style_ep_night));
            this.sbLightness.getProgressDrawable().setBounds(bounds);
            return;
        }
        this.light_adjust_view.setBackgroundResource(C25727R.drawable.reader_toolbar_bottom_bg);
        this.ibtnReadMode.setImageResource(C25727R.drawable.read_mode_night);
        this.sbLightness.setThumb(this.mContext.getResources().getDrawable(C25727R.drawable.epub_progress_swipe_point));
        Rect bounds2 = this.sbLightness.getProgressDrawable().getBounds();
        this.sbLightness.setProgressDrawable(this.mContext.getResources().getDrawable(C25727R.drawable.seekbar_style_ep));
        this.sbLightness.getProgressDrawable().setBounds(bounds2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LightnessPopupWindow(Context context, int layoutId) {
        super(context);
        this.mLightnessSBListener = new SeekBar.OnSeekBarChangeListener() { // from class: com.chaoxing.widget.LightnessPopupWindow.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                LightnessPopupWindow.this.actionListener.m94810j(EnumReaderButton.LightnessSeekBar, seekBar, progress);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        };
        this.mReadModeListener = new View.OnClickListener() { // from class: com.chaoxing.widget.LightnessPopupWindow.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                LightnessPopupWindow.this.setNightMode(!r0.isNightMode);
                if (LightnessPopupWindow.this.isNightMode) {
                    LightnessPopupWindow.this.actionListener.m94810j(EnumReaderButton.ReadMode, v11, 1);
                } else {
                    LightnessPopupWindow.this.actionListener.m94810j(EnumReaderButton.ReadMode, v11, 0);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        };
        this.mContext = context;
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) context;
        this.actionListener = interfaceC23517j;
        this.mBookReaderInfo = interfaceC23517j.m94802b();
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(layoutId, (ViewGroup) null);
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setAnimationStyle(C25727R.style.popupwindow_bottom_anmation);
        this.light_adjust_view = viewInflate.findViewById(C25727R.id.light_adjust_view);
        this.sbLightness = (SeekBar) viewInflate.findViewById(C25727R.id.sb_light_adjust);
        this.ibtnReadMode = (ImageButton) viewInflate.findViewById(C25727R.id.ibtn_read_mode);
        this.sbLightness.setOnSeekBarChangeListener(this.mLightnessSBListener);
        this.sbLightness.setMax(255);
        this.ibtnReadMode.setOnClickListener(this.mReadModeListener);
        this.sbLightness.setProgress(this.mBookReaderInfo.f87402S.m94674a());
        setNightMode(this.mBookReaderInfo.f87402S.m94681h() == 1);
    }
}
