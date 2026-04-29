package com.chaoxing.lib_calculator;

import android.content.Context;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chaoxing.lib_calculator.C7655h;
import com.chaoxing.lib_calculator.DialogC7653f;
import com.chaoxing.lib_calculator_api.CommonParams;
import com.chaoxing.lib_calculator_api.ICalculatorServices;
import p715kd.C35301b;
import p715kd.InterfaceC35302c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Route(path = C35301b.f133317b)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CalculatorService implements ICalculatorServices {
    @Override // com.chaoxing.lib_calculator_api.ICalculatorServices
    /* renamed from: g */
    public void mo28767g(View view, Context context, CommonParams commonParams, InterfaceC35302c interfaceC35302c) {
        C7655h c7655hM28935d = new C7655h.f(context).m28936e(interfaceC35302c).m28937f(commonParams).m28935d();
        c7655hM28935d.showAtLocation(view.getRootView(), 81, 0, 0);
        C7658k.m28965d().m28966a(c7655hM28935d);
    }

    @Override // com.chaoxing.lib_calculator_api.ICalculatorServices
    /* renamed from: j */
    public void mo28768j(Context context, CommonParams commonParams, InterfaceC35302c interfaceC35302c) {
        DialogC7653f dialogC7653fM28901d = new DialogC7653f.f(context).m28902e(interfaceC35302c).m28903f(commonParams).m28901d();
        dialogC7653fM28901d.show();
        C7651d.m28860d().m28861a(dialogC7653fM28901d);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }
}
