package com.chaoxing.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.reader.C23772p;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.document.PageInfo;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import java.lang.reflect.InvocationTargetException;
import p584ft.C33156p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CategoryPopupWindow extends C23772p {
    private InterfaceC23517j actionListener;
    private Context mContext;
    private int mReadMode;
    private MuluAdapter muluAdapter;

    public void setMuluAdapter(MuluAdapter adapter) {
        this.muluAdapter = adapter;
    }

    public void setReadMode(int readMode) {
        this.mReadMode = readMode;
    }

    public void setReaderListener(InterfaceC23517j listener) {
        this.actionListener = listener;
    }

    public CategoryPopupWindow(Context context, View anchor, View popupView) {
        super(anchor, popupView);
        this.muluAdapter = null;
        this.mReadMode = 0;
        this.mContext = context;
        setMode(1);
        setOffsetY(20);
        popupView.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) (this.mQAWindow.m96777u() - C6514d.m23592a(context, 60.0f))));
    }

    @Override // com.chaoxing.reader.C23772p
    public void initViews() throws Resources.NotFoundException {
        super.initViews();
        ListView listView = (ListView) this.mPopubView.findViewById(C25727R.id.Cataloglist);
        if (this.mReadMode == 1) {
            listView.setDivider(new ColorDrawable(this.mContext.getResources().getColor(C25727R.color.read_set_line_color_night)));
            listView.setSelector(C25727R.drawable.read_catalog_selector_night);
        } else {
            listView.setDivider(new ColorDrawable(this.mContext.getResources().getColor(C25727R.color.read_set_line_color)));
            listView.setSelector(C25727R.drawable.read_catalog_selector);
        }
        listView.setDividerHeight(1);
        int iRgb = Color.rgb(102, 102, 102);
        int color = this.mContext.getResources().getColor(C25727R.color.read_set_text_color);
        this.muluAdapter.setColors(color, this.mContext.getResources().getColor(C25727R.color.normal_blue), iRgb, this.mContext.getResources().getColor(C25727R.color.night_blue));
        this.muluAdapter.setPageNoColors(color, iRgb);
        listView.setAdapter((ListAdapter) this.muluAdapter);
        listView.setSelection(this.muluAdapter.getCurMenuItem());
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.chaoxing.widget.CategoryPopupWindow.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View view, int position, long id2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                NBSActionInstrumentation.onItemClickEnter(view, position);
                CategoryPopupWindow.this.actionListener.m94801a(new PageInfo(CategoryPopupWindow.this.muluAdapter.mfilelist.get(position).getPageType(), CategoryPopupWindow.this.muluAdapter.mfilelist.get(position).getPageNo()));
                CategoryPopupWindow.this.dismiss();
                C33156p.m134691v(CategoryPopupWindow.this.mContext);
                NBSActionInstrumentation.onItemClickExit();
            }
        });
    }
}
