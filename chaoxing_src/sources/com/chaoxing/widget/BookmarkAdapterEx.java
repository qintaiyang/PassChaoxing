package com.chaoxing.widget;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.dao.C6827b;
import com.chaoxing.document.BookmarkElement;
import com.chaoxing.reader.util.C23876b;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookmarkAdapterEx extends BaseAdapter {
    public C23876b bitmapManager;
    public C6827b bookmarkMgr;
    public boolean isEditable;
    public boolean isTitleEditable;
    private int layoutResId;
    public List<BookmarkElement> mBookmarkList;
    private Context mContext;
    private LayoutInflater mInflater;
    private int mReadMode;
    private int nightModeTextColor;
    private int normalModeTextColor;
    private OnBookmarkChangedListener onBookmarkChangedListener;
    private String ssid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnBookmarkChangedListener {
        void onChange();

        void onDelete(int pageType, int pageNo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewHolder {
        EditText editTitle;
        ImageView icon;
        TextView textRemark;
        TextView textTitle;
        TextView titleTv;

        private ViewHolder() {
        }
    }

    public BookmarkAdapterEx() {
        this.bookmarkMgr = null;
        this.isEditable = false;
        this.isTitleEditable = true;
        this.mReadMode = 0;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public void getBookmark(String ssid) {
        Cursor cursorM25001g = this.bookmarkMgr.m25001g(ssid);
        if (!cursorM25001g.moveToFirst()) {
            cursorM25001g.close();
            return;
        }
        do {
            this.mBookmarkList.add(new BookmarkElement(cursorM25001g.getString(0), cursorM25001g.getString(1), cursorM25001g.getInt(2), cursorM25001g.getInt(3), cursorM25001g.getString(4), cursorM25001g.getString(5), cursorM25001g.getLong(6), cursorM25001g.getLong(7)));
        } while (cursorM25001g.moveToNext());
        cursorM25001g.close();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mBookmarkList.size();
    }

    public int getNightModeTextColor() {
        return this.nightModeTextColor;
    }

    public int getNormalModeTextColor() {
        return this.normalModeTextColor;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        BookmarkElement bookmarkElement = this.mBookmarkList.get(position);
        View viewInflate = this.mInflater.inflate(this.layoutResId, (ViewGroup) null);
        ViewHolder viewHolder = new ViewHolder();
        viewHolder.textTitle = (TextView) viewInflate.findViewById(C25727R.id.textTitle);
        viewHolder.editTitle = (EditText) viewInflate.findViewById(C25727R.id.editTitle);
        viewHolder.textTitle.setText(bookmarkElement.getbookmarkTitle());
        viewHolder.editTitle.setText(bookmarkElement.getbookmarkTitle());
        viewHolder.titleTv = (TextView) viewInflate.findViewById(C25727R.id.note_tv_pageType);
        viewHolder.editTitle.setVisibility(8);
        viewHolder.textRemark = (TextView) viewInflate.findViewById(C25727R.id.textRemark);
        viewHolder.icon = (ImageView) viewInflate.findViewById(C25727R.id.imageDelete);
        if (this.mReadMode == 1) {
            viewHolder.textTitle.setTextColor(this.nightModeTextColor);
            viewHolder.editTitle.setTextColor(this.nightModeTextColor);
            viewHolder.titleTv.setTextColor(this.nightModeTextColor);
            viewHolder.editTitle.setBackgroundResource(C25727R.drawable.edit_text_night);
            viewHolder.textRemark.setTextColor(this.nightModeTextColor);
            viewHolder.textRemark.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.contents_bookmark_night, 0, 0, 0);
            viewHolder.icon.setImageResource(C25727R.drawable.edit_delete_night);
        } else {
            viewHolder.textTitle.setTextColor(this.normalModeTextColor);
            viewHolder.editTitle.setTextColor(this.normalModeTextColor);
            viewHolder.titleTv.setTextColor(this.normalModeTextColor);
            viewHolder.editTitle.setBackgroundResource(C25727R.drawable.edit_text_normal);
            viewHolder.textRemark.setTextColor(this.normalModeTextColor);
            viewHolder.textRemark.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.contents_bookmark, 0, 0, 0);
            viewHolder.icon.setImageResource(C25727R.drawable.edit_delete);
        }
        String string = DateFormat.format(C37317b.f137893b, bookmarkElement.getUpdateTime()).toString();
        if (DateFormat.format(C37317b.f137893b, System.currentTimeMillis()).toString().equals(string)) {
            string = "今天";
        }
        viewHolder.textRemark.setText(string);
        viewInflate.setTag(viewHolder);
        if (this.isEditable) {
            viewHolder.icon.setVisibility(0);
            if (this.isTitleEditable) {
                viewHolder.textTitle.setVisibility(8);
                viewHolder.editTitle.setVisibility(0);
            }
        }
        viewHolder.icon.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.BookmarkAdapterEx.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                C6778g.m24682d().m24683a(new AlertDialog.Builder(BookmarkAdapterEx.this.mInflater.getContext()).setTitle(C25727R.string.warning).setMessage(C25727R.string.delete_bookmark_alert).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.chaoxing.widget.BookmarkAdapterEx.1.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialoginterface, int i11) {
                        ViewOnClickListenerC250991 viewOnClickListenerC250991 = ViewOnClickListenerC250991.this;
                        BookmarkElement bookmarkElement2 = BookmarkAdapterEx.this.mBookmarkList.get(position);
                        if (!BookmarkAdapterEx.this.bookmarkMgr.m24998d(bookmarkElement2.getssId(), bookmarkElement2.getbookmarkTitle())) {
                            C6518a.m23605j(BookmarkAdapterEx.this.mInflater.getContext(), C25727R.string.delete_bookmark_fail).m23623s();
                            return;
                        }
                        ViewOnClickListenerC250991 viewOnClickListenerC2509912 = ViewOnClickListenerC250991.this;
                        BookmarkAdapterEx.this.mBookmarkList.remove(position);
                        BookmarkAdapterEx.this.notifyDataSetChanged();
                        if (BookmarkAdapterEx.this.onBookmarkChangedListener != null) {
                            BookmarkAdapterEx.this.onBookmarkChangedListener.onDelete(bookmarkElement2.getPageType(), bookmarkElement2.getPageNo());
                        }
                    }
                }).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.chaoxing.widget.BookmarkAdapterEx.1.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialoginterface, int i11) {
                    }
                }).show());
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        viewHolder.editTitle.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.chaoxing.widget.BookmarkAdapterEx.2
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View v11, boolean hasFocus) {
                List<BookmarkElement> list;
                if (hasFocus || (list = BookmarkAdapterEx.this.mBookmarkList) == null || list.size() <= 0) {
                    return;
                }
                String str = BookmarkAdapterEx.this.mBookmarkList.get(position).getssId();
                String str2 = BookmarkAdapterEx.this.mBookmarkList.get(position).getbookmarkTitle();
                String string2 = ((EditText) v11).getText().toString();
                if (string2.equals(str2)) {
                    return;
                }
                BookmarkAdapterEx.this.bookmarkMgr.m25014t(str, str2, string2);
                BookmarkAdapterEx.this.mBookmarkList.get(position).setbookmarkTitle(string2);
            }
        });
        return viewInflate;
    }

    public void refresh() {
        this.mBookmarkList.clear();
        new Thread() { // from class: com.chaoxing.widget.BookmarkAdapterEx.3
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                BookmarkAdapterEx bookmarkAdapterEx = BookmarkAdapterEx.this;
                bookmarkAdapterEx.getBookmark(bookmarkAdapterEx.ssid);
                ((Activity) BookmarkAdapterEx.this.mContext).runOnUiThread(new Runnable() { // from class: com.chaoxing.widget.BookmarkAdapterEx.3.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        BookmarkAdapterEx.this.notifyDataSetChanged();
                        if (BookmarkAdapterEx.this.onBookmarkChangedListener != null) {
                            BookmarkAdapterEx.this.onBookmarkChangedListener.onChange();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }.start();
    }

    public void setBitmapManager(C23876b manager) {
        this.bitmapManager = manager;
    }

    public void setNightModeTextColor(int nightModeTextColor) {
        this.nightModeTextColor = nightModeTextColor;
    }

    public void setNormalModeTextColor(int normalModeTextColor) {
        this.normalModeTextColor = normalModeTextColor;
    }

    public void setOnDeleteBookmarkListener(OnBookmarkChangedListener onDeleteBookmarkListener) {
        this.onBookmarkChangedListener = onDeleteBookmarkListener;
    }

    public void setReadMode(int readMode) {
        this.mReadMode = readMode;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return Integer.valueOf(position);
    }

    public BookmarkAdapterEx(Context context, int textViewResourceId, String ssId, C6827b bookmarkMgr) {
        this.bookmarkMgr = null;
        this.isEditable = false;
        this.isTitleEditable = true;
        this.mReadMode = 0;
        this.mContext = context;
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
