package a;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class q71 extends ae0 {
    public final int e;
    public EditText f;
    public final mw g;

    public q71(zd0 zd0Var, int i) {
        super(zd0Var);
        this.e = R.drawable.design_password_eye;
        this.g = new mw(2, this);
        if (i != 0) {
            this.e = i;
        }
    }

    @Override // a.ae0
    public final void b() {
        q();
    }

    @Override // a.ae0
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // a.ae0
    public final int d() {
        return this.e;
    }

    @Override // a.ae0
    public final View.OnClickListener f() {
        return this.g;
    }

    @Override // a.ae0
    public final boolean k() {
        return true;
    }

    @Override // a.ae0
    public final boolean l() {
        EditText editText = this.f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // a.ae0
    public final void m(EditText editText) {
        this.f = editText;
        q();
    }

    @Override // a.ae0
    public final void r() {
        EditText editText = this.f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // a.ae0
    public final void s() {
        EditText editText = this.f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
