package com.chaoxing.widget;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.chaoxing.dao.C6827b;
import com.chaoxing.document.BookmarkElement;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.document.bookCatelog;
import com.chaoxing.reader.util.C23876b;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubBookmarkAdapterEx extends BookmarkAdapterEx {
    private int layoutResId;
    private C23512e mBookReaderInfo;
    private Context mContext;
    private LayoutInflater mInflater;
    private int nightModeTextColor;
    private int normalModeTextColor;
    private int normalPageNoColor;
    private OnBookmarkChangedListener onBookmarkChangedListener;
    private InterfaceC23517j readerListener;
    private String ssid;
    private int mReadMode = 0;
    Comparator<BookmarkElement> comp = new Comparator<BookmarkElement>() { // from class: com.chaoxing.widget.EpubBookmarkAdapterEx.2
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
        public TextView note_tv_time;
        public TextView tvPageNo;
        public TextView tvPageType;

        private ViewHolder() {
        }
    }

    public EpubBookmarkAdapterEx() {
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx, android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx
    public void getBookmark(final String ssid) {
        new Thread() { // from class: com.chaoxing.widget.EpubBookmarkAdapterEx.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Cursor cursorM25001g = EpubBookmarkAdapterEx.this.bookmarkMgr.m25001g(ssid);
                if (cursorM25001g.moveToFirst()) {
                    do {
                        EpubBookmarkAdapterEx.this.mBookmarkList.add(new BookmarkElement(cursorM25001g.getString(0), cursorM25001g.getString(1), cursorM25001g.getInt(2), cursorM25001g.getInt(3), cursorM25001g.getString(4), cursorM25001g.getString(5), cursorM25001g.getLong(6), cursorM25001g.getLong(7)));
                    } while (cursorM25001g.moveToNext());
                    cursorM25001g.close();
                } else {
                    cursorM25001g.close();
                }
                EpubBookmarkAdapterEx epubBookmarkAdapterEx = EpubBookmarkAdapterEx.this;
                Collections.sort(epubBookmarkAdapterEx.mBookmarkList, epubBookmarkAdapterEx.comp);
                ((Activity) EpubBookmarkAdapterEx.this.mContext).runOnUiThread(new Runnable() { // from class: com.chaoxing.widget.EpubBookmarkAdapterEx.1.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        EpubBookmarkAdapterEx.this.notifyDataSetChanged();
                        if (EpubBookmarkAdapterEx.this.onBookmarkChangedListener != null) {
                            EpubBookmarkAdapterEx.this.onBookmarkChangedListener.onChange();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }.start();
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
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        bookCatelog bookcatelogM96910I;
        if (convertView == null) {
            convertView = this.mInflater.inflate(this.layoutResId, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvPageType = (TextView) convertView.findViewById(C25727R.id.note_tv_pageType);
            viewHolder.note_tv_time = (TextView) convertView.findViewById(C25727R.id.note_tv_time);
            viewHolder.tvPageNo = (TextView) convertView.findViewById(C25727R.id.note_tv_pageNo);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        BookmarkElement bookmarkElement = this.mBookmarkList.get(position);
        int pageNo = bookmarkElement.getPageNo();
        if (this.mReadMode == 1) {
            viewHolder.tvPageType.setTextColor(this.nightModeTextColor);
            viewHolder.note_tv_time.setTextColor(this.nightModeTextColor);
            viewHolder.tvPageNo.setTextColor(this.nightModeTextColor);
        } else {
            viewHolder.tvPageType.setTextColor(this.normalModeTextColor);
            viewHolder.note_tv_time.setTextColor(this.normalModeTextColor);
            viewHolder.tvPageNo.setTextColor(this.normalPageNoColor);
        }
        C23876b c23876b = this.bitmapManager;
        if (c23876b != null && (bookcatelogM96910I = c23876b.m96910I(pageNo)) != null) {
            viewHolder.tvPageType.setText(bookcatelogM96910I.title);
        }
        viewHolder.note_tv_time.setText(bookmarkElement.getbookmarkTitle());
        viewHolder.tvPageNo.setText(String.valueOf(pageNo));
        return convertView;
    }

    @Override // com.chaoxing.widget.BookmarkAdapterEx
    public void refresh() {
        this.mBookmarkList.clear();
        getBookmark(this.ssid);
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
    public EpubBookmarkAdapterEx(Context context, int textViewResourceId, String ssId, C6827b bookmarkMgr) {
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
        this.nightModeTextColor = this.mContext.getResources().getColor(C25727R.color.epub_black_content_text_color);
        this.normalModeTextColor = this.mContext.getResources().getColor(C25727R.color.color_666666);
        this.normalPageNoColor = this.mContext.getResources().getColor(C25727R.color.color_999999);
    }
}
