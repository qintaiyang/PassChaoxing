package com.chaoxing.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TextView;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubLightnessPopupWindow extends PopupWindow implements View.OnClickListener {
    private InterfaceC23517j actionListener;
    private ImageButton blackIbn;
    private TextView greenTv;
    private ImageView highBrightIv;
    private View light_adjust_view;
    private ImageView lowDarkIv;
    private C23512e mBookReaderInfo;
    private Context mContext;
    private SeekBar.OnSeekBarChangeListener mLightnessSBListener;
    private onColorSelectChanged mOnColorSelectChanged;
    private SeekBar sbLightness;
    private TextView whiteTv;
    private TextView yellowTv;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface onColorSelectChanged {
        void onColorSelectChanged(int readMode, int color);
    }

    private void setDark() {
        this.whiteTv.setSelected(false);
        this.yellowTv.setSelected(false);
        this.greenTv.setSelected(false);
        this.blackIbn.setSelected(true);
        this.light_adjust_view.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color));
        setWhiteIcon();
    }

    private void setDarkIcon() {
        this.lowDarkIv.setImageResource(C25727R.drawable.lightness_dark);
        this.highBrightIv.setImageResource(C25727R.drawable.lightness_bright);
    }

    private void setGreen() {
        this.whiteTv.setSelected(false);
        this.yellowTv.setSelected(false);
        this.greenTv.setSelected(true);
        this.blackIbn.setSelected(false);
        this.light_adjust_view.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.green_cbe9cf));
        setDarkIcon();
    }

    private void setWhite() {
        this.whiteTv.setSelected(true);
        this.yellowTv.setSelected(false);
        this.greenTv.setSelected(false);
        this.blackIbn.setSelected(false);
        this.light_adjust_view.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.white));
        setDarkIcon();
    }

    private void setWhiteIcon() {
        this.lowDarkIv.setImageResource(C25727R.drawable.low_white);
        this.highBrightIv.setImageResource(C25727R.drawable.high_bright);
    }

    private void setYellow() {
        this.whiteTv.setSelected(false);
        this.yellowTv.setSelected(true);
        this.greenTv.setSelected(false);
        this.blackIbn.setSelected(false);
        this.light_adjust_view.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.yellow_f8f4ec));
        setDarkIcon();
    }

    public void changeTheme() {
        if (this.mContext.getResources().getColor(C25727R.color.color_f5f6f8) == this.mBookReaderInfo.f87402S.m94677d()) {
            setWhite();
            return;
        }
        if (this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            setDark();
        } else if (this.mContext.getResources().getColor(C25727R.color.color_faf3e3) == this.mBookReaderInfo.f87402S.m94677d()) {
            setYellow();
        } else if (this.mContext.getResources().getColor(C25727R.color.color_add0b2) == this.mBookReaderInfo.f87402S.m94677d()) {
            setGreen();
        }
    }

    public void setOnColorSelectChanged(onColorSelectChanged onColorSelectChanged2) {
        this.mOnColorSelectChanged = onColorSelectChanged2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EpubLightnessPopupWindow(Context context, int layoutId) {
        super(context);
        this.mLightnessSBListener = new SeekBar.OnSeekBarChangeListener() { // from class: com.chaoxing.widget.EpubLightnessPopupWindow.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                EpubLightnessPopupWindow.this.actionListener.m94810j(EnumReaderButton.LightnessSeekBar, seekBar, progress);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        };
        this.mContext = context;
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) context;
        this.actionListener = interfaceC23517j;
        this.mBookReaderInfo = interfaceC23517j.m94802b();
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(layoutId, (ViewGroup) null);
        setContentView(viewInflate);
        setFocusable(false);
        setWidth(-1);
        setHeight(-2);
        this.light_adjust_view = viewInflate.findViewById(C25727R.id.light_adjust_view);
        this.sbLightness = (SeekBar) viewInflate.findViewById(C25727R.id.sb_light_adjust);
        this.whiteTv = (TextView) viewInflate.findViewById(C25727R.id.tv_white);
        this.yellowTv = (TextView) viewInflate.findViewById(C25727R.id.tv_yellow);
        this.greenTv = (TextView) viewInflate.findViewById(C25727R.id.tv_green);
        this.blackIbn = (ImageButton) viewInflate.findViewById(C25727R.id.ib_dark);
        this.lowDarkIv = (ImageView) viewInflate.findViewById(C25727R.id.lum_dark);
        this.highBrightIv = (ImageView) viewInflate.findViewById(C25727R.id.lum_light);
        this.sbLightness.setOnSeekBarChangeListener(this.mLightnessSBListener);
        this.sbLightness.setMax(255);
        this.sbLightness.setProgress(this.mBookReaderInfo.f87402S.m94674a());
        setThumbTheme();
        this.whiteTv.setOnClickListener(this);
        this.yellowTv.setOnClickListener(this);
        this.greenTv.setOnClickListener(this);
        this.blackIbn.setOnClickListener(this);
        changeTheme();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.whiteTv) {
            setWhite();
            onColorSelectChanged oncolorselectchanged = this.mOnColorSelectChanged;
            if (oncolorselectchanged != null) {
                oncolorselectchanged.onColorSelectChanged(0, this.mContext.getResources().getColor(C25727R.color.color_f5f6f8));
            }
        } else if (v11 == this.blackIbn) {
            setDark();
            onColorSelectChanged oncolorselectchanged2 = this.mOnColorSelectChanged;
            if (oncolorselectchanged2 != null) {
                oncolorselectchanged2.onColorSelectChanged(1, this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color));
            }
        } else if (v11 == this.greenTv) {
            setGreen();
            onColorSelectChanged oncolorselectchanged3 = this.mOnColorSelectChanged;
            if (oncolorselectchanged3 != null) {
                oncolorselectchanged3.onColorSelectChanged(0, this.mContext.getResources().getColor(C25727R.color.color_add0b2));
            }
        } else if (v11 == this.yellowTv) {
            setYellow();
            onColorSelectChanged oncolorselectchanged4 = this.mOnColorSelectChanged;
            if (oncolorselectchanged4 != null) {
                oncolorselectchanged4.onColorSelectChanged(0, this.mContext.getResources().getColor(C25727R.color.color_faf3e3));
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    private void setThumbTheme() {
    }
}
