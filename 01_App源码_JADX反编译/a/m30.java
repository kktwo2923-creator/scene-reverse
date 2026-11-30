package a;

import com.omarea.Scene;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class m30 implements tu0 {
    @Override // a.tu0
    public final boolean eventFilter(ne0 ne0Var) {
        int ordinal = ne0Var.ordinal();
        return ordinal == 0 || ordinal == 1 || ordinal == 2 || ordinal == 3 || ordinal == 5 || ordinal == 10 || ordinal == 7 || ordinal == 8;
    }

    @Override // a.tu0
    public final boolean isAsync() {
        return true;
    }

    @Override // a.tu0
    public final void onReceive(ne0 ne0Var, HashMap hashMap) {
        f30 f30Var = f30.f142a;
        if (f30.r()) {
            int ordinal = ne0Var.ordinal();
            int i = 1;
            if (ordinal != 0) {
                int i2 = 2;
                if (ordinal != 1) {
                    i = 3;
                    if (ordinal != 2) {
                        if (ordinal == 3) {
                            i = 4;
                        } else if (ordinal == 5) {
                            i = 6;
                        } else if (ordinal != 10) {
                            i2 = 8;
                            if (ordinal != 7) {
                                if (ordinal != 8) {
                                    return;
                                } else {
                                    i = 9;
                                }
                            }
                        } else {
                            i = 11;
                        }
                    }
                }
                i = i2;
            }
            fq fqVar = Scene.e;
            nv1.d(new l30(ne0Var, i, null));
        }
    }

    @Override // a.tu0
    public final void onSubscribe() {
    }

    @Override // a.tu0
    public final void onUnsubscribe() {
    }
}
