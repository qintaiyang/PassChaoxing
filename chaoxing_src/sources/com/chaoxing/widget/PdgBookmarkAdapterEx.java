package com.chaoxing.widget;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.dao.C6827b;
import com.chaoxing.document.BookmarkElement;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PdgBookmarkAdapterEx extends BookmarkAdapterEx {
    private int layoutResId;
    private C23512e mBookReaderInfo;
    private Context mContext;
    private LayoutInflater mInflater;
    private int nightModeTextColor;
    private int normalModeTextColor;
    private OnBookmarkChangedListener onBookmarkChangedListener;
    private InterfaceC23517j readerListener;
    private String ssid;
    private int mReadMode = 0;
    Comparator<BookmarkElement> comp = new Comparator<BookmarkElement>() { // from class: com.chaoxing.widget.PdgBookmarkAdapterEx.2
        @Override // java.util.Comparator
        public int compare(BookmarkElement lhs, BookmarkElement rhs) {
            return lhs.getPageType() == rhs.getPageType() ? Integer.compare(lhs.getPageNo(), rhs.getPageNo()) : Integer.compare(lhs.getPageType(), rhs.getPageType());
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnBookmarkChangedListener {
        void onChange();

        void onDelete(int pageType, int pageNo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewHolder {
        public ImageView ivDel;
        public TextView note_tv_time;
        public TextView tvPageNum;
        public TextView tvPageType;

        private ViewHolder() {
        }
    }

    public PdgBookmarkAdapterEx() {
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx, android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx
    public void getBookmark(String ssid) {
        Cursor cursorM25001g = this.bookmarkMgr.m25001g(ssid);
        if (cursorM25001g.moveToFirst()) {
            do {
                this.mBookmarkList.add(new BookmarkElement(cursorM25001g.getString(0), cursorM25001g.getString(1), cursorM25001g.getInt(2), cursorM25001g.getInt(3), cursorM25001g.getString(4), cursorM25001g.getString(5), cursorM25001g.getLong(6), cursorM25001g.getLong(7)));
            } while (cursorM25001g.moveToNext());
            cursorM25001g.close();
        } else {
            cursorM25001g.close();
        }
        Collections.sort(this.mBookmarkList, this.comp);
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx, android.widget.Adapter
    public int getCount() {
        return this.mBookmarkList.size();
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx
    public int getNightModeTextColor() {
        return this.nightModeTextColor;
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx
    public int getNormalModeTextColor() {
        return this.normalModeTextColor;
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx, android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        if (convertView == null) {
            convertView = this.mInflater.inflate(this.layoutResId, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvPageType = (TextView) convertView.findViewById(C25727R.id.note_tv_pageType);
            viewHolder.note_tv_time = (TextView) convertView.findViewById(C25727R.id.note_tv_time);
            viewHolder.tvPageNum = (TextView) convertView.findViewById(C25727R.id.note_tv_pageNum);
            viewHolder.ivDel = (ImageView) convertView.findViewById(C25727R.id.imageDelete);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        BookmarkElement bookmarkElement = this.mBookmarkList.get(position);
        int pageType = bookmarkElement.getPageType();
        int pageNo = bookmarkElement.getPageNo();
        long updateTime = bookmarkElement.getUpdateTime();
        String strM25006l = this.bookmarkMgr.m25006l(pageType);
        if (strM25006l.length() > 2 && strM25006l.endsWith("页")) {
            strM25006l = strM25006l.substring(0, strM25006l.length() - 1);
        }
        if (this.mReadMode == 1) {
            viewHolder.tvPageType.setTextColor(this.nightModeTextColor);
        } else {
            viewHolder.tvPageType.setTextColor(this.normalModeTextColor);
        }
        viewHolder.tvPageType.setText(strM25006l);
        String string = DateFormat.format(C37317b.f137893b, updateTime).toString();
        if (DateFormat.format(C37317b.f137893b, System.currentTimeMillis()).toString().equals(string)) {
            string = "今天";
        }
        viewHolder.note_tv_time.setText(string);
        viewHolder.tvPageNum.setText(String.valueOf(pageNo));
        if (this.isEditable) {
            viewHolder.ivDel.setVisibility(0);
        } else {
            viewHolder.ivDel.setVisibility(8);
        }
        viewHolder.ivDel.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.PdgBookmarkAdapterEx.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                C6778g.m24682d().m24683a(new AlertDialog.Builder(PdgBookmarkAdapterEx.this.mInflater.getContext()).setTitle(C25727R.string.warning).setMessage(C25727R.string.delete_bookmark_alert).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.chaoxing.widget.PdgBookmarkAdapterEx.1.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialoginterface, int i11) {
                        ViewOnClickListenerC251431 viewOnClickListenerC251431 = ViewOnClickListenerC251431.this;
                        BookmarkElement bookmarkElement2 = PdgBookmarkAdapterEx.this.mBookmarkList.get(position);
                        String str = bookmarkElement2.getssId();
                        bookmarkElement2.getbookmarkTitle();
                        if (!PdgBookmarkAdapterEx.this.bookmarkMgr.m24997c(str, bookmarkElement2.pageType, bookmarkElement2.pageNo)) {
                            C6518a.m23605j(PdgBookmarkAdapterEx.this.mInflater.getContext(), C25727R.string.delete_bookmark_fail).m23623s();
                            return;
                        }
                        ViewOnClickListenerC251431 viewOnClickListenerC2514312 = ViewOnClickListenerC251431.this;
                        PdgBookmarkAdapterEx.this.mBookmarkList.remove(position);
                        PdgBookmarkAdapterEx.this.notifyDataSetChanged();
                        if (PdgBookmarkAdapterEx.this.onBookmarkChangedListener != null) {
                            PdgBookmarkAdapterEx.this.onBookmarkChangedListener.onDelete(bookmarkElement2.getPageType(), bookmarkElement2.getPageNo());
                        }
                    }
                }).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.chaoxing.widget.PdgBookmarkAdapterEx.1.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialoginterface, int i11) {
                    }
                }).show());
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        return convertView;
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx
    public void refresh() {
        this.mBookmarkList.clear();
        getBookmark(this.ssid);
        notifyDataSetChanged();
        OnBookmarkChangedListener onBookmarkChangedListener = this.onBookmarkChangedListener;
        if (onBookmarkChangedListener != null) {
            onBookmarkChangedListener.onChange();
        }
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx
    public void setNightModeTextColor(int nightModeTextColor) {
        this.nightModeTextColor = nightModeTextColor;
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx
    public void setNormalModeTextColor(int normalModeTextColor) {
        this.normalModeTextColor = normalModeTextColor;
    }

    public void setOnDeleteBookmarkListener(OnBookmarkChangedListener onDeleteBookmarkListener) {
        this.onBookmarkChangedListener = onDeleteBookmarkListener;
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx
    public void setReadMode(int readMode) {
        this.mReadMode = readMode;
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx, android.widget.Adapter
    public Object getItem(int position) {
        return Integer.valueOf(position);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PdgBookmarkAdapterEx(Context context, int textViewResourceId, String ssId, C6827b bookmarkMgr) {
        this.mContext = context;
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) context;
        this.readerListener = interfaceC23517j;
        this.mBookReaderInfo = interfaceC23517j.m94802b();
        this.layoutResId = textViewResourceId;
        this.mInflater = LayoutInflater.from(context);
        this.ssid = ssId;
        this.bookmarkMgr = bookmarkMgr;
        this.mBookmarkList = new ArrayList();
        getBookmark(this.ssid);
        this.nightModeTextColor = this.mContext.getResources().getColor(C25727R.color.night_mode_text_color);
        this.normalModeTextColor = this.mContext.getResources().getColor(C25727R.color.read_set_text_color);
    }
}
