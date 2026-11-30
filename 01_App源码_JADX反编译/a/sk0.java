package a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class sk0 extends qk0 {
    public StateListAnimator K;

    @Override // a.qk0
    public final float e() {
        return this.s.getElevation();
    }

    @Override // a.qk0
    public final void f(Rect rect) {
        if (((FloatingActionButton) this.t.c).m) {
            super.f(rect);
            return;
        }
        if (this.f) {
            FloatingActionButton floatingActionButton = this.s;
            int sizeDimension = floatingActionButton.getSizeDimension();
            int i = this.k;
            if (sizeDimension < i) {
                int sizeDimension2 = (i - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
                return;
            }
        }
        rect.set(0, 0, 0, 0);
    }

    @Override // a.qk0
    public final void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable drawable;
        f21 s = s();
        this.b = s;
        s.setTintList(colorStateList);
        if (mode != null) {
            this.b.setTintMode(mode);
        }
        f21 f21Var = this.b;
        FloatingActionButton floatingActionButton = this.s;
        f21Var.j(floatingActionButton.getContext());
        if (i > 0) {
            Context context = floatingActionButton.getContext();
            xj1 xj1Var = this.f492a;
            xj1Var.getClass();
            dt dtVar = new dt(xj1Var);
            Object obj = gz.f201a;
            int a2 = fz.a(context, R.color.design_fab_stroke_top_outer_color);
            int a3 = fz.a(context, R.color.design_fab_stroke_top_inner_color);
            int a4 = fz.a(context, R.color.design_fab_stroke_end_inner_color);
            int a5 = fz.a(context, R.color.design_fab_stroke_end_outer_color);
            dtVar.i = a2;
            dtVar.j = a3;
            dtVar.k = a4;
            dtVar.l = a5;
            float f = i;
            if (dtVar.h != f) {
                dtVar.h = f;
                dtVar.b.setStrokeWidth(f * 1.3333f);
                dtVar.n = true;
                dtVar.invalidateSelf();
            }
            if (colorStateList != null) {
                dtVar.m = colorStateList.getColorForState(dtVar.getState(), dtVar.m);
            }
            dtVar.p = colorStateList;
            dtVar.n = true;
            dtVar.invalidateSelf();
            this.d = dtVar;
            dt dtVar2 = this.d;
            dtVar2.getClass();
            f21 f21Var2 = this.b;
            f21Var2.getClass();
            drawable = new LayerDrawable(new Drawable[]{dtVar2, f21Var2});
        } else {
            this.d = null;
            drawable = this.b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(we1.b(colorStateList2), drawable, null);
        this.c = rippleDrawable;
        this.e = rippleDrawable;
    }

    @Override // a.qk0
    public final void h() {
    }

    @Override // a.qk0
    public final void i() {
        q();
    }

    @Override // a.qk0
    public final void j(int[] iArr) {
    }

    @Override // a.qk0
    public final void k(float f, float f2, float f3) {
        FloatingActionButton floatingActionButton = this.s;
        if (floatingActionButton.getStateListAnimator() == this.K) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(qk0.E, r(f, f3));
            stateListAnimator.addState(qk0.F, r(f, f2));
            stateListAnimator.addState(qk0.G, r(f, f2));
            stateListAnimator.addState(qk0.H, r(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f).setDuration(0L));
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(qk0.z);
            stateListAnimator.addState(qk0.I, animatorSet);
            stateListAnimator.addState(qk0.J, r(0.0f, 0.0f));
            this.K = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (o()) {
            q();
        }
    }

    @Override // a.qk0
    public final void m(ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(we1.b(colorStateList));
        } else {
            super.m(colorStateList);
        }
    }

    @Override // a.qk0
    public final boolean o() {
        return ((FloatingActionButton) this.t.c).m || (this.f && this.s.getSizeDimension() < this.k);
    }

    @Override // a.qk0
    public final void p() {
    }

    public final AnimatorSet r(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        FloatingActionButton floatingActionButton = this.s;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(qk0.z);
        return animatorSet;
    }

    public final f21 s() {
        xj1 xj1Var = this.f492a;
        xj1Var.getClass();
        return new rk0(xj1Var);
    }
}
