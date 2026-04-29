package com.chaoxing.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.fanzhou.C25727R;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PdgSharedUsersAdapter extends ArrayAdapter {
    private Context mContext;
    private LayoutInflater mInflater;
    private ArrayList<String> mUserList;
    private int selectedPos;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewHolder {
        ImageView ivRightDivideLine;
        TextView text;

        private ViewHolder() {
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.mUserList.size();
    }

    public int getSelectedPos() {
        return this.selectedPos;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate = this.mInflater.inflate(C25727R.layout.pdg_note_user_list_item, (ViewGroup) null);
        ViewHolder viewHolder = new ViewHolder();
        viewHolder.text = (TextView) viewInflate.findViewById(C25727R.id.tvNoteUsers);
        viewHolder.ivRightDivideLine = (ImageView) viewInflate.findViewById(C25727R.id.ivRightDivideLine);
        viewInflate.setTag(viewHolder);
        viewHolder.text.setText(this.mUserList.get(position));
        if (this.selectedPos == position) {
            viewHolder.ivRightDivideLine.setBackgroundResource(C25727R.drawable.read_pdg_note_vertical_line_selected);
            return viewInflate;
        }
        viewHolder.ivRightDivideLine.setBackgroundResource(C25727R.drawable.read_pdg_note_vertical_line_normal);
        return viewInflate;
    }

    public void setSelectedPos(int selectedPos) {
        this.selectedPos = selectedPos;
    }

    public PdgSharedUsersAdapter(Context context, int textViewResourceId, ArrayList<String> objects) {
        super(context, textViewResourceId, objects);
        this.selectedPos = -1;
        this.mContext = context;
        this.mInflater = LayoutInflater.from(context);
        this.mUserList = objects;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public Object getItem(int position) {
        return Integer.valueOf(position);
    }
}
