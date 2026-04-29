package ni;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.chaoxing.mobile.C8207R;
import java.io.File;
import java.util.List;
import p859pi.C38995c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ni.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37963d extends BaseAdapter {

    /* renamed from: d */
    public static final String f140317d = "d";

    /* renamed from: a */
    public Context f140318a;

    /* renamed from: b */
    public List<C38995c> f140319b;

    /* renamed from: c */
    public LayoutInflater f140320c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ni.d$a */
    public static final class a {

        /* renamed from: a */
        public ImageView f140321a;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        View viewInflate;
        a aVar;
        if (convertView == null) {
            aVar = new a();
            viewInflate = this.f140320c.inflate(C8207R.layout.feitu_photo_list_layout, (ViewGroup) null);
            aVar.f140321a = (ImageView) viewInflate.findViewById(C8207R.id.pic_thumbnail);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) this.f140318a).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, displayMetrics.heightPixels / 8));
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        if (this.f140319b.size() > 0) {
            String strM159004d = this.f140319b.get(position).m159004d();
            File file = strM159004d != null ? new File(strM159004d) : null;
            if (file != null) {
                ComponentCallbacks2C5403c.m17354E(this.f140318a).mo17506c(file).mo18325s(AbstractC5467h.f16001a).mo18308f().m17547m1(aVar.f140321a);
            }
        }
        return viewInflate;
    }

    /* renamed from: a */
    public void m156410a(List<C38995c> list) {
        this.f140319b = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f140319b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f140319b.get(position);
    }

    public C37963d(Context context, List<C38995c> list) {
        this.f140318a = context;
        this.f140319b = list;
        this.f140320c = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
