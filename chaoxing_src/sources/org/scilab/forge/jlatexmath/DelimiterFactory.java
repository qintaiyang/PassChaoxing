package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class DelimiterFactory {
    public static Box create(SymbolAtom symbolAtom, TeXEnvironment teXEnvironment, int i11) throws SymbolMappingNotFoundException {
        if (i11 > 4) {
            return symbolAtom.createBox(teXEnvironment);
        }
        TeXFont teXFont = teXEnvironment.getTeXFont();
        int style = teXEnvironment.getStyle();
        Char nextLarger = teXFont.getChar(symbolAtom.getName(), style);
        int i12 = 1;
        while (i12 <= i11 && teXFont.hasNextLarger(nextLarger)) {
            nextLarger = teXFont.getNextLarger(nextLarger, style);
            i12++;
        }
        if (i12 > i11 || teXFont.hasNextLarger(nextLarger)) {
            return new CharBox(nextLarger);
        }
        CharBox charBox = new CharBox(teXFont.getChar('A', "mathnormal", style));
        return create(symbolAtom.getName(), teXEnvironment, i11 * (charBox.getHeight() + charBox.getDepth()));
    }

    public static Box create(String str, TeXEnvironment teXEnvironment, float f11) throws SymbolMappingNotFoundException {
        float f12;
        TeXFont teXFont = teXEnvironment.getTeXFont();
        int style = teXEnvironment.getStyle();
        Char nextLarger = teXFont.getChar(str, style);
        Metrics metrics = nextLarger.getMetrics();
        float height = metrics.getHeight();
        float depth = metrics.getDepth();
        while (true) {
            f12 = height + depth;
            if (f12 >= f11 || !teXFont.hasNextLarger(nextLarger)) {
                break;
            }
            nextLarger = teXFont.getNextLarger(nextLarger, style);
            Metrics metrics2 = nextLarger.getMetrics();
            height = metrics2.getHeight();
            depth = metrics2.getDepth();
        }
        if (f12 >= f11) {
            return new CharBox(nextLarger);
        }
        if (teXFont.isExtensionChar(nextLarger)) {
            VerticalBox verticalBox = new VerticalBox();
            Extension extension = teXFont.getExtension(nextLarger, style);
            if (extension.hasTop()) {
                verticalBox.add(new CharBox(extension.getTop()));
            }
            boolean zHasMiddle = extension.hasMiddle();
            if (zHasMiddle) {
                verticalBox.add(new CharBox(extension.getMiddle()));
            }
            if (extension.hasBottom()) {
                verticalBox.add(new CharBox(extension.getBottom()));
            }
            CharBox charBox = new CharBox(extension.getRepeat());
            while (verticalBox.getHeight() + verticalBox.getDepth() <= f11) {
                if (extension.hasTop() && extension.hasBottom()) {
                    verticalBox.add(1, charBox);
                    if (zHasMiddle) {
                        verticalBox.add(verticalBox.getSize() - 1, charBox);
                    }
                } else if (extension.hasBottom()) {
                    verticalBox.add(0, charBox);
                } else {
                    verticalBox.add(charBox);
                }
            }
            return verticalBox;
        }
        return new CharBox(nextLarger);
    }
}
