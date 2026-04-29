package com.chaoxing.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.widget.PdgBookmarkAdapterEx;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PdgBookmarkManager {
    private InterfaceC23517j actionListener;
    private PdgBookmarkAdapterEx bookmarkAdapter;
    private ListView bookmarkslist;
    private Context context;
    private Button editBookmarksButton;
    private BookCatalogManager mBookCatalogManager;
    private C23512e mBookReaderInfo;
    private View rootView;
    private View vNoBookmark;
    private boolean isBookmarkEditable = false;
    private View.OnClickListener onEditButtonClickListener = new View.OnClickListener() { // from class: com.chaoxing.widget.PdgBookmarkManager.1
        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ((InputMethodManager) PdgBookmarkManager.this.context.getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
            PdgBookmarkManager.this.setNoBookMarkViewVisibility();
            if (!PdgBookmarkManager.this.isBookmarkEditable) {
                PdgBookmarkManager.this.bookmarkAdapter.isEditable = true;
                PdgBookmarkManager.this.bookmarkAdapter.notifyDataSetChanged();
                PdgBookmarkManager.this.isBookmarkEditable = true;
                PdgBookmarkManager.this.editBookmarksButton.setText(C25727R.string.done);
                PdgBookmarkManager.this.mBookCatalogManager.hiddenBtnBack();
            } else {
                PdgBookmarkManager.this.bookmarkAdapter.isEditable = false;
                PdgBookmarkManager.this.bookmarkAdapter.notifyDataSetChanged();
                PdgBookmarkManager.this.isBookmarkEditable = false;
                PdgBookmarkManager.this.editBookmarksButton.setText(C25727R.string.edit);
                PdgBookmarkManager.this.mBookCatalogManager.showBtnBack();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    };
    private AdapterView.OnItemClickListener onBookmarkItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.chaoxing.widget.PdgBookmarkManager.2
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View v11, int position, long arg3) {
            NBSActionInstrumentation.onItemClickEnter(v11, position);
            int pageNo = PdgBookmarkManager.this.bookmarkAdapter.mBookmarkList.get(position).getPageNo();
            int pageType = PdgBookmarkManager.this.bookmarkAdapter.mBookmarkList.get(position).getPageType();
            PdgBookmarkManager.this.bookmarkAdapter.mBookmarkList.get(position).getRecord();
            PdgBookmarkManager.this.actionListener.m94801a(new PageInfo(pageType, pageNo));
            NBSActionInstrumentation.onItemClickExit();
        }
    };
    private PdgBookmarkAdapterEx.OnBookmarkChangedListener onDeleteBookmarkListener = new PdgBookmarkAdapterEx.OnBookmarkChangedListener() { // from class: com.chaoxing.widget.PdgBookmarkManager.3
        @Override // com.chaoxing.widget.PdgBookmarkAdapterEx.OnBookmarkChangedListener
        public void onChange() throws Resources.NotFoundException {
            PdgBookmarkManager.this.setNoBookMarkViewVisibility();
            PdgBookmarkManager.this.changeStyle();
        }

        @Override // com.chaoxing.widget.PdgBookmarkAdapterEx.OnBookmarkChangedListener
        public void onDelete(int pageType, int pageNo) {
            PdgBookmarkManager.this.setNoBookMarkViewVisibility();
            if (PdgBookmarkManager.this.actionListener != null) {
                PdgBookmarkManager.this.actionListener.m94807g(-1, 0);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void changeStyle() throws Resources.NotFoundException {
        if (this.mBookReaderInfo.m94702B()) {
            changeListViewSelector();
        } else {
            this.bookmarkslist.setSelector(C25727R.drawable.read_catalog_selector);
        }
    }

    public void changeDividerAndTextColor() throws Resources.NotFoundException {
        int color = this.context.getResources().getColor(C25727R.color.color_cccccc);
        int iRgb = Color.rgb(51, 51, 51);
        if (this.context.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bookmarkAdapter.setNightModeTextColor(color);
        } else {
            this.bookmarkAdapter.setNormalModeTextColor(iRgb);
        }
        this.bookmarkAdapter.notifyDataSetChanged();
    }

    public void changeListViewSelector() throws Resources.NotFoundException {
        if (this.context.getResources().getColor(C25727R.color.color_f5f6f8) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bookmarkslist.setSelector(C25727R.drawable.read_catalog_selector);
            this.bookmarkslist.setDivider(this.context.getResources().getDrawable(C25727R.drawable.listview_white_divider_color));
            this.bookmarkslist.setDividerHeight(1);
        } else if (this.context.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bookmarkslist.setSelector(C25727R.drawable.read_catalog_dark_selector);
            this.bookmarkslist.setDivider(this.context.getResources().getDrawable(C25727R.drawable.listview_night_divider_color));
            this.bookmarkslist.setDividerHeight(1);
        } else if (this.context.getResources().getColor(C25727R.color.color_faf3e3) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bookmarkslist.setSelector(C25727R.drawable.read_catalog_yellow_selector);
            this.bookmarkslist.setDivider(this.context.getResources().getDrawable(C25727R.drawable.listview_white_divider_color));
            this.bookmarkslist.setDividerHeight(1);
        } else if (this.context.getResources().getColor(C25727R.color.color_add0b2) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bookmarkslist.setSelector(C25727R.drawable.read_catalog_green_selector);
            this.bookmarkslist.setDivider(this.context.getResources().getDrawable(C25727R.drawable.listview_white_divider_color));
            this.bookmarkslist.setDividerHeight(1);
        }
        changeDividerAndTextColor();
    }

    public View getRootView() {
        return this.rootView;
    }

    public void setBookCatalogManager(BookCatalogManager mBookCatalogManager) {
        this.mBookCatalogManager = mBookCatalogManager;
    }

    public void setBookmarkAdapter(PdgBookmarkAdapterEx adapter) {
        this.bookmarkAdapter = adapter;
    }

    public void setNoBookMarkViewVisibility() {
        if (this.bookmarkAdapter.getCount() > 0) {
            this.vNoBookmark.setVisibility(8);
        } else {
            this.vNoBookmark.setVisibility(0);
        }
    }

    public void setReaderListener(InterfaceC23517j listener) {
        this.actionListener = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PdgBookmarkManager(Context context, int layoutId, PdgBookmarkAdapterEx bookmarkAdapter) throws Resources.NotFoundException {
        this.bookmarkAdapter = null;
        this.context = context;
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) context;
        this.actionListener = interfaceC23517j;
        this.mBookReaderInfo = interfaceC23517j.m94802b();
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(layoutId, (ViewGroup) null);
        this.rootView = viewInflate;
        this.editBookmarksButton = (Button) viewInflate.findViewById(C25727R.id.editbookmark);
        this.bookmarkslist = (ListView) this.rootView.findViewById(C25727R.id.bookmarkslist);
        this.vNoBookmark = this.rootView.findViewById(C25727R.id.vNoBookmark);
        this.bookmarkAdapter = bookmarkAdapter;
        bookmarkAdapter.isTitleEditable = false;
        bookmarkAdapter.setOnDeleteBookmarkListener(this.onDeleteBookmarkListener);
        this.bookmarkslist.setAdapter((ListAdapter) bookmarkAdapter);
        setNoBookMarkViewVisibility();
        this.editBookmarksButton.setOnClickListener(this.onEditButtonClickListener);
        this.bookmarkslist.setOnItemClickListener(this.onBookmarkItemClickListener);
        changeStyle();
    }
}
