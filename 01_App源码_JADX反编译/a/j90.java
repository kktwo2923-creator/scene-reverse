package a;

import android.content.Context;
import android.os.Message;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class j90 extends ShellHandlerBase {
    public static final /* synthetic */ int m = 0;

    /* renamed from: a, reason: collision with root package name */
    public final k90 f273a;
    public final TextView b;
    public final ProgressBar c;
    public final Context d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public boolean i;
    public final StringBuffer j;
    public int k;
    public boolean l;

    public j90(k90 k90Var, TextView textView, ProgressBar progressBar) {
        this.f273a = k90Var;
        this.b = textView;
        this.c = progressBar;
        Context context = textView.getContext();
        this.d = context;
        xk1.x(context);
        this.e = context.getColor(R.color.kr_shell_log_error);
        xk1.x(context);
        this.f = context.getColor(R.color.kr_shell_log_basic);
        xk1.x(context);
        this.g = context.getColor(R.color.kr_shell_log_script);
        xk1.x(context);
        this.h = context.getColor(R.color.kr_shell_log_end);
        this.j = new StringBuffer();
        this.k = -1;
    }

    public final void a() {
        StringBuffer stringBuffer = this.j;
        if (stringBuffer.length() > 0) {
            SpannableString spannableString = new SpannableString(stringBuffer);
            spannableString.setSpan(new ForegroundColorSpan(this.k), 0, stringBuffer.length(), 33);
            this.b.post(new h90(this, spannableString, 1));
            stringBuffer.delete(0, stringBuffer.length());
        }
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase, android.os.Handler
    public final void handleMessage(Message message) {
        xk1.A(message, "msg");
        int i = message.what;
        if (i == -2) {
            onExit(message.obj);
            return;
        }
        if (i == 0) {
            onStart(message.obj);
            return;
        }
        if (i == 2) {
            onReaderMsg(message.obj);
            return;
        }
        if (i == 4) {
            Object obj = message.obj;
            xk1.z(obj, "msg.obj");
            onError(obj);
        } else {
            if (i != 6) {
                return;
            }
            Object obj2 = message.obj;
            xk1.z(obj2, "msg.obj");
            onWrite(obj2);
        }
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onError(Object obj) {
        xk1.A(obj, "msg");
        this.i = true;
        updateLog(obj, this.e);
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onExit(Object obj) {
        this.l = false;
        updateLog(this.d.getString(R.string.kr_shell_completed), this.h);
        a();
        k90 k90Var = this.f273a;
        l90 l90Var = k90Var.f307a;
        l90Var.t0 = false;
        Runnable runnable = l90Var.v0;
        if (runnable == null) {
            xk1.C1("onExit");
            throw null;
        }
        runnable.run();
        l90Var.Y();
        l90Var.Y().setVisibility(8);
        l90Var.X().setVisibility(0);
        ((ProgressBar) l90Var.s0.a(l90.B0[8])).setVisibility(8);
        l90Var.V(true);
        if (this.i || !k90Var.b.getAutoOff()) {
            return;
        }
        l90 l90Var2 = k90Var.f307a;
        l90Var2.getClass();
        try {
            l90Var2.T(false, false);
        } catch (Exception unused) {
        }
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onProgress(int i, int i2) {
        ProgressBar progressBar = this.c;
        if (i == -1) {
            progressBar.setVisibility(0);
            progressBar.setIndeterminate(true);
        } else {
            if (i == i2) {
                progressBar.setVisibility(8);
                return;
            }
            progressBar.setVisibility(0);
            progressBar.setIndeterminate(false);
            progressBar.setMax(i2);
            progressBar.setProgress(i);
        }
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onReader(Object obj) {
        xk1.A(obj, "msg");
        updateLog(obj, this.f);
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onStart(Object obj) {
        this.b.setText("");
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onStart(Runnable runnable) {
        k90 k90Var = this.f273a;
        l90 l90Var = k90Var.f307a;
        l90Var.t0 = true;
        if (!k90Var.b.getInterruptable() || runnable == null) {
            l90Var.X().setVisibility(8);
        } else {
            l90Var.X().setVisibility(0);
        }
        k90Var.c.c = runnable;
        this.l = true;
        j40 j40Var = za0.f763a;
        c00 c00Var = a11.f10a;
        i90 i90Var = new i90(this, null);
        int i = 2 & 1;
        c00 c00Var2 = sd0.c;
        if (i != 0) {
            c00Var = c00Var2;
        }
        int i2 = (2 & 2) != 0 ? 1 : 0;
        c00 O = q30.O(c00Var2, c00Var, true);
        j40 j40Var2 = za0.f763a;
        if (O != j40Var2 && O.g(mz.c) == null) {
            O = O.c(j40Var2);
        }
        f zx0Var = i2 == 2 ? new zx0(O, i90Var) : new sl1(O, true);
        zx0Var.S(i2, zx0Var, i90Var);
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onWrite(Object obj) {
        xk1.A(obj, "msg");
        updateLog(obj, this.g);
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void updateLog(SpannableString spannableString) {
        if (spannableString != null) {
            this.b.post(new h90(this, spannableString, 0));
        }
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void updateLog(Object obj, int i) {
        if (obj != null) {
            if (this.k != i) {
                a();
                this.k = i;
            }
            this.j.append(obj.toString());
        }
    }
}
