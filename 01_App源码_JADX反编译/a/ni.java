package a;

import android.widget.CompoundButton;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.fw.FloatMonitorRender;
import com.omarea.vtools.activities.ActivityMonitorDesigner;

/* loaded from: classes.dex */
public final /* synthetic */ class ni implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f411a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ni(int i, int i2, Object obj) {
        this.f411a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i = this.f411a;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                qi qiVar = (qi) obj;
                xk1.A(qiVar, "this$0");
                xk1.A(compoundButton, "<anonymous parameter 0>");
                qiVar.h.put(Integer.valueOf(i2), Boolean.valueOf(z));
                break;
            default:
                ActivityMonitorDesigner activityMonitorDesigner = (ActivityMonitorDesigner) obj;
                ex0[] ex0VarArr = ActivityMonitorDesigner.o;
                xk1.A(activityMonitorDesigner, "this$0");
                xk1.A(compoundButton, "<anonymous parameter 0>");
                FloatMonitorRender q = activityMonitorDesigner.q();
                q.setFlags(z ? q.Q | i2 : q.Q & (~i2));
                activityMonitorDesigner.r();
                break;
        }
    }
}
