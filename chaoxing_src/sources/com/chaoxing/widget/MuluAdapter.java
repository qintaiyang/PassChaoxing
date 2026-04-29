package com.chaoxing.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.document.MuluElement;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MuluAdapter extends BaseAdapter {
    private int curPage;
    private int curPageType;
    private Boolean isMultiLev;
    private int layoutResId;
    private C23512e mBookReaderInfo;
    private Context mContext;
    private Bitmap mIconCollapse;
    private Bitmap mIconCollapseNight;
    private Bitmap mIconExpand;
    private Bitmap mIconExpandNight;
    private LayoutInflater mInflater;
    private List<MuluElement> mPdfOutlines;
    public List<MuluElement> mfilelist;
    private int normalTextColor;
    private int normalTextColorNight;
    private InterfaceC23517j readerListener;
    private int selectedTextColor;
    private int selectedTextColorNight;
    private int mReadMode = 0;
    private int curMenuItem = -1;
    private int normalPageNoColor = -1;
    private int nightPageNoColor = -1;
    private boolean expandable = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class IconClick implements View.OnClickListener {
        private int index;

        public IconClick(int index) {
            this.index = index;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MuluAdapter.this.mfilelist.get(this.index).isExpanded()) {
                MuluAdapter.this.mfilelist.get(this.index).setExpanded(false);
                MuluElement muluElement = MuluAdapter.this.mfilelist.get(this.index);
                ArrayList arrayList = new ArrayList();
                for (int i11 = this.index + 1; i11 < MuluAdapter.this.mfilelist.size() && muluElement.getLevel() < MuluAdapter.this.mfilelist.get(i11).getLevel(); i11++) {
                    arrayList.add(MuluAdapter.this.mfilelist.get(i11));
                }
                MuluAdapter.this.mfilelist.removeAll(arrayList);
                MuluAdapter.this.notifyDataSetChanged();
            } else {
                MuluAdapter.this.mfilelist.get(this.index).setExpanded(true);
                int level = MuluAdapter.this.mfilelist.get(this.index).getLevel() + 1;
                for (int size = MuluAdapter.this.mPdfOutlines.size() - 1; size > this.index; size--) {
                    if (((MuluElement) MuluAdapter.this.mPdfOutlines.get(size)).getParentId().equals(MuluAdapter.this.mfilelist.get(this.index).getId())) {
                        ((MuluElement) MuluAdapter.this.mPdfOutlines.get(size)).setLevel(level);
                        ((MuluElement) MuluAdapter.this.mPdfOutlines.get(size)).setExpanded(false);
                        MuluAdapter muluAdapter = MuluAdapter.this;
                        muluAdapter.mfilelist.add(this.index + 1, (MuluElement) muluAdapter.mPdfOutlines.get(size));
                    }
                }
                MuluAdapter.this.notifyDataSetChanged();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewHolder {
        ImageView icon;
        TextView pageno;
        TextView text;

        private ViewHolder() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void calCurMenuIndex() {
        for (int i11 = 0; i11 < this.mfilelist.size(); i11++) {
            int pageType = getPageType(i11);
            int pageNo = getPageNo(i11);
            if (i11 != this.mfilelist.size() - 1) {
                int i12 = this.curPageType;
                if (i12 == 6) {
                    int pageNo2 = getPageNo(i11 + 1);
                    int i13 = this.curPage;
                    if ((i13 == pageNo || (i13 > pageNo && i13 < pageNo2)) && this.curPageType == pageType) {
                        if (!this.mfilelist.get(i11).isMhasChild()) {
                            this.curMenuItem = i11;
                            return;
                        }
                        new IconClick(i11).onClick(null);
                        int pageNo3 = getPageNo(i11 + 1);
                        int i14 = this.curPage;
                        if (i14 == pageNo || i14 < pageNo3) {
                            this.curMenuItem = i11;
                            return;
                        }
                    }
                } else if (i12 != pageType) {
                    continue;
                }
            }
        }
    }

    public void expandAll() {
        for (int i11 = 0; i11 < this.mfilelist.size(); i11++) {
            if (!this.mfilelist.get(i11).isExpanded()) {
                this.mfilelist.get(i11).setExpanded(true);
                int level = this.mfilelist.get(i11).getLevel() + 1;
                for (int size = this.mPdfOutlines.size() - 1; size > i11; size--) {
                    if (this.mPdfOutlines.get(size).getParentId().equals(this.mfilelist.get(i11).getId())) {
                        this.mPdfOutlines.get(size).setLevel(level);
                        this.mPdfOutlines.get(size).setExpanded(false);
                        this.mfilelist.add(i11 + 1, this.mPdfOutlines.get(size));
                    }
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    private String getHeadSpaces(int level) {
        String str = "";
        for (int i11 = 0; i11 < level; i11++) {
            str = str + "  ";
        }
        return str;
    }

    private int getPageNo(int i11) {
        MuluElement muluElement = this.mfilelist.get(i11);
        int catelogIndex = muluElement.getCatelogIndex();
        return catelogIndex == -1 ? muluElement.getPageNo() : catelogIndex;
    }

    private int getPageType(int i11) {
        return this.mfilelist.get(i11).getPageType();
    }

    private void selCurMenu(View view, ViewHolder holder) {
        if (this.mReadMode == 1) {
            holder.text.setTextColor(this.selectedTextColorNight);
        } else {
            C23512e c23512e = this.mBookReaderInfo;
            if (c23512e == null || !c23512e.m94702B()) {
                holder.text.setTextColor(this.selectedTextColor);
            } else {
                holder.text.setTextColor(this.mContext.getResources().getColor(C25727R.color.epub_seekbar_blue));
                holder.pageno.setTextColor(this.mContext.getResources().getColor(C25727R.color.epub_seekbar_blue));
            }
        }
        notifyDataSetChanged();
    }

    public void clear() {
        this.mfilelist.clear();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mfilelist.size();
    }

    public int getCurMenuItem() {
        return this.curMenuItem;
    }

    public int getCurPage() {
        return this.curPage;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        String outlineTitle;
        if (convertView == null) {
            convertView = this.mInflater.inflate(this.layoutResId, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.text = (TextView) convertView.findViewById(C25727R.id.text);
            viewHolder.icon = (ImageView) convertView.findViewById(C25727R.id.image);
            viewHolder.pageno = (TextView) convertView.findViewById(C25727R.id.tv_pageno);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        if (this.mReadMode == 1) {
            viewHolder.text.setTextColor(this.normalTextColorNight);
            viewHolder.pageno.setTextColor(this.normalTextColor);
        } else {
            viewHolder.text.setTextColor(this.normalTextColor);
            viewHolder.pageno.setTextColor(this.normalPageNoColor);
        }
        viewHolder.icon.setOnClickListener(new IconClick(position));
        if (this.curMenuItem == position) {
            selCurMenu(convertView, viewHolder);
        }
        MuluElement muluElement = this.mfilelist.get(position);
        int level = muluElement.getLevel();
        if (this.expandable) {
            outlineTitle = muluElement.getOutlineTitle();
            viewHolder.icon.setVisibility(0);
        } else {
            outlineTitle = getHeadSpaces(level) + muluElement.getOutlineTitle();
            viewHolder.icon.setVisibility(8);
        }
        viewHolder.text.setText(outlineTitle);
        viewHolder.text.setPadding(0, 0, 0, 0);
        if (!muluElement.isMhasChild() || muluElement.isExpanded()) {
            if (muluElement.isMhasChild() && muluElement.isExpanded()) {
                if (this.mReadMode == 1) {
                    viewHolder.icon.setImageBitmap(this.mIconExpandNight);
                } else {
                    viewHolder.icon.setImageBitmap(this.mIconExpand);
                }
            } else if (!muluElement.isMhasChild()) {
                if (this.mReadMode == 1) {
                    viewHolder.icon.setImageBitmap(this.mIconCollapseNight);
                } else {
                    viewHolder.icon.setImageBitmap(this.mIconCollapse);
                }
                viewHolder.icon.setVisibility(8);
                if (this.isMultiLev.booleanValue() && this.expandable) {
                    viewHolder.text.setPadding((level + 1) * 40, viewHolder.icon.getPaddingTop(), 0, viewHolder.icon.getPaddingBottom());
                }
            }
        } else if (this.mReadMode == 1) {
            viewHolder.icon.setImageBitmap(this.mIconCollapseNight);
        } else {
            viewHolder.icon.setImageBitmap(this.mIconCollapse);
        }
        if (muluElement.getPageType() != 6) {
            viewHolder.pageno.setVisibility(8);
            return convertView;
        }
        viewHolder.pageno.setVisibility(0);
        viewHolder.pageno.setText(String.valueOf(muluElement.getPageNo()));
        return convertView;
    }

    public boolean isExpandable() {
        return this.expandable;
    }

    public void setColors(int normalTextColor, int selectedTextColor, int normalTextColorNight, int selectedTextColorNight) {
        this.normalTextColor = normalTextColor;
        this.selectedTextColor = selectedTextColor;
        this.normalTextColorNight = normalTextColorNight;
        this.selectedTextColorNight = selectedTextColorNight;
        notifyDataSetChanged();
    }

    public void setCurPage(int pageType, int curPage) {
        this.curPageType = pageType;
        this.curPage = curPage;
        calCurMenuIndex();
    }

    public void setExpandable(boolean expandable) {
        this.expandable = expandable;
    }

    public void setPageNoColor(int normalPageNoColor) {
        this.normalPageNoColor = normalPageNoColor;
    }

    public void setPageNoColors(int normalPageNoColor, int nightPageNoColor) {
        this.normalPageNoColor = normalPageNoColor;
        this.nightPageNoColor = nightPageNoColor;
    }

    public void setReadMode(int readMode) {
        this.mReadMode = readMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MuluAdapter(Context context, int textViewResourceId, List<MuluElement> objects, List<MuluElement> list) {
        this.isMultiLev = Boolean.FALSE;
        this.mContext = context;
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) context;
        this.readerListener = interfaceC23517j;
        this.mBookReaderInfo = interfaceC23517j.m94802b();
        this.layoutResId = textViewResourceId;
        this.mInflater = LayoutInflater.from(context);
        this.mfilelist = objects;
        this.mIconCollapse = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C25727R.drawable.outline_list_collapse2);
        this.mIconExpand = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C25727R.drawable.outline_list_expand2);
        this.mIconCollapseNight = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C25727R.drawable.outline_list_collapse2_night);
        this.mIconExpandNight = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C25727R.drawable.outline_list_expand2_night);
        this.mPdfOutlines = list;
        if (list.size() != this.mfilelist.size()) {
            this.isMultiLev = Boolean.TRUE;
        }
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return Integer.valueOf(position);
    }
}
