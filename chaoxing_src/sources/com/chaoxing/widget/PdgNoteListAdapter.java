package com.chaoxing.widget;

import android.content.Context;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import java.util.List;
import java.util.Map;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PdgNoteListAdapter extends BaseAdapter {
    private boolean isEditMode = false;
    String[] mPageTypeArray;
    private Context m_context;
    private LayoutInflater m_listContainer;
    private List<Map<String, Object>> m_listItems;
    private OnNoteDeleteListener onNoteDeleteListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class ListItemView {
        public ImageView ivDel;
        public TextView note_tv_time;
        public TextView tvPageNum;
        public TextView tvPageType;

        public ListItemView() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnNoteDeleteListener {
        void onDelete(int position);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.m_listItems.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.m_listItems.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) throws NumberFormatException {
        View viewInflate;
        ListItemView listItemView;
        if (convertView == null) {
            listItemView = new ListItemView();
            viewInflate = this.m_listContainer.inflate(C25727R.layout.pdg_book_note_list_item, (ViewGroup) null);
            listItemView.tvPageType = (TextView) viewInflate.findViewById(C25727R.id.note_tv_pageType);
            listItemView.note_tv_time = (TextView) viewInflate.findViewById(C25727R.id.note_tv_time);
            listItemView.tvPageNum = (TextView) viewInflate.findViewById(C25727R.id.note_tv_pageNum);
            listItemView.ivDel = (ImageView) viewInflate.findViewById(C25727R.id.imageDelete);
            viewInflate.setTag(listItemView);
        } else {
            viewInflate = convertView;
            listItemView = (ListItemView) convertView.getTag();
        }
        if (this.isEditMode) {
            listItemView.ivDel.setVisibility(0);
        } else {
            listItemView.ivDel.setVisibility(8);
        }
        Map<String, Object> map = this.m_listItems.get(position);
        int i11 = Integer.parseInt(map.get("pageType").toString());
        int i12 = Integer.parseInt(map.get("pageNum").toString());
        long jLongValue = ((Long) map.get("datetime")).longValue();
        listItemView.tvPageType.setText(this.mPageTypeArray[i11].replace("页", ""));
        String string = DateFormat.format(C37317b.f137893b, jLongValue).toString();
        if (DateFormat.format(C37317b.f137893b, System.currentTimeMillis()).toString().equals(string)) {
            string = "今天";
        }
        listItemView.note_tv_time.setText(string);
        listItemView.tvPageNum.setText(i12 + "");
        listItemView.ivDel.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.PdgNoteListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (PdgNoteListAdapter.this.onNoteDeleteListener != null) {
                    PdgNoteListAdapter.this.onNoteDeleteListener.onDelete(position);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        return viewInflate;
    }

    public boolean isEditMode() {
        return this.isEditMode;
    }

    public void setEditMode(boolean isEditMode) {
        this.isEditMode = isEditMode;
    }

    public void setOnNoteDeleteListener(OnNoteDeleteListener onNoteDeleteListener) {
        this.onNoteDeleteListener = onNoteDeleteListener;
    }

    public PdgNoteListAdapter(Context context, List<Map<String, Object>> noteList) {
        this.m_context = context;
        this.m_listItems = noteList;
        this.m_listContainer = LayoutInflater.from(context);
        this.mPageTypeArray = this.m_context.getResources().getStringArray(C25727R.array.page_type);
    }
}
