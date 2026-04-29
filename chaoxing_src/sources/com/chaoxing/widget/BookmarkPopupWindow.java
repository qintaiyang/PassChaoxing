package com.chaoxing.widget;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.dao.C6827b;
import com.chaoxing.document.BookmarkElement;
import com.chaoxing.reader.C23772p;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.document.BookPagesInfo;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.reader.document.PageWordInfo;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookmarkPopupWindow extends C23772p {
    private InterfaceC23517j actionListener;
    private Button addBookmarksButton;
    private BookmarkAdapterEx bookmarkAdapter;
    public C6827b bookmarkMgr;
    private ListView bookmarkslist;
    private Button editBookmarksButton;
    private EditText edtBookmarktitle;
    private boolean isBookmarkEditable;
    public C23512e mBookReaderInfo;
    private Context mContext;
    private int mReadMode;
    private TextView mTvAddTitle;
    private TextView mTvTitle;
    private View v_line;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean addBookmark(String title, String remark) {
        String str;
        PageInfo pageInfo = this.mBookReaderInfo.f87428z;
        if (this.actionListener.m94804d(true)) {
            return false;
        }
        PageWordInfo pageWordInfo = this.mBookReaderInfo.f87428z.mBookPageInfo.f87321b.pageWordsInfo;
        String firstWordRecord = pageWordInfo != null ? pageWordInfo.getFirstWordRecord() : "";
        if (title == null || "".equals(title)) {
            String strSubString = pageWordInfo != null ? pageWordInfo.subString(30) : "";
            str = (strSubString.equals("") || !title.equals("")) ? title : strSubString;
        }
        if (pageInfo != null) {
            long jM25011q = this.bookmarkMgr.m25011q(this.mBookReaderInfo.f87412j, str, pageInfo.pageType, pageInfo.pageNo, firstWordRecord, remark);
            if (jM25011q == -2) {
                C6518a.m23605j(this.mContext, C25727R.string.bookmark_exist).m23623s();
                return true;
            }
            if (jM25011q == -1) {
                return false;
            }
        }
        BookmarkAdapterEx bookmarkAdapterEx = this.bookmarkAdapter;
        if (bookmarkAdapterEx != null) {
            bookmarkAdapterEx.refresh();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteAllBookmark() {
        C6778g.m24682d().m24683a(new AlertDialog.Builder(this.mContext).setTitle(C25727R.string.warning).setMessage(C25727R.string.bookmark_alert_clear).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.chaoxing.widget.BookmarkPopupWindow.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialoginterface, int i11) {
                BookmarkPopupWindow bookmarkPopupWindow = BookmarkPopupWindow.this;
                String str = bookmarkPopupWindow.mBookReaderInfo.f87412j;
                if (str != null) {
                    bookmarkPopupWindow.bookmarkMgr.m24996b(str);
                    BookmarkPopupWindow.this.bookmarkAdapter.refresh();
                }
            }
        }).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.chaoxing.widget.BookmarkPopupWindow.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialoginterface, int i11) {
            }
        }).show());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void editOver() {
        this.editBookmarksButton.setText(C25727R.string.bookmark_btn_edit);
        this.addBookmarksButton.setText(C25727R.string.bookmark_btn_add);
        BookmarkAdapterEx bookmarkAdapterEx = this.bookmarkAdapter;
        bookmarkAdapterEx.isEditable = false;
        bookmarkAdapterEx.notifyDataSetChanged();
        this.isBookmarkEditable = false;
    }

    public void setBookmarkAdapter(BookmarkAdapterEx adapter) {
        this.bookmarkAdapter = adapter;
    }

    public void setBookmarkMgr(C6827b bookmarkMgr) {
        this.bookmarkMgr = bookmarkMgr;
    }

    public void setReadMode(int readMode) {
        this.mReadMode = readMode;
    }

    public void setReaderListener(InterfaceC23517j listener) {
        this.actionListener = listener;
        this.mBookReaderInfo = listener.m94802b();
    }

    public BookmarkPopupWindow(Context context, View anchor, View popupView) {
        super(anchor, popupView);
        this.bookmarkAdapter = null;
        this.isBookmarkEditable = false;
        this.mReadMode = 0;
        this.mContext = context;
        setMode(1);
        setOffsetY(20);
    }

    @Override // com.chaoxing.reader.C23772p
    public void initViews() throws Resources.NotFoundException {
        int color;
        int i11;
        super.initViews();
        this.addBookmarksButton = (Button) this.mPopubView.findViewById(C25727R.id.addbookmark);
        this.editBookmarksButton = (Button) this.mPopubView.findViewById(C25727R.id.editbookmark);
        this.bookmarkslist = (ListView) this.mPopubView.findViewById(C25727R.id.bookmarkslist);
        this.v_line = this.mPopubView.findViewById(C25727R.id.v_line);
        this.mTvTitle = (TextView) this.mPopubView.findViewById(C25727R.id.bookmarkstitle);
        this.mTvAddTitle = (TextView) this.mPopubView.findViewById(C25727R.id.txtTitle);
        this.edtBookmarktitle = (EditText) this.mPopubView.findViewById(C25727R.id.edtBookmarktitle);
        Button button = (Button) this.mPopubView.findViewById(C25727R.id.btnOk);
        Button button2 = (Button) this.mPopubView.findViewById(C25727R.id.btnCancel);
        if (this.mReadMode == 1) {
            this.bookmarkslist.setDivider(new ColorDrawable(this.mContext.getResources().getColor(C25727R.color.read_set_line_color_night)));
            this.bookmarkslist.setSelector(new ColorDrawable(this.mContext.getResources().getColor(C25727R.color.list_selector_night)));
            this.v_line.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.read_set_line_color_night));
            color = this.mContext.getResources().getColor(C25727R.color.night_blue);
            i11 = C25727R.drawable.border_blue_night;
            this.edtBookmarktitle.setBackgroundResource(C25727R.drawable.edit_text_night);
        } else {
            this.bookmarkslist.setDivider(new ColorDrawable(this.mContext.getResources().getColor(C25727R.color.read_set_line_color)));
            this.bookmarkslist.setSelector(new ColorDrawable(this.mContext.getResources().getColor(C25727R.color.list_selector)));
            this.v_line.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.read_set_line_color));
            color = this.mContext.getResources().getColor(C25727R.color.normal_blue);
            i11 = C25727R.drawable.border_blue;
            this.edtBookmarktitle.setBackgroundResource(C25727R.drawable.edit_text_normal);
        }
        this.mTvTitle.setTextColor(color);
        this.mTvAddTitle.setTextColor(color);
        this.editBookmarksButton.setTextColor(color);
        this.editBookmarksButton.setBackgroundResource(i11);
        this.addBookmarksButton.setTextColor(color);
        this.addBookmarksButton.setBackgroundResource(i11);
        button.setTextColor(color);
        button.setBackgroundResource(i11);
        button2.setTextColor(color);
        button2.setBackgroundResource(i11);
        this.bookmarkslist.setDividerHeight(1);
        this.bookmarkslist.setAdapter((ListAdapter) this.bookmarkAdapter);
        List<BookmarkElement> list = this.bookmarkAdapter.mBookmarkList;
        if (list != null && !list.isEmpty()) {
            this.editBookmarksButton.setVisibility(0);
        } else {
            this.editBookmarksButton.setVisibility(8);
        }
        final InputMethodManager inputMethodManager = (InputMethodManager) this.mContext.getSystemService("input_method");
        this.addBookmarksButton.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.BookmarkPopupWindow.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (!BookmarkPopupWindow.this.addBookmarksButton.getText().toString().equals(BookmarkPopupWindow.this.mContext.getResources().getString(C25727R.string.bookmark_btn_add))) {
                    BookmarkPopupWindow.this.deleteAllBookmark();
                    BookmarkPopupWindow.this.editOver();
                    BookmarkPopupWindow.this.editBookmarksButton.setVisibility(8);
                } else {
                    View viewFindViewById = ((C23772p) BookmarkPopupWindow.this).mPopubView.findViewById(C25727R.id.bookmarksview);
                    View viewFindViewById2 = ((C23772p) BookmarkPopupWindow.this).mPopubView.findViewById(C25727R.id.addbookmarksview);
                    viewFindViewById.setVisibility(8);
                    viewFindViewById2.setVisibility(0);
                    BookmarkPopupWindow.this.edtBookmarktitle.requestFocusFromTouch();
                    inputMethodManager.toggleSoftInput(0, 2);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.editBookmarksButton.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.BookmarkPopupWindow.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ((InputMethodManager) BookmarkPopupWindow.this.mContext.getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
                if (BookmarkPopupWindow.this.bookmarkslist.getCount() == 0) {
                    if (!BookmarkPopupWindow.this.addBookmarksButton.getText().toString().equals(BookmarkPopupWindow.this.mContext.getResources().getString(C25727R.string.bookmark_btn_add))) {
                        BookmarkPopupWindow.this.editBookmarksButton.setText(C25727R.string.bookmark_btn_edit);
                        BookmarkPopupWindow.this.addBookmarksButton.setText(C25727R.string.bookmark_btn_add);
                        BookmarkPopupWindow.this.bookmarkAdapter.isEditable = false;
                        BookmarkPopupWindow.this.bookmarkAdapter.notifyDataSetChanged();
                        BookmarkPopupWindow.this.isBookmarkEditable = false;
                    }
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                if (BookmarkPopupWindow.this.isBookmarkEditable) {
                    BookmarkPopupWindow.this.editOver();
                } else {
                    BookmarkPopupWindow.this.editBookmarksButton.setText(C25727R.string.bookmark_btn_edit_back);
                    BookmarkPopupWindow.this.addBookmarksButton.setText(C25727R.string.bookmark_btn_clearall);
                    BookmarkPopupWindow.this.bookmarkAdapter.isEditable = true;
                    BookmarkPopupWindow.this.bookmarkAdapter.notifyDataSetChanged();
                    BookmarkPopupWindow.this.isBookmarkEditable = true;
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.bookmarkslist.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.chaoxing.widget.BookmarkPopupWindow.3
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View v11, int position, long arg3) {
                NBSActionInstrumentation.onItemClickEnter(v11, position);
                int pageNo = BookmarkPopupWindow.this.bookmarkAdapter.mBookmarkList.get(position).getPageNo();
                int pageType = BookmarkPopupWindow.this.bookmarkAdapter.mBookmarkList.get(position).getPageType();
                String record = BookmarkPopupWindow.this.bookmarkAdapter.mBookmarkList.get(position).getRecord();
                PageInfo pageInfo = new PageInfo(pageType, pageNo);
                pageInfo.bookPagesInfo = new BookPagesInfo(record);
                BookmarkPopupWindow.this.actionListener.m94801a(pageInfo);
                BookmarkPopupWindow.this.dismiss();
                NBSActionInstrumentation.onItemClickExit();
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.BookmarkPopupWindow.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                View viewFindViewById = ((C23772p) BookmarkPopupWindow.this).mPopubView.findViewById(C25727R.id.bookmarksview);
                View viewFindViewById2 = ((C23772p) BookmarkPopupWindow.this).mPopubView.findViewById(C25727R.id.addbookmarksview);
                BookmarkPopupWindow bookmarkPopupWindow = BookmarkPopupWindow.this;
                bookmarkPopupWindow.addBookmark(bookmarkPopupWindow.edtBookmarktitle.getText().toString(), null);
                BookmarkPopupWindow.this.edtBookmarktitle.setText("");
                viewFindViewById.setVisibility(0);
                viewFindViewById2.setVisibility(8);
                ((InputMethodManager) BookmarkPopupWindow.this.mContext.getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
                if (BookmarkPopupWindow.this.editBookmarksButton.getVisibility() == 8) {
                    BookmarkPopupWindow.this.editBookmarksButton.setVisibility(0);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.BookmarkPopupWindow.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                View viewFindViewById = ((C23772p) BookmarkPopupWindow.this).mPopubView.findViewById(C25727R.id.bookmarksview);
                View viewFindViewById2 = ((C23772p) BookmarkPopupWindow.this).mPopubView.findViewById(C25727R.id.addbookmarksview);
                BookmarkPopupWindow.this.edtBookmarktitle.setText("");
                viewFindViewById.setVisibility(0);
                viewFindViewById2.setVisibility(8);
                ((InputMethodManager) BookmarkPopupWindow.this.mContext.getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }
}
