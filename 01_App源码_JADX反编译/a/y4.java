package a;

import android.text.Editable;
import android.view.KeyEvent;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityApplications;

/* loaded from: classes.dex */
public final /* synthetic */ class y4 implements TextView.OnEditorActionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f736a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y4(Object obj, int i, Object obj2) {
        this.f736a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2 = this.f736a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ActivityApplications activityApplications = (ActivityApplications) obj2;
                ed1 ed1Var = (ed1) obj;
                ex0[] ex0VarArr = ActivityApplications.o;
                xk1.A(activityApplications, "this$0");
                xk1.A(ed1Var, "$appState");
                if (i != 3 && i != 5 && i != 6) {
                    return true;
                }
                Editable text = activityApplications.q().getText();
                xk1.z(text, "apps_search_box.text");
                activityApplications.t(text, (en0) ed1Var.c);
                return true;
            default:
                hm1 hm1Var = (hm1) obj2;
                TextView textView2 = (TextView) obj;
                xk1.A(hm1Var, "this$0");
                if (i != 5 && i != 6) {
                    return false;
                }
                hm1Var.j(textView2.getText().toString());
                return false;
        }
    }
}
