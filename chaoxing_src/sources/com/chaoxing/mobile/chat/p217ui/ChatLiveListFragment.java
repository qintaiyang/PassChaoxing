package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatLiveInfo2;
import com.chaoxing.mobile.chat.ChatLiveList;
import com.chaoxing.mobile.common.DefaultListFragment;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatLiveListFragment extends DefaultListFragment {

    /* renamed from: o */
    public Activity f29794o;

    /* renamed from: p */
    public ChatLiveList f29795p;

    /* renamed from: q */
    public C25836a f29796q = C25836a.m105597h();

    /* renamed from: r */
    public List<ChatLiveInfo2> f29797r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatLiveListFragment$a */
    public class C8849a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ C8851c f29798a;

        public C8849a(final C8851c val$chatLiveAdapter) {
            this.f29798a = val$chatLiveAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ChatLiveInfo2 chatLiveInfo2 = (ChatLiveInfo2) this.f29798a.getItem(position);
            Intent intent = new Intent();
            intent.putExtra("chatLiveInfo", chatLiveInfo2);
            ChatLiveListFragment.this.f29794o.setResult(-1, intent);
            ChatLiveListFragment.this.f29794o.finish();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatLiveListFragment$b */
    public class C8850b extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ boolean f29800a;

        /* renamed from: b */
        public final /* synthetic */ String f29801b;

        public C8850b(final boolean val$isLocalExit1, final String val$localImgPath) {
            this.f29800a = val$isLocalExit1;
            this.f29801b = val$localImgPath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage == null || this.f29800a) {
                return;
            }
            C26119y.m106935m0(loadedImage, this.f29801b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatLiveListFragment$c */
    public class C8851c extends BaseAdapter {

        /* renamed from: a */
        public List<ChatLiveInfo2> f29803a;

        public C8851c(List<ChatLiveInfo2> mliveList) {
            new ArrayList();
            this.f29803a = mliveList;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<ChatLiveInfo2> list = this.f29803a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            List<ChatLiveInfo2> list = this.f29803a;
            if (list == null) {
                return null;
            }
            return list.get(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate;
            C8852d c8852d;
            if (convertView == null) {
                c8852d = ChatLiveListFragment.this.new C8852d();
                viewInflate = LayoutInflater.from(ChatLiveListFragment.this.f29794o).inflate(C8207R.layout.chatlivelist_item, (ViewGroup) null);
                c8852d.f29805a = (ImageView) viewInflate.findViewById(C8207R.id.ivAvatar);
                c8852d.f29806b = (TextView) viewInflate.findViewById(C8207R.id.tvName);
                c8852d.f29807c = (ImageView) viewInflate.findViewById(C8207R.id.ivPlay);
                c8852d.f29808d = (TextView) viewInflate.findViewById(C8207R.id.tvTitle);
                viewInflate.setTag(c8852d);
            } else {
                viewInflate = convertView;
                c8852d = (C8852d) convertView.getTag();
            }
            ChatLiveInfo2 chatLiveInfo2 = this.f29803a.get(position);
            ChatLiveListFragment.this.m34609p9(c8852d.f29805a, chatLiveInfo2.getIconUrl());
            c8852d.f29806b.setText(chatLiveInfo2.getUserName());
            c8852d.f29808d.setText(chatLiveInfo2.getViewerName());
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatLiveListFragment$d */
    public class C8852d {

        /* renamed from: a */
        public ImageView f29805a;

        /* renamed from: b */
        public TextView f29806b;

        /* renamed from: c */
        public ImageView f29807c;

        /* renamed from: d */
        public TextView f29808d;

        public C8852d() {
        }
    }

    /* renamed from: p9 */
    public final void m34609p9(final ImageView ivImage, String url) {
        boolean z11;
        ivImage.setImageResource(C25727R.drawable.ic_group_head_item);
        if (C26117w.m106865q(url)) {
            return;
        }
        String strM4697f = C3030c.m4697f(url);
        File file = new File(strM4697f);
        if (file.exists()) {
            url = Uri.fromFile(file).toString();
            z11 = true;
        } else {
            z11 = false;
        }
        this.f29796q.m105600d(url, ivImage, null, new C8850b(z11, strM4697f), null);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f36736e.f36801f.setVisibility(8);
        this.f36736e.f36800e.setVisibility(8);
        this.f36738g.setVisibility(8);
        this.f36739h.setVisibility(8);
        this.f29795p = (ChatLiveList) this.f29794o.getIntent().getParcelableExtra("chatLiveList");
        this.f36736e.f36798c.setText(this.f29794o.getIntent().getStringExtra("title"));
        ChatLiveList chatLiveList = this.f29795p;
        if (chatLiveList != null) {
            ArrayList<ChatLiveInfo2> liveList = chatLiveList.getLiveList();
            this.f29797r = liveList;
            if (liveList != null) {
                C8851c c8851c = new C8851c(this.f29797r);
                this.f36737f.setAdapter((BaseAdapter) c8851c);
                this.f36740i.setVisibility(8);
                this.f36737f.setOnItemClickListener(new C8849a(c8851c));
            }
        }
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f29794o = activity;
    }
}
