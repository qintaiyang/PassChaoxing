package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.widget.ViewSwipeListItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.r2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15923r2 extends ArrayAdapter<Resource> {

    /* renamed from: a */
    public Context f56575a;

    /* renamed from: b */
    public List<Resource> f56576b;

    /* renamed from: c */
    public LayoutInflater f56577c;

    /* renamed from: d */
    public boolean f56578d;

    /* renamed from: e */
    public c f56579e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.r2$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f56580a;

        public a(final Resource val$item) {
            this.f56580a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15923r2.this.f56579e.m61492l(this.f56580a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.r2$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f56582a;

        public b(final Resource val$item) {
            this.f56582a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15923r2.this.f56579e.m61493m(this.f56582a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.r2$c */
    public interface c {
        /* renamed from: l */
        void m61492l(Resource item);

        /* renamed from: m */
        void m61493m(Resource item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.r2$d */
    public class d {

        /* renamed from: a */
        public LinearLayout f56584a;

        /* renamed from: b */
        public TextView f56585b;

        /* renamed from: c */
        public ImageView f56586c;

        /* renamed from: d */
        public LinearLayout f56587d;

        /* renamed from: e */
        public TextView f56588e;

        /* renamed from: f */
        public TextView f56589f;

        public d() {
        }
    }

    /* renamed from: e */
    public final void m61489e(d holder) {
        holder.f56587d.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f56587d.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f56584a.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f56584a.setLayoutParams(marginLayoutParams);
    }

    public C15923r2(Context context, List<Resource> topicResFolder) {
        super(context, C8207R.layout.item_group_res_folder_item, topicResFolder);
        this.f56578d = true;
        this.f56575a = context;
        this.f56576b = topicResFolder;
        this.f56577c = LayoutInflater.from(context);
    }

    /* renamed from: b */
    public final void m61486b(View convertView, d holder, final Resource item) {
        if (this.f56578d) {
            holder.f56588e.setVisibility(0);
            holder.f56588e.setText(this.f56575a.getResources().getString(C8207R.string.grouplist_Edit));
            holder.f56588e.setOnClickListener(new a(item));
            m61490f(convertView, true);
            holder.f56589f.setVisibility(0);
            holder.f56589f.setText(this.f56575a.getResources().getString(C8207R.string.grouplist_Delete));
            holder.f56589f.setOnClickListener(new b(item));
            m61490f(convertView, true);
        } else {
            holder.f56588e.setVisibility(8);
            holder.f56589f.setVisibility(8);
            m61490f(convertView, false);
        }
        m61489e(holder);
    }

    /* renamed from: c */
    public final void m61487c(d holder, Resource item) {
        holder.f56585b.setText(C21081a0.m83141a(item).getFolderName());
    }

    /* renamed from: d */
    public void m61488d(c onOptionsClickedListener) {
        this.f56579e = onOptionsClickedListener;
    }

    /* renamed from: f */
    public final void m61490f(View view, boolean b11) {
        if (ViewSwipeListItem.class.isInstance(view)) {
            ((ViewSwipeListItem) view).setSlideable(b11);
        }
    }

    /* renamed from: g */
    public void m61491g(boolean slideable) {
        this.f56578d = slideable;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @NonNull
    public View getView(int position, View convertView, ViewGroup parent) {
        d dVar;
        if (convertView == null) {
            convertView = this.f56577c.inflate(C8207R.layout.item_group_res_folder_item, parent, false);
            dVar = new d();
            dVar.f56584a = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            dVar.f56586c = (ImageView) convertView.findViewById(C8207R.id.ivIcon);
            dVar.f56585b = (TextView) convertView.findViewById(C8207R.id.tvFolderName);
            dVar.f56587d = (LinearLayout) convertView.findViewById(C8207R.id.ll_options);
            dVar.f56588e = (TextView) convertView.findViewById(C8207R.id.tv_option1);
            dVar.f56589f = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            convertView.setTag(dVar);
        } else {
            dVar = (d) convertView.getTag();
        }
        Resource resource = this.f56576b.get(position);
        m61487c(dVar, resource);
        m61486b(convertView, dVar, resource);
        return convertView;
    }
}
