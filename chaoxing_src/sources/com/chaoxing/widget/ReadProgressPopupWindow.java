package com.chaoxing.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.document.PageInfo;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReadProgressPopupWindow extends PopupWindow {
    private InterfaceC23517j actionListener;
    private Button btnGotoPage;
    private View.OnClickListener gotoPageListener;
    private C23512e mBookReaderInfo;
    private SeekBar.OnSeekBarChangeListener mLightnessSBListener;
    private SeekBar sbReadProgress;

    /* JADX WARN: Multi-variable type inference failed */
    public ReadProgressPopupWindow(Context context, int layoutId) {
        super(context);
        this.mLightnessSBListener = new SeekBar.OnSeekBarChangeListener() { // from class: com.chaoxing.widget.ReadProgressPopupWindow.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    int i11 = ReadProgressPopupWindow.this.mBookReaderInfo.f87426x + progress;
                    ReadProgressPopupWindow.this.btnGotoPage.setText(i11 + "/" + ReadProgressPopupWindow.this.mBookReaderInfo.f87422t);
                    ReadProgressPopupWindow.this.actionListener.m94810j(EnumReaderButton.ReadProgresseSeekBar, seekBar, progress);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (ReadProgressPopupWindow.this.actionListener != null) {
                    ReadProgressPopupWindow.this.actionListener.m94810j(EnumReaderButton.ReadProgresseSeekBar, seekBar, -1);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }
        };
        this.gotoPageListener = new View.OnClickListener() { // from class: com.chaoxing.widget.ReadProgressPopupWindow.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (ReadProgressPopupWindow.this.actionListener != null) {
                    ReadProgressPopupWindow.this.actionListener.m94810j(EnumReaderButton.PageNum, v11, 0);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        };
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) context;
        this.actionListener = interfaceC23517j;
        this.mBookReaderInfo = interfaceC23517j.m94802b();
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(layoutId, (ViewGroup) null);
        setContentView(viewGroup);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setAnimationStyle(C25727R.style.popupwindow_bottom_anmation);
        this.sbReadProgress = (SeekBar) viewGroup.findViewById(C25727R.id.sb_read_progress);
        this.btnGotoPage = (Button) viewGroup.findViewById(C25727R.id.btn_goto_page);
        this.sbReadProgress.setOnSeekBarChangeListener(this.mLightnessSBListener);
        this.btnGotoPage.setOnClickListener(this.gotoPageListener);
        C23512e c23512e = this.mBookReaderInfo;
        PageInfo pageInfo = c23512e.f87428z;
        int i11 = pageInfo.pageNo;
        int i12 = pageInfo.pageType;
        if (i12 < 6) {
            i11 = 1;
        } else if (i12 > 6) {
            i11 = c23512e.f87422t - c23512e.f87426x;
        }
        this.sbReadProgress.setMax(c23512e.f87422t - c23512e.f87426x);
        this.sbReadProgress.setProgress(i11);
        this.btnGotoPage.setText(i11 + "/" + this.mBookReaderInfo.f87422t);
        if (this.mBookReaderInfo.f87402S.m94681h() == 0) {
            viewGroup.setBackgroundResource(C25727R.drawable.reader_toolbar_bottom_bg);
            this.sbReadProgress.setThumb(context.getResources().getDrawable(C25727R.drawable.epub_progress_swipe_point));
            this.sbReadProgress.setProgressDrawable(context.getResources().getDrawable(C25727R.drawable.seekbar_style_ep));
            this.btnGotoPage.setBackgroundResource(C25727R.drawable.border_blue);
            this.btnGotoPage.setTextColor(context.getResources().getColor(C25727R.color.normal_blue));
            int iM23592a = (int) C6514d.m23592a(context, 5.0f);
            this.btnGotoPage.setPadding(iM23592a, iM23592a, iM23592a, iM23592a);
            return;
        }
        if (this.mBookReaderInfo.f87402S.m94681h() == 1) {
            viewGroup.setBackgroundResource(C25727R.drawable.reader_toolbar_bottom_bg_night);
            this.sbReadProgress.setThumb(context.getResources().getDrawable(C25727R.drawable.progress_swipe_point_night));
            this.sbReadProgress.setProgressDrawable(context.getResources().getDrawable(C25727R.drawable.seekbar_style_ep_night));
            this.btnGotoPage.setBackgroundResource(C25727R.drawable.border_blue_night);
            this.btnGotoPage.setTextColor(context.getResources().getColor(C25727R.color.night_blue));
            int iM23592a2 = (int) C6514d.m23592a(context, 5.0f);
            this.btnGotoPage.setPadding(iM23592a2, iM23592a2, iM23592a2, iM23592a2);
        }
    }
}
