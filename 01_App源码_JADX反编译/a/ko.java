package a;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.SpinnerAdapter;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ko extends uz0 implements mo {
    public CharSequence E;
    public ListAdapter F;
    public final Rect G;
    public int H;
    public final /* synthetic */ no I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko(no noVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.I = noVar;
        this.G = new Rect();
        this.q = noVar;
        this.A = true;
        this.B.setFocusable(true);
        this.r = new rl(this, 1, noVar);
    }

    @Override // a.mo
    public final void e(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        xn xnVar = this.B;
        boolean isShowing = xnVar.isShowing();
        s();
        this.B.setInputMethodMode(2);
        f();
        yb0 yb0Var = this.e;
        yb0Var.setChoiceMode(1);
        fo.d(yb0Var, i);
        fo.c(yb0Var, i2);
        no noVar = this.I;
        int selectedItemPosition = noVar.getSelectedItemPosition();
        yb0 yb0Var2 = this.e;
        if (xnVar.isShowing() && yb0Var2 != null) {
            yb0Var2.setListSelectionHidden(false);
            yb0Var2.setSelection(selectedItemPosition);
            if (yb0Var2.getChoiceMode() != 0) {
                yb0Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = noVar.getViewTreeObserver()) == null) {
            return;
        }
        lu luVar = new lu(3, this);
        viewTreeObserver.addOnGlobalLayoutListener(luVar);
        this.B.setOnDismissListener(new jo(this, luVar));
    }

    @Override // a.mo
    public final CharSequence j() {
        return this.E;
    }

    @Override // a.mo
    public final void l(CharSequence charSequence) {
        this.E = charSequence;
    }

    @Override // a.uz0, a.mo
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.F = listAdapter;
    }

    @Override // a.mo
    public final void p(int i) {
        this.H = i;
    }

    public final void s() {
        int i;
        xn xnVar = this.B;
        Drawable background = xnVar.getBackground();
        no noVar = this.I;
        if (background != null) {
            background.getPadding(noVar.j);
            boolean a2 = hv1.a(noVar);
            Rect rect = noVar.j;
            i = a2 ? rect.right : -rect.left;
        } else {
            Rect rect2 = noVar.j;
            rect2.right = 0;
            rect2.left = 0;
            i = 0;
        }
        int paddingLeft = noVar.getPaddingLeft();
        int paddingRight = noVar.getPaddingRight();
        int width = noVar.getWidth();
        int i2 = noVar.i;
        if (i2 == -2) {
            int a3 = noVar.a((SpinnerAdapter) this.F, xnVar.getBackground());
            int i3 = noVar.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = noVar.j;
            int i4 = (i3 - rect3.left) - rect3.right;
            if (a3 > i4) {
                a3 = i4;
            }
            r(Math.max(a3, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        this.h = hv1.a(noVar) ? (((width - paddingRight) - this.g) - this.H) + i : paddingLeft + this.H + i;
    }
}
