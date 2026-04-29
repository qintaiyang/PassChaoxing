package com.chaoxing.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.chaoxing.document.MuluElement;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.document.PageInfo;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReadCatalogManager {
    private InterfaceC23517j actionListener;
    private ListView lvReadCatalog;
    private C23512e mBookReaderInfo;
    private Context mContext;
    private MuluAdapter muluAdapter;
    private ArrayList<MuluElement> pdfOutlines;
    private ArrayList<MuluElement> pdfOutlinesCount;
    private View rootView;

    private void changeDividerAndTextColor() throws Resources.NotFoundException {
        int color = this.mContext.getResources().getColor(C25727R.color.epub_black_content_text_color);
        int color2 = this.mContext.getResources().getColor(C25727R.color.color_666666);
        int iRgb = Color.rgb(14, 111, 231);
        if (this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            int color3 = this.mContext.getResources().getColor(C25727R.color.epub_black_content_text_color);
            this.muluAdapter.setReadMode(1);
            this.muluAdapter.setColors(color3, iRgb, color, iRgb);
        } else {
            this.muluAdapter.setReadMode(0);
            this.muluAdapter.setColors(color2, iRgb, color2, iRgb);
            this.muluAdapter.setPageNoColor(this.mContext.getResources().getColor(C25727R.color.color_999999));
        }
    }

    public void changeListViewSelector() throws Resources.NotFoundException {
        if (this.mContext.getResources().getColor(C25727R.color.color_f5f6f8) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.lvReadCatalog.setSelector(C25727R.drawable.read_catalog_selector);
            this.lvReadCatalog.setDivider(this.mContext.getResources().getDrawable(C25727R.drawable.listview_white_divider_color));
            this.lvReadCatalog.setDividerHeight(1);
        } else if (this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.lvReadCatalog.setSelector(C25727R.drawable.read_catalog_dark_selector);
            this.lvReadCatalog.setDivider(this.mContext.getResources().getDrawable(C25727R.drawable.listview_night_divider_color));
            this.lvReadCatalog.setDividerHeight(1);
        } else if (this.mContext.getResources().getColor(C25727R.color.color_faf3e3) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.lvReadCatalog.setSelector(C25727R.drawable.read_catalog_yellow_selector);
            this.lvReadCatalog.setDivider(this.mContext.getResources().getDrawable(C25727R.drawable.listview_white_divider_color));
            this.lvReadCatalog.setDividerHeight(1);
        } else if (this.mContext.getResources().getColor(C25727R.color.color_add0b2) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.lvReadCatalog.setSelector(C25727R.drawable.read_catalog_green_selector);
            this.lvReadCatalog.setDivider(this.mContext.getResources().getDrawable(C25727R.drawable.listview_white_divider_color));
            this.lvReadCatalog.setDividerHeight(1);
        }
        changeDividerAndTextColor();
    }

    public ArrayList<MuluElement> getPdfOutlines() {
        return this.pdfOutlines;
    }

    public ArrayList<MuluElement> getPdfOutlinesCount() {
        return this.pdfOutlinesCount;
    }

    public View getRootView() {
        return this.rootView;
    }

    public void setCurrentPage(int pageType, int pageNum) throws Resources.NotFoundException {
        this.muluAdapter.setCurPage(pageType, pageNum);
        this.lvReadCatalog.setAdapter((ListAdapter) this.muluAdapter);
        this.lvReadCatalog.setSelection(this.muluAdapter.getCurMenuItem());
        this.muluAdapter.expandAll();
        if (this.mBookReaderInfo.m94702B()) {
            changeListViewSelector();
        }
    }

    public void setPdfOutlines(ArrayList<MuluElement> pdfOutlines) {
        this.pdfOutlines.clear();
        this.pdfOutlines.addAll(pdfOutlines);
        this.muluAdapter.expandAll();
        this.muluAdapter.notifyDataSetChanged();
    }

    public void setPdfOutlinesCount(ArrayList<MuluElement> pdfOutlinesCount) {
        this.pdfOutlinesCount.clear();
        this.pdfOutlinesCount.addAll(pdfOutlinesCount);
        this.muluAdapter.expandAll();
        this.muluAdapter.notifyDataSetChanged();
    }

    public void setReaderListener(InterfaceC23517j actionListener) {
        this.actionListener = actionListener;
        this.mBookReaderInfo = actionListener.m94802b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReadCatalogManager(Context context, int layoutId) throws Resources.NotFoundException {
        this.muluAdapter = null;
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.mContext = context;
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) context;
        this.actionListener = interfaceC23517j;
        this.mBookReaderInfo = interfaceC23517j.m94802b();
        this.rootView = layoutInflater.inflate(layoutId, (ViewGroup) null);
        this.pdfOutlinesCount = new ArrayList<>();
        this.pdfOutlines = new ArrayList<>();
        int iRgb = Color.rgb(51, 51, 51);
        int iRgb2 = Color.rgb(14, 111, 231);
        if (this.mBookReaderInfo.m94702B()) {
            this.muluAdapter = new MuluAdapter(context, C25727R.layout.epub_catalog_listitem, this.pdfOutlinesCount, this.pdfOutlines);
            int color = this.mContext.getResources().getColor(C25727R.color.color_666666);
            int color2 = this.mContext.getResources().getColor(C25727R.color.color_cccccc);
            if (this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
                int color3 = this.mContext.getResources().getColor(C25727R.color.color_cccccc);
                this.muluAdapter.setReadMode(1);
                this.muluAdapter.setColors(color3, iRgb2, color2, iRgb2);
            } else {
                this.muluAdapter.setReadMode(0);
                this.muluAdapter.setColors(color, iRgb2, color, iRgb2);
                this.muluAdapter.setPageNoColor(this.mContext.getResources().getColor(C25727R.color.color_999999));
            }
        } else {
            MuluAdapter muluAdapter = new MuluAdapter(context, C25727R.layout.pdg_catalog_listitem, this.pdfOutlinesCount, this.pdfOutlines);
            this.muluAdapter = muluAdapter;
            muluAdapter.setColors(iRgb, iRgb2, iRgb, iRgb2);
        }
        this.muluAdapter.setExpandable(false);
        ListView listView = (ListView) this.rootView;
        this.lvReadCatalog = listView;
        listView.setAdapter((ListAdapter) this.muluAdapter);
        this.lvReadCatalog.setSelection(this.muluAdapter.getCurMenuItem());
        C23512e c23512e = this.mBookReaderInfo;
        if (c23512e != null && c23512e.m94702B()) {
            changeListViewSelector();
        } else {
            this.lvReadCatalog.setSelector(C25727R.drawable.read_catalog_selector);
        }
        this.lvReadCatalog.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.chaoxing.widget.ReadCatalogManager.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
                NBSActionInstrumentation.onItemClickEnter(view, position);
                ReadCatalogManager.this.actionListener.m94801a(new PageInfo(ReadCatalogManager.this.muluAdapter.mfilelist.get(position).getPageType(), ReadCatalogManager.this.muluAdapter.mfilelist.get(position).getPageNo()));
                NBSActionInstrumentation.onItemClickExit();
            }
        });
    }
}
