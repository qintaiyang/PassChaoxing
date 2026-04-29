package org.scilab.forge.jlatexmath;

import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class LongdivAtom extends VRowAtom {
    public LongdivAtom(long j11, long j12) {
        setHalign(1);
        setVtop(true);
        String[] strArrMakeResults = makeResults(j11, j12);
        RuleAtom ruleAtom = new RuleAtom(1, 0.0f, 1, 2.6f, 1, 0.5f);
        for (int i11 = 0; i11 < strArrMakeResults.length; i11++) {
            Atom atom = new TeXFormula(strArrMakeResults[i11]).root;
            if (i11 % 2 == 0) {
                RowAtom rowAtom = new RowAtom(atom);
                rowAtom.add(ruleAtom);
                if (i11 == 0) {
                    append(rowAtom);
                } else {
                    append(new UnderlinedAtom(rowAtom));
                }
            } else if (i11 == 1) {
                String string = Long.toString(j11);
                BigDelimiterAtom bigDelimiterAtom = new BigDelimiterAtom(SymbolAtom.get(TeXFormula.symbolMappings[41]), 1);
                RowAtom rowAtom2 = new RowAtom(new PhantomAtom(bigDelimiterAtom, false, true, true));
                rowAtom2.add(new SmashedAtom(new RaiseAtom(bigDelimiterAtom, 13, 3.5f, 13, 0.0f, 13, 0.0f)));
                rowAtom2.add(atom);
                OverlinedAtom overlinedAtom = new OverlinedAtom(rowAtom2);
                RowAtom rowAtom3 = new RowAtom(new TeXFormula(string).root);
                rowAtom3.add(new SpaceAtom(1));
                rowAtom3.add(overlinedAtom);
                append(rowAtom3);
            } else {
                RowAtom rowAtom4 = new RowAtom(atom);
                rowAtom4.add(ruleAtom);
                append(rowAtom4);
            }
        }
    }

    private String[] makeResults(long j11, long j12) {
        ArrayList arrayList = new ArrayList();
        long j13 = j12 / j11;
        arrayList.add(Long.toString(j13));
        arrayList.add(Long.toString(j12));
        while (j13 != 0) {
            double d11 = j13;
            double dPow = Math.pow(10.0d, Math.floor(Math.log10(d11)));
            long jFloor = (long) (Math.floor(d11 / dPow) * dPow);
            long j14 = jFloor * j11;
            arrayList.add(Long.toString(j14));
            j12 -= j14;
            arrayList.add(Long.toString(j12));
            j13 -= jFloor;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
