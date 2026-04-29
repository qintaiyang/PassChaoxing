package com.chaoxing.mobile.resource;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.mobeta.android.dslv.C29080a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ChapterAdapter extends C29080a {

    /* renamed from: a */
    public Context f76314a;

    /* renamed from: b */
    public List<Chapter> f76315b;

    /* renamed from: c */
    public boolean f76316c;

    /* renamed from: d */
    public int f76317d;

    /* renamed from: e */
    public InterfaceC20790k f76318e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        chapter,
        subChapter
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ChapterAdapter$a */
    public class ViewOnClickListenerC20780a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Chapter f76319a;

        public ViewOnClickListenerC20780a(final Chapter val$item) {
            this.f76319a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChapterAdapter.this.f76318e.mo82207c(this.f76319a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ChapterAdapter$b */
    public class ViewOnClickListenerC20781b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Chapter f76321a;

        public ViewOnClickListenerC20781b(final Chapter val$chapter) {
            this.f76321a = val$chapter;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChapterAdapter.this.f76318e.mo82205a(this.f76321a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ChapterAdapter$c */
    public class ViewOnClickListenerC20782c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Chapter f76323a;

        public ViewOnClickListenerC20782c(final Chapter val$chapter) {
            this.f76323a = val$chapter;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChapterAdapter.this.f76318e.mo82208d(this.f76323a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ChapterAdapter$d */
    public class ViewOnClickListenerC20783d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Chapter f76325a;

        public ViewOnClickListenerC20783d(final Chapter val$chapter) {
            this.f76325a = val$chapter;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChapterAdapter.this.f76318e.mo82209e(this.f76325a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ChapterAdapter$e */
    public class ViewOnClickListenerC20784e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Chapter f76327a;

        public ViewOnClickListenerC20784e(final Chapter val$chapter) {
            this.f76327a = val$chapter;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChapterAdapter.this.f76318e.mo82206b(this.f76327a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ChapterAdapter$f */
    public class ViewOnClickListenerC20785f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Chapter f76329a;

        public ViewOnClickListenerC20785f(final Chapter val$chapter) {
            this.f76329a = val$chapter;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChapterAdapter.this.f76318e.mo82205a(this.f76329a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ChapterAdapter$g */
    public class ViewOnClickListenerC20786g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Chapter f76331a;

        public ViewOnClickListenerC20786g(final Chapter val$chapter) {
            this.f76331a = val$chapter;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChapterAdapter.this.f76318e.mo82208d(this.f76331a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ChapterAdapter$h */
    public class ViewOnClickListenerC20787h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Chapter f76333a;

        public ViewOnClickListenerC20787h(final Chapter val$chapter) {
            this.f76333a = val$chapter;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChapterAdapter.this.f76318e.mo82209e(this.f76333a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ChapterAdapter$i */
    public class ViewOnClickListenerC20788i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Chapter f76335a;

        public ViewOnClickListenerC20788i(final Chapter val$chapter) {
            this.f76335a = val$chapter;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChapterAdapter.this.f76318e.mo82206b(this.f76335a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ChapterAdapter$j */
    public static class C20789j {

        /* renamed from: a */
        public LinearLayout f76337a;

        /* renamed from: b */
        public TextView f76338b;

        /* renamed from: c */
        public TextView f76339c;

        /* renamed from: d */
        public ImageView f76340d;

        /* renamed from: e */
        public LinearLayout f76341e;

        /* renamed from: f */
        public TextView f76342f;

        /* renamed from: g */
        public ImageView f76343g;

        /* renamed from: h */
        public TextView f76344h;

        /* renamed from: i */
        public TextView f76345i;

        /* renamed from: j */
        public TextView f76346j;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ChapterAdapter$k */
    public interface InterfaceC20790k {
        /* renamed from: a */
        void mo82205a(Chapter chapter);

        /* renamed from: b */
        void mo82206b(Chapter chapter);

        /* renamed from: c */
        void mo82207c(Chapter chapter);

        /* renamed from: d */
        void mo82208d(Chapter chapter);

        /* renamed from: e */
        void mo82209e(Chapter chapter);

        /* renamed from: f */
        boolean mo82210f(Chapter chapter);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ChapterAdapter$l */
    public static class C20791l {

        /* renamed from: a */
        public LinearLayout f76347a;

        /* renamed from: b */
        public TextView f76348b;

        /* renamed from: c */
        public TextView f76349c;

        /* renamed from: d */
        public ImageView f76350d;

        /* renamed from: e */
        public LinearLayout f76351e;

        /* renamed from: f */
        public TextView f76352f;

        /* renamed from: g */
        public TextView f76353g;

        /* renamed from: h */
        public TextView f76354h;

        /* renamed from: i */
        public TextView f76355i;
    }

    @Override // com.mobeta.android.dslv.C29080a, android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: j */
    public final void m82201j(C20789j holder) {
        holder.f76341e.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f76341e.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f76337a.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f76337a.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: k */
    public final void m82202k(C20791l holder) {
        holder.f76351e.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f76351e.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f76347a.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f76347a.setLayoutParams(marginLayoutParams);
    }

    @Override // com.mobeta.android.dslv.C29080a
    /* renamed from: b */
    public boolean mo49830b(int position) {
        if (this.f76316c) {
            return (this.f76317d == 0 && getItemViewType(position) == ViewType.chapter.ordinal()) ? false : true;
        }
        return false;
    }

    @Override // com.mobeta.android.dslv.C29080a, android.widget.Adapter
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Chapter getItem(int position) {
        return this.f76315b.get(position);
    }

    /* renamed from: e */
    public final void m82196e(C20789j holder, final Chapter item) {
        holder.f76338b.setText(item.getLabel());
        holder.f76339c.setText(item.getName());
        if (this.f76318e != null) {
            holder.f76340d.setOnClickListener(new ViewOnClickListenerC20780a(item));
            holder.f76340d.setVisibility(0);
        } else {
            holder.f76340d.setVisibility(8);
        }
        if (this.f76317d == 1) {
            holder.f76343g.setVisibility(0);
        } else {
            holder.f76343g.setVisibility(8);
        }
        if (C39327a.f143039q) {
            holder.f76341e.setVisibility(8);
        }
        m82199h(holder, item);
    }

    /* renamed from: f */
    public void m82197f(boolean editMode) {
        this.f76316c = editMode;
    }

    /* renamed from: g */
    public void m82198g(InterfaceC20790k onOptionSelectedListener) {
        this.f76318e = onOptionSelectedListener;
    }

    @Override // com.mobeta.android.dslv.C29080a, android.widget.Adapter
    public int getCount() {
        return this.f76315b.size();
    }

    /* renamed from: h */
    public final void m82199h(C20789j holder, final Chapter chapter) {
        holder.f76342f.setText("新增");
        holder.f76342f.setBackgroundResource(C8207R.color.common_stick);
        holder.f76342f.setOnClickListener(new ViewOnClickListenerC20781b(chapter));
        holder.f76342f.setVisibility(8);
        holder.f76344h.setText("设置");
        holder.f76344h.setBackgroundResource(C8207R.color.common_setting);
        holder.f76344h.setOnClickListener(new ViewOnClickListenerC20782c(chapter));
        holder.f76344h.setVisibility(8);
        holder.f76345i.setText(this.f76314a.getString(C8207R.string.common_modify));
        holder.f76345i.setBackgroundResource(C8207R.color.public_swipe_menu_orange);
        holder.f76345i.setOnClickListener(new ViewOnClickListenerC20783d(chapter));
        holder.f76345i.setVisibility(0);
        holder.f76346j.setText(this.f76314a.getString(C25727R.string.common_delete));
        holder.f76346j.setBackgroundResource(C8207R.color.common_delete);
        holder.f76346j.setOnClickListener(new ViewOnClickListenerC20784e(chapter));
        holder.f76346j.setVisibility(0);
        m82201j(holder);
    }

    /* renamed from: i */
    public final void m82200i(C20791l holder, final Chapter chapter) {
        holder.f76352f.setText("插入");
        holder.f76352f.setBackgroundResource(C8207R.color.public_swipe_menu_blue);
        holder.f76352f.setOnClickListener(new ViewOnClickListenerC20785f(chapter));
        holder.f76352f.setVisibility(0);
        holder.f76353g.setText("设置");
        holder.f76353g.setBackgroundResource(C8207R.color.common_setting);
        holder.f76353g.setOnClickListener(new ViewOnClickListenerC20786g(chapter));
        holder.f76353g.setVisibility(8);
        holder.f76354h.setText(this.f76314a.getString(C8207R.string.common_edit));
        holder.f76354h.setBackgroundResource(C8207R.color.public_swipe_menu_orange);
        holder.f76354h.setOnClickListener(new ViewOnClickListenerC20787h(chapter));
        holder.f76354h.setVisibility(8);
        holder.f76355i.setText(this.f76314a.getString(C25727R.string.common_delete));
        holder.f76355i.setBackgroundResource(C8207R.color.common_delete);
        holder.f76355i.setOnClickListener(new ViewOnClickListenerC20788i(chapter));
        holder.f76355i.setVisibility(0);
        m82202k(holder);
    }

    /* renamed from: l */
    public void m82203l(int sortMode) {
        this.f76317d = sortMode;
    }

    /* renamed from: m */
    public final void m82204m(C20791l holder, int position, Chapter item) {
        holder.f76348b.setText(item.getLabel());
        holder.f76349c.setText(item.getName());
        if (mo49830b(position)) {
            holder.f76350d.setVisibility(0);
        } else {
            holder.f76350d.setVisibility(8);
        }
        if (C39327a.f143039q) {
            holder.f76351e.setVisibility(8);
        }
        m82200i(holder, item);
    }

    public ChapterAdapter(Context context, List<Chapter> chapterList) {
        this.f76314a = context;
        this.f76315b = chapterList;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (getItem(position).getLayer() == 1) {
            return ViewType.chapter.ordinal();
        }
        return ViewType.subChapter.ordinal();
    }

    @Override // com.mobeta.android.dslv.C29080a, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        C20791l c20791l;
        C20789j c20789j;
        if (getItemViewType(position) == ViewType.chapter.ordinal()) {
            if (convertView == null) {
                convertView = LayoutInflater.from(this.f76314a).inflate(C8207R.layout.item_chapter, (ViewGroup) null);
                c20789j = new C20789j();
                c20789j.f76337a = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
                c20789j.f76338b = (TextView) convertView.findViewById(C8207R.id.tv_label);
                c20789j.f76339c = (TextView) convertView.findViewById(C8207R.id.tv_title);
                c20789j.f76340d = (ImageView) convertView.findViewById(C8207R.id.iv_add);
                c20789j.f76341e = (LinearLayout) convertView.findViewById(C8207R.id.options);
                c20789j.f76342f = (TextView) convertView.findViewById(C8207R.id.tv_option);
                c20789j.f76343g = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
                c20789j.f76344h = (TextView) convertView.findViewById(C8207R.id.tv_option2);
                c20789j.f76345i = (TextView) convertView.findViewById(C8207R.id.tv_option3);
                c20789j.f76346j = (TextView) convertView.findViewById(C8207R.id.tv_option4);
                convertView.setTag(c20789j);
            } else {
                c20789j = (C20789j) convertView.getTag();
            }
            m82196e(c20789j, getItem(position));
            return convertView;
        }
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f76314a).inflate(C8207R.layout.item_sub_chapter, (ViewGroup) null);
            c20791l = new C20791l();
            c20791l.f76347a = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            c20791l.f76348b = (TextView) convertView.findViewById(C8207R.id.tv_label);
            c20791l.f76349c = (TextView) convertView.findViewById(C8207R.id.tv_title);
            c20791l.f76350d = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            c20791l.f76351e = (LinearLayout) convertView.findViewById(C8207R.id.options);
            c20791l.f76352f = (TextView) convertView.findViewById(C8207R.id.tv_option);
            c20791l.f76353g = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            c20791l.f76354h = (TextView) convertView.findViewById(C8207R.id.tv_option3);
            c20791l.f76355i = (TextView) convertView.findViewById(C8207R.id.tv_option4);
            convertView.setTag(c20791l);
        } else {
            c20791l = (C20791l) convertView.getTag();
        }
        m82204m(c20791l, position, getItem(position));
        return convertView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ViewType.values().length;
    }
}
