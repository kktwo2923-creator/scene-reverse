package com.omarea.vtools.activities;

import a.ex0;
import a.fd1;
import a.gu1;
import a.hj;
import a.jj;
import a.mw;
import a.n1;
import a.p5;
import a.va1;
import a.xk1;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.omarea.ui.BlurViewRecyclerView;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ActivityCommandList extends p5 implements hj {
    public static final /* synthetic */ ex0[] f;
    public final gu1 d = xk1.o(this, R.id.list_add_command);
    public final gu1 e = xk1.o(this, R.id.list_commands);

    static {
        va1 va1Var = new va1(ActivityCommandList.class, "list_add_command", "getList_add_command()Landroid/view/View;");
        fd1.f150a.getClass();
        f = new ex0[]{va1Var, new va1(ActivityCommandList.class, "list_commands", "getList_commands()Lcom/omarea/ui/BlurViewRecyclerView;")};
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_command_list);
        setBackArrow();
        this.d.a(f[0]).setOnClickListener(new mw(21, this));
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_command_list));
        ArrayList h = new n1(this, 11).h();
        p().setLayoutManager(new LinearLayoutManager(1));
        BlurViewRecyclerView p = p();
        jj jjVar = new jj(this, h);
        jjVar.h = this;
        p.setAdapter(jjVar);
    }

    public final BlurViewRecyclerView p() {
        return (BlurViewRecyclerView) this.e.a(f[1]);
    }
}
