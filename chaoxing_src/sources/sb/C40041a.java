package sb;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sb.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40041a extends BaseAdapter {

    /* renamed from: a */
    public Context f145963a;

    /* renamed from: b */
    public List<String> f145964b;

    /* renamed from: c */
    public int f145965c = 0;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String getItem(int position) {
        return this.f145964b.get(position);
    }

    /* renamed from: c */
    public int m162771c() {
        return this.f145965c;
    }

    /* renamed from: d */
    public void m162772d(int selPosition) {
        this.f145965c = selPosition;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<String> list = this.f145964b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f145963a).inflate(C8207R.layout.item_video_line, (ViewGroup) null);
        }
        TextView textView = (TextView) convertView.findViewById(C8207R.id.tv_video_line_name);
        Button button = (Button) convertView.findViewById(C8207R.id.btn_sel);
        textView.setText(getItem(position));
        if (this.f145965c == position) {
            button.setVisibility(0);
            return convertView;
        }
        button.setVisibility(4);
        return convertView;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f145963a).inflate(C8207R.layout.item_video_line, (ViewGroup) null);
        }
        TextView textView = (TextView) convertView.findViewById(C8207R.id.tv_video_line_name);
        Button button = (Button) convertView.findViewById(C8207R.id.btn_sel);
        textView.setText(getItem(position));
        button.setVisibility(8);
        return convertView;
    }

    public C40041a(Context mContext, List<String> list_video_line) {
        this.f145963a = mContext;
        this.f145964b = list_video_line;
    }
}
