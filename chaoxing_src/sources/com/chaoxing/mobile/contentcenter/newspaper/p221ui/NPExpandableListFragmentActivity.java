package com.chaoxing.mobile.contentcenter.newspaper.p221ui;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.contentcenter.p222ui.C11485b;
import com.chaoxing.mobile.resource.ResourceCloudService;
import com.chaoxing.mobile.rss.NPAreaInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.p248ui.RssChannelContentActivity;
import com.chaoxing.mobile.widget.ExpandableListFragment;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p1161zl.C41951d;
import p626hg.C33634b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NPExpandableListFragmentActivity extends DefaultFragmentActivity {

    /* renamed from: a */
    public static final int f39110a = 0;

    /* renamed from: b */
    public static final int f39111b = 1;

    /* renamed from: c */
    public static final String f39112c = "groupPosition";

    /* renamed from: d */
    public static final String f39113d = "areaId";

    /* renamed from: e */
    public static final String f39114e = "areaName";

    /* renamed from: f */
    public static final String f39115f = "requestUrl";

    /* renamed from: g */
    public static final String f39116g = "bundle";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class NPExpandableListFragment extends ExpandableListFragment implements C11485b.e, ServiceConnection {

        /* renamed from: A */
        public static final int f39117A = 16711682;

        /* renamed from: B */
        public static final int f39118B = 16711683;

        /* renamed from: C */
        public static final String f39119C = "NPExpandableListFragment";

        /* renamed from: z */
        public static final int f39120z = 16711681;

        /* renamed from: r */
        public C11459b f39121r;

        /* renamed from: s */
        public ResourceCloudService.BinderC20952c f39122s;

        /* renamed from: t */
        public String f39123t;

        /* renamed from: u */
        public C41951d f39124u;

        /* renamed from: v */
        public int f39125v;

        /* renamed from: w */
        public ArrayList<NPAreaInfo> f39126w;

        /* renamed from: x */
        public HashMap<Integer, List<RssChannelInfo>> f39127x;

        /* renamed from: y */
        public C26058b f39128y = new C11456b();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.NPExpandableListFragmentActivity$NPExpandableListFragment$a */
        public class ViewOnClickListenerC11455a implements View.OnClickListener {
            public ViewOnClickListenerC11455a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C33960f.m137136l(NPExpandableListFragment.this.getActivity())) {
                    NPExpandableListFragment.this.m43980n9();
                } else {
                    C6518a.m23605j(NPExpandableListFragment.this.getActivity(), C25727R.string.message_no_network).m23623s();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.NPExpandableListFragmentActivity$NPExpandableListFragment$b */
        public class C11456b extends C26058b {
            public C11456b() {
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object data) {
                if (data != null) {
                    NPExpandableListFragment.this.f39126w.addAll((List) data);
                    NPExpandableListFragment.this.f39121r.notifyDataSetChanged();
                }
                if (NPExpandableListFragment.this.isVisible()) {
                    NPExpandableListFragment.this.setListShownNoAnimation(true);
                }
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityResult(int requestCode, int resultCode, Intent data) {
            if (requestCode != 0 || data == null) {
                if (requestCode != 1 || data == null) {
                    return;
                }
                ((ExpandableListView) getListView()).collapseGroup(data.getIntExtra(NPExpandableListFragmentActivity.f39112c, 0));
                return;
            }
            if (data.getBooleanExtra("isAdded", false)) {
                this.f39121r.m44010h(true);
                this.f39121r.notifyDataSetChanged();
            }
        }

        @Override // com.chaoxing.mobile.contentcenter.p222ui.C11485b.e
        /* renamed from: B0 */
        public void mo43947B0(final RssChannelInfo channelInfo, long folderId) throws Throwable {
            ResourceCloudService.BinderC20952c binderC20952c = this.f39122s;
            if (binderC20952c != null) {
                binderC20952c.m82737c(channelInfo, folderId);
            }
            C26112r.m106749c(getActivity());
        }

        @Override // com.chaoxing.mobile.contentcenter.p222ui.C11485b.e
        /* renamed from: d0 */
        public void mo43948d0(RssChannelInfo channelInfo) {
            ResourceCloudService.BinderC20952c binderC20952c = this.f39122s;
            if (binderC20952c == null || channelInfo == null) {
                return;
            }
            binderC20952c.m82740f(channelInfo);
            String strM4697f = C3030c.m4697f(channelInfo.getImgUrl());
            if (C26117w.m106867s(strM4697f)) {
                return;
            }
            File file = new File(strM4697f);
            if (file.exists()) {
                file.delete();
            }
        }

        /* renamed from: o9 */
        public final void m43981o9(int groupPosition) {
            Intent intent = new Intent(getActivity(), (Class<?>) NPCommonListFragmentActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt(NPExpandableListFragmentActivity.f39112c, groupPosition);
            bundle.putInt(NPExpandableListFragmentActivity.f39113d, this.f39126w.get(groupPosition).getAreaId());
            bundle.putString(NPExpandableListFragmentActivity.f39114e, this.f39126w.get(groupPosition).getAreaName());
            intent.putExtra(NPExpandableListFragmentActivity.f39116g, bundle);
            getActivity().startActivityForResult(intent, 1);
        }

        @Override // com.chaoxing.mobile.widget.ExpandableListFragment, android.widget.ExpandableListView.OnChildClickListener
        public boolean onChildClick(ExpandableListView parent, View v11, int groupPosition, int childPosition, long id2) {
            RssChannelInfo rssChannelInfo = (RssChannelInfo) this.f39121r.getChild(groupPosition, childPosition);
            Intent intent = new Intent(getActivity(), (Class<?>) RssChannelContentActivity.class);
            intent.putExtra("channelInfo", rssChannelInfo);
            intent.putExtra("from", "contentCenter");
            intent.putExtra("cataId", "-2");
            startActivity(intent);
            getActivity().startActivityForResult(intent, 0);
            return true;
        }

        @Override // com.chaoxing.mobile.widget.ExpandableListFragment, android.widget.ExpandableListView.OnGroupExpandListener
        public void onGroupExpand(int groupPosition) {
            int areaId = this.f39126w.get(groupPosition).getAreaId();
            m43981o9(groupPosition);
            this.f39127x.put(Integer.valueOf(areaId), new ArrayList());
            if (this.f39127x.get(Integer.valueOf(areaId)) == null) {
                C6335d.m22919d().mo22909i(f39119C, "load from web for child group:" + areaId);
            } else {
                C6335d.m22919d().mo22909i(f39119C, "load from local for child group:" + areaId);
            }
            super.onGroupExpand(groupPosition);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            this.f39122s = (ResourceCloudService.BinderC20952c) service;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n9 */
        public void m43980n9() {
            String string;
            if (getArguments() == null) {
                string = "";
            } else {
                string = getArguments().getString(NPExpandableListFragmentActivity.f39115f);
            }
            new C33634b(this.f39128y).m106456f(string);
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle savedInstanceState) {
            super.onActivityCreated(savedInstanceState);
            setEmptyText(getActivity().getString(C8207R.string.no_data));
            ArrayList<NPAreaInfo> arrayList = this.f39126w;
            if (arrayList == null) {
                this.f39126w = new ArrayList<>();
                this.f39127x = new HashMap<>();
            } else {
                arrayList.clear();
                this.f39127x.clear();
            }
            this.f39124u = C41951d.m169865o(getActivity().getApplicationContext());
            if (this.f39121r == null) {
                C11459b c11459b = new C11459b(getActivity(), this.f39126w, this.f39127x);
                this.f39121r = c11459b;
                c11459b.m44011i(this.f39124u);
                this.f39121r.m44012j(this);
                m93734k9(this.f39121r);
            }
            setListShownNoAnimation(false);
            m43980n9();
            getActivity().bindService(new Intent(getActivity(), (Class<?>) ResourceCloudService.class), this, 0);
        }

        @Override // com.chaoxing.mobile.widget.ExpandableListFragment, androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
            FrameLayout frameLayout = (FrameLayout) inflater.inflate(C8207R.layout.fragment_list_np_expandable, (ViewGroup) null);
            frameLayout.findViewById(C8207R.id.progressContainer).setId(16711682);
            frameLayout.findViewById(C8207R.id.listContainer).setId(16711683);
            ((TextView) frameLayout.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.loading_newspaper_please_wait);
            View viewFindViewById = frameLayout.findViewById(C8207R.id.empty);
            viewFindViewById.setOnClickListener(new ViewOnClickListenerC11455a());
            viewFindViewById.setId(16711681);
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return frameLayout;
        }

        @Override // androidx.fragment.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            getActivity().unbindService(this);
        }

        @Override // com.chaoxing.mobile.widget.ExpandableListFragment, android.widget.ExpandableListView.OnGroupCollapseListener
        public void onGroupCollapse(int groupPosition) {
            super.onGroupCollapse(groupPosition);
        }

        @Override // com.chaoxing.mobile.widget.ExpandableListFragment, androidx.fragment.app.Fragment
        public void onResume() {
            NBSFragmentSession.fragmentResumeBegin(this);
            super.onResume();
            NBSFragmentSession.fragmentResumeEnd(this);
        }

        @Override // com.chaoxing.mobile.widget.ExpandableListFragment, androidx.fragment.app.Fragment
        public void onStart() {
            NBSFragmentSession.fragmentStartBegin(this);
            super.onStart();
            NBSFragmentSession.fragmentStartEnd(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_fragment_container);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.beginTransaction().add(C8207R.id.fl_container, new NPExpandableListFragment()).commit();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
