package a;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.vtools.R;
import java.nio.channels.SocketChannel;

/* loaded from: classes.dex */
public final class v50 implements j30 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f633a;
    public final u80 b;
    public final a5 c;
    public final TextView d;
    public final StringBuilder e;
    public int f;

    public v50(Activity activity, View view, u80 u80Var, a5 a5Var) {
        xk1.A(activity, "context");
        xk1.A(a5Var, "handler");
        this.f633a = activity;
        this.b = u80Var;
        this.c = a5Var;
        View findViewById = view.findViewById(R.id.dialog_text);
        xk1.z(findViewById, "dialog.findViewById(R.id.dialog_text)");
        TextView textView = (TextView) findViewById;
        this.d = textView;
        this.e = new StringBuilder();
        this.f = -1;
        textView.setText("正在获取权限");
    }

    @Override // a.j30
    public final void a(SocketChannel socketChannel) {
    }

    @Override // a.j30
    public final void b(String str, String str2) {
        xk1.A(str, "type");
        xk1.A(str2, "message");
        if (!am1.d2(str2, "[operation completed]")) {
            g(str2);
            return;
        }
        fq fqVar = Scene.e;
        Scene.g.postDelayed(new u50(this, 0), 1200L);
        this.c.a();
    }

    @Override // a.j30
    public final void c(SocketChannel socketChannel, a20 a20Var) {
        String string = this.f633a.getString(R.string.apps_op_ongoing);
        xk1.z(string, "context.getString(R.string.apps_op_ongoing)");
        g(string);
    }

    @Override // a.j30
    public final void d(SocketChannel socketChannel) {
        xk1.A(socketChannel, "socketChannel");
        int i = this.f;
        Context context = this.f633a;
        if (i == 0) {
            String string = context.getString(R.string.apps_op_completed);
            xk1.z(string, "context.getString(R.string.apps_op_completed)");
            g(string);
        } else {
            g(context.getString(R.string.apps_op_fail) + this.f);
        }
        fq fqVar = Scene.e;
        Scene.g.postDelayed(new u50(this, 1), 2000L);
    }

    @Override // a.j30
    public final void e(String str, String str2) {
        xk1.A(str, "type");
        xk1.A(str2, "error");
        StringBuilder sb = this.e;
        sb.append(str2);
        sb.append("\n");
    }

    @Override // a.j30
    public final void f(int i) {
        this.f = i;
    }

    public final void g(String str) {
        this.d.post(new zb(str, 9, this));
    }
}
