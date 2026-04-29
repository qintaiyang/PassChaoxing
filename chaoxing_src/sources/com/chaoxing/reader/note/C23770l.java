package com.chaoxing.reader.note;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.fanzhou.C25727R;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.note.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23770l extends ArrayAdapter {

    /* renamed from: a */
    public LayoutInflater f89040a;

    /* renamed from: b */
    public ArrayList<String> f89041b;

    /* renamed from: c */
    public int f89042c;

    /* renamed from: d */
    public Context f89043d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.l$b */
    public class b {

        /* renamed from: a */
        public TextView f89044a;

        public b() {
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: b */
    public void m96311b(int readMode) {
        this.f89042c = readMode;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.f89041b.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        View viewInflate = this.f89040a.inflate(C25727R.layout.note_user_list_item, (ViewGroup) null);
        b bVar = new b();
        bVar.f89044a = (TextView) viewInflate.findViewById(C25727R.id.tvNoteUsers);
        viewInflate.setTag(bVar);
        bVar.f89044a.setText(this.f89041b.get(position));
        if (this.f89042c == 1) {
            bVar.f89044a.setTextColor(this.f89043d.getResources().getColor(C25727R.color.night_mode_text_color));
            return viewInflate;
        }
        bVar.f89044a.setTextColor(this.f89043d.getResources().getColor(C25727R.color.read_set_text_color));
        return viewInflate;
    }

    public C23770l(Context context, int textViewResourceId, ArrayList<String> objects) {
        super(context, textViewResourceId, objects);
        this.f89042c = 0;
        this.f89043d = context;
        this.f89040a = LayoutInflater.from(context);
        this.f89041b = objects;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public Object getItem(int position) {
        return Integer.valueOf(position);
    }
}
