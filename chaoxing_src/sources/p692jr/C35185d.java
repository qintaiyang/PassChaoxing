package p692jr;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.reminder.C23932R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jr.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35185d extends BaseAdapter {

    /* renamed from: a */
    public Context f132845a;

    /* renamed from: b */
    public String[] f132846b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jr.d$b */
    public class b {

        /* renamed from: a */
        public TextView f132847a;

        /* renamed from: b */
        public ImageView f132848b;

        public b() {
        }
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f132846b.length;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            view = View.inflate(this.f132845a, C23932R.layout.item_repeat_choose, null);
            bVar = new b();
            bVar.f132847a = (TextView) view.findViewById(C23932R.id.tv_repeat);
            bVar.f132848b = (ImageView) view.findViewById(C23932R.id.iv_repeat_choosed);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        if (i11 == 0) {
            bVar.f132848b.setVisibility(0);
        }
        bVar.f132847a.setText(this.f132846b[i11]);
        return view;
    }

    public C35185d(Context context) {
        this.f132845a = context;
        this.f132846b = new String[]{context.getResources().getString(C23932R.string.remind_never), context.getResources().getString(C23932R.string.remind_everyday), context.getResources().getString(C23932R.string.remind_one_week), context.getResources().getString(C23932R.string.remind_two_weeks), context.getResources().getString(C23932R.string.remind_one_mounth), context.getResources().getString(C23932R.string.remind_one_year)};
    }
}
