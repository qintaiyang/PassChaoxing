package ni;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.C16265b;
import com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.ImageLoader;
import java.util.List;
import p859pi.C38996d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ni.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37964e extends BaseAdapter {

    /* renamed from: d */
    public static final String f140322d = "e";

    /* renamed from: a */
    public Context f140323a;

    /* renamed from: b */
    public List<C38996d> f140324b;

    /* renamed from: c */
    public LayoutInflater f140325c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ni.e$a */
    public static final class a {

        /* renamed from: a */
        public ImageView f140326a;

        /* renamed from: b */
        public TextView f140327b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public void m156413a(List<C38996d> list) {
        this.f140324b = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f140324b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f140324b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        View viewInflate;
        a aVar;
        if (convertView == null) {
            aVar = new a();
            viewInflate = this.f140325c.inflate(C8207R.layout.video_feitu_list_layout, (ViewGroup) null);
            aVar.f140326a = (ImageView) viewInflate.findViewById(C8207R.id.video_thumbnail);
            aVar.f140327b = (TextView) viewInflate.findViewById(C8207R.id.video_duration_text);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) this.f140323a).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, displayMetrics.heightPixels / 8));
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        aVar.f140327b.setText(C16265b.m62926f(this.f140324b.get(position).m159012b()));
        String strM159014d = this.f140324b.get(position).m159014d();
        if (strM159014d != null) {
            ImageLoader.m62908s(3, ImageLoader.Type.LIFO).m62918w(strM159014d, aVar.f140326a);
        }
        return viewInflate;
    }

    public C37964e(Context context, List<C38996d> list) {
        this.f140323a = context;
        this.f140324b = list;
        this.f140325c = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
