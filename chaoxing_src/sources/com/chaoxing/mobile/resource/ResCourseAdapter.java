package com.chaoxing.mobile.resource;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.ExcellentCourse;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.android.material.imageview.ShapeableImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResCourseAdapter extends BaseAdapter {

    /* renamed from: a */
    public Context f76516a;

    /* renamed from: b */
    public LayoutInflater f76517b;

    /* renamed from: c */
    public InterfaceC20849l f76518c;

    /* renamed from: d */
    public InterfaceC20850m f76519d;

    /* renamed from: e */
    public List<Resource> f76520e;

    /* renamed from: f */
    public int f76521f;

    /* renamed from: g */
    public boolean f76522g;

    /* renamed from: h */
    public boolean f76523h;

    /* renamed from: i */
    public String f76524i;

    /* renamed from: j */
    public boolean f76525j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ShowMode {
        NORMAL,
        EDIT,
        MOVE,
        OTHER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        FOLDER,
        RESOURCE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$a */
    public class ViewOnClickListenerC20838a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76526a;

        public ViewOnClickListenerC20838a(final Resource val$resource) {
            this.f76526a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResCourseAdapter.this.f76518c != null) {
                ResCourseAdapter.this.f76518c.m82390g0(this.f76526a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$b */
    public class ViewOnClickListenerC20839b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76528a;

        public ViewOnClickListenerC20839b(final Resource val$resource) {
            this.f76528a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResCourseAdapter.this.f76518c != null) {
                ResCourseAdapter.this.f76518c.m82388e0(this.f76528a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$c */
    public class ViewOnClickListenerC20840c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76530a;

        public ViewOnClickListenerC20840c(final Resource val$resource) {
            this.f76530a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResCourseAdapter.this.f76518c != null) {
                ResCourseAdapter.this.f76518c.m82390g0(this.f76530a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$d */
    public class C20841d implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76532a;

        public C20841d(final Resource val$item) {
            this.f76532a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ResCourseAdapter.this.f76519d.mo82267b(isChecked, this.f76532a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$e */
    public class C20842e implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76534a;

        public C20842e(final Resource val$item) {
            this.f76534a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ResCourseAdapter.this.f76519d.mo82267b(isChecked, this.f76534a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$f */
    public class ViewOnClickListenerC20843f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76536a;

        public ViewOnClickListenerC20843f(final Resource val$folder) {
            this.f76536a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResCourseAdapter.this.f76518c != null) {
                ResCourseAdapter.this.f76518c.m82385b0(this.f76536a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$g */
    public class ViewOnClickListenerC20844g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76538a;

        public ViewOnClickListenerC20844g(final Resource val$folder) {
            this.f76538a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResCourseAdapter.this.f76518c != null) {
                ResCourseAdapter.this.f76518c.m82385b0(this.f76538a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$h */
    public class ViewOnClickListenerC20845h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76540a;

        public ViewOnClickListenerC20845h(final Resource val$resource) {
            this.f76540a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResCourseAdapter.this.f76518c != null) {
                ResCourseAdapter.this.f76518c.m82389f0(this.f76540a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$i */
    public class ViewOnClickListenerC20846i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76542a;

        public ViewOnClickListenerC20846i(final Resource val$resource) {
            this.f76542a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResCourseAdapter.this.f76518c != null) {
                ResCourseAdapter.this.f76518c.m82387d0(this.f76542a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$j */
    public class ViewOnClickListenerC20847j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f76544a;

        public ViewOnClickListenerC20847j(final Resource val$resource) {
            this.f76544a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ResCourseAdapter.this.f76518c != null) {
                ResCourseAdapter.this.f76518c.m82388e0(this.f76544a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$k */
    public static class C20848k {

        /* renamed from: a */
        public CheckBox f76546a;

        /* renamed from: b */
        public View f76547b;

        /* renamed from: c */
        public View f76548c;

        /* renamed from: d */
        public ShapeableImageView f76549d;

        /* renamed from: e */
        public TextView f76550e;

        /* renamed from: f */
        public TextView f76551f;

        /* renamed from: g */
        public TextView f76552g;

        /* renamed from: h */
        public TextView f76553h;

        /* renamed from: i */
        public TextView f76554i;

        /* renamed from: j */
        public ImageView f76555j;

        /* renamed from: k */
        public View f76556k;

        /* renamed from: l */
        public TextView f76557l;

        /* renamed from: m */
        public TextView f76558m;

        /* renamed from: n */
        public TextView f76559n;

        /* renamed from: o */
        public TextView f76560o;

        /* renamed from: p */
        public View f76561p;

        /* renamed from: q */
        public View f76562q;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$l */
    public interface InterfaceC20849l {
        /* renamed from: b0 */
        void m82385b0(Resource resource);

        /* renamed from: c0 */
        int m82386c0(Resource item);

        /* renamed from: d0 */
        void m82387d0(Resource resource);

        /* renamed from: e0 */
        void m82388e0(Resource resource);

        /* renamed from: f0 */
        void m82389f0(Resource resource);

        /* renamed from: g0 */
        void m82390g0(Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$m */
    public interface InterfaceC20850m {
        /* renamed from: a */
        boolean mo82266a(Resource item);

        /* renamed from: b */
        void mo82267b(boolean checked, Resource item);

        /* renamed from: c */
        boolean mo82268c(Resource item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResCourseAdapter$n */
    public static class C20851n {

        /* renamed from: a */
        public CheckBox f76563a;

        /* renamed from: b */
        public View f76564b;

        /* renamed from: c */
        public View f76565c;

        /* renamed from: d */
        public View f76566d;

        /* renamed from: e */
        public ShapeableImageView f76567e;

        /* renamed from: f */
        public ShapeableImageView f76568f;

        /* renamed from: g */
        public TextView f76569g;

        /* renamed from: h */
        public TextView f76570h;

        /* renamed from: i */
        public TextView f76571i;

        /* renamed from: j */
        public TextView f76572j;

        /* renamed from: k */
        public TextView f76573k;

        /* renamed from: l */
        public TextView f76574l;

        /* renamed from: m */
        public TextView f76575m;

        /* renamed from: n */
        public ImageView f76576n;

        /* renamed from: o */
        public View f76577o;

        /* renamed from: p */
        public TextView f76578p;

        /* renamed from: q */
        public TextView f76579q;

        /* renamed from: r */
        public TextView f76580r;

        /* renamed from: s */
        public TextView f76581s;

        /* renamed from: t */
        public View f76582t;

        /* renamed from: u */
        public View f76583u;
    }

    /* renamed from: c */
    public final void m82363c(ShapeableImageView gaIcon, String iconUrl, int defaultIcon) {
        gaIcon.setVisibility(0);
        if (C26117w.m106865q(iconUrl)) {
            if (this.f76521f == ShowMode.NORMAL.ordinal()) {
                gaIcon.setImageResource(C8207R.drawable.ic_default_image);
                return;
            } else {
                gaIcon.setImageResource(C8207R.drawable.ic_default_image);
                return;
            }
        }
        if (this.f76521f == ShowMode.NORMAL.ordinal() && !this.f76523h) {
            C26119y.m106944r(this.f76516a, ImageUrlBuilder.m98169l(iconUrl).m98180k(120).m98171b(), gaIcon, defaultIcon, defaultIcon);
        } else {
            String strM98171b = ImageUrlBuilder.m98169l(iconUrl).m98180k(120).m98171b();
            Context context = this.f76516a;
            int i11 = C8207R.drawable.ic_default_image;
            C26119y.m106944r(context, strM98171b, gaIcon, i11, i11);
        }
    }

    /* renamed from: e */
    public final View m82365e(int position, View convertView, ViewGroup parent) {
        C20848k c20848k;
        if (convertView == null) {
            convertView = this.f76517b.inflate(C8207R.layout.item_course_folder, parent, false);
            c20848k = new C20848k();
            c20848k.f76547b = convertView.findViewById(C8207R.id.itemContainer);
            c20848k.f76546a = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            c20848k.f76548c = convertView.findViewById(C8207R.id.icon);
            c20848k.f76550e = (TextView) convertView.findViewById(C8207R.id.tv_title);
            c20848k.f76551f = (TextView) convertView.findViewById(C8207R.id.tv_top_tag);
            c20848k.f76552g = (TextView) convertView.findViewById(C8207R.id.tv_content);
            c20848k.f76553h = (TextView) convertView.findViewById(C8207R.id.tv_folder);
            c20848k.f76554i = (TextView) convertView.findViewById(C8207R.id.tv_arrow);
            c20848k.f76555j = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            c20848k.f76556k = convertView.findViewById(C8207R.id.options);
            c20848k.f76557l = (TextView) convertView.findViewById(C8207R.id.tv_option);
            c20848k.f76558m = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            c20848k.f76559n = (TextView) convertView.findViewById(C8207R.id.tv_option3);
            c20848k.f76560o = (TextView) convertView.findViewById(C8207R.id.tv_option4);
            c20848k.f76549d = (ShapeableImageView) convertView.findViewById(C8207R.id.ga_folder);
            c20848k.f76561p = convertView.findViewById(C8207R.id.divider);
            c20848k.f76562q = convertView.findViewById(C8207R.id.rl_content);
            convertView.setTag(c20848k);
        } else {
            c20848k = (C20848k) convertView.getTag();
        }
        c20848k.f76550e.setVisibility(8);
        c20848k.f76552g.setVisibility(8);
        c20848k.f76553h.setVisibility(8);
        c20848k.f76549d.setVisibility(8);
        Resource item = getItem(position);
        m82374o(c20848k, item);
        Object objM82675A = ResourceClassBridge.m82675A(item);
        if (item.getTopsign() == 1) {
            c20848k.f76551f.setVisibility(0);
        } else {
            c20848k.f76551f.setVisibility(8);
        }
        if (this.f76525j) {
            c20848k.f76555j.setVisibility(0);
        } else {
            c20848k.f76555j.setVisibility(8);
        }
        boolean z11 = objM82675A instanceof FolderInfo;
        if (z11) {
            m82371l(c20848k, item, (FolderInfo) objM82675A);
        }
        c20848k.f76554i.setVisibility(8);
        if ((this.f76521f == ShowMode.NORMAL.ordinal() || this.f76523h) && z11) {
            c20848k.f76554i.setVisibility(0);
        }
        m82373n(c20848k, item);
        if (this.f76522g) {
            this.f76518c.m82386c0(item);
        }
        return convertView;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: m */
    public final void m82372m(C20848k holder) {
        holder.f76556k.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f76556k.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f76547b.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f76547b.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: u */
    public final void m82380u(C20851n holder) {
        holder.f76577o.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f76577o.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f76564b.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f76564b.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: h */
    public static List<Integer> m82362h(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m82362h(upperCase2, upperCase, iIndexOf + 1, result);
    }

    @Override // android.widget.Adapter
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Resource getItem(int position) {
        return this.f76520e.get(position);
    }

    /* renamed from: g */
    public final SpannableString m82367g(String text, String lightText, SpannableString span) {
        if (text == null) {
            text = "";
        }
        if (!C26117w.m106865q(lightText)) {
            ArrayList<Integer> arrayList = new ArrayList();
            m82362h(text, lightText, 0, arrayList);
            for (Integer num : arrayList) {
                span.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), num.intValue(), num.intValue() + lightText.length(), 33);
            }
        }
        return span;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f76520e.size();
    }

    /* renamed from: i */
    public final void m82368i(C20851n holder, Resource resource, Clazz clazz) {
        holder.f76568f.setVisibility(8);
        holder.f76566d.setVisibility(0);
        new C5576h().mo18308f().mo18334w0(100, 100);
        m82363c(holder.f76567e, clazz.course.imageurl, C8207R.drawable.ic_default_image);
        String str = clazz.course.name;
        holder.f76570h.setText(str);
        holder.f76570h.setVisibility(0);
        String str2 = clazz.course.teacherfactor;
        if (C26117w.m106867s(str2)) {
            holder.f76573k.setVisibility(8);
        } else {
            holder.f76573k.setText(str2);
            holder.f76573k.setVisibility(0);
        }
        if (this.f76523h) {
            Resource parent = resource.getParent();
            if (parent != null) {
                holder.f76574l.setVisibility(0);
                holder.f76574l.setText(C21081a0.m83141a(parent).getFolderName());
                if (parent.getCfid() == -2) {
                    holder.f76574l.setTextColor(this.f76516a.getResources().getColor(C8207R.color.gray_999999));
                    holder.f76574l.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                    holder.f76574l.setOnClickListener(null);
                } else {
                    holder.f76574l.setTextColor(this.f76516a.getResources().getColor(C8207R.color.blue_0099ff));
                    holder.f76574l.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                    holder.f76574l.setOnClickListener(new ViewOnClickListenerC20843f(parent));
                }
            } else {
                holder.f76574l.setVisibility(8);
            }
            SpannableString spannableString = new SpannableString(str);
            SpannableString spannableString2 = new SpannableString(str2);
            if (C26117w.m106865q(this.f76524i)) {
                return;
            }
            if (str.contains(this.f76524i)) {
                holder.f76570h.setText(m82367g(str, this.f76524i, spannableString));
            } else if (str2.contains(this.f76524i)) {
                holder.f76573k.setText(m82367g(str2, this.f76524i, spannableString2));
            }
        }
    }

    /* renamed from: j */
    public final void m82369j(C20851n holder, Resource resource, Course course) {
        holder.f76568f.setVisibility(8);
        holder.f76566d.setVisibility(0);
        m82363c(holder.f76567e, course.imageurl, C8207R.drawable.ic_default_image);
        holder.f76570h.setText(course.name);
        holder.f76570h.setVisibility(0);
        String str = course.teacherfactor;
        if (C26117w.m106867s(str)) {
            holder.f76573k.setVisibility(8);
        } else {
            holder.f76573k.setVisibility(0);
        }
        holder.f76573k.setText(str);
        holder.f76571i.setVisibility(0);
        if (this.f76523h) {
            Resource parent = resource.getParent();
            if (parent != null) {
                holder.f76574l.setVisibility(0);
                holder.f76574l.setText(C21081a0.m83141a(parent).getFolderName());
                if (parent.getCfid() == -2) {
                    holder.f76574l.setTextColor(this.f76516a.getResources().getColor(C8207R.color.gray_999999));
                    holder.f76574l.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                    holder.f76574l.setOnClickListener(null);
                } else {
                    holder.f76574l.setTextColor(this.f76516a.getResources().getColor(C8207R.color.blue_0099ff));
                    holder.f76574l.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                    holder.f76574l.setOnClickListener(new ViewOnClickListenerC20844g(parent));
                }
            } else {
                holder.f76574l.setVisibility(8);
            }
            SpannableString spannableString = new SpannableString(course.name);
            SpannableString spannableString2 = new SpannableString(str);
            if (C26117w.m106865q(this.f76524i)) {
                return;
            }
            if (course.name.contains(this.f76524i)) {
                holder.f76570h.setText(m82367g(course.name, this.f76524i, spannableString));
            } else if (str.contains(this.f76524i)) {
                holder.f76573k.setText(m82367g(str, this.f76524i, spannableString2));
            }
        }
    }

    /* renamed from: k */
    public final void m82370k(C20851n holder, Resource item, ExcellentCourse course) {
        holder.f76568f.setVisibility(8);
        holder.f76566d.setVisibility(0);
        m82363c(holder.f76567e, course.getImageurl(), C8207R.drawable.ic_default_image);
        holder.f76570h.setText(course.getName());
        holder.f76570h.setVisibility(0);
        holder.f76573k.setText(course.getTeacherfactor());
        holder.f76573k.setVisibility(0);
    }

    /* renamed from: l */
    public final void m82371l(C20848k holder, Resource item, FolderInfo folder) {
        holder.f76549d.setVisibility(0);
        holder.f76549d.setImageResource(C8207R.drawable.ic_course_folder);
        if (folder.getCfid() == -1 || folder.getCfid() == -2) {
            holder.f76548c.setVisibility(8);
        } else {
            holder.f76548c.setVisibility(0);
        }
        holder.f76550e.setText(folder.getFolderName());
        holder.f76550e.setVisibility(0);
        if (this.f76521f == ShowMode.MOVE.ordinal()) {
            if (this.f76519d.mo82266a(item)) {
                holder.f76550e.setTextColor(-13421773);
            } else {
                holder.f76550e.setTextColor(-6710887);
            }
        }
        holder.f76553h.setVisibility(8);
        holder.f76561p.setVisibility(0);
        if (this.f76523h) {
            SpannableString spannableString = new SpannableString(folder.getFolderName());
            if (C26117w.m106865q(this.f76524i) || !folder.getFolderName().contains(this.f76524i)) {
                return;
            }
            holder.f76550e.setText(m82367g(folder.getFolderName(), this.f76524i, spannableString));
        }
    }

    /* renamed from: n */
    public final void m82373n(C20848k holder, final Resource resource) {
        holder.f76557l.setVisibility(8);
        holder.f76558m.setVisibility(8);
        holder.f76559n.setText(C8207R.string.common_Edit);
        holder.f76559n.setBackgroundColor(this.f76516a.getResources().getColor(C8207R.color.common_edit));
        holder.f76559n.setOnClickListener(new ViewOnClickListenerC20839b(resource));
        holder.f76559n.setVisibility(0);
        holder.f76560o.setText(C25727R.string.delete);
        holder.f76560o.setBackgroundColor(this.f76516a.getResources().getColor(C8207R.color.common_delete));
        holder.f76560o.setOnClickListener(new ViewOnClickListenerC20840c(resource));
        holder.f76560o.setVisibility(0);
        m82372m(holder);
    }

    /* renamed from: o */
    public final void m82374o(C20848k holder, final Resource item) {
        if (this.f76521f != ShowMode.EDIT.ordinal()) {
            holder.f76546a.setVisibility(8);
            return;
        }
        holder.f76546a.setVisibility(0);
        holder.f76546a.setOnCheckedChangeListener(null);
        holder.f76546a.setChecked(this.f76519d.mo82268c(item));
        holder.f76546a.setOnCheckedChangeListener(new C20842e(item));
    }

    /* renamed from: p */
    public void m82375p(boolean fromSearch) {
        this.f76523h = fromSearch;
    }

    /* renamed from: q */
    public void m82376q(InterfaceC20849l itemListener) {
        this.f76518c = itemListener;
    }

    /* renamed from: r */
    public void m82377r(String searchKey) {
        this.f76524i = searchKey;
    }

    /* renamed from: s */
    public void m82378s(InterfaceC20850m onCheckedChangedListener) {
        this.f76519d = onCheckedChangedListener;
    }

    /* renamed from: v */
    public final void m82381v(C20851n holder, final Resource item) {
        if (this.f76521f != ShowMode.EDIT.ordinal()) {
            holder.f76563a.setVisibility(8);
            return;
        }
        holder.f76563a.setVisibility(0);
        holder.f76563a.setOnCheckedChangeListener(null);
        holder.f76563a.setChecked(this.f76519d.mo82268c(item));
        holder.f76563a.setOnCheckedChangeListener(new C20841d(item));
    }

    /* renamed from: w */
    public void m82382w(int showMode) {
        this.f76521f = showMode;
    }

    /* renamed from: x */
    public void m82383x(boolean showRedCount) {
        this.f76522g = showRedCount;
    }

    /* renamed from: y */
    public void m82384y(boolean sortable) {
        this.f76525j = sortable;
    }

    public ResCourseAdapter(Context context, List<Resource> courseList) {
        this.f76516a = context;
        this.f76520e = courseList;
        this.f76517b = LayoutInflater.from(context);
    }

    /* renamed from: d */
    public final View m82364d(int position, View convertView, ViewGroup parent) {
        C20851n c20851n;
        int iM82386c0;
        Resource item = getItem(position);
        if (convertView == null) {
            convertView = this.f76517b.inflate(C8207R.layout.item_res_other_course, parent, false);
            c20851n = new C20851n();
            c20851n.f76564b = convertView.findViewById(C8207R.id.itemContainer);
            c20851n.f76563a = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            c20851n.f76565c = convertView.findViewById(C8207R.id.icon);
            c20851n.f76567e = (ShapeableImageView) convertView.findViewById(C8207R.id.ga_icon);
            c20851n.f76569g = (TextView) convertView.findViewById(C8207R.id.tv_red_count);
            c20851n.f76570h = (TextView) convertView.findViewById(C8207R.id.tv_title);
            c20851n.f76571i = (TextView) convertView.findViewById(C8207R.id.tv_tag);
            c20851n.f76572j = (TextView) convertView.findViewById(C8207R.id.tv_top_tag);
            c20851n.f76573k = (TextView) convertView.findViewById(C8207R.id.tv_content);
            c20851n.f76574l = (TextView) convertView.findViewById(C8207R.id.tv_folder);
            c20851n.f76575m = (TextView) convertView.findViewById(C8207R.id.tv_arrow);
            c20851n.f76576n = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            c20851n.f76577o = convertView.findViewById(C8207R.id.options);
            c20851n.f76578p = (TextView) convertView.findViewById(C8207R.id.tv_option);
            c20851n.f76579q = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            c20851n.f76580r = (TextView) convertView.findViewById(C8207R.id.tv_option3);
            c20851n.f76581s = (TextView) convertView.findViewById(C8207R.id.tv_option4);
            c20851n.f76568f = (ShapeableImageView) convertView.findViewById(C8207R.id.ga_folder);
            c20851n.f76566d = convertView.findViewById(C8207R.id.rl_icon_course);
            c20851n.f76582t = convertView.findViewById(C8207R.id.divider);
            c20851n.f76583u = convertView.findViewById(C8207R.id.rl_content);
            convertView.setTag(c20851n);
        } else {
            c20851n = (C20851n) convertView.getTag();
        }
        c20851n.f76570h.setVisibility(8);
        c20851n.f76573k.setVisibility(8);
        c20851n.f76571i.setVisibility(8);
        c20851n.f76574l.setVisibility(8);
        c20851n.f76568f.setVisibility(8);
        c20851n.f76566d.setVisibility(8);
        if (item.getTopsign() == 1) {
            c20851n.f76572j.setVisibility(0);
        } else {
            c20851n.f76572j.setVisibility(8);
        }
        if (this.f76525j) {
            c20851n.f76576n.setVisibility(0);
        } else {
            c20851n.f76576n.setVisibility(8);
        }
        Object objM82675A = ResourceClassBridge.m82675A(item);
        m82381v(c20851n, item);
        if (objM82675A instanceof Clazz) {
            m82368i(c20851n, item, (Clazz) objM82675A);
        } else if (objM82675A instanceof Course) {
            m82369j(c20851n, item, (Course) objM82675A);
        } else if (objM82675A instanceof ExcellentCourse) {
            m82370k(c20851n, item, (ExcellentCourse) objM82675A);
        }
        c20851n.f76575m.setVisibility(8);
        if ((this.f76521f == ShowMode.NORMAL.ordinal() || this.f76523h) && (objM82675A instanceof FolderInfo)) {
            c20851n.f76575m.setVisibility(0);
        }
        m82379t(c20851n, item);
        c20851n.f76569g.setVisibility(8);
        if (this.f76522g && (iM82386c0 = this.f76518c.m82386c0(item)) > 0) {
            if (iM82386c0 > 99) {
                iM82386c0 = 99;
            }
            c20851n.f76569g.setText(iM82386c0 + "");
            c20851n.f76569g.setVisibility(0);
        }
        return convertView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (C26117w.m106852d(getItem(position).getCataid(), "100000017")) {
            return ViewType.FOLDER.ordinal();
        }
        return ViewType.RESOURCE.ordinal();
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        if (getItemViewType(position) == ViewType.FOLDER.ordinal()) {
            return m82365e(position, convertView, parent);
        }
        return m82364d(position, convertView, parent);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ViewType.values().length;
    }

    /* renamed from: t */
    public final void m82379t(C20851n holder, final Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000027")) {
            holder.f76578p.setVisibility(8);
            holder.f76579q.setVisibility(8);
            holder.f76581s.setVisibility(8);
            holder.f76580r.setVisibility(8);
        } else {
            if (resource.getTopsign() == 0) {
                holder.f76578p.setText(C8207R.string.common_stick);
            } else {
                holder.f76578p.setText(C8207R.string.common_cancel_stick);
            }
            holder.f76578p.setBackgroundColor(this.f76516a.getResources().getColor(C8207R.color.common_stick));
            holder.f76578p.setOnClickListener(new ViewOnClickListenerC20845h(resource));
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                holder.f76578p.setVisibility(8);
            } else {
                holder.f76578p.setVisibility(0);
            }
            holder.f76579q.setText(C8207R.string.common_move);
            holder.f76579q.setBackgroundColor(this.f76516a.getResources().getColor(C8207R.color.common_move));
            holder.f76579q.setOnClickListener(new ViewOnClickListenerC20846i(resource));
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                holder.f76579q.setVisibility(8);
            } else {
                holder.f76579q.setVisibility(0);
            }
            holder.f76580r.setText(C8207R.string.common_Edit);
            holder.f76580r.setBackgroundColor(this.f76516a.getResources().getColor(C8207R.color.common_edit));
            holder.f76580r.setOnClickListener(new ViewOnClickListenerC20847j(resource));
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                holder.f76580r.setVisibility(0);
            } else {
                holder.f76580r.setVisibility(8);
            }
            Object contents = resource.getContents();
            holder.f76581s.setText(C25727R.string.common_delete);
            holder.f76581s.setBackgroundColor(this.f76516a.getResources().getColor(C8207R.color.common_delete));
            holder.f76581s.setOnClickListener(new ViewOnClickListenerC20838a(resource));
            if (contents instanceof Course) {
                if (((Course) contents).roletype == 1) {
                    holder.f76581s.setVisibility(0);
                } else {
                    holder.f76581s.setVisibility(0);
                }
            } else if ((contents instanceof Clazz) || C26117w.m106852d(resource.getCataid(), "100000017")) {
                holder.f76581s.setVisibility(0);
            } else {
                holder.f76581s.setVisibility(8);
            }
        }
        m82380u(holder);
    }
}
