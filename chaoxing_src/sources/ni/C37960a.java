package ni;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import java.util.List;
import p859pi.C38993a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ni.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37960a extends BaseAdapter {

    /* renamed from: e */
    public static final String f140284e = "a";

    /* renamed from: a */
    public Context f140285a;

    /* renamed from: b */
    public List<C38993a> f140286b;

    /* renamed from: c */
    public LayoutInflater f140287c;

    /* renamed from: d */
    public int f140288d = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ni.a$a */
    public static final class a {

        /* renamed from: a */
        public TextView f140289a;

        /* renamed from: b */
        public TextView f140290b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public int m156394a() {
        return this.f140288d;
    }

    /* renamed from: b */
    public void m156395b(int clickedPos) {
        this.f140288d = clickedPos;
    }

    /* renamed from: c */
    public void m156396c(List<C38993a> list) {
        this.f140286b = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f140286b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f140286b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        View viewInflate;
        a aVar;
        if (convertView == null) {
            aVar = new a();
            viewInflate = this.f140287c.inflate(C8207R.layout.feitu_audio_list_layout, (ViewGroup) null);
            aVar.f140289a = (TextView) viewInflate.findViewById(C8207R.id.audio_name);
            aVar.f140290b = (TextView) viewInflate.findViewById(C8207R.id.audio_artist);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        aVar.f140289a.setText(this.f140286b.get(position).m158989c());
        aVar.f140290b.setText(this.f140286b.get(position).f141973e);
        if (m156394a() == -1 || m156394a() != position) {
            aVar.f140289a.setTextColor(this.f140285a.getResources().getColor(C8207R.color.music_name_color));
            aVar.f140290b.setTextColor(this.f140285a.getResources().getColor(C8207R.color.music_artist_color));
            return viewInflate;
        }
        aVar.f140289a.setTextColor(this.f140285a.getResources().getColor(C8207R.color.title_bar_bg));
        aVar.f140290b.setTextColor(this.f140285a.getResources().getColor(C8207R.color.title_bar_bg));
        return viewInflate;
    }

    public C37960a(Context context, List<C38993a> list) {
        this.f140285a = context;
        this.f140286b = list;
        this.f140287c = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
