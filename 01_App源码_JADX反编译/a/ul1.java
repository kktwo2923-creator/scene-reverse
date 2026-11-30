package a;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.omarea.vtools.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class ul1 extends LinearLayout {
    public final TextInputLayout c;
    public final yo d;
    public CharSequence e;
    public final CheckableImageButton f;
    public ColorStateList g;
    public PorterDuff.Mode h;
    public int i;
    public ImageView.ScaleType j;
    public View.OnLongClickListener k;
    public boolean l;

    public ul1(TextInputLayout textInputLayout, ql qlVar) {
        super(textInputLayout.getContext());
        CharSequence A;
        this.c = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f = checkableImageButton;
        yo yoVar = new yo(getContext(), null);
        this.d = yoVar;
        if (q30.E0(getContext())) {
            f11.g((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        View.OnLongClickListener onLongClickListener = this.k;
        checkableImageButton.setOnClickListener(null);
        xk1.s1(checkableImageButton, onLongClickListener);
        this.k = null;
        checkableImageButton.setOnLongClickListener(null);
        xk1.s1(checkableImageButton, null);
        if (qlVar.C(67)) {
            this.g = q30.R(getContext(), qlVar, 67);
        }
        if (qlVar.C(68)) {
            this.h = q30.Z0(qlVar.o(68, -1), null);
        }
        if (qlVar.C(64)) {
            a(qlVar.l(64));
            if (qlVar.C(63) && checkableImageButton.getContentDescription() != (A = qlVar.A(63))) {
                checkableImageButton.setContentDescription(A);
            }
            checkableImageButton.setCheckable(qlVar.h(62, true));
        }
        int k = qlVar.k(65, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (k < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (k != this.i) {
            this.i = k;
            checkableImageButton.setMinimumWidth(k);
            checkableImageButton.setMinimumHeight(k);
        }
        if (qlVar.C(66)) {
            ImageView.ScaleType L = xk1.L(qlVar.o(66, -1));
            this.j = L;
            checkableImageButton.setScaleType(L);
        }
        yoVar.setVisibility(8);
        yoVar.setId(R.id.textinput_prefix_text);
        yoVar.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = qt1.f501a;
        bt1.f(yoVar, 1);
        yoVar.setTextAppearance(qlVar.x(58, 0));
        if (qlVar.C(59)) {
            yoVar.setTextColor(qlVar.i(59));
        }
        CharSequence A2 = qlVar.A(57);
        this.e = TextUtils.isEmpty(A2) ? null : A2;
        yoVar.setText(A2);
        d();
        addView(checkableImageButton);
        addView(yoVar);
    }

    public final void a(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.g;
            PorterDuff.Mode mode = this.h;
            TextInputLayout textInputLayout = this.c;
            xk1.e(textInputLayout, checkableImageButton, colorStateList, mode);
            b(true);
            xk1.h1(textInputLayout, checkableImageButton, this.g);
            return;
        }
        b(false);
        View.OnLongClickListener onLongClickListener = this.k;
        checkableImageButton.setOnClickListener(null);
        xk1.s1(checkableImageButton, onLongClickListener);
        this.k = null;
        checkableImageButton.setOnLongClickListener(null);
        xk1.s1(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void b(boolean z) {
        CheckableImageButton checkableImageButton = this.f;
        if ((checkableImageButton.getVisibility() == 0) != z) {
            checkableImageButton.setVisibility(z ? 0 : 8);
            c();
            d();
        }
    }

    public final void c() {
        int f;
        EditText editText = this.c.f;
        if (editText == null) {
            return;
        }
        if (this.f.getVisibility() == 0) {
            f = 0;
        } else {
            WeakHashMap weakHashMap = qt1.f501a;
            f = zs1.f(editText);
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = qt1.f501a;
        zs1.k(this.d, f, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void d() {
        int i = (this.e == null || this.l) ? 8 : 0;
        setVisibility((this.f.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.d.setVisibility(i);
        this.c.p();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c();
    }
}
