package com.chaoxing.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.reader.C23772p;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteColorPopupWindow extends C23772p {
    private InterfaceC23517j actionListener;
    private ImageButton ibtnBlk;
    private ImageButton ibtnBlu;
    private ImageButton ibtnGrn;
    private ImageButton ibtnRed;
    private ImageButton ibtnYel;
    private Context mContext;
    private LinearLayout mLayoutNoteColorWinBack;
    private int mReadMode;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class NoteColorBtnListener implements View.OnClickListener {
        public NoteColorBtnListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            NoteColorPopupWindow.this.setColorDefaultBgP();
            int i11 = -2130771968;
            if (C25727R.id.mNoteColorDlgToRed == id2) {
                NoteColorPopupWindow.this.ibtnRed.setBackgroundResource(C25727R.drawable.stocke_red_bg_xml);
            } else if (C25727R.id.mNoteColorDlgToGrn == id2) {
                NoteColorPopupWindow.this.ibtnGrn.setBackgroundResource(C25727R.drawable.stocke_grn_bg_xml);
                i11 = -2143944893;
            } else if (C25727R.id.mNoteColorDlgToBlu == id2) {
                NoteColorPopupWindow.this.ibtnBlu.setBackgroundResource(C25727R.drawable.stocke_blue_bg_xml);
                i11 = -2147483393;
            } else if (C25727R.id.mNoteColorDlgToBlk == id2) {
                NoteColorPopupWindow.this.ibtnBlk.setBackgroundResource(C25727R.drawable.stocke_blk_bg_xml);
                i11 = Integer.MIN_VALUE;
            } else if (C25727R.id.mNoteColorDlgToYel == id2) {
                NoteColorPopupWindow.this.ibtnYel.setBackgroundResource(C25727R.drawable.stocke_yel_bg_xml);
                i11 = -2130706688;
            }
            NoteColorPopupWindow.this.actionListener.m94810j(EnumReaderButton.NoteColor, v11, i11);
            NoteColorPopupWindow.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    private void adjustViews() {
        if (this.mReadMode == 1) {
            this.mLayoutNoteColorWinBack.setBackgroundResource(C25727R.drawable.epub_lum_back_nightmode);
        } else {
            this.mLayoutNoteColorWinBack.setBackgroundResource(C25727R.drawable.epub_lum_back);
        }
    }

    private void injectViews() {
        this.mLayoutNoteColorWinBack = (LinearLayout) this.mPopubView.findViewById(C25727R.id.note_color_win_back);
        this.ibtnRed = (ImageButton) this.mPopubView.findViewById(C25727R.id.mNoteColorDlgToRed);
        this.ibtnYel = (ImageButton) this.mPopubView.findViewById(C25727R.id.mNoteColorDlgToYel);
        this.ibtnBlu = (ImageButton) this.mPopubView.findViewById(C25727R.id.mNoteColorDlgToBlu);
        this.ibtnGrn = (ImageButton) this.mPopubView.findViewById(C25727R.id.mNoteColorDlgToGrn);
        this.ibtnBlk = (ImageButton) this.mPopubView.findViewById(C25727R.id.mNoteColorDlgToBlk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColorDefaultBgP() {
        this.ibtnBlk.setBackgroundColor(-16777216);
        this.ibtnRed.setBackgroundColor(SupportMenu.CATEGORY_MASK);
        this.ibtnYel.setBackgroundColor(-256);
        this.ibtnGrn.setBackgroundColor(-16711936);
        this.ibtnBlu.setBackgroundColor(-16776961);
    }

    public void setReadMode(int readMode) {
        this.mReadMode = readMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NoteColorPopupWindow(Context context, View anchor, View popupView) {
        super(anchor, popupView);
        this.mReadMode = 0;
        this.mContext = context;
        this.actionListener = (InterfaceC23517j) context;
        setMode(1);
    }

    @Override // com.chaoxing.reader.C23772p
    public void initViews() {
        super.initViews();
        injectViews();
        NoteColorBtnListener noteColorBtnListener = new NoteColorBtnListener();
        this.ibtnRed.setOnClickListener(noteColorBtnListener);
        this.ibtnBlk.setOnClickListener(noteColorBtnListener);
        this.ibtnBlu.setOnClickListener(noteColorBtnListener);
        this.ibtnGrn.setOnClickListener(noteColorBtnListener);
        this.ibtnYel.setOnClickListener(noteColorBtnListener);
        adjustViews();
        setColorDefaultBgP();
    }
}
