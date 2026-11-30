package a;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.omarea.vtools.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class zd0 extends LinearLayout {
    public static final /* synthetic */ int y = 0;
    public final TextInputLayout c;
    public final FrameLayout d;
    public final CheckableImageButton e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public View.OnLongClickListener h;
    public final CheckableImageButton i;
    public final rv0 j;
    public int k;
    public final LinkedHashSet l;
    public ColorStateList m;
    public PorterDuff.Mode n;
    public int o;
    public ImageView.ScaleType p;
    public View.OnLongClickListener q;
    public CharSequence r;
    public final yo s;
    public boolean t;
    public EditText u;
    public final AccessibilityManager v;
    public z w;
    public final xd0 x;

    public zd0(TextInputLayout textInputLayout, ql qlVar) {
        super(textInputLayout.getContext());
        CharSequence A;
        this.k = 0;
        this.l = new LinkedHashSet();
        this.x = new xd0(this);
        yd0 yd0Var = new yd0(this);
        this.v = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.c = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.d = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton a2 = a(this, from, R.id.text_input_error_icon);
        this.e = a2;
        CheckableImageButton a3 = a(frameLayout, from, R.id.text_input_end_icon);
        this.i = a3;
        rv0 rv0Var = new rv0();
        rv0Var.e = new SparseArray();
        rv0Var.f = this;
        rv0Var.c = qlVar.x(26, 0);
        rv0Var.d = qlVar.x(50, 0);
        this.j = rv0Var;
        yo yoVar = new yo(getContext(), null);
        this.s = yoVar;
        if (qlVar.C(36)) {
            this.f = q30.R(getContext(), qlVar, 36);
        }
        if (qlVar.C(37)) {
            this.g = q30.Z0(qlVar.o(37, -1), null);
        }
        if (qlVar.C(35)) {
            h(qlVar.l(35));
        }
        a2.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.s(a2, 2);
        a2.setClickable(false);
        a2.setPressable(false);
        a2.setFocusable(false);
        if (!qlVar.C(51)) {
            if (qlVar.C(30)) {
                this.m = q30.R(getContext(), qlVar, 30);
            }
            if (qlVar.C(31)) {
                this.n = q30.Z0(qlVar.o(31, -1), null);
            }
        }
        if (qlVar.C(28)) {
            f(qlVar.o(28, 0));
            if (qlVar.C(25) && a3.getContentDescription() != (A = qlVar.A(25))) {
                a3.setContentDescription(A);
            }
            a3.setCheckable(qlVar.h(24, true));
        } else if (qlVar.C(51)) {
            if (qlVar.C(52)) {
                this.m = q30.R(getContext(), qlVar, 52);
            }
            if (qlVar.C(53)) {
                this.n = q30.Z0(qlVar.o(53, -1), null);
            }
            f(qlVar.h(51, false) ? 1 : 0);
            CharSequence A2 = qlVar.A(49);
            if (a3.getContentDescription() != A2) {
                a3.setContentDescription(A2);
            }
        }
        int k = qlVar.k(27, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (k < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (k != this.o) {
            this.o = k;
            a3.setMinimumWidth(k);
            a3.setMinimumHeight(k);
            a2.setMinimumWidth(k);
            a2.setMinimumHeight(k);
        }
        if (qlVar.C(29)) {
            ImageView.ScaleType L = xk1.L(qlVar.o(29, -1));
            this.p = L;
            a3.setScaleType(L);
            a2.setScaleType(L);
        }
        yoVar.setVisibility(8);
        yoVar.setId(R.id.textinput_suffix_text);
        yoVar.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        bt1.f(yoVar, 1);
        yoVar.setTextAppearance(qlVar.x(70, 0));
        if (qlVar.C(71)) {
            yoVar.setTextColor(qlVar.i(71));
        }
        CharSequence A3 = qlVar.A(69);
        this.r = TextUtils.isEmpty(A3) ? null : A3;
        yoVar.setText(A3);
        m();
        frameLayout.addView(a3);
        addView(yoVar);
        addView(frameLayout);
        addView(a2);
        textInputLayout.e0.add(yd0Var);
        if (textInputLayout.f != null) {
            yd0Var.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new mu(2, this));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i);
        if (q30.E0(getContext())) {
            f11.h((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    public final ae0 b() {
        int i = this.k;
        rv0 rv0Var = this.j;
        SparseArray sparseArray = (SparseArray) rv0Var.e;
        ae0 ae0Var = (ae0) sparseArray.get(i);
        if (ae0Var == null) {
            if (i != -1) {
                int i2 = 1;
                if (i == 0) {
                    ae0Var = new m10((zd0) rv0Var.f, i2);
                } else if (i == 1) {
                    ae0Var = new q71((zd0) rv0Var.f, rv0Var.d);
                } else if (i == 2) {
                    ae0Var = new pw((zd0) rv0Var.f);
                } else {
                    if (i != 3) {
                        throw new IllegalArgumentException(wk1.d("Invalid end icon mode: ", i));
                    }
                    ae0Var = new cc0((zd0) rv0Var.f);
                }
            } else {
                ae0Var = new m10((zd0) rv0Var.f, 0);
            }
            sparseArray.append(i, ae0Var);
        }
        return ae0Var;
    }

    public final boolean c() {
        return this.d.getVisibility() == 0 && this.i.getVisibility() == 0;
    }

    public final boolean d() {
        return this.e.getVisibility() == 0;
    }

    public final void e(boolean z) {
        boolean z2;
        boolean isActivated;
        boolean isChecked;
        ae0 b = b();
        boolean k = b.k();
        CheckableImageButton checkableImageButton = this.i;
        boolean z3 = true;
        if (!k || (isChecked = checkableImageButton.isChecked()) == b.l()) {
            z2 = false;
        } else {
            checkableImageButton.setChecked(!isChecked);
            z2 = true;
        }
        if (!(b instanceof cc0) || (isActivated = checkableImageButton.isActivated()) == b.j()) {
            z3 = z2;
        } else {
            checkableImageButton.setActivated(!isActivated);
        }
        if (z || z3) {
            xk1.h1(this.c, checkableImageButton, this.m);
        }
    }

    public final void f(int i) {
        if (this.k == i) {
            return;
        }
        ae0 b = b();
        z zVar = this.w;
        AccessibilityManager accessibilityManager = this.v;
        if (zVar != null && accessibilityManager != null) {
            y.b(accessibilityManager, zVar);
        }
        this.w = null;
        b.s();
        this.k = i;
        Iterator it = this.l.iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            throw null;
        }
        g(i != 0);
        ae0 b2 = b();
        int i2 = this.j.c;
        if (i2 == 0) {
            i2 = b2.d();
        }
        Drawable V = i2 != 0 ? q30.V(getContext(), i2) : null;
        CheckableImageButton checkableImageButton = this.i;
        checkableImageButton.setImageDrawable(V);
        TextInputLayout textInputLayout = this.c;
        if (V != null) {
            xk1.e(textInputLayout, checkableImageButton, this.m, this.n);
            xk1.h1(textInputLayout, checkableImageButton, this.m);
        }
        int c = b2.c();
        CharSequence text = c != 0 ? getResources().getText(c) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(b2.k());
        if (!b2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        b2.r();
        z h = b2.h();
        this.w = h;
        if (h != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = qt1.f501a;
            if (bt1.b(this)) {
                y.a(accessibilityManager, this.w);
            }
        }
        View.OnClickListener f = b2.f();
        View.OnLongClickListener onLongClickListener = this.q;
        checkableImageButton.setOnClickListener(f);
        xk1.s1(checkableImageButton, onLongClickListener);
        EditText editText = this.u;
        if (editText != null) {
            b2.m(editText);
            i(b2);
        }
        xk1.e(textInputLayout, checkableImageButton, this.m, this.n);
        e(true);
    }

    public final void g(boolean z) {
        if (c() != z) {
            this.i.setVisibility(z ? 0 : 8);
            j();
            l();
            this.c.p();
        }
    }

    public final void h(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.e;
        checkableImageButton.setImageDrawable(drawable);
        k();
        xk1.e(this.c, checkableImageButton, this.f, this.g);
    }

    public final void i(ae0 ae0Var) {
        if (this.u == null) {
            return;
        }
        if (ae0Var.e() != null) {
            this.u.setOnFocusChangeListener(ae0Var.e());
        }
        if (ae0Var.g() != null) {
            this.i.setOnFocusChangeListener(ae0Var.g());
        }
    }

    public final void j() {
        this.d.setVisibility((this.i.getVisibility() != 0 || d()) ? 8 : 0);
        setVisibility((c() || d() || !((this.r == null || this.t) ? 8 : false)) ? 0 : 8);
    }

    public final void k() {
        CheckableImageButton checkableImageButton = this.e;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.c;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.l.q && textInputLayout.m()) ? 0 : 8);
        j();
        l();
        if (this.k != 0) {
            return;
        }
        textInputLayout.p();
    }

    public final void l() {
        int i;
        TextInputLayout textInputLayout = this.c;
        if (textInputLayout.f == null) {
            return;
        }
        if (c() || d()) {
            i = 0;
        } else {
            EditText editText = textInputLayout.f;
            WeakHashMap weakHashMap = qt1.f501a;
            i = zs1.e(editText);
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f.getPaddingTop();
        int paddingBottom = textInputLayout.f.getPaddingBottom();
        WeakHashMap weakHashMap2 = qt1.f501a;
        zs1.k(this.s, dimensionPixelSize, paddingTop, i, paddingBottom);
    }

    public final void m() {
        yo yoVar = this.s;
        int visibility = yoVar.getVisibility();
        int i = (this.r == null || this.t) ? 8 : 0;
        if (visibility != i) {
            b().p(i == 0);
        }
        j();
        yoVar.setVisibility(i);
        this.c.p();
    }
}
