package com.networkbench.agent.impl.floatbtnmanager;

import android.annotation.TargetApi;
import android.app.Fragment;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.networkbench.agent.impl.data.p392a.C29251a;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.data.p395d.C29275b;
import com.networkbench.agent.impl.data.p395d.C29279f;
import com.networkbench.agent.impl.data.p395d.C29281h;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.p430b.C29688c;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(11)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SubmitPageVisualFragment extends Fragment implements View.OnClickListener {

    /* renamed from: A */
    private static final int f110852A = 1118480;

    /* renamed from: b */
    private static int f110853b = 13;

    /* renamed from: c */
    private static int f110854c = 20;

    /* renamed from: d */
    private static int f110855d = 150;

    /* renamed from: e */
    private static int f110856e = 150;

    /* renamed from: f */
    private static int f110857f = 1000;

    /* renamed from: g */
    private static int f110858g = 1193046;

    /* renamed from: h */
    private static int f110859h = 8947302;

    /* renamed from: i */
    private static final float f110860i = 18.0f;

    /* renamed from: j */
    private static final int f110861j = 1048575;

    /* renamed from: k */
    private static final int f110862k = 69905;

    /* renamed from: l */
    private static final int f110863l = 69906;

    /* renamed from: m */
    private static final int f110864m = 69907;

    /* renamed from: n */
    private static final int f110865n = 69908;

    /* renamed from: o */
    private static final int f110866o = 69909;

    /* renamed from: p */
    private static final int f110867p = 32;

    /* renamed from: t */
    private static Bitmap f110868t = null;

    /* renamed from: u */
    private static final String f110869u = "selectpage.png";

    /* renamed from: w */
    private static final int f110871w = -591618;

    /* renamed from: y */
    private static final int f110873y = -11440145;

    /* renamed from: z */
    private static final int f110874z = 69911;

    /* renamed from: a */
    private Context f110875a;

    /* renamed from: q */
    private EditText f110876q;

    /* renamed from: r */
    private InterfaceC29364l f110877r;

    /* renamed from: s */
    private C29362j f110878s;

    /* renamed from: v */
    private static final InterfaceC29242e f110870v = C29243f.m117462a();

    /* renamed from: x */
    private static C29365m f110872x = new C29365m();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.floatbtnmanager.SubmitPageVisualFragment$a */
    public class RunnableC29343a implements Runnable {

        /* renamed from: b */
        private String f110882b;

        public RunnableC29343a(String str) {
            this.f110882b = str == null ? "" : str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Harvest.getInstance().getHarvestConnection().sendVisualInfo(SubmitPageVisualFragment.this.f110877r, SubmitPageVisualFragment.f110872x, this.f110882b);
            } catch (Throwable th2) {
                C29245h.m117490q(" SubmitPageVisualFragment run  has an error : " + th2.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m118116b(final String str) {
        if (C29355c.m118140a().m118158d() == null || C29355c.m118140a().m118158d().get() == null) {
            return;
        }
        C29355c.m118140a().m118158d().get().runOnUiThread(new Runnable() { // from class: com.networkbench.agent.impl.floatbtnmanager.SubmitPageVisualFragment.3
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(C29355c.m118140a().m118158d().get(), str, 1).show();
            }
        });
    }

    /* renamed from: c */
    private RelativeLayout m118117c() {
        RelativeLayout relativeLayout = new RelativeLayout(this.f110875a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        relativeLayout.setPadding(0, f110855d, 0, 0);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.setId(f110874z);
        relativeLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(this.f110875a);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = f110854c;
        textView.setLayoutParams(layoutParams2);
        textView.setText("< 返回");
        textView.setTextSize(f110860i);
        textView.setTextColor(f110873y);
        textView.setOnClickListener(this);
        textView.setId(f110862k);
        TextView textView2 = new TextView(this.f110875a);
        textView2.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        ((RelativeLayout.LayoutParams) textView2.getLayoutParams()).addRule(14);
        textView2.setText("可视化页面命名");
        textView2.setTextSize(f110860i);
        relativeLayout.addView(textView);
        relativeLayout.addView(textView2);
        relativeLayout.addView(m118118d());
        View view = new View(this.f110875a);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, 1);
        layoutParams3.addRule(3, f110852A);
        layoutParams3.topMargin = f110854c;
        view.setBackgroundColor(-7829368);
        view.setLayoutParams(layoutParams3);
        relativeLayout.addView(view);
        return relativeLayout;
    }

    /* renamed from: d */
    private LinearLayout m118118d() {
        LinearLayout linearLayout = new LinearLayout(this.f110875a);
        linearLayout.setId(f110858g);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, f110862k);
        int i11 = f110854c;
        layoutParams.leftMargin = i11 * 2;
        layoutParams.topMargin = i11 * 2;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setId(f110852A);
        EditText editTextM118114b = m118114b("请输入页面名称", f110864m);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.weight = 3.0f;
        editTextM118114b.setLayoutParams(layoutParams2);
        this.f110876q = editTextM118114b;
        View viewM118110a = m118110a("上传", 1048575);
        linearLayout.addView(editTextM118114b);
        linearLayout.addView(viewM118110a);
        return linearLayout;
    }

    /* renamed from: e */
    private ShapeDrawable m118119e() {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        shapeDrawable.getPaint().setColor(-16777216);
        shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
        shapeDrawable.getPaint().setStrokeWidth(2.0f);
        return shapeDrawable;
    }

    /* renamed from: f */
    private ImageView m118120f() {
        ImageView imageView = new ImageView(this.f110875a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, f110857f);
        layoutParams.addRule(14);
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    /* renamed from: g */
    private void m118121g() throws Throwable {
        String string = this.f110876q.getText().toString();
        String str = C29357e.m118161a(getActivity()) + File.separator + f110869u;
        C29357e.m118166a(str, f110868t);
        C29365m c29365m = f110872x;
        if (string == null) {
            string = "";
        }
        c29365m.m118191c(string);
        f110872x.m118196f(str);
    }

    static {
        C29688c.m119730a().m119733a(new Runnable() { // from class: com.networkbench.agent.impl.floatbtnmanager.SubmitPageVisualFragment.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Harvest.getInstance().getHarvestConnection().getActionDefinerHost();
                } catch (Throwable th2) {
                    C29245h.m117490q(" SubmitPageVisualFragment run  has an error : " + th2.getMessage());
                }
            }
        });
    }

    @Override // android.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            f110868t = PageFloatingBtn.f110826a;
            f110872x.m118195e(C29355c.f110899b);
            f110872x.m118189b(C29355c.f110900c);
            C29275b c29275b = C29258h.f110430b;
            if (C29279f.f110547a == null) {
                C29705p.f112214B.mo117454a("NBSPageData.lastPageData == null:" + C29258h.f110430b.toJsonString());
                f110872x.m118193d(C29258h.f110430b.toJsonString());
            } else {
                String strM117777b = C29281h.m117777b();
                if (!TextUtils.isEmpty(strM117777b)) {
                    C29279f.f110547a.m117735b(strM117777b);
                }
                if (TextUtils.isEmpty(C29279f.f110547a.m117736c())) {
                    C29279f.f110547a.m117735b(C29258h.f110430b.m117736c());
                }
                C29705p.f112214B.mo117454a("NBSPageData.lastPageData != null:" + C29279f.f110547a.toJsonString());
                f110872x.m118193d(C29279f.f110547a.toJsonString());
            }
            if (getArguments() != null) {
                f110872x.f110946a = (C29251a) getArguments().getSerializable(ActionFloatingViewItem.f110798b);
            }
            this.f110877r = new InterfaceC29364l() { // from class: com.networkbench.agent.impl.floatbtnmanager.SubmitPageVisualFragment.2
                @Override // com.networkbench.agent.impl.floatbtnmanager.InterfaceC29364l
                /* renamed from: a */
                public void mo118107a(int i11) {
                    String str;
                    if (i11 == 200) {
                        str = "上传成功";
                    } else if (i11 != 8888) {
                        switch (i11) {
                            case 500:
                                str = "上传失败-后台逻辑异常";
                                break;
                            case 501:
                                str = "上传失败-Token失效，请刷新页面重新扫描二维码";
                                break;
                            case 502:
                                str = "上传失败-请检查AppID";
                                break;
                            case 503:
                                str = "上传失败-上传图片错误";
                                break;
                            default:
                                str = "上传失败-未知错误";
                                break;
                        }
                    } else {
                        str = "获取上传的URL错误";
                    }
                    SubmitPageVisualFragment.m118116b(str);
                }
            };
        } catch (Throwable th2) {
            f110870v.mo117455a("error submitPageVisualFragment onAttach", th2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        String strM117546a;
        int id2 = view.getId();
        if (id2 != f110862k) {
            if (id2 != 1048575) {
                return;
            }
            if (TextUtils.isEmpty(this.f110876q.getText().toString().trim())) {
                Toast.makeText(C29705p.m119822v().m119833K(), "页面名称为空， 请设置相应页面", 1).show();
                return;
            }
            m118121g();
            C29688c c29688cM119730a = C29688c.m119730a();
            C29251a c29251a = f110872x.f110946a;
            if (c29251a == null) {
                strM117546a = "";
            } else {
                strM117546a = c29251a.m117546a(true, true);
            }
            c29688cM119730a.m119733a(new RunnableC29343a(strM117546a));
            getActivity().getFragmentManager().popBackStack();
            return;
        }
        getActivity().getFragmentManager().popBackStack();
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        this.f110875a = context;
        this.f110878s = new C29362j(context);
        float f11 = this.f110875a.getResources().getDisplayMetrics().density;
        f110854c = (int) (7.0f * f11);
        f110853b = (int) (13.0f * f11);
        f110855d = (int) (40.0f * f11);
        f110856e = (int) (50.0f * f11);
        f110857f = (int) (f11 * 400.0f);
        RelativeLayout relativeLayoutM118182a = this.f110878s.m118182a();
        relativeLayoutM118182a.addView(m118117c());
        RelativeLayout relativeLayoutM118115b = m118115b();
        ((RelativeLayout.LayoutParams) relativeLayoutM118115b.getLayoutParams()).addRule(3, f110874z);
        relativeLayoutM118182a.addView(relativeLayoutM118115b);
        return relativeLayoutM118182a;
    }

    @TargetApi(17)
    /* renamed from: a */
    private TextView m118110a(String str, int i11) {
        TextView textView = new TextView(this.f110875a);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 1.0f));
        ((LinearLayout.LayoutParams) textView.getLayoutParams()).gravity = 17;
        textView.setText(str);
        textView.setTextColor(f110873y);
        textView.setTextSize(f110860i);
        textView.setId(i11);
        textView.setTextAlignment(4);
        textView.setOnClickListener(this);
        return textView;
    }

    /* renamed from: b */
    private RelativeLayout m118115b() {
        RelativeLayout relativeLayout = new RelativeLayout(this.f110875a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        int i11 = f110854c;
        layoutParams.leftMargin = i11 * 2;
        layoutParams.topMargin = i11 * 2;
        layoutParams.rightMargin = i11 * 2;
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.setBackgroundColor(-1);
        TextView textView = new TextView(this.f110875a);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14);
        textView.setId(1118481);
        textView.setText("页面截图");
        textView.setTextSize(f110860i);
        layoutParams2.topMargin = f110854c;
        textView.setLayoutParams(layoutParams2);
        relativeLayout.addView(textView);
        View view = new View(this.f110875a);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, 1);
        layoutParams3.addRule(3, 1118481);
        layoutParams3.topMargin = f110854c;
        view.setBackgroundColor(-7829368);
        view.setId(1118484);
        view.setLayoutParams(layoutParams3);
        relativeLayout.addView(view);
        ImageView imageViewM118120f = m118120f();
        imageViewM118120f.setId(f110859h);
        imageViewM118120f.setLayoutParams(m118109a(f110868t.getWidth(), f110868t.getHeight(), imageViewM118120f));
        ((RelativeLayout.LayoutParams) imageViewM118120f.getLayoutParams()).addRule(3, 1118484);
        ((RelativeLayout.LayoutParams) imageViewM118120f.getLayoutParams()).topMargin = f110854c;
        ((RelativeLayout.LayoutParams) imageViewM118120f.getLayoutParams()).bottomMargin = f110854c;
        imageViewM118120f.setImageBitmap(f110868t);
        relativeLayout.addView(imageViewM118120f);
        return relativeLayout;
    }

    /* renamed from: a */
    private LinearLayout m118108a(int i11, int i12) {
        LinearLayout linearLayout = new LinearLayout(this.f110875a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i11, i12);
        int i13 = f110854c;
        layoutParams.leftMargin = i13;
        layoutParams.rightMargin = i13;
        layoutParams.topMargin = i13;
        linearLayout.setLayoutParams(layoutParams);
        return linearLayout;
    }

    /* renamed from: a */
    private RelativeLayout.LayoutParams m118109a(int i11, int i12, View view) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = (i11 * layoutParams.height) / i12;
        return layoutParams;
    }

    /* renamed from: b */
    private EditText m118114b(String str, int i11) {
        EditText editText = new EditText(this.f110875a);
        editText.setHint(str);
        editText.setSingleLine();
        editText.setId(i11);
        editText.setBackground(m118119e());
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        return editText;
    }
}
