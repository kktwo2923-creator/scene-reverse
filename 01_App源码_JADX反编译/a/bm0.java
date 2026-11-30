package a;

import android.text.Editable;
import android.view.KeyEvent;
import android.widget.EditText;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.FpsWatchSession;
import com.omarea.vtools.activities.ActivityFpsSession;
import com.omarea.vtools.activities.ActivityThreadsStat;
import java.util.List;

/* loaded from: classes.dex */
public final class bm0 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bm0(KeyEvent.Callback callback, Object obj, Object obj2, int i) {
        super(0);
        this.d = i;
        this.e = callback;
        this.g = obj;
        this.f = obj2;
    }

    public final void a() {
        String obj;
        String obj2;
        int i = this.d;
        String str = "";
        Object obj3 = this.f;
        Object obj4 = this.g;
        KeyEvent.Callback callback = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Editable text = ((EditText) callback).getText();
                if (text != null && (obj = text.toString()) != null) {
                    str = obj;
                }
                ed1 ed1Var = (ed1) obj4;
                if (!xk1.g(str, ed1Var.c)) {
                    ed1Var.c = str;
                    ((vl0) obj3).setValue(str);
                    break;
                }
                break;
            case 1:
                EditText editText = (EditText) callback;
                Editable text2 = editText.getText();
                if (text2 != null && (obj2 = text2.toString()) != null) {
                    str = obj2;
                }
                try {
                    double parseDouble = Double.parseDouble(str);
                    ((ad1) obj4).c = parseDouble;
                    ((vl0) obj3).setValue(Double.valueOf(parseDouble));
                    break;
                } catch (Exception unused) {
                    editText.setText(String.valueOf(((ad1) obj4).c));
                    return;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                int i2 = w80.f674a;
                ActivityFpsSession activityFpsSession = (ActivityFpsSession) callback;
                q30.K0(q30.b(za0.b), null, new k9(activityFpsSession, (FpsWatchSession) obj4, (String) obj3, nv1.K(activityFpsSession, null), null), 3);
                break;
            default:
                int i3 = w80.f674a;
                ActivityThreadsStat activityThreadsStat = (ActivityThreadsStat) callback;
                q30.K0(q30.b(za0.b), null, new kh(activityThreadsStat, (List) obj4, (String) obj3, nv1.K(activityThreadsStat, null), null), 3);
                break;
        }
    }

    @Override // a.lr0
    public final /* bridge */ /* synthetic */ Object b() {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a();
                break;
            case 1:
                a();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                a();
                break;
            default:
                a();
                break;
        }
        return ur1Var;
    }
}
