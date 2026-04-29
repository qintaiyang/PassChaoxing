package com.chaoxing.document;

import java.io.Serializable;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PdgInfo implements Serializable {
    public int endPage;
    public HashMap<Integer, Integer> pageInfo = new HashMap<>();
    public int startPage;
    public int totalPage;
}
