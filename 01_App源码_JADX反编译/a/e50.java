package a;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.services.CompileService;

/* loaded from: classes.dex */
public final class e50 extends nl {
    public static final /* synthetic */ int g = 0;
    public final p5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e50(p5 p5Var, int i) {
        super(p5Var, null);
        if (i != 1) {
            this.f = p5Var;
        } else {
            super(p5Var, null);
            this.f = p5Var;
        }
    }

    public final void d() {
        final int i = 0;
        if (CompileService.i) {
            p5 p5Var = this.f;
            Toast.makeText(p5Var, p5Var.getString(R.string.dex2oat_compiling), 0).show();
            return;
        }
        View inflate = this.f.getLayoutInflater().inflate(R.layout.dialog_addin_compile, (ViewGroup) null);
        int i2 = w80.f674a;
        p5 p5Var2 = this.f;
        xk1.z(inflate, "view");
        final int i3 = 1;
        final u80 m = nv1.m(p5Var2, inflate, true);
        inflate.findViewById(R.id.mode_speed_profile).setOnClickListener(new View.OnClickListener() { // from class: a.d50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i;
                e50 e50Var = this;
                u80 u80Var = m;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string = e50Var.f.getString(R.string.scene_speed_profile_compile);
                        xk1.z(string, "context.getString(R.stri…ne_speed_profile_compile)");
                        e50Var.e(string);
                        break;
                    case 1:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string2 = e50Var.f.getString(R.string.scene_speed_compile);
                        xk1.z(string2, "context.getString(R.string.scene_speed_compile)");
                        e50Var.e(string2);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string3 = e50Var.f.getString(R.string.scene_everything_compile);
                        xk1.z(string3, "context.getString(R.stri…scene_everything_compile)");
                        e50Var.e(string3);
                        break;
                    case 3:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string4 = e50Var.f.getString(R.string.scene_reset_compile);
                        xk1.z(string4, "context.getString(R.string.scene_reset_compile)");
                        e50Var.e(string4);
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        p5 p5Var3 = e50Var.f;
                        Toast.makeText(p5Var3, p5Var3.getString(R.string.dex2oat_faq_cn), 1).show();
                        e50Var.f.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(e50Var.f.getString(R.string.addin_dex2oat_helplink))));
                        break;
                }
            }
        });
        inflate.findViewById(R.id.mode_speed).setOnClickListener(new View.OnClickListener() { // from class: a.d50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                e50 e50Var = this;
                u80 u80Var = m;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string = e50Var.f.getString(R.string.scene_speed_profile_compile);
                        xk1.z(string, "context.getString(R.stri…ne_speed_profile_compile)");
                        e50Var.e(string);
                        break;
                    case 1:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string2 = e50Var.f.getString(R.string.scene_speed_compile);
                        xk1.z(string2, "context.getString(R.string.scene_speed_compile)");
                        e50Var.e(string2);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string3 = e50Var.f.getString(R.string.scene_everything_compile);
                        xk1.z(string3, "context.getString(R.stri…scene_everything_compile)");
                        e50Var.e(string3);
                        break;
                    case 3:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string4 = e50Var.f.getString(R.string.scene_reset_compile);
                        xk1.z(string4, "context.getString(R.string.scene_reset_compile)");
                        e50Var.e(string4);
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        p5 p5Var3 = e50Var.f;
                        Toast.makeText(p5Var3, p5Var3.getString(R.string.dex2oat_faq_cn), 1).show();
                        e50Var.f.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(e50Var.f.getString(R.string.addin_dex2oat_helplink))));
                        break;
                }
            }
        });
        final int i4 = 2;
        inflate.findViewById(R.id.mode_everything).setOnClickListener(new View.OnClickListener() { // from class: a.d50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i4;
                e50 e50Var = this;
                u80 u80Var = m;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string = e50Var.f.getString(R.string.scene_speed_profile_compile);
                        xk1.z(string, "context.getString(R.stri…ne_speed_profile_compile)");
                        e50Var.e(string);
                        break;
                    case 1:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string2 = e50Var.f.getString(R.string.scene_speed_compile);
                        xk1.z(string2, "context.getString(R.string.scene_speed_compile)");
                        e50Var.e(string2);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string3 = e50Var.f.getString(R.string.scene_everything_compile);
                        xk1.z(string3, "context.getString(R.stri…scene_everything_compile)");
                        e50Var.e(string3);
                        break;
                    case 3:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string4 = e50Var.f.getString(R.string.scene_reset_compile);
                        xk1.z(string4, "context.getString(R.string.scene_reset_compile)");
                        e50Var.e(string4);
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        p5 p5Var3 = e50Var.f;
                        Toast.makeText(p5Var3, p5Var3.getString(R.string.dex2oat_faq_cn), 1).show();
                        e50Var.f.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(e50Var.f.getString(R.string.addin_dex2oat_helplink))));
                        break;
                }
            }
        });
        final int i5 = 3;
        inflate.findViewById(R.id.mode_reset).setOnClickListener(new View.OnClickListener() { // from class: a.d50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i5;
                e50 e50Var = this;
                u80 u80Var = m;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string = e50Var.f.getString(R.string.scene_speed_profile_compile);
                        xk1.z(string, "context.getString(R.stri…ne_speed_profile_compile)");
                        e50Var.e(string);
                        break;
                    case 1:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string2 = e50Var.f.getString(R.string.scene_speed_compile);
                        xk1.z(string2, "context.getString(R.string.scene_speed_compile)");
                        e50Var.e(string2);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string3 = e50Var.f.getString(R.string.scene_everything_compile);
                        xk1.z(string3, "context.getString(R.stri…scene_everything_compile)");
                        e50Var.e(string3);
                        break;
                    case 3:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string4 = e50Var.f.getString(R.string.scene_reset_compile);
                        xk1.z(string4, "context.getString(R.string.scene_reset_compile)");
                        e50Var.e(string4);
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        p5 p5Var3 = e50Var.f;
                        Toast.makeText(p5Var3, p5Var3.getString(R.string.dex2oat_faq_cn), 1).show();
                        e50Var.f.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(e50Var.f.getString(R.string.addin_dex2oat_helplink))));
                        break;
                }
            }
        });
        View findViewById = inflate.findViewById(R.id.mode_compact);
        if (Build.VERSION.SDK_INT > 28) {
            findViewById.setOnClickListener(new vh(m, this, findViewById, 16));
        } else {
            findViewById.setVisibility(8);
        }
        final int i6 = 4;
        inflate.findViewById(R.id.faq).setOnClickListener(new View.OnClickListener() { // from class: a.d50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i6;
                e50 e50Var = this;
                u80 u80Var = m;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string = e50Var.f.getString(R.string.scene_speed_profile_compile);
                        xk1.z(string, "context.getString(R.stri…ne_speed_profile_compile)");
                        e50Var.e(string);
                        break;
                    case 1:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string2 = e50Var.f.getString(R.string.scene_speed_compile);
                        xk1.z(string2, "context.getString(R.string.scene_speed_compile)");
                        e50Var.e(string2);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string3 = e50Var.f.getString(R.string.scene_everything_compile);
                        xk1.z(string3, "context.getString(R.stri…scene_everything_compile)");
                        e50Var.e(string3);
                        break;
                    case 3:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        String string4 = e50Var.f.getString(R.string.scene_reset_compile);
                        xk1.z(string4, "context.getString(R.string.scene_reset_compile)");
                        e50Var.e(string4);
                        break;
                    default:
                        xk1.A(u80Var, "$dialog");
                        xk1.A(e50Var, "this$0");
                        u80Var.a();
                        p5 p5Var3 = e50Var.f;
                        Toast.makeText(p5Var3, p5Var3.getString(R.string.dex2oat_faq_cn), 1).show();
                        e50Var.f.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(e50Var.f.getString(R.string.addin_dex2oat_helplink))));
                        break;
                }
            }
        });
    }

    public final void e(String str) {
        if (CompileService.i) {
            p5 p5Var = this.f;
            Toast.makeText(p5Var, p5Var.getString(R.string.dex2oat_compiling), 0).show();
            return;
        }
        try {
            Intent intent = new Intent(this.f, (Class<?>) CompileService.class);
            intent.setAction(str);
            this.f.startService(intent);
            p5 p5Var2 = this.f;
            Toast.makeText(p5Var2, p5Var2.getString(R.string.dex2oat_start_ok), 0).show();
        } catch (Exception unused) {
            p5 p5Var3 = this.f;
            Toast.makeText(p5Var3, p5Var3.getString(R.string.dex2oat_start_fail), 0).show();
        }
    }
}
