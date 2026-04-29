package com.chaoxing.mobile.course.p225ui.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.Curriculum;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CurriculumListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<Curriculum.CustomItem> f40724a;

    /* renamed from: b */
    public InterfaceC11878h f40725b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CurriculumListAdapter$a */
    public class ViewOnClickListenerC11871a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Curriculum.CustomItem f40726a;

        public ViewOnClickListenerC11871a(final Curriculum.CustomItem val$item) {
            this.f40726a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CurriculumListAdapter.this.f40725b != null) {
                CurriculumListAdapter.this.f40725b.mo45777c(this.f40726a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CurriculumListAdapter$b */
    public class ViewOnClickListenerC11872b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Curriculum.CustomItem f40728a;

        public ViewOnClickListenerC11872b(final Curriculum.CustomItem val$item) {
            this.f40728a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CurriculumListAdapter.this.f40725b != null) {
                CurriculumListAdapter.this.f40725b.mo45776b(this.f40728a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CurriculumListAdapter$c */
    public class ViewOnClickListenerC11873c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Curriculum.CustomItem f40730a;

        public ViewOnClickListenerC11873c(final Curriculum.CustomItem val$item) {
            this.f40730a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CurriculumListAdapter.this.f40725b != null) {
                CurriculumListAdapter.this.f40725b.mo45777c(this.f40730a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CurriculumListAdapter$d */
    public class C11874d implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Curriculum.CustomItem f40732a;

        public C11874d(final Curriculum.CustomItem val$item) {
            this.f40732a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (CurriculumListAdapter.this.f40725b != null) {
                CurriculumListAdapter.this.f40725b.mo45775a(this.f40732a, isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CurriculumListAdapter$e */
    public class ViewOnClickListenerC11875e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Curriculum.CustomItem f40734a;

        public ViewOnClickListenerC11875e(final Curriculum.CustomItem val$item) {
            this.f40734a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CurriculumListAdapter.this.f40725b != null) {
                CurriculumListAdapter.this.f40725b.mo45777c(this.f40734a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CurriculumListAdapter$f */
    public class C11876f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public AppCompatTextView f40736a;

        /* renamed from: b */
        public AppCompatTextView f40737b;

        public C11876f(View view) {
            super(view);
            this.f40736a = (AppCompatTextView) view.findViewById(C8207R.id.left_tv);
            this.f40737b = (AppCompatTextView) view.findViewById(C8207R.id.left_content);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CurriculumListAdapter$g */
    public interface InterfaceC11877g {

        /* renamed from: a */
        public static final int f40739a = 0;

        /* renamed from: b */
        public static final int f40740b = 1;

        /* renamed from: c */
        public static final int f40741c = 2;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CurriculumListAdapter$h */
    public interface InterfaceC11878h {
        /* renamed from: a */
        void mo45775a(Curriculum.CustomItem item, boolean isChecked);

        /* renamed from: b */
        void mo45776b(Curriculum.CustomItem item);

        /* renamed from: c */
        void mo45777c(Curriculum.CustomItem item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CurriculumListAdapter$i */
    public class C11879i extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public AppCompatTextView f40742a;

        /* renamed from: b */
        public AppCompatTextView f40743b;

        /* renamed from: c */
        public AppCompatTextView f40744c;

        public C11879i(View view) {
            super(view);
            this.f40742a = (AppCompatTextView) view.findViewById(C8207R.id.left_tv);
            this.f40743b = (AppCompatTextView) view.findViewById(C8207R.id.left_content);
            this.f40744c = (AppCompatTextView) view.findViewById(C8207R.id.btn_right);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.CurriculumListAdapter$j */
    public class C11880j extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public AppCompatTextView f40746a;

        /* renamed from: b */
        public AppCompatTextView f40747b;

        /* renamed from: c */
        public SwitchButton f40748c;

        public C11880j(View view) {
            super(view);
            this.f40746a = (AppCompatTextView) view.findViewById(C8207R.id.left_tv);
            this.f40747b = (AppCompatTextView) view.findViewById(C8207R.id.left_content);
            this.f40748c = (SwitchButton) view.findViewById(C8207R.id.switch_btn);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == 0) {
            return new C11876f(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.curriculum_list_item_style_defalut, (ViewGroup) null));
        }
        if (viewType == 1) {
            return new C11879i(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.curriculum_list_item_style1, (ViewGroup) null));
        }
        if (viewType == 2) {
            return new C11880j(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.curriculum_list_item_style2, (ViewGroup) null));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f40724a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Curriculum.CustomItem customItem = this.f40724a.get(position);
        if (customItem.getRightContent() != null && customItem.getRightContent().getAccessory() != null) {
            if (customItem.getRightContent().getAccessory().getStyle() == 1) {
                return 1;
            }
            if (customItem.getRightContent().getAccessory().getStyle() == 2) {
                return 2;
            }
        }
        return 0;
    }

    /* renamed from: o */
    public void m45769o(InterfaceC11878h optionClickListener) {
        this.f40725b = optionClickListener;
    }

    public CurriculumListAdapter(List<Curriculum.CustomItem> list) {
        this.f40724a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Curriculum.CustomItem customItem = this.f40724a.get(position);
        if (holder instanceof C11876f) {
            m45772r((C11876f) holder, customItem);
        } else if (holder instanceof C11879i) {
            m45771q((C11879i) holder, customItem);
        } else if (holder instanceof C11880j) {
            m45770p((C11880j) holder, customItem);
        }
    }

    /* renamed from: p */
    public final void m45770p(C11880j holder, Curriculum.CustomItem item) {
        holder.f40748c.setOnCheckedChangeListener(null);
        if (item.getLeftContent() != null) {
            try {
                holder.f40746a.setText(item.getLeftContent().getLeftText());
                if (item.getLeftContent().getColor() != null) {
                    holder.f40746a.setTextColor(Color.parseColor(item.getLeftContent().getColor().toLowerCase().replace("0x", "#").trim().toUpperCase()));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (item.getRightContent() != null) {
            try {
                holder.f40747b.setText(item.getRightContent().getText());
                boolean z11 = true;
                if (item.getRightContent().getClick() == 1) {
                    holder.f40747b.setOnClickListener(new ViewOnClickListenerC11873c(item));
                }
                if (item.getRightContent().getColor() != null) {
                    holder.f40747b.setTextColor(Color.parseColor(item.getRightContent().getColor().toLowerCase().replace("0x", "#").trim().toUpperCase()));
                }
                if (item.getRightContent().getAccessory() != null) {
                    SwitchButton switchButton = holder.f40748c;
                    if (item.getRightContent().getAccessory().getOpenState() != 1) {
                        z11 = false;
                    }
                    switchButton.setChecked(z11);
                    holder.f40748c.setOnCheckedChangeListener(new C11874d(item));
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    /* renamed from: q */
    public final void m45771q(C11879i holder, Curriculum.CustomItem item) {
        if (item.getLeftContent() != null) {
            try {
                holder.f40742a.setText(item.getLeftContent().getLeftText());
                holder.f40742a.setTextColor(Color.parseColor(item.getLeftContent().getColor().toLowerCase().replace("0xff", "#").trim().toUpperCase()));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (item.getRightContent() != null) {
            try {
                holder.f40743b.setText(item.getRightContent().getText());
                if (item.getRightContent().getClick() == 1) {
                    holder.f40743b.setOnClickListener(new ViewOnClickListenerC11871a(item));
                }
                if (item.getRightContent().getColor() != null) {
                    holder.f40743b.setTextColor(Color.parseColor(item.getRightContent().getColor().toLowerCase().replace("0x", "#").trim().toUpperCase()));
                }
                if (item.getRightContent().getAccessory() != null) {
                    holder.f40744c.setText(item.getRightContent().getAccessory().getText());
                    try {
                        if (item.getRightContent().getAccessory().getColor() != null) {
                            holder.f40744c.setTextColor(Color.parseColor(item.getRightContent().getAccessory().getColor().toLowerCase().replace("0x", "#").trim().toUpperCase()));
                        }
                        if (item.getRightContent().getAccessory().getOpenState() == 1) {
                            holder.f40744c.setOnClickListener(new ViewOnClickListenerC11872b(item));
                        }
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
    }

    /* renamed from: r */
    public final void m45772r(C11876f holder, Curriculum.CustomItem item) {
        if (item.getLeftContent() != null) {
            try {
                holder.f40736a.setText(item.getLeftContent().getLeftText());
                if (item.getLeftContent().getColor() != null) {
                    holder.f40736a.setTextColor(Color.parseColor(item.getLeftContent().getColor().toLowerCase().replace("0x", "#").trim().toUpperCase()));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (item.getRightContent() != null) {
            try {
                holder.f40737b.setText(item.getRightContent().getText());
                if (item.getRightContent().getClick() == 1) {
                    holder.f40737b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
                    holder.f40737b.setOnClickListener(new ViewOnClickListenerC11875e(item));
                } else {
                    holder.f40737b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
                }
                if (item.getRightContent().getColor() != null) {
                    holder.f40737b.setTextColor(Color.parseColor(item.getRightContent().getColor().toLowerCase().replace("0x", "#").trim().toUpperCase()));
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }
}
