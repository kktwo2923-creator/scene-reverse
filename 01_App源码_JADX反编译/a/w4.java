package a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppXposedDetails;

/* loaded from: classes.dex */
public final /* synthetic */ class w4 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityAppXposedDetails d;

    public /* synthetic */ w4(ActivityAppXposedDetails activityAppXposedDetails, int i) {
        this.c = i;
        this.d = activityAppXposedDetails;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        ActivityAppXposedDetails activityAppXposedDetails = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityAppXposedDetails.s;
                xk1.A(activityAppXposedDetails, "this$0");
                activityAppXposedDetails.s();
                break;
            case 1:
                ex0[] ex0VarArr2 = ActivityAppXposedDetails.s;
                xk1.A(activityAppXposedDetails, "this$0");
                activityAppXposedDetails.getOnBackPressedDispatcher().b();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr3 = ActivityAppXposedDetails.s;
                xk1.A(activityAppXposedDetails, "this$0");
                try {
                    activityAppXposedDetails.t();
                    activityAppXposedDetails.startActivity(activityAppXposedDetails.getPackageManager().getLaunchIntentForPackage(activityAppXposedDetails.m));
                    break;
                } catch (Exception unused) {
                    Toast.makeText(activityAppXposedDetails.getApplicationContext(), activityAppXposedDetails.getString(R.string.start_app_fail), 0).show();
                    return;
                }
            case 3:
                ex0[] ex0VarArr4 = ActivityAppXposedDetails.s;
                xk1.A(activityAppXposedDetails, "this$0");
                xx1 r = activityAppXposedDetails.r();
                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                r.c = ((Switch) view).isChecked();
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr5 = ActivityAppXposedDetails.s;
                xk1.A(activityAppXposedDetails, "this$0");
                xx1 r2 = activityAppXposedDetails.r();
                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                r2.d = ((Switch) view).isChecked();
                break;
            case 5:
                ex0[] ex0VarArr6 = ActivityAppXposedDetails.s;
                xk1.A(activityAppXposedDetails, "this$0");
                xx1 r3 = activityAppXposedDetails.r();
                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                r3.e = ((Switch) view).isChecked();
                break;
            default:
                ex0[] ex0VarArr7 = ActivityAppXposedDetails.s;
                xk1.A(activityAppXposedDetails, "this$0");
                ed1 ed1Var = new ed1();
                View inflate = activityAppXposedDetails.getLayoutInflater().inflate(R.layout.dialog_dpi_input, (ViewGroup) null);
                EditText editText = (EditText) inflate.findViewById(R.id.input_dpi);
                editText.setFilters(new nv0[]{new nv0()});
                if (activityAppXposedDetails.r().b >= 96) {
                    editText.setText(String.valueOf(activityAppXposedDetails.r().b));
                }
                int i2 = w80.f674a;
                String string = activityAppXposedDetails.getString(R.string.xp_dpi_input);
                xk1.z(string, "getString(R.string.xp_dpi_input)");
                String string2 = activityAppXposedDetails.getString(R.string.btn_confirm);
                xk1.z(string2, "getString(R.string.btn_confirm)");
                t80 t80Var = new t80(string2, (Runnable) new yc0(editText, activityAppXposedDetails, ed1Var, 12), false);
                String string3 = activityAppXposedDetails.getString(R.string.btn_cancel);
                xk1.z(string3, "getString(R.string.btn_cancel)");
                ed1Var.c = nv1.h(activityAppXposedDetails, string, "", inflate, t80Var, new t80(string3, (Runnable) null, 6));
                break;
        }
    }
}
