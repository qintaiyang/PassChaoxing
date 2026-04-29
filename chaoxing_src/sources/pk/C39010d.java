package pk;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.LeaveTypeBean;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pk.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C39010d extends BaseAdapter {

    /* renamed from: a */
    public final Context f142034a;

    /* renamed from: b */
    public final List<LeaveTypeBean> f142035b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pk.d$b */
    public static class b {

        /* renamed from: a */
        public TextView f142036a;

        /* renamed from: b */
        public TextView f142037b;

        public b() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<LeaveTypeBean> list = this.f142035b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List<LeaveTypeBean> list = this.f142035b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        b bVar;
        if (convertView == null) {
            bVar = new b();
            viewInflate = LayoutInflater.from(this.f142034a).inflate(C8207R.layout.item_leave_type_info, parent, false);
            bVar.f142036a = (TextView) viewInflate.findViewById(C8207R.id.numberTv);
            bVar.f142037b = (TextView) viewInflate.findViewById(C8207R.id.typeTv);
            viewInflate.setTag(bVar);
        } else {
            viewInflate = convertView;
            bVar = (b) convertView.getTag();
        }
        LeaveTypeBean leaveTypeBean = (LeaveTypeBean) getItem(position);
        bVar.f142036a.setText(String.valueOf(leaveTypeBean.getNumber()));
        bVar.f142036a.setTextColor(C39059t0.m159051b(leaveTypeBean.getTname()));
        bVar.f142037b.setText(leaveTypeBean.getTname());
        return viewInflate;
    }

    public C39010d(Context context, List<LeaveTypeBean> datas) {
        this.f142034a = context;
        this.f142035b = datas;
    }
}
