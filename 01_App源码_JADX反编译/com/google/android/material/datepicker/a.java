package com.google.android.material.datepicker;

import a.n30;
import a.n41;
import a.of;
import a.v11;
import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes.dex */
public final class a implements AdapterView.OnItemClickListener {
    public final /* synthetic */ MaterialCalendarGridView c;
    public final /* synthetic */ c d;

    public a(c cVar, MaterialCalendarGridView materialCalendarGridView) {
        this.d = cVar;
        this.c = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.c;
        n41 a2 = materialCalendarGridView.a();
        if (i < a2.a() || i > a2.c()) {
            return;
        }
        of ofVar = this.d.g;
        long longValue = materialCalendarGridView.a().getItem(i).longValue();
        Object obj = ofVar.c;
        if (longValue < ((n30) ((v11) obj).Y.e).c) {
            return;
        }
        ((v11) obj).getClass();
        throw null;
    }
}
