package com.google.android.material.datepicker;

import a.c21;
import a.fc1;
import a.m41;
import a.n41;
import a.of;
import a.v11;
import a.vc1;
import a.vt;
import a.wb1;
import a.zr1;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.vtools.R;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class c extends wb1 {
    public final vt f;
    public final of g;
    public final int h;

    public c(ContextThemeWrapper contextThemeWrapper, vt vtVar, of ofVar) {
        m41 m41Var = vtVar.c;
        m41 m41Var2 = vtVar.f;
        if (m41Var.c.compareTo(m41Var2.c) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (m41Var2.c.compareTo(vtVar.d.c) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int i = n41.f;
        int i2 = v11.i0;
        this.h = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i) + (c21.Z(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f = vtVar;
        this.g = ofVar;
        o();
    }

    @Override // a.wb1
    public final int c() {
        return this.f.i;
    }

    @Override // a.wb1
    public final long d(int i) {
        Calendar b = zr1.b(this.f.c.c);
        b.add(2, i);
        return new m41(b).c.getTimeInMillis();
    }

    @Override // a.wb1
    public final void i(vc1 vc1Var, int i) {
        b bVar = (b) vc1Var;
        vt vtVar = this.f;
        Calendar b = zr1.b(vtVar.c.c);
        b.add(2, i);
        m41 m41Var = new m41(b);
        bVar.u.setText(m41Var.t());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.v.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !m41Var.equals(materialCalendarGridView.a().c)) {
            new n41(m41Var, vtVar);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().getClass();
        throw null;
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, (ViewGroup) recyclerView, false);
        if (!c21.Z(recyclerView.getContext(), android.R.attr.windowFullscreen)) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new fc1(-1, this.h));
        return new b(linearLayout, true);
    }
}
