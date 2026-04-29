package com.chaoxing.imageeditlibrary.editimage.fragment;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.imageeditlibrary.editimage.task.AbstractAsyncTaskC7553a;
import com.chaoxing.imageeditlibrary.editimage.view.ColorSelectorView;
import com.chaoxing.imageeditlibrary.editimage.view.TextStickerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import mc.InterfaceC37728c;
import mc.InterfaceC37730e;
import tc.C40273d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AddTextEditFragment extends BaseEditFragment implements InterfaceC37728c, View.OnClickListener {

    /* renamed from: f */
    public View f24076f;

    /* renamed from: g */
    public EditText f24077g;

    /* renamed from: h */
    public ColorSelectorView f24078h;

    /* renamed from: i */
    public List<TextStickerView> f24079i;

    /* renamed from: k */
    public AsyncTaskC7536d f24081k;

    /* renamed from: l */
    public TextView f24082l;

    /* renamed from: m */
    public int f24083m;

    /* renamed from: o */
    public boolean f24085o;

    /* renamed from: j */
    public int f24080j = SupportMenu.CATEGORY_MASK;

    /* renamed from: n */
    public int f24084n = 0;

    /* renamed from: p */
    public final TextWatcher f24086p = new C7533a();

    /* renamed from: q */
    public final View.OnClickListener f24087q = new ViewOnClickListenerC7534b();

    /* renamed from: r */
    public final ColorSelectorView.InterfaceC7558d f24088r = new C7535c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.AddTextEditFragment$a */
    public class C7533a implements TextWatcher {
        public C7533a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (AddTextEditFragment.this.getContext() == null) {
                return;
            }
            if (editable.toString().length() > 0) {
                AddTextEditFragment.this.f24077g.setHint("");
            } else {
                AddTextEditFragment.this.f24077g.setHint(C7489R.string.image_edit_input_hint);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.AddTextEditFragment$b */
    public class ViewOnClickListenerC7534b implements View.OnClickListener {
        public ViewOnClickListenerC7534b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i11;
            NBSActionInstrumentation.onClickEventEnter(view);
            AddTextEditFragment.this.m28203v9();
            String strTrim = AddTextEditFragment.this.f24077g.getText().toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (AddTextEditFragment.this.f24079i == null) {
                AddTextEditFragment.this.m28194A9(strTrim);
                AddTextEditFragment.this.getActivity().finish();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int currentTextColor = AddTextEditFragment.this.f24077g.getCurrentTextColor();
            if (AddTextEditFragment.this.f24085o) {
                i11 = AddTextEditFragment.this.f24080j;
            } else {
                i11 = 0;
            }
            AddTextEditFragment addTextEditFragment = AddTextEditFragment.this;
            addTextEditFragment.f24092e.m28131Z5(strTrim, currentTextColor, i11, addTextEditFragment.f24084n);
            AddTextEditFragment addTextEditFragment2 = AddTextEditFragment.this;
            addTextEditFragment2.f24092e.f24003z.m28178e(addTextEditFragment2, 8);
            AddTextEditFragment.this.f24076f.setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.AddTextEditFragment$c */
    public class C7535c implements ColorSelectorView.InterfaceC7558d {
        public C7535c() {
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.view.ColorSelectorView.InterfaceC7558d
        /* renamed from: a */
        public void mo28205a(int i11) {
            AddTextEditFragment.this.f24080j = i11;
            AddTextEditFragment.this.m28195B9();
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.view.ColorSelectorView.InterfaceC7558d
        /* renamed from: b */
        public void mo28206b(boolean z11) {
            AddTextEditFragment.this.f24085o = z11;
            AddTextEditFragment.this.m28195B9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.AddTextEditFragment$d */
    public final class AsyncTaskC7536d extends AbstractAsyncTaskC7553a {
        public AsyncTaskC7536d(EditImageActivity editImageActivity, InterfaceC37730e interfaceC37730e) {
            super(editImageActivity, interfaceC37730e, AddTextEditFragment.this.f24083m);
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.task.AbstractAsyncTaskC7553a
        public void handleImage(Canvas canvas, Matrix matrix) {
            if (AddTextEditFragment.this.f24079i == null) {
                return;
            }
            float[] fArr = new float[9];
            this.mContext.f23978a.m28338t(null).getValues(fArr);
            float[] fArrM163527b = new C40273d(fArr).m163528c().m163527b();
            int i11 = (int) fArrM163527b[2];
            int i12 = (int) fArrM163527b[5];
            float f11 = fArrM163527b[0];
            float f12 = fArrM163527b[4];
            canvas.save();
            canvas.translate(i11, i12);
            canvas.scale(f11, f12);
            for (TextStickerView textStickerView : AddTextEditFragment.this.f24079i) {
                textStickerView.m28375f(canvas, textStickerView.f24340s, textStickerView.f24341t, textStickerView.f24345x, textStickerView.f24344w);
            }
            canvas.restore();
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.task.AbstractAsyncTaskC7553a
        public void onPostResult(Bitmap bitmap) {
            if (AddTextEditFragment.this.f24079i == null) {
                return;
            }
            for (TextStickerView textStickerView : AddTextEditFragment.this.f24079i) {
                textStickerView.m28371b();
                textStickerView.m28382m();
            }
            AddTextEditFragment.this.f24079i.clear();
            AddTextEditFragment.this.f24092e.m28118H5(bitmap);
        }
    }

    /* renamed from: y9 */
    public static AddTextEditFragment m28192y9() {
        return new AddTextEditFragment();
    }

    /* renamed from: z9 */
    public static AddTextEditFragment m28193z9(EditImageActivity editImageActivity, int i11) {
        AddTextEditFragment addTextEditFragment = new AddTextEditFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("colorConfig", i11);
        addTextEditFragment.setArguments(bundle);
        addTextEditFragment.f24092e = editImageActivity;
        addTextEditFragment.f24079i = editImageActivity.f23996s;
        return addTextEditFragment;
    }

    /* renamed from: A9 */
    public final void m28194A9(String str) {
        int currentTextColor = this.f24077g.getCurrentTextColor();
        int i11 = this.f24085o ? this.f24080j : 0;
        Intent intent = new Intent();
        intent.putExtra("text", str);
        intent.putExtra("textcolor", currentTextColor);
        intent.putExtra("textBgColor", i11);
        intent.putExtra("operationType", this.f24084n);
        getActivity().setResult(-1, intent);
    }

    /* renamed from: B9 */
    public final void m28195B9() {
        if (this.f24085o && this.f24080j == getResources().getColor(C7489R.color.image_edit_white)) {
            this.f24077g.setTextColor(-16777216);
            this.f24077g.setHintTextColor(-16777216);
        } else {
            this.f24077g.setHintTextColor(-1);
            this.f24077g.setTextColor(this.f24085o ? -1 : this.f24080j);
        }
        this.f24077g.setBackground(this.f24085o ? m28202u9(this.f24080j) : null);
    }

    /* renamed from: C9 */
    public void m28196C9() {
        this.f24077g.setFocusable(true);
        this.f24077g.setFocusableInTouchMode(true);
        this.f24077g.requestFocus();
        ((InputMethodManager) this.f24077g.getContext().getSystemService("input_method")).showSoftInput(this.f24077g, 0);
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: I4 */
    public void mo28197I4(InterfaceC37730e interfaceC37730e) {
        AsyncTaskC7536d asyncTaskC7536d = this.f24081k;
        if (asyncTaskC7536d != null) {
            asyncTaskC7536d.cancel(true);
        }
        AsyncTaskC7536d asyncTaskC7536d2 = new AsyncTaskC7536d(this.f24092e, interfaceC37730e);
        this.f24081k = asyncTaskC7536d2;
        asyncTaskC7536d2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.f24092e.f23961C);
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: N */
    public void mo28199N() {
        this.f24076f.setVisibility(0);
        m28196C9();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f24076f = view;
        View viewFindViewById = view.findViewById(C7489R.id.back_btn);
        this.f24077g = (EditText) view.findViewById(C7489R.id.text_input);
        this.f24082l = (TextView) view.findViewById(C7489R.id.save_btn);
        this.f24078h = (ColorSelectorView) view.findViewById(C7489R.id.colorSlider);
        viewFindViewById.setOnClickListener(this);
        this.f24078h.setOnColorSelectCallback(this.f24088r);
        this.f24082l.setOnClickListener(this.f24087q);
        this.f24077g.addTextChangedListener(this.f24086p);
    }

    /* renamed from: u9 */
    public final Drawable m28202u9(@ColorInt int i11) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i11);
        gradientDrawable.setCornerRadius(C6514d.m23592a(getContext(), 4.0f));
        return gradientDrawable;
    }

    /* renamed from: w9 */
    private void m28191w9() {
        String string = "";
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            boolean z11 = false;
            this.f24083m = arguments.getInt("colorConfig", 0);
            this.f24084n = arguments.getInt("operationType");
            this.f24080j = arguments.getInt("textColor");
            int i11 = arguments.getInt("textBgColor", 0);
            if (i11 != 0) {
                z11 = true;
            }
            this.f24085o = z11;
            if (z11) {
                this.f24080j = i11;
            } else {
                this.f24080j = -1;
            }
            string = arguments.getString("inputText", "");
        }
        if (this.f24084n == 1) {
            this.f24077g.setText(string);
            if (!TextUtils.isEmpty(string)) {
                this.f24077g.setSelection(string.length());
            }
        }
        m28195B9();
        this.f24078h.m28278d(this.f24080j, this.f24085o);
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: J5 */
    public void mo28198J5() {
        m28203v9();
        this.f24092e.f23978a.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m28191w9();
        if (getArguments() != null && getArguments().getInt("showKeyboard") == 1) {
            m28196C9();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C7489R.id.back_btn) {
            getActivity().onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7489R.layout.image_edit_fragment_edit_image_add_text, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        AsyncTaskC7536d asyncTaskC7536d = this.f24081k;
        if (asyncTaskC7536d != null && !asyncTaskC7536d.isCancelled()) {
            this.f24081k.cancel(true);
        }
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

    /* renamed from: v9 */
    public void m28203v9() {
        if (getActivity() != null && getActivity().getCurrentFocus() != null && m28204x9()) {
            ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(getActivity().getCurrentFocus().getWindowToken(), 2);
        }
    }

    /* renamed from: x9 */
    public boolean m28204x9() {
        return ((InputMethodManager) getActivity().getSystemService("input_method")).isActive();
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: U7 */
    public void mo28200U7() {
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: i8 */
    public void mo28201i8() {
    }
}
