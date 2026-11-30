package a;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import com.omarea.vtools.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class c21<S> extends k80 {
    public TextView A0;
    public CheckableImageButton B0;
    public f21 C0;
    public Button D0;
    public boolean E0;
    public CharSequence F0;
    public CharSequence G0;
    public final LinkedHashSet m0;
    public final LinkedHashSet n0;
    public int o0;
    public j81 p0;
    public vt q0;
    public v11 r0;
    public int s0;
    public CharSequence t0;
    public boolean u0;
    public int v0;
    public int w0;
    public CharSequence x0;
    public int y0;
    public CharSequence z0;

    public c21() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.m0 = new LinkedHashSet();
        this.n0 = new LinkedHashSet();
    }

    public static int Y(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar c = zr1.c();
        c.set(5, 1);
        Calendar b = zr1.b(c);
        b.get(2);
        b.get(1);
        int maximum = b.getMaximum(7);
        b.getActualMaximum(5);
        b.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean Z(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(q30.p1(R.attr.materialCalendarStyle, context, v11.class.getCanonicalName()).data, new int[]{i});
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    @Override // a.k80, a.tm0
    public final void A(Bundle bundle) {
        super.A(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.o0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        vt vtVar = this.q0;
        tt ttVar = new tt();
        int i = tt.b;
        int i2 = tt.b;
        long j = vtVar.c.h;
        long j2 = vtVar.d.h;
        ttVar.f596a = Long.valueOf(vtVar.f.h);
        int i3 = vtVar.g;
        v11 v11Var = this.r0;
        m41 m41Var = v11Var == null ? null : v11Var.Z;
        if (m41Var != null) {
            ttVar.f596a = Long.valueOf(m41Var.h);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", vtVar.e);
        m41 s = m41.s(j);
        m41 s2 = m41.s(j2);
        ut utVar = (ut) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = ttVar.f596a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new vt(s, s2, utVar, l == null ? null : m41.s(l.longValue()), i3));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.s0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.t0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.w0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.x0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.y0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.z0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a.k80, a.tm0
    public final void B() {
        j81 j81Var;
        px1 px1Var;
        px1 px1Var2;
        WindowInsetsController insetsController;
        WindowInsetsController insetsController2;
        super.B();
        Dialog dialog = this.h0;
        if (dialog == null) {
            throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
        }
        Window window = dialog.getWindow();
        if (this.u0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.C0);
            if (!this.E0) {
                View findViewById = N().findViewById(R.id.fullscreen_header);
                Integer valueOf = findViewById.getBackground() instanceof ColorDrawable ? Integer.valueOf(((ColorDrawable) findViewById.getBackground()).getColor()) : null;
                int i = Build.VERSION.SDK_INT;
                boolean z = false;
                boolean z2 = valueOf == null || valueOf.intValue() == 0;
                int P = q30.P(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z2) {
                    valueOf = Integer.valueOf(P);
                }
                Integer valueOf2 = Integer.valueOf(P);
                if (i >= 30) {
                    jw1.a(window, false);
                } else {
                    iw1.a(window, false);
                }
                window.getContext();
                int d = i < 27 ? yw.d(q30.P(window.getContext(), android.R.attr.navigationBarColor, -16777216), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(d);
                boolean z3 = q30.C0(0) || q30.C0(valueOf.intValue());
                View decorView = window.getDecorView();
                if (Build.VERSION.SDK_INT >= 30) {
                    insetsController2 = window.getInsetsController();
                    qx1 qx1Var = new qx1(insetsController2);
                    qx1Var.f = window;
                    px1Var = qx1Var;
                } else {
                    px1Var = new px1(window, decorView);
                }
                px1Var.v(z3);
                boolean C0 = q30.C0(valueOf2.intValue());
                if (q30.C0(d) || (d == 0 && C0)) {
                    z = true;
                }
                View decorView2 = window.getDecorView();
                if (Build.VERSION.SDK_INT >= 30) {
                    insetsController = window.getInsetsController();
                    qx1 qx1Var2 = new qx1(insetsController);
                    qx1Var2.f = window;
                    px1Var2 = qx1Var2;
                } else {
                    px1Var2 = new px1(window, decorView2);
                }
                px1Var2.u(z);
                int paddingTop = findViewById.getPaddingTop();
                int i2 = findViewById.getLayoutParams().height;
                rv0 rv0Var = new rv0();
                rv0Var.f = this;
                rv0Var.c = i2;
                rv0Var.e = findViewById;
                rv0Var.d = paddingTop;
                WeakHashMap weakHashMap = qt1.f501a;
                et1.u(findViewById, rv0Var);
                this.E0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = j().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.C0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            View decorView3 = window.getDecorView();
            Dialog dialog2 = this.h0;
            if (dialog2 == null) {
                throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
            }
            decorView3.setOnTouchListener(new jv0(dialog2, rect));
        }
        M();
        int i3 = this.o0;
        if (i3 == 0) {
            X();
            throw null;
        }
        X();
        vt vtVar = this.q0;
        v11 v11Var = new v11();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i3);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", vtVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", vtVar.f);
        v11Var.Q(bundle);
        this.r0 = v11Var;
        boolean isChecked = this.B0.isChecked();
        if (isChecked) {
            X();
            vt vtVar2 = this.q0;
            j81Var = new g21();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i3);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", vtVar2);
            j81Var.Q(bundle2);
        } else {
            j81Var = this.r0;
        }
        this.p0 = j81Var;
        this.A0.setText((isChecked && j().getConfiguration().orientation == 2) ? this.G0 : this.F0);
        X();
        f();
        throw null;
    }

    @Override // a.k80, a.tm0
    public final void C() {
        this.p0.W.clear();
        super.C();
    }

    @Override // a.k80
    public final Dialog U() {
        Context M = M();
        M();
        int i = this.o0;
        if (i == 0) {
            X();
            throw null;
        }
        Dialog dialog = new Dialog(M, i);
        Context context = dialog.getContext();
        this.u0 = Z(context, android.R.attr.windowFullscreen);
        int i2 = q30.p1(R.attr.colorSurface, context, c21.class.getCanonicalName()).data;
        f21 f21Var = new f21(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        this.C0 = f21Var;
        f21Var.j(context);
        this.C0.l(ColorStateList.valueOf(i2));
        f21 f21Var2 = this.C0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = qt1.f501a;
        f21Var2.k(et1.i(decorView));
        return dialog;
    }

    public final void X() {
        dl1.s(this.i.getParcelable("DATE_SELECTOR_KEY"));
    }

    @Override // a.k80, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.m0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // a.k80, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.n0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.H;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // a.k80, a.tm0
    public final void s(Bundle bundle) {
        super.s(bundle);
        if (bundle == null) {
            bundle = this.i;
        }
        this.o0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        dl1.s(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.q0 = (vt) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        dl1.s(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.s0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.t0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.v0 = bundle.getInt("INPUT_MODE_KEY");
        this.w0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.x0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.y0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.z0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        CharSequence charSequence = this.t0;
        if (charSequence == null) {
            charSequence = M().getResources().getText(this.s0);
        }
        this.F0 = charSequence;
        if (charSequence != null) {
            CharSequence[] split = TextUtils.split(String.valueOf(charSequence), "\n");
            if (split.length > 1) {
                charSequence = split[0];
            }
        } else {
            charSequence = null;
        }
        this.G0 = charSequence;
    }

    @Override // a.tm0
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(this.u0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = inflate.getContext();
        if (this.u0) {
            inflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(Y(context), -2));
        } else {
            inflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(Y(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(R.id.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = qt1.f501a;
        bt1.f(textView, 1);
        this.B0 = (CheckableImageButton) inflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.A0 = (TextView) inflate.findViewById(R.id.mtrl_picker_title_text);
        this.B0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.B0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, q30.V(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], q30.V(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.B0.setChecked(this.v0 != 0);
        qt1.o(this.B0, null);
        CheckableImageButton checkableImageButton2 = this.B0;
        this.B0.setContentDescription(checkableImageButton2.isChecked() ? checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
        this.B0.setOnClickListener(new b21(this));
        this.D0 = (Button) inflate.findViewById(R.id.confirm_button);
        X();
        throw null;
    }
}
