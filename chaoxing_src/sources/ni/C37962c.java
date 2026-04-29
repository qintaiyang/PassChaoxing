package ni;

import android.content.Context;
import android.text.format.Formatter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p859pi.C38994b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ni.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37962c extends BaseAdapter {

    /* renamed from: f */
    public static final String f140305f = "c";

    /* renamed from: a */
    public Context f140306a;

    /* renamed from: b */
    public List<C38994b> f140307b;

    /* renamed from: c */
    public LayoutInflater f140308c;

    /* renamed from: d */
    public int f140309d = -1;

    /* renamed from: e */
    public b f140310e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ni.c$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C38994b f140311a;

        public a(final C38994b val$item) {
            this.f140311a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C37962c.this.f140310e != null) {
                C37962c.this.f140310e.mo62682l4(this.f140311a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ni.c$b */
    public interface b {
        /* renamed from: l4 */
        void mo62682l4(C38994b item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ni.c$c */
    public static final class c {

        /* renamed from: a */
        public ImageView f140313a;

        /* renamed from: b */
        public TextView f140314b;

        /* renamed from: c */
        public TextView f140315c;

        /* renamed from: d */
        public TextView f140316d;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: b */
    public int m156406b() {
        return this.f140309d;
    }

    /* renamed from: c */
    public void m156407c(int clickedPos) {
        this.f140309d = clickedPos;
    }

    /* renamed from: d */
    public void m156408d(List<C38994b> list) {
        this.f140307b = list;
    }

    /* renamed from: e */
    public void m156409e(b iDocumentClick) {
        this.f140310e = iDocumentClick;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f140307b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f140307b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        View viewInflate;
        c cVar;
        if (convertView == null) {
            cVar = new c();
            viewInflate = this.f140308c.inflate(C8207R.layout.feitu_item_document_list, (ViewGroup) null);
            cVar.f140313a = (ImageView) viewInflate.findViewById(C8207R.id.doc_type_imageView);
            cVar.f140314b = (TextView) viewInflate.findViewById(C8207R.id.doc_name_textView);
            cVar.f140315c = (TextView) viewInflate.findViewById(C8207R.id.doc_size_textView);
            cVar.f140316d = (TextView) viewInflate.findViewById(C8207R.id.start_play_textView);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = convertView;
            cVar = (c) convertView.getTag();
        }
        C38994b c38994b = (C38994b) getItem(position);
        cVar.f140313a.setImageResource(C8207R.drawable.feitu_icon_txt);
        int i11 = c38994b.f141984c;
        if (i11 == 0) {
            cVar.f140313a.setImageResource(C8207R.drawable.feitu_pictures_no);
        } else if (i11 == 1) {
            cVar.f140313a.setImageResource(C8207R.drawable.feitu_icon_word);
        } else if (i11 == 2) {
            cVar.f140313a.setImageResource(C8207R.drawable.feitu_icon_excel);
        } else if (i11 == 3) {
            cVar.f140313a.setImageResource(C8207R.drawable.feitu_icon_ppt);
        } else if (i11 == 4) {
            cVar.f140313a.setImageResource(C8207R.drawable.feitu_icon_pdf);
        } else if (i11 == 5) {
            cVar.f140313a.setImageResource(C8207R.drawable.feitu_icon_txt);
        }
        cVar.f140314b.setText(c38994b.f141983b);
        cVar.f140315c.setText(Formatter.formatFileSize(this.f140306a, c38994b.f141985d));
        cVar.f140316d.setOnClickListener(new a(c38994b));
        return viewInflate;
    }

    public C37962c(Context context, List<C38994b> list) {
        this.f140306a = context;
        this.f140307b = list;
        this.f140308c = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
