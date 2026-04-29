package com.chaoxing.widget;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.chaoxing.reader.C23772p;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.note.C23760b;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteLineSizePopupWindow extends C23772p {
    private InterfaceC23517j actionListener;
    private ListView lvNoteLineSizeList;
    private C23760b mAdapter;
    private Context mContext;
    private RelativeLayout mLayoutNoteLineSizeWinBack;
    private int mReadMode;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class NoteLineSizeItemClickListener implements AdapterView.OnItemClickListener {
        public NoteLineSizeItemClickListener() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            NoteLineSizePopupWindow.this.actionListener.m94810j(EnumReaderButton.NoteLineSize, view, position);
            NoteLineSizePopupWindow.this.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    private void adjustViews() {
        if (this.mReadMode == 1) {
            this.mLayoutNoteLineSizeWinBack.setBackgroundResource(C25727R.drawable.epub_lum_back_nightmode);
        } else {
            this.mLayoutNoteLineSizeWinBack.setBackgroundResource(C25727R.drawable.epub_lum_back);
        }
    }

    private void injectViews() {
        this.mLayoutNoteLineSizeWinBack = (RelativeLayout) this.mPopubView.findViewById(C25727R.id.win_back);
        this.lvNoteLineSizeList = (ListView) this.mPopubView.findViewById(C25727R.id.note_line_size_list);
    }

    public void setNoteLineSizeAdapter(C23760b adapter) {
        this.mAdapter = adapter;
    }

    public void setReadMode(int readMode) {
        this.mReadMode = readMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NoteLineSizePopupWindow(Context context, View anchor, View popupView) {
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
        this.lvNoteLineSizeList.setAdapter((ListAdapter) this.mAdapter);
        this.lvNoteLineSizeList.setOnItemClickListener(new NoteLineSizeItemClickListener());
        adjustViews();
    }
}
