package a;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class h10 extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f203a = 0;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h10(i10 i10Var) {
        super(new Handler());
        this.b = i10Var;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        switch (this.f203a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Cursor cursor;
        switch (this.f203a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                i10 i10Var = (i10) this.b;
                if (i10Var.d && (cursor = i10Var.e) != null && !cursor.isClosed()) {
                    i10Var.c = i10Var.e.requery();
                    break;
                }
                break;
            default:
                super.onChange(z);
                break;
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        switch (this.f203a) {
            case 1:
                ((el0) this.b).c();
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }
}
