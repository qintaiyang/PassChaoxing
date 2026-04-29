package p692jr;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.reminder.C23932R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jr.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35182a extends BaseAdapter {

    /* renamed from: a */
    public Context f132801a;

    /* renamed from: b */
    public String[] f132802b = {"新增提醒", "批量编辑"};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jr.a$b */
    public class b {

        /* renamed from: a */
        public TextView f132803a;

        public b() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f132802b.length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        return this.f132802b[i11];
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            view = View.inflate(this.f132801a, C23932R.layout.item_popup_menu, null);
            bVar = new b();
            bVar.f132803a = (TextView) view.findViewById(C23932R.id.folder_name);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        bVar.f132803a.setText(this.f132802b[i11]);
        return view;
    }

    public C35182a(Context context) {
        this.f132801a = context;
    }
}
