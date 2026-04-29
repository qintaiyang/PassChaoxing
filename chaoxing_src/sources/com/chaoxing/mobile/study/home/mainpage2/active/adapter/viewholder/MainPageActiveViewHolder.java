package com.chaoxing.mobile.study.home.mainpage2.active.adapter.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.document.BookWeb;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.resource.ResLive;
import com.chaoxing.mobile.resource.ResXyCourse;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage2.active.adapter.MainPageActiveListAdapter;
import com.chaoxing.mobile.study.home.mainpage2.active.adapter.viewholder.MainPageActiveViewHolder;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainActiveData;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.math.BigDecimal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageActiveViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public Context f82625a;

    /* renamed from: b */
    public RoundedImageView f82626b;

    /* renamed from: c */
    public TextView f82627c;

    /* renamed from: d */
    public ImageView f82628d;

    /* renamed from: e */
    public TextView f82629e;

    /* renamed from: f */
    public ImageView f82630f;

    /* renamed from: g */
    public TextView f82631g;

    /* renamed from: h */
    public View f82632h;

    /* renamed from: i */
    public TextView f82633i;

    /* renamed from: j */
    public ImageView f82634j;

    /* renamed from: k */
    public TextView f82635k;

    /* renamed from: l */
    public MainPageActiveListAdapter.InterfaceC22411a f82636l;

    /* renamed from: p */
    private void m89361p(ImageView ivIcon, int iconID) {
        ivIcon.setVisibility(0);
        ComponentCallbacks2C5403c.m17354E(this.f82625a).mo17512p(Integer.valueOf(iconID)).m17547m1(ivIcon);
    }

    /* renamed from: o */
    public void m89363o(ImageView ivIcon, String url, int defaultIcon) {
        ivIcon.setVisibility(0);
        ivIcon.setImageResource(defaultIcon);
        if (C26117w.m106865q(url)) {
            return;
        }
        C26119y.m106942q(this.f82625a, ImageUrlBuilder.m98169l(url).m98180k(120).m98171b(), ivIcon, defaultIcon);
    }

    /* renamed from: n */
    private void m89360n() {
        this.f82626b = (RoundedImageView) this.itemView.findViewById(C8207R.id.iv_icon);
        this.f82627c = (TextView) this.itemView.findViewById(C8207R.id.tv_create_tag);
        this.f82628d = (ImageView) this.itemView.findViewById(C8207R.id.iv_video_tag);
        this.f82629e = (TextView) this.itemView.findViewById(C8207R.id.tv_title);
        this.f82630f = (ImageView) this.itemView.findViewById(C8207R.id.iv_tag);
        this.f82631g = (TextView) this.itemView.findViewById(C8207R.id.tv_tag);
        this.f82632h = this.itemView.findViewById(C8207R.id.tag_divider);
        this.f82633i = (TextView) this.itemView.findViewById(C8207R.id.tv_content);
        this.f82634j = (ImageView) this.itemView.findViewById(C8207R.id.iv_option);
        this.f82635k = (TextView) this.itemView.findViewById(C8207R.id.tv_active_option);
    }

    /* renamed from: q */
    public final String m89364q(long number) {
        if (number <= 0) {
            return "";
        }
        if (number < 10000) {
            return number + "";
        }
        if (number > 100000) {
            return "10万+";
        }
        return new BigDecimal(number / 10000.0d).setScale(1, 4).doubleValue() + "万";
    }

    /* renamed from: r */
    public void m89365r() {
        this.f82626b.setVisibility(8);
        this.f82627c.setVisibility(8);
        this.f82628d.setVisibility(8);
        this.f82629e.setVisibility(8);
        this.f82629e.setTextColor(Color.parseColor("#333333"));
        this.f82629e.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        this.f82633i.setVisibility(8);
        this.f82630f.setVisibility(8);
        this.f82631g.setVisibility(8);
        this.f82632h.setVisibility(8);
        this.f82634j.setVisibility(8);
        this.f82635k.setVisibility(8);
        this.f82634j.setOnClickListener(null);
        this.f82634j.setClickable(false);
    }

    /* renamed from: s */
    public void m89366s(MainPageActiveListAdapter.InterfaceC22411a onActiveCallback) {
        this.f82636l = onActiveCallback;
    }

    /* renamed from: t */
    public void m89367t(final MainActiveData data, BookWeb bookWeb) {
        this.f82629e.setText(bookWeb.getBookName());
        this.f82629e.setVisibility(0);
        this.f82633i.setText(bookWeb.getAuthor());
        this.f82633i.setVisibility(0);
        this.f82631g.setText("图书");
        this.f82631g.setVisibility(0);
        this.f82632h.setVisibility(0);
        m89363o(this.f82626b, bookWeb.getCoverUrl(), C25727R.drawable.ic_resource_default);
        this.f82634j.setImageResource(C8207R.drawable.ic_main_page_add_common);
        this.f82634j.setVisibility(0);
        this.f82634j.setOnClickListener(new View.OnClickListener() { // from class: an.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageActiveViewHolder.m89357j(this.f728a, data, view);
            }
        });
    }

    /* renamed from: u */
    public final void m89368u() {
        this.f82629e.setText("");
        this.f82633i.setText("");
        m89361p(this.f82626b, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: v */
    public final void m89369v(final MainActiveData data, Group group) {
        this.f82629e.setText(group.getName());
        this.f82629e.setVisibility(0);
        if (group.isShowMemberCount()) {
            this.f82633i.setText(group.getS_memCount2() + "人");
        }
        this.f82633i.setVisibility(0);
        if (group.isShowTopicCount()) {
            this.f82631g.setText(group.getS_topicCount2() + "话题");
        }
        this.f82631g.setVisibility(0);
        this.f82632h.setVisibility(0);
        m89363o(this.f82626b, group.getLogo(), C25727R.drawable.ic_resource_default);
        this.f82634j.setImageResource(C8207R.drawable.ic_main_page_add_common);
        this.f82634j.setVisibility(0);
        this.f82634j.setOnClickListener(new View.OnClickListener() { // from class: an.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageActiveViewHolder.m89358k(this.f726a, data, view);
            }
        });
    }

    /* renamed from: w */
    public final void m89370w(ResLive resLive, String coverImg) {
        this.f82629e.setText(resLive.getLiveTitle());
        this.f82629e.setVisibility(0);
        if (resLive.getLiveState() == 0) {
            this.f82633i.setText("直播预告");
            this.f82633i.setVisibility(0);
            this.f82634j.setImageResource(C8207R.drawable.ic_main_active_watch);
            this.f82634j.setVisibility(0);
        } else if (resLive.getLiveState() == 1) {
            this.f82633i.setText("正在直播");
            this.f82633i.setVisibility(0);
            this.f82634j.setImageResource(C8207R.drawable.ic_main_active_watch);
            this.f82634j.setVisibility(0);
        } else {
            this.f82633i.setText("直播回看");
            this.f82633i.setVisibility(0);
            this.f82634j.setImageResource(C8207R.drawable.ic_main_active_review);
            this.f82634j.setVisibility(0);
        }
        m89371x(false);
        this.f82631g.setText("直播");
        this.f82631g.setVisibility(0);
        this.f82632h.setVisibility(0);
        m89363o(this.f82626b, coverImg, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: x */
    public final void m89371x(boolean selected) {
        Context context = this.f82635k.getContext();
        if (selected) {
            this.f82635k.setPadding((int) C6514d.m23592a(context, 9.0f), (int) C6514d.m23592a(context, 4.0f), (int) C6514d.m23592a(context, 9.0f), (int) C6514d.m23592a(context, 4.0f));
            this.f82635k.setBackgroundResource(C8207R.drawable.bg_main_active_live_button_selected);
        } else {
            this.f82635k.setPadding((int) C6514d.m23592a(context, 15.0f), (int) C6514d.m23592a(context, 4.0f), (int) C6514d.m23592a(context, 15.0f), (int) C6514d.m23592a(context, 4.0f));
            this.f82635k.setBackgroundResource(C8207R.drawable.bg_main_active_live_button);
        }
    }

    /* renamed from: y */
    public final void m89372y(final MainActiveData data, AppInfo appInfo) {
        this.f82629e.setText(appInfo.getName());
        this.f82629e.setVisibility(0);
        this.f82633i.setText(appInfo.getAuthor());
        this.f82633i.setVisibility(0);
        this.f82631g.setText("专题");
        this.f82632h.setVisibility(0);
        this.f82631g.setVisibility(0);
        m89363o(this.f82626b, appInfo.getLogoUrl(), C25727R.drawable.ic_resource_default);
        this.f82634j.setImageResource(C8207R.drawable.ic_main_page_add_common);
        this.f82634j.setVisibility(0);
        this.f82634j.setOnClickListener(new View.OnClickListener() { // from class: an.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageActiveViewHolder.m89359l(this.f724a, data, view);
            }
        });
    }

    /* renamed from: z */
    public final void m89373z(ResXyCourse course, boolean isSigned) {
        this.f82629e.setText(course.getName());
        this.f82629e.setVisibility(0);
        this.f82633i.setText(course.getTeacherfactor());
        this.f82633i.setVisibility(0);
        this.f82631g.setText("课程");
        this.f82631g.setVisibility(0);
        this.f82632h.setVisibility(0);
        this.f82634j.setImageResource(isSigned ? C8207R.drawable.ic_main_active_signed : C8207R.drawable.ic_main_active_sign);
        this.f82634j.setVisibility(0);
        m89363o(this.f82626b, course.getResLogo(), C25727R.drawable.ic_resource_default);
    }

    public MainPageActiveViewHolder(View itemView) {
        super(itemView);
        this.f82625a = itemView.getContext();
        m89360n();
    }

    /* renamed from: j */
    public static /* synthetic */ void m89357j(MainPageActiveViewHolder mainPageActiveViewHolder, MainActiveData mainActiveData, View view) {
        mainPageActiveViewHolder.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        MainPageActiveListAdapter.InterfaceC22411a interfaceC22411a = mainPageActiveViewHolder.f82636l;
        if (interfaceC22411a != null) {
            interfaceC22411a.mo89305a(mainActiveData);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k */
    public static /* synthetic */ void m89358k(MainPageActiveViewHolder mainPageActiveViewHolder, MainActiveData mainActiveData, View view) {
        mainPageActiveViewHolder.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        MainPageActiveListAdapter.InterfaceC22411a interfaceC22411a = mainPageActiveViewHolder.f82636l;
        if (interfaceC22411a != null) {
            interfaceC22411a.mo89305a(mainActiveData);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: l */
    public static /* synthetic */ void m89359l(MainPageActiveViewHolder mainPageActiveViewHolder, MainActiveData mainActiveData, View view) {
        mainPageActiveViewHolder.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        MainPageActiveListAdapter.InterfaceC22411a interfaceC22411a = mainPageActiveViewHolder.f82636l;
        if (interfaceC22411a != null) {
            interfaceC22411a.mo89305a(mainActiveData);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: m */
    public void m89362m(MainActiveData activeData) {
        m89365r();
        if (activeData != null && activeData.getResource() != null) {
            Resource resource = activeData.getResource();
            Object contents = resource.getContents();
            if (contents instanceof Group) {
                m89369v(activeData, (Group) contents);
                return;
            }
            if (contents instanceof ResXyCourse) {
                ResXyCourse resXyCourse = (ResXyCourse) contents;
                boolean z11 = true;
                if (activeData.getState() != 1) {
                    z11 = false;
                }
                m89373z(resXyCourse, z11);
                return;
            }
            if (contents instanceof ResLive) {
                m89370w((ResLive) contents, resource.getCoverImg());
                return;
            }
            if (contents instanceof AppInfo) {
                m89372y(activeData, (AppInfo) contents);
                return;
            } else if (contents instanceof BookWeb) {
                m89367t(activeData, (BookWeb) contents);
                return;
            } else {
                m89368u();
                return;
            }
        }
        m89368u();
    }
}
