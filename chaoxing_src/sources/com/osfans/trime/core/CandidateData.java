package com.osfans.trime.core;

import com.osfans.trime.core.Rime;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CandidateData {
    private List<Rime.RimeCandidate> candidates;
    private boolean isLastPage;
    private int numCandidates;
    private int pageNo = -1;
    private int pageSize;

    public List<Rime.RimeCandidate> getCandidates() {
        return this.candidates;
    }

    public int getNumCandidates() {
        return this.numCandidates;
    }

    public int getPageNo() {
        return this.pageNo;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public boolean isLastPage() {
        return this.isLastPage;
    }

    public void setCandidates(List<Rime.RimeCandidate> list) {
        this.candidates = list;
    }

    public void setLastPage(boolean z11) {
        this.isLastPage = z11;
    }

    public void setNumCandidates(int i11) {
        this.numCandidates = i11;
    }

    public void setPageNo(int i11) {
        this.pageNo = i11;
    }

    public void setPageSize(int i11) {
        this.pageSize = i11;
    }

    public String toString() {
        return "CandidateData{pageNo=" + this.pageNo + ", pageSize=" + this.pageSize + ", isLastPage=" + this.isLastPage + ", numCandidates=" + this.numCandidates + '}';
    }
}
