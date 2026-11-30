package a;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class pw extends ae0 {
    public final int e;
    public final int f;
    public final TimeInterpolator g;
    public final TimeInterpolator h;
    public EditText i;
    public final mw j;
    public final nw k;
    public AnimatorSet l;
    public ValueAnimator m;

    public pw(zd0 zd0Var) {
        super(zd0Var);
        int i = 0;
        this.j = new mw(i, this);
        this.k = new nw(i, this);
        this.e = q30.n1(zd0Var.getContext(), R.attr.motionDurationShort3, 100);
        this.f = q30.n1(zd0Var.getContext(), R.attr.motionDurationShort3, 150);
        this.g = q30.o1(zd0Var.getContext(), R.attr.motionEasingLinearInterpolator, hm.f217a);
        this.h = q30.o1(zd0Var.getContext(), R.attr.motionEasingEmphasizedInterpolator, hm.d);
    }

    @Override // a.ae0
    public final void a() {
        if (this.b.r != null) {
            return;
        }
        t(u());
    }

    @Override // a.ae0
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // a.ae0
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // a.ae0
    public final View.OnFocusChangeListener e() {
        return this.k;
    }

    @Override // a.ae0
    public final View.OnClickListener f() {
        return this.j;
    }

    @Override // a.ae0
    public final View.OnFocusChangeListener g() {
        return this.k;
    }

    @Override // a.ae0
    public final void m(EditText editText) {
        this.i = editText;
        this.f21a.setEndIconVisible(u());
    }

    @Override // a.ae0
    public final void p(boolean z) {
        if (this.b.r == null) {
            return;
        }
        t(z);
    }

    @Override // a.ae0
    public final void r() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(this.h);
        ofFloat.setDuration(this.f);
        final int i = 0;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: a.lw
            public final /* synthetic */ pw b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2 = i;
                pw pwVar = this.b;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        pwVar.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = pwVar.d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                    default:
                        pwVar.getClass();
                        pwVar.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        ofFloat2.setInterpolator(timeInterpolator);
        int i2 = this.e;
        ofFloat2.setDuration(i2);
        final int i3 = 1;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: a.lw
            public final /* synthetic */ pw b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i3;
                pw pwVar = this.b;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        pwVar.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = pwVar.d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                    default:
                        pwVar.getClass();
                        pwVar.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.l = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2);
        this.l.addListener(new ow(this, i));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat3.setInterpolator(timeInterpolator);
        ofFloat3.setDuration(i2);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: a.lw
            public final /* synthetic */ pw b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i22 = i3;
                pw pwVar = this.b;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        pwVar.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = pwVar.d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                    default:
                        pwVar.getClass();
                        pwVar.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                }
            }
        });
        this.m = ofFloat3;
        ofFloat3.addListener(new ow(this, i3));
    }

    @Override // a.ae0
    public final void s() {
        EditText editText = this.i;
        if (editText != null) {
            editText.post(new lx(6, this));
        }
    }

    public final void t(boolean z) {
        boolean z2 = this.b.c() == z;
        if (z && !this.l.isRunning()) {
            this.m.cancel();
            this.l.start();
            if (z2) {
                this.l.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.l.cancel();
        this.m.start();
        if (z2) {
            this.m.end();
        }
    }

    public final boolean u() {
        EditText editText = this.i;
        return editText != null && (editText.hasFocus() || this.d.hasFocus()) && this.i.getText().length() > 0;
    }
}
