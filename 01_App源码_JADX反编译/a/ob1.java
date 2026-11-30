package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.omarea.vtools.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class ob1 extends ConstraintLayout {
    public final nb1 r;
    public int s;
    public final f21 t;

    /* JADX WARN: Type inference failed for: r6v2, types: [a.nb1] */
    public ob1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        f21 f21Var = new f21();
        this.t = f21Var;
        td1 td1Var = new td1(0.5f);
        wj1 e = f21Var.c.f124a.e();
        e.e = td1Var;
        e.f = td1Var;
        e.g = td1Var;
        e.h = td1Var;
        f21Var.setShapeAppearanceModel(e.a());
        this.t.l(ColorStateList.valueOf(-1));
        f21 f21Var2 = this.t;
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.q(this, f21Var2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lb1.w, R.attr.materialClockStyle, 0);
        this.s = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.r = new Runnable() { // from class: a.nb1
            @Override // java.lang.Runnable
            public final void run() {
                ob1.this.g();
            }
        };
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = qt1.f501a;
            view.setId(zs1.a());
        }
        Handler handler = getHandler();
        if (handler != null) {
            nb1 nb1Var = this.r;
            handler.removeCallbacks(nb1Var);
            handler.post(nb1Var);
        }
    }

    public abstract void g();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        g();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            nb1 nb1Var = this.r;
            handler.removeCallbacks(nb1Var);
            handler.post(nb1Var);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        this.t.l(ColorStateList.valueOf(i));
    }
}
