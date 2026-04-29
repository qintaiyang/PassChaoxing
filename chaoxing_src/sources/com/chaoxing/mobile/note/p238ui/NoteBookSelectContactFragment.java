package com.chaoxing.mobile.note.p238ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.notify.p239ui.SelReceiverActivity;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import hk.C33665n;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteBookSelectContactFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: w */
    public static final int f64311w = 9814;

    /* renamed from: x */
    public static final int f64312x = 9815;

    /* renamed from: y */
    public static final int f64313y = 9816;

    /* renamed from: e */
    public Button f64314e;

    /* renamed from: f */
    public TextView f64315f;

    /* renamed from: g */
    public Button f64316g;

    /* renamed from: h */
    public View f64317h;

    /* renamed from: i */
    public View f64318i;

    /* renamed from: j */
    public Activity f64319j;

    /* renamed from: k */
    public View f64320k;

    /* renamed from: l */
    public String f64321l;

    /* renamed from: p */
    public View f64325p;

    /* renamed from: q */
    public View f64326q;

    /* renamed from: r */
    public View f64327r;

    /* renamed from: s */
    public TextView f64328s;

    /* renamed from: t */
    public TextView f64329t;

    /* renamed from: u */
    public TextView f64330u;

    /* renamed from: m */
    public ArrayList<ContactPersonInfo> f64322m = null;

    /* renamed from: n */
    public ArrayList<Group> f64323n = null;

    /* renamed from: o */
    public ArrayList<ContactsDepartmentInfo> f64324o = null;

    /* renamed from: v */
    public SelPersonInfo f64331v = new SelPersonInfo();

    private void initView(View view) {
        this.f64314e = (Button) view.findViewById(C8207R.id.btnRight);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f64315f = textView;
        textView.setText(C8207R.string.pcenter_notes_share);
        this.f64315f.setVisibility(0);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f64316g = button;
        button.setVisibility(0);
        this.f64317h = view.findViewById(C8207R.id.rlpersonGroup);
        this.f64318i = view.findViewById(C8207R.id.rlGroup);
        this.f64320k = view.findViewById(C8207R.id.rlPerson);
        this.f64325p = view.findViewById(C8207R.id.line);
        this.f64326q = view.findViewById(C8207R.id.line1);
        this.f64327r = view.findViewById(C8207R.id.line2);
        this.f64328s = (TextView) view.findViewById(C8207R.id.tv_personGroup);
        this.f64329t = (TextView) view.findViewById(C8207R.id.tv_group);
        this.f64330u = (TextView) view.findViewById(C8207R.id.tv_person);
        this.f64318i.setOnClickListener(this);
        this.f64320k.setOnClickListener(this);
        this.f64316g.setOnClickListener(this);
        this.f64317h.setVisibility(8);
        this.f64325p.setVisibility(8);
        this.f64329t.setText(C8207R.string.pcenter_notes_share_to_group);
        this.f64330u.setText(C8207R.string.pcenter_notes_share_to_person);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 9814) {
            if (resultCode == -1 && data != null) {
                this.f64319j.setResult(-1, data);
                this.f64319j.finish();
            }
        } else if (requestCode == 9816 && resultCode == -1 && data != null) {
            data.putExtra("isFromGroup", 3);
            this.f64319j.setResult(-1, data);
            this.f64319j.finish();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f64321l = arguments.getString(C17342n.f61941v, null);
            this.f64322m = arguments.getParcelableArrayList("selectedItems");
            this.f64323n = arguments.getParcelableArrayList("selectedGroupItems");
            this.f64324o = arguments.getParcelableArrayList("selectedDeptItems");
            ArrayList<ContactPersonInfo> arrayList = this.f64322m;
            if (arrayList != null) {
                this.f64331v.addPersonList(arrayList);
            }
            if (this.f64324o != null) {
                this.f64331v.addGroupList(this.f64323n);
            }
            ArrayList<ContactsDepartmentInfo> arrayList2 = this.f64324o;
            if (arrayList2 != null) {
                this.f64331v.addDepartmentInfoList(arrayList2, false);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f64319j = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            this.f64319j.setResult(0);
            this.f64319j.finish();
        } else if (id2 == C8207R.id.rlGroup) {
            Bundle bundle = new Bundle();
            bundle.putInt(C10883e.f36843a, C10883e.f36851e);
            bundle.putBoolean("onlyChoiceGroup", true);
            bundle.putParcelable(C33665n.f128666z, this.f64331v);
            Intent intent = new Intent(this.f64319j, (Class<?>) SelReceiverActivity.class);
            intent.putExtras(bundle);
            startActivityForResult(intent, 9814);
        } else if (id2 == C8207R.id.rlPerson) {
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable(C33665n.f128666z, this.f64331v);
            bundle2.putString(C17342n.f61941v, this.f64321l);
            bundle2.putBoolean("onlyChoicePerson", true);
            bundle2.putInt(C10883e.f36843a, C10883e.f36851e);
            Intent intent2 = new Intent(this.f64319j, (Class<?>) SelReceiverActivity.class);
            intent2.putExtras(bundle2);
            startActivityForResult(intent2, 9816);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.notebook_select_contact_fragment, (ViewGroup) null);
        initView(viewInflate);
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
}
