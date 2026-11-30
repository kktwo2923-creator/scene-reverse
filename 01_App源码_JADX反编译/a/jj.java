package a;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityCommandList;
import com.omarea.vtools.activities.ActivityCustomCommand;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class jj extends wb1 {
    public final Context f;
    public final ArrayList g;
    public hj h;

    public jj(Context context, ArrayList arrayList) {
        xk1.A(context, "context");
        this.f = context;
        this.g = arrayList;
    }

    @Override // a.wb1
    public final int c() {
        return this.g.size();
    }

    @Override // a.wb1
    public final void i(vc1 vc1Var, int i) {
        ij ijVar = (ij) vc1Var;
        h30 p = p(i);
        TextView textView = ijVar.u;
        xk1.x(textView);
        textView.setText(p.c);
        TextView textView2 = ijVar.v;
        xk1.x(textView2);
        textView2.setText(p.d);
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        xk1.A(recyclerView, "parent");
        final int i2 = 0;
        View inflate = LayoutInflater.from(this.f).inflate(R.layout.list_item_command, (ViewGroup) recyclerView, false);
        xk1.z(inflate, "convertView");
        final ij ijVar = new ij(inflate);
        ijVar.u = (TextView) inflate.findViewById(R.id.ItemTitle);
        ijVar.v = (TextView) inflate.findViewById(R.id.ItemText);
        ijVar.w = inflate.findViewById(R.id.action_delete);
        ijVar.x = inflate.findViewById(R.id.action_edit);
        inflate.setOnClickListener(new View.OnClickListener(this) { // from class: a.gj
            public final /* synthetic */ jj d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                ij ijVar2 = ijVar;
                jj jjVar = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(jjVar, "this$0");
                        xk1.A(ijVar2, "$viewHolder");
                        hj hjVar = jjVar.h;
                        if (hjVar != null) {
                            xk1.z(view, "it");
                            int d = ijVar2.d();
                            ActivityCommandList activityCommandList = (ActivityCommandList) hjVar;
                            wb1 adapter = activityCommandList.p().getAdapter();
                            xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.AdapterCommandList");
                            h30 p = ((jj) adapter).p(d);
                            int i4 = w80.f674a;
                            String str = p.c;
                            String str2 = "# " + p.d + "\n\n" + xk1.e1(new File(p.d), gv.f197a);
                            String string = activityCommandList.getString(R.string.btn_test_run);
                            xk1.z(string, "getString(R.string.btn_test_run)");
                            t80 t80Var = new t80(string, new vp(activityCommandList, 20, p), 4);
                            String string2 = activityCommandList.getString(R.string.btn_back);
                            xk1.z(string2, "getString(R.string.btn_back)");
                            nv1.g(activityCommandList, str, str2, t80Var, new t80(string2, (Runnable) null, 6));
                            break;
                        }
                        break;
                    case 1:
                        xk1.A(jjVar, "this$0");
                        xk1.A(ijVar2, "$viewHolder");
                        hj hjVar2 = jjVar.h;
                        if (hjVar2 != null) {
                            xk1.z(view, "it");
                            final int d2 = ijVar2.d();
                            final ActivityCommandList activityCommandList2 = (ActivityCommandList) hjVar2;
                            wb1 adapter2 = activityCommandList2.p().getAdapter();
                            xk1.y(adapter2, "null cannot be cast to non-null type com.omarea.ui.AdapterCommandList");
                            final jj jjVar2 = (jj) adapter2;
                            final h30 p2 = jjVar2.p(d2);
                            int i5 = w80.f674a;
                            String str3 = p2.c;
                            String str4 = p2.d;
                            String string3 = activityCommandList2.getString(R.string.btn_delete);
                            xk1.z(string3, "getString(R.string.btn_delete)");
                            nv1.g(activityCommandList2, str3, str4, new t80(string3, new Runnable() { // from class: a.e6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ex0[] ex0VarArr = ActivityCommandList.f;
                                    xk1.A(ActivityCommandList.this, "this$0");
                                    h30 h30Var = p2;
                                    xk1.A(h30Var, "$item");
                                    jj jjVar3 = jjVar2;
                                    xk1.A(jjVar3, "$adapter");
                                    File file = new File(h30Var.d);
                                    if (file.exists()) {
                                        file.delete();
                                    }
                                    ArrayList arrayList = jjVar3.g;
                                    int i6 = d2;
                                    arrayList.remove(i6);
                                    jjVar3.c.f(i6, 1);
                                }
                            }, 4), null);
                            break;
                        }
                        break;
                    default:
                        xk1.A(jjVar, "this$0");
                        xk1.A(ijVar2, "$viewHolder");
                        hj hjVar3 = jjVar.h;
                        if (hjVar3 != null) {
                            xk1.z(view, "it");
                            int d3 = ijVar2.d();
                            ActivityCommandList activityCommandList3 = (ActivityCommandList) hjVar3;
                            wb1 adapter3 = activityCommandList3.p().getAdapter();
                            xk1.y(adapter3, "null cannot be cast to non-null type com.omarea.ui.AdapterCommandList");
                            h30 p3 = ((jj) adapter3).p(d3);
                            Intent intent = new Intent(activityCommandList3, (Class<?>) ActivityCustomCommand.class);
                            intent.putExtra("command", p3.d);
                            intent.putExtra("name", p3.c);
                            activityCommandList3.startActivity(intent);
                            break;
                        }
                        break;
                }
            }
        });
        View view = ijVar.w;
        if (view != null) {
            final int i3 = 1;
            view.setOnClickListener(new View.OnClickListener(this) { // from class: a.gj
                public final /* synthetic */ jj d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i32 = i3;
                    ij ijVar2 = ijVar;
                    jj jjVar = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.A(jjVar, "this$0");
                            xk1.A(ijVar2, "$viewHolder");
                            hj hjVar = jjVar.h;
                            if (hjVar != null) {
                                xk1.z(view2, "it");
                                int d = ijVar2.d();
                                ActivityCommandList activityCommandList = (ActivityCommandList) hjVar;
                                wb1 adapter = activityCommandList.p().getAdapter();
                                xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.AdapterCommandList");
                                h30 p = ((jj) adapter).p(d);
                                int i4 = w80.f674a;
                                String str = p.c;
                                String str2 = "# " + p.d + "\n\n" + xk1.e1(new File(p.d), gv.f197a);
                                String string = activityCommandList.getString(R.string.btn_test_run);
                                xk1.z(string, "getString(R.string.btn_test_run)");
                                t80 t80Var = new t80(string, new vp(activityCommandList, 20, p), 4);
                                String string2 = activityCommandList.getString(R.string.btn_back);
                                xk1.z(string2, "getString(R.string.btn_back)");
                                nv1.g(activityCommandList, str, str2, t80Var, new t80(string2, (Runnable) null, 6));
                                break;
                            }
                            break;
                        case 1:
                            xk1.A(jjVar, "this$0");
                            xk1.A(ijVar2, "$viewHolder");
                            hj hjVar2 = jjVar.h;
                            if (hjVar2 != null) {
                                xk1.z(view2, "it");
                                final int d2 = ijVar2.d();
                                final ActivityCommandList activityCommandList2 = (ActivityCommandList) hjVar2;
                                wb1 adapter2 = activityCommandList2.p().getAdapter();
                                xk1.y(adapter2, "null cannot be cast to non-null type com.omarea.ui.AdapterCommandList");
                                final jj jjVar2 = (jj) adapter2;
                                final h30 p2 = jjVar2.p(d2);
                                int i5 = w80.f674a;
                                String str3 = p2.c;
                                String str4 = p2.d;
                                String string3 = activityCommandList2.getString(R.string.btn_delete);
                                xk1.z(string3, "getString(R.string.btn_delete)");
                                nv1.g(activityCommandList2, str3, str4, new t80(string3, new Runnable() { // from class: a.e6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ex0[] ex0VarArr = ActivityCommandList.f;
                                        xk1.A(ActivityCommandList.this, "this$0");
                                        h30 h30Var = p2;
                                        xk1.A(h30Var, "$item");
                                        jj jjVar3 = jjVar2;
                                        xk1.A(jjVar3, "$adapter");
                                        File file = new File(h30Var.d);
                                        if (file.exists()) {
                                            file.delete();
                                        }
                                        ArrayList arrayList = jjVar3.g;
                                        int i6 = d2;
                                        arrayList.remove(i6);
                                        jjVar3.c.f(i6, 1);
                                    }
                                }, 4), null);
                                break;
                            }
                            break;
                        default:
                            xk1.A(jjVar, "this$0");
                            xk1.A(ijVar2, "$viewHolder");
                            hj hjVar3 = jjVar.h;
                            if (hjVar3 != null) {
                                xk1.z(view2, "it");
                                int d3 = ijVar2.d();
                                ActivityCommandList activityCommandList3 = (ActivityCommandList) hjVar3;
                                wb1 adapter3 = activityCommandList3.p().getAdapter();
                                xk1.y(adapter3, "null cannot be cast to non-null type com.omarea.ui.AdapterCommandList");
                                h30 p3 = ((jj) adapter3).p(d3);
                                Intent intent = new Intent(activityCommandList3, (Class<?>) ActivityCustomCommand.class);
                                intent.putExtra("command", p3.d);
                                intent.putExtra("name", p3.c);
                                activityCommandList3.startActivity(intent);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        View view2 = ijVar.x;
        if (view2 != null) {
            final int i4 = 2;
            view2.setOnClickListener(new View.OnClickListener(this) { // from class: a.gj
                public final /* synthetic */ jj d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view22) {
                    int i32 = i4;
                    ij ijVar2 = ijVar;
                    jj jjVar = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.A(jjVar, "this$0");
                            xk1.A(ijVar2, "$viewHolder");
                            hj hjVar = jjVar.h;
                            if (hjVar != null) {
                                xk1.z(view22, "it");
                                int d = ijVar2.d();
                                ActivityCommandList activityCommandList = (ActivityCommandList) hjVar;
                                wb1 adapter = activityCommandList.p().getAdapter();
                                xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.AdapterCommandList");
                                h30 p = ((jj) adapter).p(d);
                                int i42 = w80.f674a;
                                String str = p.c;
                                String str2 = "# " + p.d + "\n\n" + xk1.e1(new File(p.d), gv.f197a);
                                String string = activityCommandList.getString(R.string.btn_test_run);
                                xk1.z(string, "getString(R.string.btn_test_run)");
                                t80 t80Var = new t80(string, new vp(activityCommandList, 20, p), 4);
                                String string2 = activityCommandList.getString(R.string.btn_back);
                                xk1.z(string2, "getString(R.string.btn_back)");
                                nv1.g(activityCommandList, str, str2, t80Var, new t80(string2, (Runnable) null, 6));
                                break;
                            }
                            break;
                        case 1:
                            xk1.A(jjVar, "this$0");
                            xk1.A(ijVar2, "$viewHolder");
                            hj hjVar2 = jjVar.h;
                            if (hjVar2 != null) {
                                xk1.z(view22, "it");
                                final int d2 = ijVar2.d();
                                final ActivityCommandList activityCommandList2 = (ActivityCommandList) hjVar2;
                                wb1 adapter2 = activityCommandList2.p().getAdapter();
                                xk1.y(adapter2, "null cannot be cast to non-null type com.omarea.ui.AdapterCommandList");
                                final jj jjVar2 = (jj) adapter2;
                                final h30 p2 = jjVar2.p(d2);
                                int i5 = w80.f674a;
                                String str3 = p2.c;
                                String str4 = p2.d;
                                String string3 = activityCommandList2.getString(R.string.btn_delete);
                                xk1.z(string3, "getString(R.string.btn_delete)");
                                nv1.g(activityCommandList2, str3, str4, new t80(string3, new Runnable() { // from class: a.e6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ex0[] ex0VarArr = ActivityCommandList.f;
                                        xk1.A(ActivityCommandList.this, "this$0");
                                        h30 h30Var = p2;
                                        xk1.A(h30Var, "$item");
                                        jj jjVar3 = jjVar2;
                                        xk1.A(jjVar3, "$adapter");
                                        File file = new File(h30Var.d);
                                        if (file.exists()) {
                                            file.delete();
                                        }
                                        ArrayList arrayList = jjVar3.g;
                                        int i6 = d2;
                                        arrayList.remove(i6);
                                        jjVar3.c.f(i6, 1);
                                    }
                                }, 4), null);
                                break;
                            }
                            break;
                        default:
                            xk1.A(jjVar, "this$0");
                            xk1.A(ijVar2, "$viewHolder");
                            hj hjVar3 = jjVar.h;
                            if (hjVar3 != null) {
                                xk1.z(view22, "it");
                                int d3 = ijVar2.d();
                                ActivityCommandList activityCommandList3 = (ActivityCommandList) hjVar3;
                                wb1 adapter3 = activityCommandList3.p().getAdapter();
                                xk1.y(adapter3, "null cannot be cast to non-null type com.omarea.ui.AdapterCommandList");
                                h30 p3 = ((jj) adapter3).p(d3);
                                Intent intent = new Intent(activityCommandList3, (Class<?>) ActivityCustomCommand.class);
                                intent.putExtra("command", p3.d);
                                intent.putExtra("name", p3.c);
                                activityCommandList3.startActivity(intent);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        return ijVar;
    }

    public final h30 p(int i) {
        Object obj = this.g.get(i);
        xk1.z(obj, "items[position]");
        return (h30) obj;
    }
}
