package com.chaoxing.reader.note;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.fanzhou.C25727R;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.note.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23760b extends BaseAdapter {

    /* renamed from: a */
    public Context f88861a;

    /* renamed from: b */
    public List<Map<String, Object>> f88862b;

    /* renamed from: c */
    public LayoutInflater f88863c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.b$a */
    public final class a {

        /* renamed from: a */
        public ImageView f88864a;

        /* renamed from: b */
        public TextView f88865b;

        public a() {
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f88862b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f88862b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        a aVar;
        if (convertView == null) {
            aVar = new a();
            viewInflate = this.f88863c.inflate(C25727R.layout.book_note_line_size_list_item, (ViewGroup) null);
            aVar.f88864a = (ImageView) viewInflate.findViewById(C25727R.id.note_iv_line_size);
            aVar.f88865b = (TextView) viewInflate.findViewById(C25727R.id.note_tv_line_size);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        int iIntValue = ((Integer) this.f88862b.get(position).get("lineSize")).intValue();
        aVar.f88864a.setBackgroundColor(this.f88861a.getResources().getColor(C25727R.color.saddle_brown));
        aVar.f88864a.setMinimumHeight(iIntValue);
        aVar.f88865b.setText(iIntValue + " px");
        return viewInflate;
    }

    public C23760b(Context context, List<Map<String, Object>> noteList) {
        this.f88861a = context;
        this.f88862b = noteList;
        this.f88863c = LayoutInflater.from(context);
    }
}
