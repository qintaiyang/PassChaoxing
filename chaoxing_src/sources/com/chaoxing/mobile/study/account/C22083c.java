package com.chaoxing.mobile.study.account;

import java.text.Collator;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.account.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22083c implements Comparator<NationalCode> {
    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(NationalCode o12, NationalCode o22) {
        return Collator.getInstance().compare(o12.getInitials(), o22.getInitials());
    }
}
