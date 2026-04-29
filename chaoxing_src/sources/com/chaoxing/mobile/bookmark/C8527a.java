package com.chaoxing.mobile.bookmark;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.bookmark.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8527a extends ArrayAdapter<Bookmark> {

    /* renamed from: a */
    public final int f28004a;

    /* renamed from: b */
    public final int f28005b;

    /* renamed from: c */
    public Context f28006c;

    /* renamed from: d */
    public LayoutInflater f28007d;

    /* renamed from: e */
    public c f28008e;

    /* renamed from: f */
    public int f28009f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.bookmark.a$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Bookmark f28010a;

        public a(final Bookmark val$bookmark) {
            this.f28010a = val$bookmark;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C8527a.this.f28008e.mo32277b(this.f28010a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.bookmark.a$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Bookmark f28012a;

        public b(final Bookmark val$bookmark) {
            this.f28012a = val$bookmark;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C8527a.this.f28008e.mo32276a(this.f28012a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.bookmark.a$c */
    public interface c {
        /* renamed from: a */
        void mo32276a(Bookmark bookmark);

        /* renamed from: b */
        void mo32277b(Bookmark bookmark);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.bookmark.a$d */
    public static class d {

        /* renamed from: a */
        public LinearLayout f28014a;

        /* renamed from: b */
        public ImageView f28015b;

        /* renamed from: c */
        public TextView f28016c;

        /* renamed from: d */
        public TextView f28017d;

        /* renamed from: e */
        public TextView f28018e;

        /* renamed from: f */
        public TextView f28019f;

        /* renamed from: g */
        public LinearLayout f28020g;

        /* renamed from: h */
        public TextView f28021h;
    }

    /* renamed from: h */
    public final void m32292h(d holder) {
        holder.f28020g.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f28020g.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f28014a.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f28014a.setLayoutParams(marginLayoutParams);
    }

    public C8527a(Context context, List<Bookmark> bookmarkList) {
        super(context, C8207R.layout.item_bookmark_new, bookmarkList);
        this.f28009f = C8207R.drawable.img_default_bookmark;
        this.f28006c = context;
        this.f28007d = LayoutInflater.from(context);
        this.f28004a = context.getResources().getDimensionPixelSize(C8207R.dimen.downloadcenter_itemicon_width);
        this.f28005b = context.getResources().getDimensionPixelSize(C8207R.dimen.downloadcenter_itemicon_height);
    }

    /* renamed from: f */
    public void m32290f(c onOperationListener) {
        this.f28008e = onOperationListener;
    }

    /* renamed from: g */
    public final void m32291g(d holder, final Bookmark bookmark) {
        holder.f28021h.setText("删除");
        holder.f28021h.setBackgroundColor(Color.parseColor("#FA372D"));
        holder.f28021h.setOnClickListener(new b(bookmark));
        m32292h(holder);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        d dVar;
        if (convertView == null) {
            convertView = this.f28007d.inflate(C8207R.layout.item_bookmark_new, (ViewGroup) null);
            dVar = new d();
            dVar.f28014a = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            dVar.f28016c = (TextView) convertView.findViewById(C8207R.id.tv_title);
            dVar.f28017d = (TextView) convertView.findViewById(C8207R.id.tv_content);
            dVar.f28021h = (TextView) convertView.findViewById(C8207R.id.tv_option);
            dVar.f28020g = (LinearLayout) convertView.findViewById(C8207R.id.ll_options);
            dVar.f28015b = (ImageView) convertView.findViewById(C8207R.id.iv_icon);
            convertView.setTag(dVar);
        } else {
            dVar = (d) convertView.getTag();
        }
        Bookmark bookmark = (Bookmark) getItem(position);
        m32286b(dVar.f28015b, bookmark.getCover(), this.f28009f);
        dVar.f28016c.setText(bookmark.getChapterName());
        m32288d(dVar, bookmark);
        m32291g(dVar, bookmark);
        return convertView;
    }

    /* renamed from: i */
    public final void m32293i(d holder, final Bookmark bookmark) {
        holder.f28018e.setVisibility(0);
        if (bookmark.getType() == 4) {
            if (bookmark.getAttach().equals("1")) {
                return;
            }
            holder.f28018e.setVisibility(8);
            return;
        }
        if (C26117w.m106865q(bookmark.getCourseName())) {
            holder.f28018e.setText("");
        } else {
            holder.f28018e.setText("《" + bookmark.getCourseName() + "》");
        }
        holder.f28018e.setOnClickListener(new a(bookmark));
    }

    /* renamed from: b */
    public final void m32286b(ImageView ivLogo, String url, int defaultIcon) {
        ivLogo.setImageResource(defaultIcon);
        if (C26117w.m106865q(url)) {
            return;
        }
        C26119y.m106940p(this.f28006c, ImageUrlBuilder.m98169l(url).m98180k(this.f28004a).m98174e(this.f28005b).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b(), ivLogo);
    }

    /* renamed from: c */
    public final void m32287c(d holder, Bookmark bookmark) {
        if (bookmark.getType() == 2) {
            holder.f28019f.setText(bookmark.getAttach());
            holder.f28019f.setVisibility(0);
        } else {
            holder.f28019f.setVisibility(8);
        }
    }

    /* renamed from: d */
    public final void m32288d(d holder, Bookmark bookmark) {
        String str;
        if (C26117w.m106867s(bookmark.getAuthor())) {
            str = "";
        } else {
            str = bookmark.getAuthor() + C3734b.f7400h;
        }
        holder.f28017d.setText(str + "《" + bookmark.getCourseName() + "》");
    }

    /* renamed from: e */
    public final void m32289e(d holder, Bookmark bookmark) {
        if (bookmark.getType() == 2) {
            holder.f28015b.setImageResource(C8207R.drawable.img_qikan_icon);
        } else {
            holder.f28015b.setImageResource(C8207R.drawable.ic_bookmark_item);
        }
    }
}
