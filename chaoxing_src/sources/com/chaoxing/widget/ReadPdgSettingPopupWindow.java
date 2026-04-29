package com.chaoxing.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReadPdgSettingPopupWindow extends PopupWindow {
    private InterfaceC23517j actionListener;
    private C23512e mBookReaderInfo;
    private Context mContext;
    private RadioGroup.OnCheckedChangeListener onCheckedChangeListener;
    private RadioButton[] rbPageTurningModes;
    private RadioButton[] rbScreenCloseModes;
    private RadioGroup rgPageTurningMode;
    private RadioGroup rgScreenCloseMode;

    private void setScreenCloseMode(int screenCloseMode) {
        if (screenCloseMode >= 0 && screenCloseMode <= 2) {
            this.rbScreenCloseModes[screenCloseMode].setChecked(true);
        } else if (screenCloseMode > 2) {
            this.rbScreenCloseModes[4].setChecked(true);
        }
    }

    private void setPageTurningMode(int pageTurningMode) {
        if (pageTurningMode >= 0) {
            RadioButton[] radioButtonArr = this.rbPageTurningModes;
            if (pageTurningMode < radioButtonArr.length) {
                radioButtonArr[pageTurningMode].setChecked(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReadPdgSettingPopupWindow(Context context, int layoutId) {
        super(context);
        this.onCheckedChangeListener = new RadioGroup.OnCheckedChangeListener() { // from class: com.chaoxing.widget.ReadPdgSettingPopupWindow.1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (ReadPdgSettingPopupWindow.this.actionListener == null) {
                    return;
                }
                if (group.getId() == C25727R.id.rg_page_mode) {
                    if (checkedId == C25727R.id.rb_page_mode_book) {
                        ReadPdgSettingPopupWindow.this.actionListener.m94810j(EnumReaderButton.PageMode, group, 1);
                    } else if (checkedId == C25727R.id.rb_page_mode_hor) {
                        ReadPdgSettingPopupWindow.this.actionListener.m94810j(EnumReaderButton.PageMode, group, 0);
                    } else if (checkedId == C25727R.id.rb_page_mode_ver) {
                        ReadPdgSettingPopupWindow.this.actionListener.m94810j(EnumReaderButton.PageMode, group, 2);
                    }
                } else if (group.getId() == C25727R.id.rg_screen_close_mode) {
                    if (checkedId == C25727R.id.rb_screen_close_time_sys) {
                        ReadPdgSettingPopupWindow.this.actionListener.m94810j(EnumReaderButton.ScreenCloseMode, group, 0);
                    } else if (checkedId == C25727R.id.rb_screen_close_time_5m) {
                        ReadPdgSettingPopupWindow.this.actionListener.m94810j(EnumReaderButton.ScreenCloseMode, group, 1);
                    } else if (checkedId == C25727R.id.rb_screen_close_time_10m) {
                        ReadPdgSettingPopupWindow.this.actionListener.m94810j(EnumReaderButton.ScreenCloseMode, group, 2);
                    } else if (checkedId == C25727R.id.rb_screen_close_time_not) {
                        ReadPdgSettingPopupWindow.this.actionListener.m94810j(EnumReaderButton.ScreenCloseMode, group, 100);
                    }
                }
                ReadPdgSettingPopupWindow.this.dismiss();
            }
        };
        this.mContext = context;
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) context;
        this.actionListener = interfaceC23517j;
        this.mBookReaderInfo = interfaceC23517j.m94802b();
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(layoutId, (ViewGroup) null);
        setContentView(viewGroup);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setAnimationStyle(C25727R.style.popupwindow_bottom_anmation);
        this.rgPageTurningMode = (RadioGroup) viewGroup.findViewById(C25727R.id.rg_page_mode);
        this.rgScreenCloseMode = (RadioGroup) viewGroup.findViewById(C25727R.id.rg_screen_close_mode);
        this.rgPageTurningMode.setOnCheckedChangeListener(this.onCheckedChangeListener);
        this.rgScreenCloseMode.setOnCheckedChangeListener(this.onCheckedChangeListener);
        RadioButton[] radioButtonArr = new RadioButton[3];
        this.rbPageTurningModes = radioButtonArr;
        this.rbScreenCloseModes = new RadioButton[5];
        radioButtonArr[0] = (RadioButton) viewGroup.findViewById(C25727R.id.rb_page_mode_hor);
        this.rbPageTurningModes[1] = (RadioButton) viewGroup.findViewById(C25727R.id.rb_page_mode_book);
        this.rbPageTurningModes[2] = (RadioButton) viewGroup.findViewById(C25727R.id.rb_page_mode_ver);
        this.rbScreenCloseModes[0] = (RadioButton) viewGroup.findViewById(C25727R.id.rb_screen_close_time_sys);
        this.rbScreenCloseModes[1] = (RadioButton) viewGroup.findViewById(C25727R.id.rb_screen_close_time_5m);
        this.rbScreenCloseModes[2] = (RadioButton) viewGroup.findViewById(C25727R.id.rb_screen_close_time_10m);
        this.rbScreenCloseModes[4] = (RadioButton) viewGroup.findViewById(C25727R.id.rb_screen_close_time_not);
        setPageTurningMode(this.mBookReaderInfo.f87402S.m94680g());
        setScreenCloseMode(this.mBookReaderInfo.f87402S.m94683j());
    }
}
