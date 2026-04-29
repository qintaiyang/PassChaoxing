package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.p230ui.TopicDeleteCauseAdapter;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicDeleteCauseFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: F */
    public static final int f54412F = 4065;

    /* renamed from: G */
    public static final int f54413G = 28931;

    /* renamed from: A */
    public int f54414A;

    /* renamed from: B */
    public boolean f54415B;

    /* renamed from: C */
    public InputMethodManager f54416C;

    /* renamed from: e */
    public Activity f54419e;

    /* renamed from: f */
    public SwipeRecyclerView f54420f;

    /* renamed from: g */
    public View f54421g;

    /* renamed from: h */
    public TextView f54422h;

    /* renamed from: i */
    public Button f54423i;

    /* renamed from: j */
    public Button f54424j;

    /* renamed from: k */
    public Button f54425k;

    /* renamed from: l */
    public Button f54426l;

    /* renamed from: m */
    public Button f54427m;

    /* renamed from: n */
    public TopicDetailViewModel f54428n;

    /* renamed from: p */
    public TopicDeleteCauseAdapter f54430p;

    /* renamed from: q */
    public boolean f54431q;

    /* renamed from: r */
    public int f54432r;

    /* renamed from: s */
    public Group f54433s;

    /* renamed from: u */
    public List<TopicTagsInfo> f54435u;

    /* renamed from: w */
    public View f54437w;

    /* renamed from: x */
    public CheckBox f54438x;

    /* renamed from: y */
    public ImageView f54439y;

    /* renamed from: z */
    public EditText f54440z;

    /* renamed from: o */
    public List<TopicTagsInfo> f54429o = new ArrayList();

    /* renamed from: t */
    public List<TopicTagsInfo> f54434t = new ArrayList();

    /* renamed from: v */
    public Handler f54436v = new Handler();

    /* renamed from: D */
    public TopicDeleteCauseAdapter.InterfaceC15526h f54417D = new C15537j();

    /* renamed from: E */
    public TopicDeleteCauseAdapter.InterfaceC15527i f54418E = new C15528a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseFragment$a */
    public class C15528a implements TopicDeleteCauseAdapter.InterfaceC15527i {
        public C15528a() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicDeleteCauseAdapter.InterfaceC15527i
        /* renamed from: a */
        public void mo60013a(boolean selected, TopicTagsInfo resource) {
            if (!selected) {
                Iterator it = TopicDeleteCauseFragment.this.f54434t.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (C26117w.m106852d(((TopicTagsInfo) it.next()).getUuid() + "", resource.getUuid() + "")) {
                        it.remove();
                        break;
                    }
                }
            } else {
                TopicDeleteCauseFragment.this.f54434t.add(resource);
            }
            TopicDeleteCauseFragment.this.m60028U9();
            TopicDeleteCauseFragment.this.m60027T9();
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicDeleteCauseAdapter.InterfaceC15527i
        /* renamed from: b */
        public boolean mo60014b(TopicTagsInfo resource) {
            Iterator it = TopicDeleteCauseFragment.this.f54434t.iterator();
            while (it.hasNext()) {
                if (C26117w.m106852d(((TopicTagsInfo) it.next()).getUuid() + "", resource.getUuid() + "")) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseFragment$b */
    public class RunnableC15529b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15529b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicDeleteCauseFragment.this.m60051J9();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseFragment$c */
    public class C15530c implements CompoundButton.OnCheckedChangeListener {
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                if (TextUtils.isEmpty(TopicDeleteCauseFragment.this.f54440z.getText().toString().trim()) && TopicDeleteCauseFragment.this.f54434t.isEmpty()) {
                    TopicDeleteCauseFragment.this.m60052O9(false);
                } else {
                    TopicDeleteCauseFragment.this.m60052O9(true);
                }
            } else if (TopicDeleteCauseFragment.this.f54434t.isEmpty() && TextUtils.isEmpty(TopicDeleteCauseFragment.this.f54440z.getText().toString().trim())) {
                TopicDeleteCauseFragment.this.m60052O9(false);
            } else {
                TopicDeleteCauseFragment.this.m60052O9(true);
            }
            TopicDeleteCauseFragment.this.f54415B = isChecked;
        }

        public C15530c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseFragment$d */
    public class C15531d implements TextWatcher {
        public C15531d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (!TextUtils.isEmpty(s11.toString().trim())) {
                TopicDeleteCauseFragment.this.m60052O9(true);
            } else if (TopicDeleteCauseFragment.this.f54434t.isEmpty()) {
                TopicDeleteCauseFragment.this.m60052O9(false);
            } else {
                TopicDeleteCauseFragment.this.m60052O9(true);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseFragment$e */
    public class C15532e implements Observer<TDataListNew<TopicTagsInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseFragment$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicDeleteCauseFragment.this.m60026S9();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15532e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataListNew<TopicTagsInfo> pStringTData) {
            TopicDeleteCauseFragment.this.f54421g.setVisibility(8);
            if (pStringTData.getResult() != 1) {
                if (TextUtils.isEmpty(pStringTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(TopicDeleteCauseFragment.this.f54419e, pStringTData.getErrorMsg()).m23623s();
                return;
            }
            if (pStringTData.getData() != null) {
                TopicDeleteCauseFragment.this.f54435u = pStringTData.getData();
                TopicDeleteCauseFragment.this.f54429o.clear();
                if (TopicDeleteCauseFragment.this.f54435u == null || TopicDeleteCauseFragment.this.f54435u.isEmpty()) {
                    TopicDeleteCauseFragment.this.f54426l.setTextColor(-5000269);
                    TopicDeleteCauseFragment.this.f54426l.setClickable(false);
                } else {
                    TopicDeleteCauseFragment.this.f54429o.addAll(TopicDeleteCauseFragment.this.f54435u);
                    TopicDeleteCauseFragment.this.f54426l.setTextColor(-16737793);
                    TopicDeleteCauseFragment.this.f54426l.setClickable(true);
                }
                if (TopicDeleteCauseFragment.this.f54430p != null) {
                    TopicDeleteCauseFragment.this.f54430p.notifyDataSetChanged();
                }
                TopicDeleteCauseFragment.this.f54436v.postDelayed(new a(), 100L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseFragment$f */
    public class C15533f implements Observer<TData<TopicTagsInfo>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f54445a;

        /* renamed from: b */
        public final /* synthetic */ String f54446b;

        public C15533f(final boolean val$isDeleteTopic, final String val$reasonName) {
            this.f54445a = val$isDeleteTopic;
            this.f54446b = val$reasonName;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicTagsInfo> pStringTData) {
            TopicTagsInfo data;
            TopicDeleteCauseFragment.this.f54421g.setVisibility(8);
            TopicDeleteCauseFragment.this.m60051J9();
            if (pStringTData.getResult() != 1) {
                if (TextUtils.isEmpty(pStringTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(TopicDeleteCauseFragment.this.f54419e, pStringTData.getErrorMsg()).m23623s();
                return;
            }
            if (pStringTData.getData() != null && (data = pStringTData.getData()) != null) {
                TopicDeleteCauseFragment.this.f54429o.add(data);
            }
            if (TopicDeleteCauseFragment.this.f54429o != null && !TopicDeleteCauseFragment.this.f54429o.isEmpty()) {
                TopicDeleteCauseFragment.this.f54426l.setTextColor(-16737793);
                TopicDeleteCauseFragment.this.f54426l.setClickable(true);
            }
            TopicDeleteCauseFragment.this.f54440z.setText("");
            if (TopicDeleteCauseFragment.this.f54430p != null) {
                TopicDeleteCauseFragment.this.f54430p.notifyDataSetChanged();
            }
            if (!TextUtils.isEmpty(pStringTData.getMsg())) {
                C6518a.m23606k(TopicDeleteCauseFragment.this.f54419e, pStringTData.getMsg()).m23623s();
            }
            if (this.f54445a && TopicDeleteCauseFragment.this.f54415B) {
                StringBuffer stringBuffer = new StringBuffer();
                if (TopicDeleteCauseFragment.this.f54434t != null && !TopicDeleteCauseFragment.this.f54434t.isEmpty()) {
                    for (int i11 = 0; i11 < TopicDeleteCauseFragment.this.f54434t.size(); i11++) {
                        stringBuffer.append(((TopicTagsInfo) TopicDeleteCauseFragment.this.f54434t.get(i11)).getName() + ",");
                    }
                    if (!TextUtils.isEmpty(stringBuffer.toString()) && stringBuffer.substring(stringBuffer.length() - 1, stringBuffer.length()).equals(",")) {
                        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                    }
                }
                String str = TextUtils.isEmpty(stringBuffer.toString()) ? this.f54446b : stringBuffer.toString() + "," + this.f54446b;
                Intent intent = new Intent();
                intent.putExtra("reasonName", str);
                TopicDeleteCauseFragment.this.f54419e.setResult(-1, intent);
                TopicDeleteCauseFragment.this.f54419e.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseFragment$g */
    public class DialogInterfaceOnClickListenerC15534g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f54448a;

        public DialogInterfaceOnClickListenerC15534g(final CustomerDialog val$cd) {
            this.f54448a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f54448a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseFragment$h */
    public class DialogInterfaceOnClickListenerC15535h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f54450a;

        public DialogInterfaceOnClickListenerC15535h(final String val$uuids) {
            this.f54450a = val$uuids;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicDeleteCauseFragment.this.m60019H9(this.f54450a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseFragment$i */
    public class C15536i implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f54452a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseFragment$i$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicDeleteCauseFragment.this.m60026S9();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15536i(final String val$uuids) {
            this.f54452a = val$uuids;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> pStringTData) {
            TopicDeleteCauseFragment.this.f54421g.setVisibility(8);
            if (pStringTData.getResult() != 1) {
                if (TextUtils.isEmpty(pStringTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(TopicDeleteCauseFragment.this.f54419e, pStringTData.getErrorMsg()).m23623s();
                return;
            }
            if (TopicDeleteCauseFragment.this.f54429o != null && !TopicDeleteCauseFragment.this.f54429o.isEmpty()) {
                for (int size = TopicDeleteCauseFragment.this.f54429o.size() - 1; size >= 0; size--) {
                    TopicTagsInfo topicTagsInfo = (TopicTagsInfo) TopicDeleteCauseFragment.this.f54429o.get(size);
                    if (!TopicDeleteCauseFragment.this.f54434t.isEmpty()) {
                        for (int i11 = 0; i11 < TopicDeleteCauseFragment.this.f54434t.size(); i11++) {
                            if (TextUtils.equals(((TopicTagsInfo) TopicDeleteCauseFragment.this.f54434t.get(i11)).getUuid(), topicTagsInfo.getUuid())) {
                                TopicDeleteCauseFragment.this.f54429o.remove(topicTagsInfo);
                            }
                        }
                    } else if (TextUtils.equals(this.f54452a, topicTagsInfo.getUuid())) {
                        TopicDeleteCauseFragment.this.f54429o.remove(topicTagsInfo);
                    }
                }
            }
            if (TopicDeleteCauseFragment.this.f54430p != null) {
                TopicDeleteCauseFragment.this.f54430p.notifyDataSetChanged();
            }
            C6518a.m23606k(TopicDeleteCauseFragment.this.f54419e, pStringTData.getMsg()).m23623s();
            TopicDeleteCauseFragment.this.m60027T9();
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("listLabelArray", (ArrayList) TopicDeleteCauseFragment.this.f54429o);
            TopicDeleteCauseFragment.this.getActivity().setResult(-1, intent);
            if (TopicDeleteCauseFragment.this.f54431q && TopicDeleteCauseFragment.this.f54429o.isEmpty()) {
                TopicDeleteCauseFragment.this.getActivity().finish();
            }
            TopicDeleteCauseFragment.this.f54436v.postDelayed(new a(), 100L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicDeleteCauseFragment$j */
    public class C15537j implements TopicDeleteCauseAdapter.InterfaceC15526h {
        @Override // com.chaoxing.mobile.group.p230ui.TopicDeleteCauseAdapter.InterfaceC15526h
        /* renamed from: b */
        public void mo60007b(TopicFolderListItem itemView, TopicTagsInfo folder) {
            itemView.m60119g(true);
            if (folder == null) {
                return;
            }
            TopicDeleteCauseFragment.this.m60024Q9(folder.getUuid());
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicDeleteCauseAdapter.InterfaceC15526h
        /* renamed from: c */
        public boolean mo60008c(TopicTagsInfo item) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicDeleteCauseAdapter.InterfaceC15526h
        /* renamed from: e */
        public void mo60010e(TopicFolderListItem itemView, TopicTagsInfo folder) {
            itemView.m60119g(true);
            TopicDeleteCauseFragment.this.m60048F9(folder);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicDeleteCauseAdapter.InterfaceC15526h
        /* renamed from: f */
        public boolean mo60011f(TopicTagsInfo item) {
            return false;
        }

        public C15537j() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicDeleteCauseAdapter.InterfaceC15526h
        /* renamed from: a */
        public void mo60006a(TopicTagsInfo item, View pView) {
            TopicDeleteCauseFragment.this.m60050I9(item);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicDeleteCauseAdapter.InterfaceC15526h
        /* renamed from: d */
        public void mo60009d(TopicFolderListItem itemView, TopicTagsInfo folder) {
            TopicDeleteCauseFragment.this.m60025R9();
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicDeleteCauseAdapter.InterfaceC15526h
        /* renamed from: g */
        public void mo60012g(TopicTagsInfo folder, boolean checked) {
        }
    }

    /* renamed from: O9 */
    public final void m60052O9(boolean isShow) {
        if (isShow) {
            Button button = this.f54425k;
            if (button != null) {
                button.setTextColor(-1);
                this.f54425k.setClickable(true);
                this.f54425k.setBackground(getResources().getDrawable(C8207R.drawable.bg_btn_cause_group));
                return;
            }
            return;
        }
        Button button2 = this.f54425k;
        if (button2 != null) {
            button2.setTextColor(-1);
            this.f54425k.setBackground(getResources().getDrawable(C8207R.drawable.bg_btn_cause_unclickable_group));
            this.f54425k.setClickable(false);
        }
    }

    /* renamed from: L9 */
    private void m60021L9(List<TopicTagsInfo> pTagInfoList) {
        if (pTagInfoList == null || pTagInfoList.isEmpty()) {
            return;
        }
        this.f54429o.addAll(pTagInfoList);
        this.f54430p.notifyDataSetChanged();
    }

    /* renamed from: M9 */
    private void m60022M9() {
        this.f54438x.setOnCheckedChangeListener(new C15530c());
        this.f54440z.addTextChangedListener(new C15531d());
    }

    /* renamed from: N9 */
    private boolean m60023N9() {
        List<TopicTagsInfo> list = this.f54429o;
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (TopicTagsInfo topicTagsInfo : this.f54429o) {
            for (TopicTagsInfo topicTagsInfo2 : this.f54434t) {
                if (C26117w.m106852d(topicTagsInfo.getUuid() + "", topicTagsInfo2.getUuid() + "")) {
                    if (C26117w.m106852d(topicTagsInfo.getUuid() + "", topicTagsInfo2.getUuid() + "")) {
                        break;
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m60024Q9(String uuids) {
        CustomerDialog customerDialog = new CustomerDialog(this.f54419e);
        customerDialog.m24883z(C8207R.string.comment__delete_message3);
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC15534g(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC15535h(uuids));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m60025R9() {
        Bundle bundle = new Bundle();
        bundle.putInt("editType", 1);
        bundle.putBoolean("choiceModel", true);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f54433s);
        bundle.putParcelableArrayList("listTopicTag", (ArrayList) this.f54429o);
        C8107h.m31048c(this.f54419e, TopicDeleteCauseFragment.class, bundle, 4065);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m60027T9() {
        if (this.f54431q) {
            if (this.f54434t.isEmpty()) {
                this.f54427m.setTextColor(Color.parseColor(WheelView.f45511y));
                this.f54427m.setBackgroundColor(0);
            } else {
                this.f54427m.setTextColor(-1);
                this.f54427m.setBackgroundColor(Color.parseColor("#FF3B30"));
            }
            if (this.f54414A == 1) {
                this.f54427m.setVisibility(0);
            } else {
                this.f54427m.setVisibility(8);
            }
        } else {
            this.f54427m.setVisibility(8);
        }
        if (this.f54434t.isEmpty()) {
            m60052O9(false);
        } else {
            m60052O9(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m60028U9() {
        if (!this.f54431q || this.f54414A != 1) {
            this.f54424j.setVisibility(8);
            return;
        }
        if (m60023N9()) {
            this.f54424j.setText(C8207R.string.grouplist_CancelAll);
        } else {
            this.f54424j.setText(C8207R.string.grouplist_SelectAll);
        }
        this.f54424j.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f54424j.setVisibility(0);
    }

    /* renamed from: V9 */
    private void m60029V9() {
        if (this.f54429o == null) {
            return;
        }
        if (m60023N9()) {
            this.f54434t.clear();
        } else {
            this.f54434t.clear();
            this.f54434t.addAll(this.f54429o);
        }
        this.f54430p.notifyDataSetChanged();
        m60028U9();
        m60027T9();
    }

    private void initView(View pView) {
        TextView textView = (TextView) pView.findViewById(C8207R.id.tvTitle);
        this.f54422h = textView;
        if (!this.f54431q) {
            textView.setText(C8207R.string.pcenter_groupsetting_delete_cause_start);
        } else if (this.f54414A == 1) {
            textView.setText(C8207R.string.menu_group_list_edit);
        } else {
            textView.setText(C8207R.string.topic_deleteCause);
        }
        Button button = (Button) pView.findViewById(C8207R.id.btnLeft);
        this.f54423i = button;
        button.setOnClickListener(this);
        Button button2 = (Button) pView.findViewById(C8207R.id.btnLeft2);
        this.f54424j = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) pView.findViewById(C8207R.id.btnRight2);
        this.f54426l = button3;
        button3.setText(C8207R.string.topiclist_code_Edit);
        this.f54426l.setTextColor(-5000269);
        this.f54426l.setOnClickListener(this);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) pView.findViewById(C8207R.id.lvTopic);
        this.f54420f = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this.f54419e));
        View viewFindViewById = pView.findViewById(C8207R.id.pbWait);
        this.f54421g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        Button button4 = (Button) pView.findViewById(C8207R.id.btn_delete);
        this.f54427m = button4;
        button4.setOnClickListener(this);
        TopicDeleteCauseAdapter topicDeleteCauseAdapter = new TopicDeleteCauseAdapter(this.f54419e, this.f54429o);
        this.f54430p = topicDeleteCauseAdapter;
        topicDeleteCauseAdapter.m60001u(this.f54431q);
        if (this.f54431q) {
            this.f54430p.m60004x(this.f54418E);
        }
        this.f54430p.m60003w(this.f54417D);
        this.f54420f.setAdapter(this.f54430p);
        this.f54438x = (CheckBox) this.f54437w.findViewById(C8207R.id.cb_selector);
        this.f54439y = (ImageView) this.f54437w.findViewById(C8207R.id.iv_addimage);
        this.f54440z = (EditText) this.f54437w.findViewById(C8207R.id.et_title);
        Button button5 = (Button) this.f54437w.findViewById(C8207R.id.bn_ok_submit);
        this.f54425k = button5;
        button5.setOnClickListener(this);
        this.f54440z.postDelayed(new RunnableC15529b(), 40L);
        if (this.f54431q) {
            this.f54438x.setVisibility(0);
            this.f54439y.setVisibility(8);
            this.f54440z.setHint(C8207R.string.topic_inputDeleteCause);
            this.f54426l.setVisibility(8);
        } else {
            this.f54438x.setVisibility(8);
            this.f54439y.setVisibility(0);
            this.f54440z.setHint(C8207R.string.topic_addDeleteCause);
            this.f54426l.setVisibility(0);
        }
        if (this.f54414A != 1) {
            this.f54420f.m131409b(this.f54437w);
        }
        if (this.f54431q && this.f54414A == 1) {
            this.f54425k.setVisibility(8);
        } else {
            this.f54425k.setVisibility(0);
        }
        m60028U9();
        m60027T9();
        m60022M9();
    }

    /* renamed from: E9 */
    public final void m60047E9(String reasonName, boolean isDeleteTopic) {
        if (this.f54433s == null) {
            return;
        }
        this.f54421g.setVisibility(0);
        HashMap map = new HashMap();
        map.put("bbsid", this.f54433s.getBbsid());
        map.put("name", reasonName + "");
        this.f54428n.m61660f(map, this.f54433s.getBbsid()).observe(this, new C15533f(isDeleteTopic, reasonName));
    }

    /* renamed from: F9 */
    public void m60048F9(TopicTagsInfo folder) {
        Intent intent = new Intent(this.f54419e, (Class<?>) BuildNewTagActivity.class);
        intent.putExtra("folder", folder);
        intent.putExtra("bbsid", this.f54433s.getBbsid());
        intent.putExtra("deleteCause", 1);
        startActivityForResult(intent, 28931);
    }

    /* renamed from: G9 */
    public final void m60049G9() {
        String strTrim = this.f54440z.getText().toString().trim();
        if (!TextUtils.isEmpty(strTrim)) {
            m60047E9(strTrim, true);
            return;
        }
        List<TopicTagsInfo> list = this.f54434t;
        String strSubstring = "";
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < this.f54434t.size(); i11++) {
                strSubstring = strSubstring + this.f54434t.get(i11).getName() + ",";
            }
            if (!TextUtils.isEmpty(strSubstring)) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            }
        }
        Intent intent = new Intent();
        intent.putExtra("reasonName", strSubstring);
        this.f54419e.setResult(-1, intent);
        this.f54419e.finish();
    }

    /* renamed from: I9 */
    public final void m60050I9(TopicTagsInfo pItem) {
        if (this.f54431q) {
            return;
        }
        m60048F9(pItem);
    }

    /* renamed from: J9 */
    public void m60051J9() {
        this.f54416C.hideSoftInputFromWindow(this.f54440z.getWindowToken(), 0);
    }

    /* renamed from: P9 */
    public final void m60053P9() {
        if (this.f54433s == null) {
            return;
        }
        this.f54421g.setVisibility(0);
        HashMap map = new HashMap();
        map.put("bbsid", this.f54433s.getBbsid());
        this.f54428n.m61633D(map, this.f54433s.getBbsid()).observe(this, new C15532e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public void m60019H9(String uuids) {
        if (TextUtils.isEmpty(uuids)) {
            return;
        }
        this.f54421g.setVisibility(0);
        HashMap map = new HashMap();
        map.put("bbsid", this.f54433s.getBbsid());
        map.put("reasonUuids", uuids);
        this.f54428n.m61669o(map, this.f54433s.getBbsid()).observe(this, new C15536i(uuids));
    }

    /* renamed from: K9 */
    private void m60020K9() {
        m60053P9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            if (requestCode == 28931 || requestCode == 4065) {
                m60053P9();
                Intent intent = new Intent();
                intent.putParcelableArrayListExtra("listLabelArray", (ArrayList) this.f54429o);
                getActivity().setResult(-1, intent);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f54419e = getActivity();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            this.f54419e.onBackPressed();
        } else if (v11.getId() == C8207R.id.bn_ok_submit) {
            if (C33147g.m134601b(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m60049G9();
        } else if (v11.getId() == C8207R.id.btnRight2) {
            m60025R9();
        } else if (v11.getId() == C8207R.id.btn_delete) {
            List<TopicTagsInfo> list = this.f54434t;
            if (list != null && !list.isEmpty()) {
                String strSubstring = "";
                for (int i11 = 0; i11 < this.f54434t.size(); i11++) {
                    strSubstring = strSubstring + this.f54434t.get(i11).getUuid() + ",";
                }
                if (!TextUtils.isEmpty(strSubstring)) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                }
                m60024Q9(strSubstring);
            }
        } else if (v11.getId() == C8207R.id.btnLeft2) {
            m60029V9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topic_delete_causelist, (ViewGroup) null);
        this.f54437w = LayoutInflater.from(this.f54419e).inflate(C8207R.layout.item_sub_topic_delete_cause_e, (ViewGroup) null);
        this.f54428n = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        this.f54416C = (InputMethodManager) getActivity().getSystemService("input_method");
        Bundle arguments = getArguments();
        this.f54431q = arguments.getBoolean("choiceModel", false);
        this.f54432r = arguments.getInt("from", 0);
        this.f54433s = (Group) arguments.getParcelable(CreateTopicActivityNew.f51311b1);
        this.f54414A = arguments.getInt("editType");
        initView(viewInflate);
        if (this.f54431q) {
            m60020K9();
        } else {
            m60020K9();
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public void m60026S9() {
    }
}
