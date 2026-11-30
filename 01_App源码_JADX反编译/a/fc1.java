package a;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class fc1 extends ViewGroup.MarginLayoutParams {
    public vc1 c;
    public final Rect d;
    public boolean e;
    public boolean f;

    public fc1(int i, int i2) {
        super(i, i2);
        this.d = new Rect();
        this.e = true;
        this.f = false;
    }

    public fc1(fc1 fc1Var) {
        super((ViewGroup.LayoutParams) fc1Var);
        this.d = new Rect();
        this.e = true;
        this.f = false;
    }

    public fc1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new Rect();
        this.e = true;
        this.f = false;
    }

    public fc1(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.d = new Rect();
        this.e = true;
        this.f = false;
    }

    public fc1(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.d = new Rect();
        this.e = true;
        this.f = false;
    }
}
