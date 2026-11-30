package a;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import com.omarea.vtools.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class cc0 extends ae0 {
    public final int e;
    public final int f;
    public final TimeInterpolator g;
    public AutoCompleteTextView h;
    public final mw i;
    public final nw j;
    public final l6 k;
    public boolean l;
    public boolean m;
    public boolean n;
    public long o;
    public AccessibilityManager p;
    public ValueAnimator q;
    public ValueAnimator r;

    public cc0(zd0 zd0Var) {
        super(zd0Var);
        int i = 1;
        this.i = new mw(i, this);
        this.j = new nw(i, this);
        this.k = new l6(this);
        this.o = Long.MAX_VALUE;
        this.f = q30.n1(zd0Var.getContext(), R.attr.motionDurationShort3, 67);
        this.e = q30.n1(zd0Var.getContext(), R.attr.motionDurationShort3, 50);
        this.g = q30.o1(zd0Var.getContext(), R.attr.motionEasingLinearInterpolator, hm.f217a);
    }

    @Override // a.ae0
    public final void a() {
        if (this.p.isTouchExplorationEnabled() && this.h.getInputType() != 0 && !this.d.hasFocus()) {
            this.h.dismissDropDown();
        }
        this.h.post(new lx(7, this));
    }

    @Override // a.ae0
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // a.ae0
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // a.ae0
    public final View.OnFocusChangeListener e() {
        return this.j;
    }

    @Override // a.ae0
    public final View.OnClickListener f() {
        return this.i;
    }

    @Override // a.ae0
    public final z h() {
        return this.k;
    }

    @Override // a.ae0
    public final boolean i(int i) {
        return i != 0;
    }

    @Override // a.ae0
    public final boolean j() {
        return this.l;
    }

    @Override // a.ae0
    public final boolean l() {
        return this.n;
    }

    @Override // a.ae0
    public final void m(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new ac0(0, this));
        this.h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: a.bc0
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                cc0 cc0Var = cc0.this;
                cc0Var.m = true;
                cc0Var.o = System.currentTimeMillis();
                cc0Var.t(false);
            }
        });
        this.h.setThreshold(0);
        TextInputLayout textInputLayout = this.f21a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (editText.getInputType() == 0 && this.p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = qt1.f501a;
            ys1.s(this.d, 2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // a.ae0
    public final void n(i0 i0Var) {
        if (this.h.getInputType() == 0) {
            i0Var.g(Spinner.class.getName());
        }
        AccessibilityNodeInfo accessibilityNodeInfo = i0Var.f230a;
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // a.ae0
    public final void o(AccessibilityEvent accessibilityEvent) {
        if (this.p.isEnabled() && this.h.getInputType() == 0) {
            boolean z = accessibilityEvent.getEventType() == 32768 && this.n && !this.h.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z) {
                u();
                this.m = true;
                this.o = System.currentTimeMillis();
            }
        }
    }

    @Override // a.ae0
    public final void r() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.setDuration(this.f);
        int i = 0;
        ofFloat.addUpdateListener(new zb0(i, this));
        this.r = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration(this.e);
        ofFloat2.addUpdateListener(new zb0(i, this));
        this.q = ofFloat2;
        ofFloat2.addListener(new j1(7, this));
        this.p = (AccessibilityManager) this.c.getSystemService("accessibility");
    }

    @Override // a.ae0
    public final void s() {
        AutoCompleteTextView autoCompleteTextView = this.h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.h.setOnDismissListener(null);
        }
    }

    public final void t(boolean z) {
        if (this.n != z) {
            this.n = z;
            this.r.cancel();
            this.q.start();
        }
    }

    public final void u() {
        if (this.h == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.o;
        if (currentTimeMillis < 0 || currentTimeMillis > 300) {
            this.m = false;
        }
        if (this.m) {
            this.m = false;
            return;
        }
        t(!this.n);
        if (!this.n) {
            this.h.dismissDropDown();
        } else {
            this.h.requestFocus();
            this.h.showDropDown();
        }
    }
}
