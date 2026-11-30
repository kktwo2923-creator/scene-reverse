package a;

import android.text.Editable;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityApplications;
import com.omarea.vtools.activities.ActivityFiles;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class c5 extends tx0 implements as0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c5(Object obj, int i, Object obj2) {
        super(2);
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ur1 ur1Var = ur1.f627a;
        int i = this.d;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                mj1 mj1Var = (mj1) obj;
                ((Number) obj2).intValue();
                xk1.A(mj1Var, "item");
                ed1 ed1Var = (ed1) obj4;
                String str = mj1Var.c;
                xk1.x(str);
                ed1Var.c = en0.valueOf(str);
                ActivityApplications activityApplications = (ActivityApplications) obj3;
                ex0[] ex0VarArr = ActivityApplications.o;
                Editable text = activityApplications.q().getText();
                xk1.z(text, "apps_search_box.text");
                activityApplications.t(text, (en0) ed1Var.c);
                break;
            case 1:
                final ff1 ff1Var = (ff1) obj;
                View view = (View) obj2;
                xk1.A(ff1Var, "file");
                xk1.A(view, "view");
                if (!am1.e2(ff1Var.b, ".sh", false)) {
                    t81 t81Var = new t81(((ActivityFiles) obj4).getContext(), view, 0);
                    final w51 w51Var = (w51) obj3;
                    t81Var.d = new s81() { // from class: a.n8
                        @Override // a.s81
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            w51 w51Var2 = w51.this;
                            xk1.A(w51Var2, "$fileOpen");
                            ff1 ff1Var2 = ff1Var;
                            xk1.A(ff1Var2, "$file");
                            int itemId = menuItem.getItemId();
                            if (itemId == R.id.mode_edit_text) {
                                w51Var2.a(ff1Var2.c);
                                return true;
                            }
                            if (itemId != R.id.mode_open_with) {
                                return true;
                            }
                            w51Var2.f(ff1Var2.c, "*/*");
                            return true;
                        }
                    };
                    t81Var.a(R.menu.file_unknown_options);
                    t81Var.b();
                    xk1.C(t81Var);
                    break;
                } else {
                    ActivityFiles activityFiles = (ActivityFiles) obj4;
                    t81 t81Var2 = new t81(activityFiles.getContext(), view, 0);
                    t81Var2.d = new o8((w51) obj3, ff1Var, activityFiles, r2);
                    t81Var2.a(R.menu.file_sh_options);
                    t81Var2.b();
                    xk1.C(t81Var2);
                    break;
                }
            default:
                ((Number) obj).intValue();
                ((Boolean) obj2).booleanValue();
                in0 in0Var = (in0) obj4;
                fc0 fc0Var = in0.f0;
                CheckBox X = in0Var.X();
                WeakReference weakReference = (WeakReference) obj3;
                qi qiVar = (qi) weakReference.get();
                X.setChecked(qiVar != null && qiVar.a());
                View V = in0Var.V();
                qi qiVar2 = (qi) weakReference.get();
                V.setVisibility((qiVar2 == null || !qiVar2.d()) ? 8 : 0);
                break;
        }
        return ur1Var;
    }
}
