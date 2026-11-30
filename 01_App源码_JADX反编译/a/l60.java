package a;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.common.ui.Tags;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ChargeStatSession;
import com.omarea.model.PowerStatSession;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class l60 extends l80 {
    public final /* synthetic */ int o0;
    public final Activity p0;
    public final int q0;
    public final wr0 r0;
    public final fv s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l60(p5 p5Var, so1 so1Var, int i, p20 p20Var, int i2) {
        super(R.layout.list_battery, so1Var.f553a);
        this.o0 = i2;
        if (i2 != 1) {
            xk1.A(so1Var, "themeMode");
            this.p0 = p5Var;
            this.q0 = i;
            this.r0 = p20Var;
            this.s0 = fv.g();
            return;
        }
        xk1.A(so1Var, "themeMode");
        super(R.layout.list_battery, so1Var.f553a);
        this.p0 = p5Var;
        this.q0 = i;
        this.r0 = p20Var;
        this.s0 = fv.f();
    }

    /* JADX WARN: Type inference failed for: r14v1, types: [a.h60, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r7v5, types: [a.h60, java.lang.Runnable] */
    @Override // a.l80, a.tm0
    public final void D(View view, Bundle bundle) {
        int i = this.o0;
        int i2 = -1;
        int i3 = this.q0;
        fv fvVar = this.s0;
        final int i4 = 1;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(view, "view");
                super.D(view, bundle);
                ArrayList l = fvVar.l();
                if (l.size() > 1) {
                    uw.q2(l, new vz(28));
                }
                view.findViewById(R.id.list_empty).setVisibility(l.isEmpty() ? 0 : 8);
                RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.list);
                recyclerView.getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager(1));
                Context context = recyclerView.getContext();
                xk1.z(context, "context");
                Iterator it = l.iterator();
                int i5 = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (((PowerStatSession) it.next()).session == i3) {
                            i2 = i5;
                        } else {
                            i5++;
                        }
                    }
                }
                mk mkVar = new mk(context, l, i2);
                mkVar.p = new k60(this, mkVar, 0);
                mkVar.o = new k60(this, mkVar, 1);
                recyclerView.setAdapter(mkVar);
                final zc1 zc1Var = new zc1();
                final View findViewById = view.findViewById(R.id.delete_confirm);
                final View findViewById2 = view.findViewById(R.id.delete);
                final int i6 = 0;
                ?? r14 = new Runnable() { // from class: a.h60
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i7 = i6;
                        View view2 = findViewById;
                        View view3 = findViewById2;
                        zc1 zc1Var2 = zc1Var;
                        switch (i7) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(zc1Var2, "$editing");
                                zc1Var2.c = false;
                                view3.setVisibility(0);
                                view2.setVisibility(8);
                                break;
                            default:
                                xk1.A(zc1Var2, "$editing");
                                zc1Var2.c = false;
                                view3.setVisibility(0);
                                view2.setVisibility(8);
                                break;
                        }
                    }
                };
                Tags tags = (Tags) view.findViewById(R.id.tags);
                String[] strArr = {m(R.string.power_all), "≤ 1H", "≤ 3H", "≤ 5H"};
                pb1 a2 = tags.a(strArr, 0);
                a2.b = new y20(a2, recyclerView, zc1Var, this, strArr, r14, 1);
                final int i7 = 0;
                findViewById2.setOnClickListener(new View.OnClickListener() { // from class: a.i60
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i8 = i7;
                        View view3 = findViewById;
                        View view4 = findViewById2;
                        zc1 zc1Var2 = zc1Var;
                        switch (i8) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(zc1Var2, "$editing");
                                zc1Var2.c = true;
                                view4.setVisibility(8);
                                view3.setVisibility(0);
                                break;
                            default:
                                xk1.A(zc1Var2, "$editing");
                                zc1Var2.c = true;
                                view4.setVisibility(8);
                                view3.setVisibility(0);
                                break;
                        }
                    }
                });
                findViewById.setOnClickListener(new j60(r14, 0));
                recyclerView.setVisibility(l.isEmpty() ^ true ? 0 : 8);
                break;
            default:
                xk1.A(view, "view");
                super.D(view, bundle);
                ArrayList l2 = fvVar.l();
                if (l2.size() > 1) {
                    uw.q2(l2, new jq0(1));
                }
                view.findViewById(R.id.list_empty).setVisibility(l2.isEmpty() ? 0 : 8);
                RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R.id.list);
                recyclerView2.getContext();
                recyclerView2.setLayoutManager(new LinearLayoutManager(1));
                Context context2 = recyclerView2.getContext();
                xk1.z(context2, "context");
                Iterator it2 = l2.iterator();
                int i8 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        if (((ChargeStatSession) it2.next()).session == i3) {
                            i2 = i8;
                        } else {
                            i8++;
                        }
                    }
                }
                fj fjVar = new fj(context2, l2, i2);
                fjVar.p = new m60(this, fjVar, 0);
                fjVar.o = new m60(this, fjVar, 1);
                recyclerView2.setAdapter(fjVar);
                final zc1 zc1Var2 = new zc1();
                final View findViewById3 = view.findViewById(R.id.delete_confirm);
                final View findViewById4 = view.findViewById(R.id.delete);
                ?? r7 = new Runnable() { // from class: a.h60
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i72 = i4;
                        View view2 = findViewById3;
                        View view3 = findViewById4;
                        zc1 zc1Var22 = zc1Var2;
                        switch (i72) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(zc1Var22, "$editing");
                                zc1Var22.c = false;
                                view3.setVisibility(0);
                                view2.setVisibility(8);
                                break;
                            default:
                                xk1.A(zc1Var22, "$editing");
                                zc1Var22.c = false;
                                view3.setVisibility(0);
                                view2.setVisibility(8);
                                break;
                        }
                    }
                };
                Tags tags2 = (Tags) view.findViewById(R.id.tags);
                String[] strArr2 = {m(R.string.power_all), "≤ 20%", "≤ 50%", "≤ 80%"};
                pb1 a3 = tags2.a(strArr2, 0);
                a3.b = new y20(a3, recyclerView2, zc1Var2, this, strArr2, r7, 2);
                final int i9 = 1;
                findViewById4.setOnClickListener(new View.OnClickListener() { // from class: a.i60
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i82 = i9;
                        View view3 = findViewById3;
                        View view4 = findViewById4;
                        zc1 zc1Var22 = zc1Var2;
                        switch (i82) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(zc1Var22, "$editing");
                                zc1Var22.c = true;
                                view4.setVisibility(8);
                                view3.setVisibility(0);
                                break;
                            default:
                                xk1.A(zc1Var22, "$editing");
                                zc1Var22.c = true;
                                view4.setVisibility(8);
                                view3.setVisibility(0);
                                break;
                        }
                    }
                });
                findViewById3.setOnClickListener(new j60(r7, 1));
                recyclerView2.setVisibility(l2.isEmpty() ^ true ? 0 : 8);
                break;
        }
    }
}
