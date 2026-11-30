package a;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* loaded from: classes.dex */
public class fx1 extends ex1 {
    public fx1(lx1 lx1Var, WindowInsets windowInsets) {
        super(lx1Var, windowInsets);
    }

    @Override // a.ix1
    public lx1 a() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.c.consumeDisplayCutout();
        return lx1.h(null, consumeDisplayCutout);
    }

    @Override // a.ix1
    public bb0 e() {
        DisplayCutout displayCutout;
        displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new bb0(displayCutout);
    }

    @Override // a.dx1, a.ix1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fx1)) {
            return false;
        }
        fx1 fx1Var = (fx1) obj;
        return Objects.equals(this.c, fx1Var.c) && Objects.equals(this.g, fx1Var.g);
    }

    @Override // a.ix1
    public int hashCode() {
        return this.c.hashCode();
    }
}
