package a;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class v11<S> extends j81 {
    public static final /* synthetic */ int i0 = 0;
    public int X;
    public vt Y;
    public m41 Z;
    public int a0;
    public wt b0;
    public RecyclerView c0;
    public RecyclerView d0;
    public View e0;
    public View f0;
    public View g0;
    public View h0;

    @Override // a.tm0
    public final void A(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.X);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.Y);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.Z);
    }

    public final void T(m41 m41Var) {
        com.google.android.material.datepicker.c cVar = (com.google.android.material.datepicker.c) this.d0.getAdapter();
        int u = cVar.f.c.u(m41Var);
        int u2 = u - cVar.f.c.u(this.Z);
        boolean z = Math.abs(u2) > 3;
        boolean z2 = u2 > 0;
        this.Z = m41Var;
        if (z && z2) {
            this.d0.i0(u - 3);
            this.d0.post(new q11(this, u));
        } else if (!z) {
            this.d0.post(new q11(this, u));
        } else {
            this.d0.i0(u + 3);
            this.d0.post(new q11(this, u));
        }
    }

    public final void U(int i) {
        this.a0 = i;
        if (i == 2) {
            this.c0.getLayoutManager().z0(this.Z.e - ((dy1) this.c0.getAdapter()).f.Y.c.e);
            this.g0.setVisibility(0);
            this.h0.setVisibility(8);
            this.e0.setVisibility(8);
            this.f0.setVisibility(8);
            return;
        }
        if (i == 1) {
            this.g0.setVisibility(8);
            this.h0.setVisibility(0);
            this.e0.setVisibility(0);
            this.f0.setVisibility(0);
            T(this.Z);
        }
    }

    @Override // a.tm0
    public final void s(Bundle bundle) {
        super.s(bundle);
        if (bundle == null) {
            bundle = this.i;
        }
        this.X = bundle.getInt("THEME_RES_ID_KEY");
        dl1.s(bundle.getParcelable("GRID_SELECTOR_KEY"));
        this.Y = (vt) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        dl1.s(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.Z = (m41) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // a.tm0
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        int i2;
        v61 v61Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(f(), this.X);
        this.b0 = new wt(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        m41 m41Var = this.Y.c;
        int i3 = 1;
        int i4 = 0;
        if (c21.Z(contextThemeWrapper, R.attr.windowFullscreen)) {
            i = com.omarea.vtools.R.layout.mtrl_calendar_vertical;
            i2 = 1;
        } else {
            i = com.omarea.vtools.R.layout.mtrl_calendar_horizontal;
            i2 = 0;
        }
        View inflate = cloneInContext.inflate(i, viewGroup, false);
        Resources resources = M().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.omarea.vtools.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.omarea.vtools.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.omarea.vtools.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.omarea.vtools.R.dimen.mtrl_calendar_days_of_week_height);
        int i5 = n41.f;
        inflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.omarea.vtools.R.dimen.mtrl_calendar_month_vertical_padding) * (i5 - 1)) + (resources.getDimensionPixelSize(com.omarea.vtools.R.dimen.mtrl_calendar_day_height) * i5) + resources.getDimensionPixelOffset(com.omarea.vtools.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) inflate.findViewById(com.omarea.vtools.R.id.mtrl_calendar_days_of_week);
        qt1.o(gridView, new r11(this, i4));
        int i6 = this.Y.g;
        gridView.setAdapter((ListAdapter) (i6 > 0 ? new o30(i6) : new o30()));
        gridView.setNumColumns(m41Var.f);
        gridView.setEnabled(false);
        this.d0 = (RecyclerView) inflate.findViewById(com.omarea.vtools.R.id.mtrl_calendar_months);
        f();
        this.d0.setLayoutManager(new s11(this, i2, i2));
        this.d0.setTag("MONTHS_VIEW_GROUP_TAG");
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c(contextThemeWrapper, this.Y, new of(this));
        this.d0.setAdapter(cVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.omarea.vtools.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) inflate.findViewById(com.omarea.vtools.R.id.mtrl_calendar_year_selector_frame);
        this.c0 = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.c0.setLayoutManager(new GridLayoutManager(integer, 0));
            this.c0.setAdapter(new dy1(this));
            this.c0.i(new t11(this));
        }
        if (inflate.findViewById(com.omarea.vtools.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) inflate.findViewById(com.omarea.vtools.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            int i7 = 2;
            qt1.o(materialButton, new r11(this, i7));
            View findViewById = inflate.findViewById(com.omarea.vtools.R.id.month_navigation_previous);
            this.e0 = findViewById;
            findViewById.setTag("NAVIGATION_PREV_TAG");
            View findViewById2 = inflate.findViewById(com.omarea.vtools.R.id.month_navigation_next);
            this.f0 = findViewById2;
            findViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.g0 = inflate.findViewById(com.omarea.vtools.R.id.mtrl_calendar_year_selector_frame);
            this.h0 = inflate.findViewById(com.omarea.vtools.R.id.mtrl_calendar_day_selector_frame);
            U(1);
            materialButton.setText(this.Z.t());
            this.d0.j(new u11(this, cVar, materialButton));
            materialButton.setOnClickListener(new pl(i7, this));
            this.f0.setOnClickListener(new p11(this, cVar, i3));
            this.e0.setOnClickListener(new p11(this, cVar, i4));
        }
        if (!c21.Z(contextThemeWrapper, R.attr.windowFullscreen) && (recyclerView2 = (v61Var = new v61()).f636a) != (recyclerView = this.d0)) {
            cl1 cl1Var = v61Var.b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.l0;
                if (arrayList != null) {
                    arrayList.remove(cl1Var);
                }
                v61Var.f636a.setOnFlingListener(null);
            }
            v61Var.f636a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                v61Var.f636a.j(cl1Var);
                v61Var.f636a.setOnFlingListener(v61Var);
                new Scroller(v61Var.f636a.getContext(), new DecelerateInterpolator());
                v61Var.f();
            }
        }
        this.d0.i0(cVar.f.c.u(this.Z));
        qt1.o(this.d0, new r11(this, i3));
        return inflate;
    }
}
