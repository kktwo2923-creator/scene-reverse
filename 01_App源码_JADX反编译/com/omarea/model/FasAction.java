package com.omarea.model;

import a.t30;

/* loaded from: classes.dex */
public enum FasAction {
    None(0),
    FreqUp(3),
    FreqDown(6),
    LightBoost(9),
    RecBoost(12),
    ExitBoost(15),
    ThreadBoost(18);

    public static final Companion Companion = new Companion(null);
    private final int value;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(t30 t30Var) {
            this();
        }

        public final FasAction fromInt(int i) {
            FasAction fasAction;
            FasAction[] values = FasAction.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    fasAction = null;
                    break;
                }
                fasAction = values[i2];
                if (fasAction.getValue() == i) {
                    break;
                }
                i2++;
            }
            return fasAction == null ? FasAction.None : fasAction;
        }
    }

    FasAction(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
