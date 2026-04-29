package com.chaoxing.mobile.fanya.p229ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.model.Config;
import com.chaoxing.mobile.fanya.model.CourseWeightItem;
import com.chaoxing.mobile.fanya.model.WeightItem;
import com.chaoxing.mobile.fanya.view.C13270c;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseWeightAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f43803a;

    /* renamed from: b */
    public List<CourseWeightItem> f43804b;

    /* renamed from: c */
    public InterfaceC12790g f43805c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ITEM_TYPE {
        ITEM_FLAG_CONFIG,
        ITEM_WEIGHT_ITEM
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightAdapter$a */
    public class C12784a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ CourseWeightItem f43806a;

        public C12784a(final CourseWeightItem val$item) {
            this.f43806a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                this.f43806a.getFlagConfig().setFlag(1);
            } else {
                this.f43806a.getFlagConfig().setFlag(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightAdapter$b */
    public class ViewOnClickListenerC12785b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CourseWeightItem f43808a;

        public ViewOnClickListenerC12785b(final CourseWeightItem val$item) {
            this.f43808a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseWeightAdapter.this.f43805c != null) {
                CourseWeightAdapter.this.f43805c.mo49482b(this.f43808a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightAdapter$c */
    public class C12786c extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ CourseWeightItem f43810a;

        /* renamed from: b */
        public final /* synthetic */ Config f43811b;

        public C12786c(final CourseWeightItem val$item, final Config val$config) {
            this.f43810a = val$item;
            this.f43811b = val$config;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (CourseWeightAdapter.this.f43805c != null) {
                CourseWeightAdapter.this.f43805c.mo49483c(this.f43810a, this.f43811b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(Color.parseColor("#0099ff"));
            ds2.setUnderlineText(true);
            ds2.setTextSize(C6514d.m23595d(CourseWeightAdapter.this.f43803a, 16.0f));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightAdapter$d */
    public class C12787d extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ WeightItem f43813a;

        public C12787d(final WeightItem val$weightItem) {
            this.f43813a = val$weightItem;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (CourseWeightAdapter.this.f43805c != null) {
                CourseWeightAdapter.this.f43805c.mo49481a(this.f43813a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightAdapter$e */
    public class C12788e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f43815a;

        /* renamed from: b */
        public TextView f43816b;

        /* renamed from: c */
        public TextView f43817c;

        /* renamed from: d */
        public TextView f43818d;

        /* renamed from: e */
        public View f43819e;

        public C12788e(View view) {
            super(view);
            this.f43815a = (TextView) view.findViewById(C8207R.id.tv_title);
            this.f43816b = (TextView) view.findViewById(C8207R.id.tv_proportion);
            this.f43817c = (TextView) view.findViewById(C8207R.id.tv_subtitle);
            this.f43818d = (TextView) view.findViewById(C8207R.id.tv_footer);
            this.f43819e = view.findViewById(C8207R.id.divider_view);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightAdapter$f */
    public class C12789f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f43821a;

        /* renamed from: b */
        public SwitchButton f43822b;

        public C12789f(View view) {
            super(view);
            this.f43821a = (TextView) view.findViewById(C8207R.id.tv_flag);
            this.f43822b = (SwitchButton) view.findViewById(C8207R.id.switch_button);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseWeightAdapter$g */
    public interface InterfaceC12790g {
        /* renamed from: a */
        void mo49481a(WeightItem weightItem);

        /* renamed from: b */
        void mo49482b(CourseWeightItem item);

        /* renamed from: c */
        void mo49483c(CourseWeightItem config, Config config1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f43804b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.f43804b.get(position).getItemType() == 1 ? ITEM_TYPE.ITEM_FLAG_CONFIG.ordinal() : ITEM_TYPE.ITEM_WEIGHT_ITEM.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == ITEM_TYPE.ITEM_FLAG_CONFIG.ordinal() ? new C12789f(LayoutInflater.from(this.f43803a).inflate(C8207R.layout.item_flag_config, parent, false)) : new C12788e(LayoutInflater.from(this.f43803a).inflate(C8207R.layout.item_course_weight, parent, false));
    }

    /* renamed from: p */
    public InterfaceC12790g m49489p() {
        return this.f43805c;
    }

    /* renamed from: q */
    public final void m49490q(CourseWeightItem item, C12788e holder, int position) throws Resources.NotFoundException {
        holder.f43815a.setText(item.getWeightItem().getTitle());
        if (item.getWeightItem().getProportion() != null) {
            holder.f43816b.setText(item.getWeightItem().getProportion().getValue());
            holder.f43816b.setOnClickListener(new ViewOnClickListenerC12785b(item));
        }
        m49493t(item, holder);
        if (position == this.f43804b.size() - 1) {
            holder.f43818d.setVisibility(0);
            holder.f43819e.setVisibility(8);
        } else {
            holder.f43818d.setVisibility(8);
            holder.f43819e.setVisibility(0);
        }
    }

    /* renamed from: r */
    public final void m49491r(CourseWeightItem item, C12789f holder) {
        holder.f43821a.setText(item.getFlagConfig().getTitle());
        holder.f43822b.setChecked(item.getFlagConfig().getFlag() == 1);
        holder.f43822b.setOnCheckedChangeListener(null);
        holder.f43822b.setOnCheckedChangeListener(new C12784a(item));
    }

    /* renamed from: s */
    public void m49492s(InterfaceC12790g onItemOperationListener) {
        this.f43805c = onItemOperationListener;
    }

    /* renamed from: t */
    public final void m49493t(CourseWeightItem item, C12788e holder) throws Resources.NotFoundException {
        holder.f43817c.setText("");
        WeightItem weightItem = item.getWeightItem();
        if (weightItem.getConfig() == null || weightItem.getConfig().isEmpty()) {
            holder.f43817c.setText(weightItem.getSubtitle());
            return;
        }
        String subtitle = weightItem.getSubtitle();
        for (Config config : weightItem.getConfig()) {
            if (subtitle.contains(config.getKey())) {
                config.setIndex(subtitle.indexOf(config.getKey()));
                subtitle = subtitle.replace(config.getKey(), " " + config.getValue() + " ");
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subtitle);
        for (Config config2 : weightItem.getConfig()) {
            int index = config2.getIndex();
            spannableStringBuilder.setSpan(new C12786c(item, config2), index, ("" + config2.getValue()).length() + index + 2, 33);
        }
        if (weightItem.getShowTipIcon() == 1) {
            spannableStringBuilder.append((CharSequence) "i");
            Drawable drawable = this.f43803a.getResources().getDrawable(C8207R.drawable.ic_course_weight_tips);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            spannableStringBuilder.setSpan(new C13270c(drawable, (int) C6514d.m23592a(this.f43803a, 4.0f), 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new C12787d(weightItem), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        holder.f43817c.setText(spannableStringBuilder);
        holder.f43817c.setMovementMethod(LinkMovementMethod.getInstance());
        holder.f43817c.setHighlightColor(ContextCompat.getColor(this.f43803a, R.color.transparent));
    }

    public CourseWeightAdapter(Context mContext, List<CourseWeightItem> mList) {
        this.f43803a = mContext;
        this.f43804b = mList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        CourseWeightItem courseWeightItem = this.f43804b.get(position);
        if (holder instanceof C12789f) {
            m49491r(courseWeightItem, (C12789f) holder);
        } else if (holder instanceof C12788e) {
            m49490q(courseWeightItem, (C12788e) holder, position);
        }
    }
}
