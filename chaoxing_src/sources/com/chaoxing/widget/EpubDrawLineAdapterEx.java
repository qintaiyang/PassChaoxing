package com.chaoxing.widget;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.dao.C6826a;
import com.chaoxing.document.BookNote;
import com.chaoxing.reader.document.BookPagesInfo;
import com.chaoxing.reader.document.bookCatelog;
import com.chaoxing.reader.util.C23876b;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubDrawLineAdapterEx extends BaseAdapter {
    private C23876b bitmapManager;
    private C6826a bookNoteDBManager;
    private int layoutResId;
    private Context mContext;
    private LayoutInflater mInflater;
    private int nightModeTextColor;
    private int normalModeTextColor;
    private OnBookLineChangedListener onBookLineChangedListener;
    private String ssid;
    private int mReadMode = 0;
    public List<BookNote> bookNoteList = new ArrayList();
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.chaoxing.widget.EpubDrawLineAdapterEx.1
        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            EpubDrawLineAdapterEx.this.deleteLine(((Integer) v11.getTag()).intValue());
            NBSActionInstrumentation.onClickEventExit();
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnBookLineChangedListener {
        void onChange();

        void onDelete(int pageType, int pageNo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewHolder {
        private TextView tvContent;
        private TextView tvDelete;
        private TextView tvFileId;
        private TextView tvPageNo;

        private ViewHolder() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public void getBookLine(final String ssid) {
        new Thread() { // from class: com.chaoxing.widget.EpubDrawLineAdapterEx.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                ArrayList<BookNote> arrayListM24988e = EpubDrawLineAdapterEx.this.bookNoteDBManager.m24988e(ssid);
                if (arrayListM24988e != null && !arrayListM24988e.isEmpty()) {
                    EpubDrawLineAdapterEx.this.bookNoteList.addAll(arrayListM24988e);
                }
                ((Activity) EpubDrawLineAdapterEx.this.mContext).runOnUiThread(new Runnable() { // from class: com.chaoxing.widget.EpubDrawLineAdapterEx.2.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        EpubDrawLineAdapterEx.this.notifyDataSetChanged();
                        if (EpubDrawLineAdapterEx.this.onBookLineChangedListener != null) {
                            EpubDrawLineAdapterEx.this.onBookLineChangedListener.onChange();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }.start();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<BookNote> list = this.bookNoteList;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.bookNoteList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.bookNoteList.get(position);
    }

    public int getNightModeTextColor() {
        return this.nightModeTextColor;
    }

    public int getNormalModeTextColor() {
        return this.normalModeTextColor;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        BookNote bookNote;
        if (convertView == null) {
            convertView = this.mInflater.inflate(this.layoutResId, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvFileId = (TextView) convertView.findViewById(C25727R.id.tv_fileId);
            viewHolder.tvContent = (TextView) convertView.findViewById(C25727R.id.tv_content);
            viewHolder.tvPageNo = (TextView) convertView.findViewById(C25727R.id.tv_pageNo);
            viewHolder.tvDelete = (TextView) convertView.findViewById(C25727R.id.tvDelete);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        List<BookNote> list = this.bookNoteList;
        if (list != null && !list.isEmpty() && (bookNote = this.bookNoteList.get(position)) != null) {
            viewHolder.tvContent.setText(bookNote.getNote());
            BookPagesInfo bookPagesInfo = new BookPagesInfo();
            bookPagesInfo.setContentID(bookNote.getbContentId());
            bookPagesInfo.setOffset(bookNote.getbOffset());
            bookPagesInfo.setFileID(bookNote.getFileId());
            int iM97001p0 = this.bitmapManager.m97001p0(bookPagesInfo);
            this.bookNoteList.get(position).setPageNo(iM97001p0);
            bookCatelog bookcatelogM96910I = this.bitmapManager.m96910I(iM97001p0);
            if (bookcatelogM96910I != null) {
                viewHolder.tvFileId.setText(bookcatelogM96910I.title);
            }
            if (this.mReadMode == 1) {
                viewHolder.tvFileId.setTextColor(this.nightModeTextColor);
                viewHolder.tvContent.setTextColor(this.nightModeTextColor);
            } else {
                viewHolder.tvFileId.setTextColor(this.normalModeTextColor);
                viewHolder.tvContent.setTextColor(this.normalModeTextColor);
            }
            viewHolder.tvDelete.setTag(Integer.valueOf(position));
            viewHolder.tvDelete.setOnClickListener(this.onClickListener);
        }
        return convertView;
    }

    public void refresh() {
        List<BookNote> list = this.bookNoteList;
        if (list != null && !list.isEmpty()) {
            this.bookNoteList.clear();
        }
        getBookLine(this.ssid);
    }

    public void setBitmapManager(C23876b bitmapManager) {
        this.bitmapManager = bitmapManager;
    }

    public void setNightModeTextColor(int nightModeTextColor) {
        this.nightModeTextColor = nightModeTextColor;
    }

    public void setNormalModeTextColor(int normalModeTextColor) {
        this.normalModeTextColor = normalModeTextColor;
    }

    public void setOnDeleteBookLineListener(OnBookLineChangedListener onDeleteBookLineListener) {
        this.onBookLineChangedListener = onDeleteBookLineListener;
    }

    public void setReadMode(int readMode) {
        this.mReadMode = readMode;
    }

    public EpubDrawLineAdapterEx(Context context, int textViewResourceId, String ssId) {
        this.mContext = context;
        this.bookNoteDBManager = new C6826a(context);
        this.layoutResId = textViewResourceId;
        this.mInflater = LayoutInflater.from(context);
        this.ssid = ssId;
        getBookLine(ssId);
        this.nightModeTextColor = this.mContext.getResources().getColor(C25727R.color.epub_black_content_text_color);
        this.normalModeTextColor = this.mContext.getResources().getColor(C25727R.color.color_666666);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteLine(int position) {
        BookNote bookNote = (BookNote) getItem(position);
        if (this.bookNoteDBManager.m24986c(bookNote.getBookId(), bookNote.getFileId(), bookNote.getbContentId(), bookNote.geteContentId(), bookNote.getbOffset(), bookNote.geteOffset()) > 0) {
            this.bookNoteList.remove(position);
            sendBroadCast();
            notifyDataSetChanged();
            OnBookLineChangedListener onBookLineChangedListener = this.onBookLineChangedListener;
            if (onBookLineChangedListener != null) {
                onBookLineChangedListener.onChange();
            }
        }
    }

    private void sendBroadCast() {
    }
}
