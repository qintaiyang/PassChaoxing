package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import bw.C3030c;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.group.widget.AtToInBlueEditText;
import com.chaoxing.mobile.group.widget.MyHorizontalScrollView;
import com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import p010a9.C0112b;
import p1063wv.C41240a;
import p1135yv.C41774a;
import p1135yv.C41775b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicBaseFragment extends DefaultFragment implements View.OnClickListener {

    /* renamed from: I */
    public static final int f53735I = 0;

    /* renamed from: J */
    public static final int f53736J = 1;

    /* renamed from: K */
    public static final int f53737K = 65313;

    /* renamed from: L */
    public static final int f53738L = 65314;

    /* renamed from: M */
    public static final int f53739M = 65315;

    /* renamed from: N */
    public static int f53740N;

    /* renamed from: A */
    public Activity f53741A;

    /* renamed from: B */
    public List<AlbumItem> f53742B;

    /* renamed from: C */
    public int f53743C = 9;

    /* renamed from: D */
    public boolean f53744D = false;

    /* renamed from: E */
    public boolean f53745E = false;

    /* renamed from: F */
    public boolean f53746F = true;

    /* renamed from: G */
    public File f53747G;

    /* renamed from: H */
    public String f53748H;

    /* renamed from: g */
    public MyHorizontalScrollView f53749g;

    /* renamed from: h */
    public View f53750h;

    /* renamed from: i */
    public TextView f53751i;

    /* renamed from: j */
    public EditText f53752j;

    /* renamed from: k */
    public AtToInBlueEditText f53753k;

    /* renamed from: l */
    public AtToInBlueEditText f53754l;

    /* renamed from: m */
    public View f53755m;

    /* renamed from: n */
    public TextView f53756n;

    /* renamed from: o */
    public RelativeLayout f53757o;

    /* renamed from: p */
    public FrameLayout f53758p;

    /* renamed from: q */
    public TextView f53759q;

    /* renamed from: r */
    public TextView f53760r;

    /* renamed from: s */
    public FrameLayout f53761s;

    /* renamed from: t */
    public TextView f53762t;

    /* renamed from: u */
    public ImageView f53763u;

    /* renamed from: v */
    public View f53764v;

    /* renamed from: w */
    public ViewAttachment f53765w;

    /* renamed from: x */
    public View f53766x;

    /* renamed from: y */
    public View f53767y;

    /* renamed from: z */
    public Animation f53768z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBaseFragment$a */
    public class C15342a implements MyHorizontalScrollView.InterfaceC15979c {
        public C15342a() {
        }

        @Override // com.chaoxing.mobile.group.widget.MyHorizontalScrollView.InterfaceC15979c
        /* renamed from: a */
        public void mo59272a(View v11, int position) {
            if (position == TopicBaseFragment.this.f53742B.size()) {
                TopicBaseFragment.this.m59269J9();
                TopicBaseFragment.this.m59266F9();
                TopicBaseFragment.this.m59255I9();
            } else {
                Intent intent = new Intent();
                intent.setClass(TopicBaseFragment.this.f53741A, AlbumGalleryActivity.class);
                intent.putExtra(C41240a.f149751n, (Serializable) TopicBaseFragment.this.f53742B);
                intent.putExtra("position", position);
                TopicBaseFragment.this.startActivityForResult(intent, 65315);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBaseFragment$b */
    public class C15343b extends AnimationAnimationListenerC23400a {
        public C15343b() {
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation arg0) {
            TopicBaseFragment.this.f53741A.finish();
            TopicBaseFragment.this.f53745E = false;
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            TopicBaseFragment.this.f53745E = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBaseFragment$c */
    public class ViewOnFocusChangeListenerC15344c implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC15344c() {
        }

        public /* synthetic */ ViewOnFocusChangeListenerC15344c(TopicBaseFragment topicBaseFragment, C15342a c15342a) {
            this();
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v11, boolean hasFocus) {
            if (hasFocus) {
                TopicBaseFragment.this.f53761s.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBaseFragment$e */
    public class C15346e implements MyHorizontalScrollView.InterfaceC15978b {

        /* renamed from: a */
        public LayoutInflater f53775a;

        /* renamed from: b */
        public C41774a f53776b;

        /* renamed from: c */
        public C25836a f53777c = C25836a.m105597h();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBaseFragment$e$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f53779a;

            public a(final int val$position) {
                this.f53779a = val$position;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                TopicBaseFragment.this.m59268H9(this.f53779a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBaseFragment$e$b */
        public class b {

            /* renamed from: a */
            public ImageView f53781a;

            /* renamed from: b */
            public ImageView f53782b;

            public b() {
            }
        }

        @Override // com.chaoxing.mobile.group.widget.MyHorizontalScrollView.InterfaceC15978b
        /* renamed from: a */
        public View mo59273a(View contentView, final int position) {
            View viewInflate;
            b bVar;
            String strM4697f;
            String mediaPath;
            if (contentView == null) {
                bVar = new b();
                viewInflate = this.f53775a.inflate(C8207R.layout.item_selimg_create, (ViewGroup) null);
                bVar.f53781a = (ImageView) viewInflate.findViewById(C8207R.id.item_grid_image);
                bVar.f53782b = (ImageView) viewInflate.findViewById(C8207R.id.item_del);
                viewInflate.setTag(bVar);
            } else {
                b bVar2 = (b) contentView.getTag();
                if (TopicBaseFragment.this.f53746F && position == 0) {
                    bVar2.f53781a.setImageBitmap(null);
                    TopicBaseFragment.this.f53746F = false;
                }
                viewInflate = contentView;
                bVar = bVar2;
            }
            if (position == TopicBaseFragment.f53740N) {
                bVar.f53781a.setImageResource(C8207R.drawable.topic_img_add);
                bVar.f53782b.setVisibility(8);
                bVar.f53781a.setBackgroundResource(0);
                if (position == TopicBaseFragment.this.f53743C) {
                    bVar.f53781a.setVisibility(8);
                }
                return viewInflate;
            }
            AlbumItem albumItem = TopicBaseFragment.this.f53742B.get(position);
            if (albumItem.isFromServer()) {
                strM4697f = C3030c.m4697f(albumItem.getMediaPath());
                if (!C26115u.m106829l(strM4697f)) {
                    if (new File(strM4697f).exists()) {
                        mediaPath = "file://" + strM4697f;
                    } else {
                        mediaPath = albumItem.getMediaPath();
                    }
                    strM4697f = mediaPath;
                }
            } else {
                String thumbPath = albumItem.getThumbPath();
                if (C26115u.m106829l(thumbPath) || !new File(thumbPath).exists()) {
                    thumbPath = albumItem.getMediaPath();
                }
                strM4697f = "file://" + thumbPath;
            }
            this.f53777c.m105599c(strM4697f, bVar.f53781a, this.f53776b);
            bVar.f53781a.setBackgroundResource(C8207R.drawable.ic_topic_image_border);
            bVar.f53782b.setVisibility(0);
            bVar.f53782b.setOnClickListener(new a(position));
            return viewInflate;
        }

        public C15346e(Context context) {
            this.f53775a = LayoutInflater.from(context);
            m59274b();
        }

        /* renamed from: b */
        public final void m59274b() {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            this.f53776b = new C41774a.b().m169025t(0).m169022q(new C41775b(30)).m169018m(false).m169019n(false).m169020o(options).m169017l();
        }

        @Override // com.chaoxing.mobile.group.widget.MyHorizontalScrollView.InterfaceC15978b
        public int getCount() {
            int i11 = TopicBaseFragment.f53740N;
            int i12 = TopicBaseFragment.this.f53743C;
            return i11 == i12 ? i12 : i11 + 1;
        }
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        f53740N = 0;
        this.f53742B.clear();
        super.onDestroy();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBaseFragment$d */
    public class C15345d implements TextWatcher {

        /* renamed from: a */
        public int f53772a;

        /* renamed from: b */
        public int f53773b = 0;

        public C15345d() {
        }

        public C15345d(int editTextType) {
            this.f53772a = editTextType;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            int length = s11.toString().trim().length();
            int i11 = this.f53773b;
            if ((i11 == 0 && length > 0) || ((i11 > 0 && length == 0) || s11.toString().contains("@"))) {
                TopicBaseFragment.this.m59264D9();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
            this.f53773b = s11.toString().trim().length();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m59255I9() {
        Intent intent = new Intent();
        intent.setClass(this.f53741A, AlbumActivity.class);
        intent.putExtra(C41240a.f149751n, (Serializable) this.f53742B);
        intent.putExtra("imgMaxSize", this.f53743C);
        startActivityForResult(intent, 65314);
    }

    /* renamed from: K9 */
    private void m59256K9() {
        this.f53742B = new ArrayList();
        this.f53749g.setAdpter(new C15346e(this.f53741A));
    }

    /* renamed from: N9 */
    private void m59257N9() {
        if (ContextCompat.checkSelfPermission(this.f53741A, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this.f53741A, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this.f53741A, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
            return;
        }
        File file = new File(C15916q.m61442h(), System.currentTimeMillis() + C19747o.f72588d);
        this.f53747G = file;
        if (!file.getParentFile().exists()) {
            this.f53747G.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(getContext(), C0112b.m560a() + ".appFileProvider", this.f53747G);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 65313);
    }

    private void initView(View rootView) {
        this.f53752j = (EditText) rootView.findViewById(C8207R.id.etTitle);
        this.f53753k = (AtToInBlueEditText) rootView.findViewById(C8207R.id.etContent);
        this.f53754l = (AtToInBlueEditText) rootView.findViewById(C8207R.id.etReplyContent);
        this.f53750h = rootView.findViewById(C8207R.id.rlChoosePic);
        this.f53751i = (TextView) rootView.findViewById(C8207R.id.tvSend);
        this.f53749g = (MyHorizontalScrollView) rootView.findViewById(C8207R.id.hsvSelectedImage);
        this.f53764v = rootView.findViewById(C8207R.id.llImgChooseTip);
        this.f53757o = (RelativeLayout) rootView.findViewById(C8207R.id.rlImgGridView);
        FrameLayout frameLayout = (FrameLayout) rootView.findViewById(C8207R.id.flAttachment);
        this.f53758p = frameLayout;
        frameLayout.setVisibility(8);
        this.f53765w = (ViewAttachment) rootView.findViewById(C8207R.id.viewAttachment);
        this.f53749g.setOnItemClickListener(new C15342a());
        this.f53750h.setOnClickListener(this);
        this.f53751i.setOnClickListener(this);
        this.f53764v.setOnClickListener(this);
        C15345d c15345d = new C15345d(0);
        C15345d c15345d2 = new C15345d(1);
        this.f53752j.addTextChangedListener(c15345d);
        this.f53753k.addTextChangedListener(c15345d2);
        this.f53754l.addTextChangedListener(new C15345d());
        this.f53755m = rootView.findViewById(C8207R.id.loading_view);
        this.f53756n = (TextView) rootView.findViewById(C8207R.id.tvLoading);
        this.f53768z = AnimationUtils.loadAnimation(this.f53741A, C8207R.anim.slide_out_bottom);
        this.f53759q = (TextView) rootView.findViewById(C8207R.id.tvSelCountTip);
        this.f53760r = (TextView) rootView.findViewById(C8207R.id.tvCanSelTip);
        this.f53761s = (FrameLayout) rootView.findViewById(C8207R.id.flPicSel);
        this.f53762t = (TextView) rootView.findViewById(C8207R.id.tvSelCount);
        this.f53763u = (ImageView) rootView.findViewById(C8207R.id.ivTakePhoto);
        this.f53766x = rootView.findViewById(C8207R.id.rlContent);
        this.f53767y = rootView.findViewById(C8207R.id.rlTextContent);
        this.f53763u.setOnClickListener(this);
        rootView.findViewById(C8207R.id.vEmpty).setOnClickListener(this);
        C15342a c15342a = null;
        this.f53752j.setOnFocusChangeListener(new ViewOnFocusChangeListenerC15344c(this, c15342a));
        this.f53753k.setOnFocusChangeListener(new ViewOnFocusChangeListenerC15344c(this, c15342a));
        this.f53754l.setOnFocusChangeListener(new ViewOnFocusChangeListenerC15344c(this, c15342a));
        m59256K9();
        m59270L9(rootView);
    }

    /* renamed from: E9 */
    public void m59265E9() {
        if (this.f53752j.getText().toString().trim().length() <= 0 && this.f53753k.getText().toString().trim().length() <= 0 && f53740N <= 0) {
            this.f53751i.setTextColor(getResources().getColor(C8207R.color.gray_999999));
            this.f53751i.setBackgroundResource(C8207R.drawable.bg_circle_border_ffcccccc);
            this.f53751i.setClickable(false);
            this.f53764v.setVisibility(0);
            return;
        }
        this.f53751i.setTextColor(getResources().getColor(C8207R.color.white));
        this.f53751i.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff0099ff);
        this.f53751i.setClickable(true);
        if (f53740N > 0) {
            this.f53764v.setVisibility(8);
        } else {
            this.f53764v.setVisibility(0);
        }
    }

    /* renamed from: F9 */
    public final void m59266F9() {
        if (this.f53752j.isFocusable()) {
            this.f53752j.requestFocus();
        }
        if (this.f53753k.isFocusable()) {
            this.f53753k.clearFocus();
        }
        if (this.f53754l.isFocusable()) {
            this.f53754l.clearFocus();
        }
    }

    /* renamed from: G9 */
    public void m59267G9() {
        if (this.f53745E) {
            return;
        }
        m59269J9();
        this.f53768z.setAnimationListener(new C15343b());
        this.f53766x.startAnimation(this.f53768z);
    }

    /* renamed from: H9 */
    public final void m59268H9(int position) {
        this.f53742B.remove(position);
        f53740N--;
        this.f53749g.m61842c();
        m59264D9();
    }

    /* renamed from: J9 */
    public void m59269J9() {
        ((InputMethodManager) this.f53741A.getSystemService("input_method")).hideSoftInputFromWindow(this.f53741A.getCurrentFocus().getWindowToken(), 0);
    }

    /* renamed from: D9 */
    public void m59264D9() {
        m59265E9();
        if (f53740N > 0) {
            if (this.f53762t.getVisibility() == 8) {
                this.f53762t.setVisibility(0);
            }
            this.f53759q.setText(f53740N + "/" + this.f53743C);
            this.f53762t.setText(f53740N + "");
        } else {
            if (this.f53762t.getVisibility() == 0) {
                this.f53762t.setVisibility(8);
            }
            this.f53759q.setText("0/" + this.f53743C);
            this.f53762t.setText("");
        }
        if (f53740N < this.f53743C) {
            this.f53760r.setText("还可以选择图片");
        } else {
            this.f53760r.setText("不能再选择图片了");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        boolean z11 = true;
        if (requestCode == 65313) {
            if (resultCode == -1) {
                AlbumItem albumItem = new AlbumItem();
                albumItem.setMediaPath(this.f53747G.getPath());
                this.f53742B.add(albumItem);
                f53740N++;
            } else {
                z11 = false;
            }
            if (this.f53761s.getVisibility() == 8) {
                this.f53761s.setVisibility(0);
            }
        } else if (requestCode == 65314) {
            if (resultCode == -1) {
                List<AlbumItem> list = (List) data.getSerializableExtra(C41240a.f149751n);
                this.f53742B = list;
                f53740N = list.size();
            } else {
                z11 = false;
            }
            if (this.f53761s.getVisibility() == 8) {
                this.f53761s.setVisibility(0);
            }
        } else if (requestCode == 65315 && resultCode == -1) {
            List<AlbumItem> list2 = (List) data.getSerializableExtra(C41240a.f149751n);
            this.f53742B = list2;
            f53740N = list2.size();
        } else {
            z11 = false;
        }
        if (z11) {
            this.f53749g.m61842c();
            m59264D9();
        }
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f53741A = getActivity();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f53750h) {
            m59266F9();
            m59269J9();
            if (this.f53742B.isEmpty()) {
                m59255I9();
            } else if (this.f53761s.getVisibility() == 8) {
                this.f53761s.setVisibility(0);
            }
        } else if (v11.getId() == C8207R.id.llImgChooseTip) {
            m59269J9();
            m59255I9();
        } else if (v11.getId() == C8207R.id.vEmpty) {
            m59263C9();
        } else if (v11.getId() == C8207R.id.ivTakePhoto) {
            m59257N9();
        } else if (v11 == this.f53751i) {
            m59271M9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.createtopicview_new, container, false);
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

    /* renamed from: L9 */
    public void m59270L9(View rootView) {
    }

    /* renamed from: C9 */
    public void m59263C9() {
    }

    /* renamed from: M9 */
    public void m59271M9() {
    }
}
