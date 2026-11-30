package a;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes.dex */
public abstract class sg1 extends View {
    public final ym1 c;
    public final ym1 d;
    public final ym1 e;
    public final ym1 f;
    public final ym1 g;
    public final ym1 h;
    public final ym1 i;
    public final ym1 j;
    public final ym1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.c = new ym1(new rg1(this, 3));
        this.d = new ym1(new rg1(this, 8));
        this.e = new ym1(new rg1(this, 4));
        this.f = new ym1(new rg1(this, 6));
        this.g = new ym1(new rg1(this, 5));
        this.h = new ym1(new rg1(this, 7));
        this.i = new ym1(new rg1(this, 0));
        this.j = new ym1(new rg1(this, 2));
        this.k = new ym1(new rg1(this, 1));
    }

    public final int getColorAccent() {
        return ((Number) this.i.a()).intValue();
    }

    public final int getColorPrimary() {
        return ((Number) this.k.a()).intValue();
    }

    public final int getColorSecondary() {
        return ((Number) this.j.a()).intValue();
    }

    public final int getFull() {
        return ((Number) this.c.a()).intValue();
    }

    public final int getHigh() {
        return ((Number) this.e.a()).intValue();
    }

    public final int getLow() {
        return ((Number) this.g.a()).intValue();
    }

    public final int getMiddle() {
        return ((Number) this.f.a()).intValue();
    }

    public final int getNone() {
        return ((Number) this.h.a()).intValue();
    }

    public final int getVeryHigh() {
        return ((Number) this.d.a()).intValue();
    }
}
