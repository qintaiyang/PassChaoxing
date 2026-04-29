package com.chaoxing.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.widget.EpubDrawLineAdapterEx;
import com.fanzhou.C25727R;
import com.fanzhou.widget.SwipeListView2;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubDrawLineManager {
    private InterfaceC23517j actionListener;
    private SwipeListView2 bookListView;
    private Context context;
    private EpubDrawLineAdapterEx drawLineAdapterEx;
    private C23512e mBookReaderInfo;
    private TextView noBookLineTv;
    private View rootView;
    private AdapterView.OnItemClickListener onBookmarkItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.chaoxing.widget.EpubDrawLineManager.1
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View v11, int position, long arg3) {
            NBSActionInstrumentation.onItemClickEnter(v11, position);
            EpubDrawLineManager.this.actionListener.m94801a(new PageInfo(6, EpubDrawLineManager.this.drawLineAdapterEx.bookNoteList.get(position).getPageNo()));
            NBSActionInstrumentation.onItemClickExit();
        }
    };
    private EpubDrawLineAdapterEx.OnBookLineChangedListener onBookLineChangedListener = new EpubDrawLineAdapterEx.OnBookLineChangedListener() { // from class: com.chaoxing.widget.EpubDrawLineManager.2
        @Override // com.chaoxing.widget.EpubDrawLineAdapterEx.OnBookLineChangedListener
        public void onChange() throws Resources.NotFoundException {
            EpubDrawLineManager.this.setNoBookMarkViewVisibility();
            EpubDrawLineManager.this.changeStyle();
        }

        @Override // com.chaoxing.widget.EpubDrawLineAdapterEx.OnBookLineChangedListener
        public void onDelete(int pageType, int pageNo) {
            EpubDrawLineManager.this.setNoBookMarkViewVisibility();
            if (EpubDrawLineManager.this.actionListener != null) {
                EpubDrawLineManager.this.actionListener.m94807g(-1, 0);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void changeStyle() throws Resources.NotFoundException {
        if (this.mBookReaderInfo.m94702B()) {
            changeListViewSelector();
        } else {
            this.bookListView.setSelector(C25727R.drawable.read_catalog_selector);
        }
    }

    public void changeDividerAndTextColor() throws Resources.NotFoundException {
        int color = this.context.getResources().getColor(C25727R.color.epub_black_content_text_color);
        int color2 = this.context.getResources().getColor(C25727R.color.color_666666);
        if (this.context.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.drawLineAdapterEx.setNightModeTextColor(color);
        } else {
            this.drawLineAdapterEx.setNormalModeTextColor(color2);
        }
        this.drawLineAdapterEx.notifyDataSetChanged();
    }

    public void changeListViewSelector() throws Resources.NotFoundException {
        if (this.context.getResources().getColor(C25727R.color.color_f5f6f8) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bookListView.setSelector(C25727R.drawable.read_catalog_selector);
            this.noBookLineTv.setTextColor(this.context.getResources().getColor(C25727R.color.color_666666));
            this.bookListView.setDivider(this.context.getResources().getDrawable(C25727R.drawable.listview_white_divider_color));
            this.bookListView.setDividerHeight(1);
        } else if (this.context.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bookListView.setSelector(C25727R.drawable.read_catalog_dark_selector);
            this.noBookLineTv.setTextColor(this.context.getResources().getColor(C25727R.color.color_666666));
            this.bookListView.setDivider(this.context.getResources().getDrawable(C25727R.drawable.listview_night_divider_color));
            this.bookListView.setDividerHeight(1);
        } else if (this.context.getResources().getColor(C25727R.color.color_faf3e3) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bookListView.setSelector(C25727R.drawable.read_catalog_yellow_selector);
            this.noBookLineTv.setTextColor(this.context.getResources().getColor(C25727R.color.color_666666));
            this.bookListView.setDivider(this.context.getResources().getDrawable(C25727R.drawable.listview_white_divider_color));
            this.bookListView.setDividerHeight(1);
        } else if (this.context.getResources().getColor(C25727R.color.color_add0b2) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bookListView.setSelector(C25727R.drawable.read_catalog_green_selector);
            this.noBookLineTv.setTextColor(this.context.getResources().getColor(C25727R.color.color_666666));
            this.bookListView.setDivider(this.context.getResources().getDrawable(C25727R.drawable.listview_white_divider_color));
            this.bookListView.setDividerHeight(1);
        }
        changeDividerAndTextColor();
    }

    public View getRootView() {
        return this.rootView;
    }

    public void setBookLineAdapter(EpubDrawLineAdapterEx adapter) {
        this.drawLineAdapterEx = adapter;
    }

    public void setNoBookMarkViewVisibility() {
        if (this.drawLineAdapterEx.getCount() > 0) {
            this.noBookLineTv.setVisibility(8);
        } else {
            this.noBookLineTv.setVisibility(0);
        }
    }

    public void setReaderListener(InterfaceC23517j listener) {
        this.actionListener = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EpubDrawLineManager(Context context, int layoutId, EpubDrawLineAdapterEx drawLineAdapterEx) throws Resources.NotFoundException {
        this.drawLineAdapterEx = null;
        this.context = context;
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) context;
        this.actionListener = interfaceC23517j;
        this.mBookReaderInfo = interfaceC23517j.m94802b();
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(layoutId, (ViewGroup) null);
        this.rootView = viewInflate;
        this.bookListView = (SwipeListView2) viewInflate.findViewById(C25727R.id.drawLineListView);
        this.noBookLineTv = (TextView) this.rootView.findViewById(C25727R.id.noBookLineTv);
        this.drawLineAdapterEx = drawLineAdapterEx;
        drawLineAdapterEx.setOnDeleteBookLineListener(this.onBookLineChangedListener);
        this.bookListView.setAdapter((BaseAdapter) drawLineAdapterEx);
        this.bookListView.m107225F(SwipeListView2.f100659V0);
        this.bookListView.setOpenLongClickMod(true);
        this.bookListView.setHasMoreData(false);
        setNoBookMarkViewVisibility();
        this.bookListView.setOnItemClickListener(this.onBookmarkItemClickListener);
        changeStyle();
    }
}
