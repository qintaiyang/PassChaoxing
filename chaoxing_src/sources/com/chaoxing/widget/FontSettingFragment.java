package com.chaoxing.widget;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.widget.FontSizeSelectView;
import com.fanzhou.C25727R;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FontSettingFragment extends Fragment implements View.OnClickListener {
    private InterfaceC23517j actionListener;
    private ImageView addIv;
    private LinearLayout fontBgLayout;
    private int fontSize;
    private C23512e mBookReaderInfo;
    private Context mContext;
    private FontSizeSelectView mFontSizeSelectView;
    private TextView pageStyleTv;
    private ImageView subIv;
    private SwitchButton switchButton;
    private int switchButtonState;

    public static FontSettingFragment getInstance(int fontSize, int switchButtonState) {
        FontSettingFragment fontSettingFragment = new FontSettingFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("fontSize", fontSize);
        bundle.putInt("switchState", switchButtonState);
        fontSettingFragment.setArguments(bundle);
        return fontSettingFragment;
    }

    private void setDarkTheme() throws Resources.NotFoundException {
        this.pageStyleTv.setTextColor(this.mContext.getResources().getColor(C25727R.color.color_666666));
        this.addIv.setImageResource(C25727R.drawable.font_size_black_add);
        this.subIv.setImageResource(C25727R.drawable.font_size_black_sub);
    }

    private void setWhiteTheme() throws Resources.NotFoundException {
        this.pageStyleTv.setTextColor(this.mContext.getResources().getColor(C25727R.color.color_999999));
        this.addIv.setImageResource(C25727R.drawable.font_size_white_add);
        this.subIv.setImageResource(C25727R.drawable.font_size_white_sub);
    }

    public void changeTheme() throws Resources.NotFoundException {
        if (this.mContext.getResources().getColor(C25727R.color.color_f5f6f8) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.fontBgLayout.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.white));
            this.mFontSizeSelectView.setThumbBitmap(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C25727R.drawable.epub_white_thumb));
            this.mFontSizeSelectView.setThumbBgColor(this.mContext.getResources().getColor(C25727R.color.thumb_white_color));
            setDarkTheme();
            return;
        }
        if (this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.fontBgLayout.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.epub_black_title_bar_bg_color));
            this.mFontSizeSelectView.setThumbBitmap(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C25727R.drawable.epub_black_thumb));
            this.mFontSizeSelectView.setThumbBgColor(this.mContext.getResources().getColor(C25727R.color.color_666666));
            setWhiteTheme();
            return;
        }
        if (this.mContext.getResources().getColor(C25727R.color.color_faf3e3) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.fontBgLayout.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.yellow_f8f4ec));
            this.mFontSizeSelectView.setThumbBitmap(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C25727R.drawable.epub_yellow_thumb));
            this.mFontSizeSelectView.setThumbBgColor(this.mContext.getResources().getColor(C25727R.color.thumb_yellow_color));
            setDarkTheme();
            return;
        }
        if (this.mContext.getResources().getColor(C25727R.color.color_add0b2) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.fontBgLayout.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.green_cbe9cf));
            this.mFontSizeSelectView.setThumbBitmap(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C25727R.drawable.epub_green_thumb));
            this.mFontSizeSelectView.setThumbBgColor(this.mContext.getResources().getColor(C25727R.color.thumb_green_color));
            setDarkTheme();
        }
    }

    public void setActionListener(InterfaceC23517j actionListener) {
        this.actionListener = actionListener;
    }

    public void setBookReaderInfo(C23512e mBookReaderInfo) {
        this.mBookReaderInfo = mBookReaderInfo;
    }

    public void setSelectFont(int value) {
        this.mFontSizeSelectView.setFontLevel(value);
    }

    public void setSwitchButtonAnimationDuration() {
        SwitchButton switchButton = this.switchButton;
        if (switchButton != null) {
            switchButton.setAnimationDuration(0L);
        }
    }

    public void setSwitchButtonState(int value) {
        SwitchButton switchButton = this.switchButton;
        if (switchButton != null) {
            switchButton.setChecked(value == 1);
        }
    }

    private void initView(View view) throws Resources.NotFoundException {
        this.mContext = getActivity();
        this.fontBgLayout = (LinearLayout) view.findViewById(C25727R.id.fontBg);
        this.switchButton = (SwitchButton) view.findViewById(C25727R.id.switchBtn);
        this.pageStyleTv = (TextView) view.findViewById(C25727R.id.pageStyleTv);
        this.subIv = (ImageView) view.findViewById(C25727R.id.fontSubIv);
        this.addIv = (ImageView) view.findViewById(C25727R.id.fontAddIv);
        this.mFontSizeSelectView = (FontSizeSelectView) view.findViewById(C25727R.id.fontSizeSelectView);
        this.switchButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.chaoxing.widget.FontSettingFragment.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                FontSettingFragment.this.switchButton.setAnimationDuration(200L);
                if (FontSettingFragment.this.actionListener != null) {
                    FontSettingFragment.this.actionListener.m94810j(EnumReaderButton.PageMode, compoundButton, z11 ? 1 : 0);
                }
            }
        });
        changeTheme();
        setSelectFont(this.fontSize);
        setSwitchButtonAnimationDuration();
        setSwitchButtonState(this.switchButtonState);
        this.mFontSizeSelectView.setOnFontSizeChangeListener(new FontSizeSelectView.FontSizeChangeListener() { // from class: com.chaoxing.widget.FontSettingFragment.3
            @Override // com.chaoxing.widget.FontSizeSelectView.FontSizeChangeListener
            public void onFontSizeChange(int level) {
                if (FontSettingFragment.this.actionListener != null) {
                    FontSettingFragment.this.actionListener.m94810j(EnumReaderButton.EpubZoom, FontSettingFragment.this.mFontSizeSelectView, level);
                }
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.fontSize = arguments.getInt("fontSize");
            this.switchButtonState = arguments.getInt("switchState");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.font_settings, container, false);
        initView(viewInflate);
        viewInflate.setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.widget.FontSettingFragment.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v11, MotionEvent event) {
                return true;
            }
        });
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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
