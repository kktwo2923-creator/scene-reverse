package a;

import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class nz0 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ uz0 d;

    public /* synthetic */ nz0(uz0 uz0Var, int i) {
        this.c = i;
        this.d = uz0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        uz0 uz0Var = this.d;
        switch (i) {
            case 1:
                yb0 yb0Var = uz0Var.e;
                if (yb0Var != null) {
                    yb0Var.setListSelectionHidden(true);
                    yb0Var.requestLayout();
                    break;
                }
                break;
            default:
                yb0 yb0Var2 = uz0Var.e;
                if (yb0Var2 != null) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    if (bt1.b(yb0Var2) && uz0Var.e.getCount() > uz0Var.e.getChildCount() && uz0Var.e.getChildCount() <= uz0Var.o) {
                        uz0Var.B.setInputMethodMode(2);
                        uz0Var.f();
                        break;
                    }
                }
                break;
        }
    }
}
