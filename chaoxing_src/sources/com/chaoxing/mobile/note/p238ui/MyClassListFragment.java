package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.MicroCourse;
import com.chaoxing.mobile.common.DataListLoaderFragment2;
import com.chaoxing.mobile.note.widget.MyClassListItem;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyClassListFragment extends DataListLoaderFragment2 implements View.OnClickListener {

    /* renamed from: A */
    public static int f64182A = 256;

    /* renamed from: x */
    public boolean f64183x;

    /* renamed from: y */
    public ArrayList<MicroCourse> f64184y = new ArrayList<>();

    /* renamed from: z */
    public ArrayList<MicroCourse> f64185z = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MyClassListFragment$a */
    public class ViewOnClickListenerC17863a implements View.OnClickListener {
        public ViewOnClickListenerC17863a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(MyClassListFragment.this.f36727s, (Class<?>) MyClassListSearchActivity.class);
            intent.putExtra("choiceModel", MyClassListFragment.this.f64183x);
            intent.putParcelableArrayListExtra("mSelectedFixedItemList", MyClassListFragment.this.f64185z);
            intent.putParcelableArrayListExtra("selectedItems", MyClassListFragment.this.f64184y);
            intent.putExtra("selCount", MyClassListFragment.this.f64184y.size());
            MyClassListFragment.this.startActivityForResult(intent, MyClassListFragment.f64182A);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MyClassListFragment$b */
    public class C17864b implements AdapterView.OnItemClickListener {
        public C17864b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            MicroCourse microCourse = (MicroCourse) MyClassListFragment.this.f36719k.getItemAtPosition(position);
            if (MyClassListFragment.this.f64183x && MyClassListFragment.this.f64185z != null && MyClassListFragment.this.f64185z.size() > 0) {
                for (int i11 = 0; i11 < MyClassListFragment.this.f64185z.size(); i11++) {
                    if (C26117w.m106852d(((MicroCourse) MyClassListFragment.this.f64185z.get(i11)).getUrl(), microCourse.getUrl())) {
                        NBSActionInstrumentation.onItemClickExit();
                        return;
                    }
                }
            }
            MyClassListFragment.this.m69879J9(microCourse, (MyClassListItem) view);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* renamed from: J9 */
    public final void m69879J9(MicroCourse microCourse, MyClassListItem itemView) {
        if (!this.f64183x) {
            if (microCourse == null) {
                return;
            }
            m69880K9(microCourse);
            return;
        }
        if (itemView.f68453c.isChecked()) {
            int i11 = 0;
            itemView.f68453c.setChecked(false);
            while (true) {
                if (i11 >= this.f64184y.size()) {
                    break;
                }
                if (C26117w.m106852d(microCourse.getUrl(), this.f64184y.get(i11).getUrl())) {
                    this.f64184y.remove(i11);
                    break;
                }
                i11++;
            }
        } else {
            itemView.f68453c.setChecked(true);
            this.f64184y.add(microCourse);
        }
        m69881L9();
    }

    /* renamed from: K9 */
    public final void m69880K9(MicroCourse microCourse) {
        Intent intent = new Intent(this.f36727s, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("url", microCourse.getUrl());
        intent.putExtra("title", microCourse.getTitle());
        intent.putExtra("useClientTool", 1);
        this.f36727s.startActivity(intent);
    }

    /* renamed from: L9 */
    public final void m69881L9() {
        ArrayList<MicroCourse> arrayList = this.f64184y;
        if (arrayList != null) {
            int size = arrayList.size();
            if (this.f64183x) {
                mo31676j9(this.f36718j.f36801f, size);
            }
        }
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f36716h.clear();
        super.mo925N8(keyword);
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: o9 */
    public BaseAdapter mo34600o9() {
        C18505e0 c18505e0 = new C18505e0(this.f36727s, this.f36716h);
        c18505e0.m72620b(this.f64183x);
        c18505e0.m72621c(this.f64184y);
        c18505e0.m72622d(this.f64185z);
        return c18505e0;
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        this.f36718j.f36798c.setText(C8207R.string.my_microcourse);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f64183x = arguments.getBoolean("choiceModel", false);
            this.f64185z = arguments.getParcelableArrayList("mSelectedFixedItemList");
            this.f64184y = arguments.getParcelableArrayList("selectedItems");
        }
        super.onActivityCreated(savedInstanceState);
        if (this.f64183x) {
            this.f36718j.f36801f.setVisibility(0);
            this.f36718j.f36801f.setOnClickListener(this);
            m69881L9();
        } else {
            this.f36718j.f36801f.setVisibility(8);
        }
        if (this.f27010f == null) {
            this.f36718j.setVisibility(0);
            m41434l9();
            this.f36725q.setOnClickListener(new ViewOnClickListenerC17863a());
        } else {
            this.f36718j.setVisibility(8);
        }
        this.f36719k.setOnItemClickListener(new C17864b());
        this.f36722n.setTipText("暂无速课");
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: p9 */
    public Class mo34601p9() {
        return MicroCourse.class;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        Intent intent = new Intent();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator<MicroCourse> it = this.f64184y.iterator();
        while (it.hasNext()) {
            MicroCourse next = it.next();
            Attachment attachment = new Attachment();
            attachment.setAtt_micro_course(next);
            attachment.setAttachmentType(41);
            arrayList.add(attachment);
        }
        intent.putParcelableArrayListExtra("attachmentList", arrayList);
        this.f36727s.setResult(-1, intent);
        this.f36727s.finish();
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: t9 */
    public String mo34603t9(String lastId, int pageSize) {
        return C21883s.m86836Q5(this.f36727s, lastId, 20, this.f27011g);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == f64182A && resultCode == -1 && data != null) {
            this.f36727s.setResult(-1, data);
            this.f36727s.finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f36718j.f36801f) {
            Intent intent = new Intent();
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            Iterator<MicroCourse> it = this.f64184y.iterator();
            while (it.hasNext()) {
                MicroCourse next = it.next();
                Attachment attachment = new Attachment();
                attachment.setAtt_micro_course(next);
                attachment.setAttachmentType(41);
                arrayList.add(attachment);
            }
            intent.putParcelableArrayListExtra("attachmentList", arrayList);
            this.f36727s.setResult(-1, intent);
            this.f36727s.finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
