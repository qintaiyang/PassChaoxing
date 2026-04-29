package com.chaoxing.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.reader.bookreader.C23511d;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LightNessSettingFragment extends Fragment implements View.OnClickListener {
    private InterfaceC23517j actionListener;
    private ImageButton blackIbn;
    private TextView greenTv;
    private ImageView highBrightIv;
    private View light_adjust_view;
    private ImageView lowDarkIv;
    private C23512e mBookReaderInfo;
    private Context mContext;
    private SeekBar.OnSeekBarChangeListener mLightnessSBListener = new SeekBar.OnSeekBarChangeListener() { // from class: com.chaoxing.widget.LightNessSettingFragment.2
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            LightNessSettingFragment.this.actionListener.m94810j(EnumReaderButton.LightnessSeekBar, seekBar, progress);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    };
    private onColorSelectChanged mOnColorSelectChanged;
    private View root;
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
        this.light_adjust_view.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.epub_black_title_bar_bg_color));
        setWhiteIcon();
    }

    private void setDarkIcon() {
        this.lowDarkIv.setImageResource(C25727R.drawable.lightness_dark);
        this.highBrightIv.setImageResource(C25727R.drawable.lightness_bright);
        setSeekBarStyle(C25727R.drawable.epub_seekbar_style_ep);
    }

    private void setGreen() {
        this.whiteTv.setSelected(false);
        this.yellowTv.setSelected(false);
        this.greenTv.setSelected(true);
        this.blackIbn.setSelected(false);
        this.light_adjust_view.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.green_cbe9cf));
        setDarkIcon();
    }

    private void setSeekBarStyle(int resId) {
        Rect bounds = this.sbLightness.getProgressDrawable().getBounds();
        this.sbLightness.setProgressDrawable(this.mContext.getResources().getDrawable(resId));
        this.sbLightness.getProgressDrawable().setBounds(bounds);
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
        setSeekBarStyle(C25727R.drawable.epub_seekbar_night_style_ep);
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
        C23512e c23512e = this.mBookReaderInfo;
        if (c23512e == null || c23512e.f87402S == null) {
            return;
        }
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

    public void setActionListener(InterfaceC23517j actionListener) {
        this.actionListener = actionListener;
    }

    public void setBookReaderInfo(C23512e mBookReaderInfo) {
        this.mBookReaderInfo = mBookReaderInfo;
    }

    public void setOnColorSelectChanged(onColorSelectChanged onColorSelectChanged2) {
        this.mOnColorSelectChanged = onColorSelectChanged2;
    }

    private void initViews() {
        C23511d c23511d;
        this.mContext = getActivity();
        this.light_adjust_view = this.root.findViewById(C25727R.id.light_adjust_view);
        this.sbLightness = (SeekBar) this.root.findViewById(C25727R.id.sb_light_adjust);
        this.whiteTv = (TextView) this.root.findViewById(C25727R.id.tv_white);
        this.yellowTv = (TextView) this.root.findViewById(C25727R.id.tv_yellow);
        this.greenTv = (TextView) this.root.findViewById(C25727R.id.tv_green);
        this.blackIbn = (ImageButton) this.root.findViewById(C25727R.id.ib_dark);
        this.lowDarkIv = (ImageView) this.root.findViewById(C25727R.id.lum_dark);
        this.highBrightIv = (ImageView) this.root.findViewById(C25727R.id.lum_light);
        this.sbLightness.setOnSeekBarChangeListener(this.mLightnessSBListener);
        this.sbLightness.setMax(255);
        C23512e c23512e = this.mBookReaderInfo;
        if (c23512e != null && (c23511d = c23512e.f87402S) != null) {
            this.sbLightness.setProgress(c23511d.m94674a());
        }
        this.whiteTv.setOnClickListener(this);
        this.yellowTv.setOnClickListener(this);
        this.greenTv.setOnClickListener(this);
        this.blackIbn.setOnClickListener(this);
        changeTheme();
        this.root.setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.widget.LightNessSettingFragment.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v11, MotionEvent event) {
                return true;
            }
        });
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

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.root = inflater.inflate(C25727R.layout.epub_read_lightness_setting, container, false);
        initViews();
        View view = this.root;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
