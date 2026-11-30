package a;

import android.content.ClipData;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public final class hv0 extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l6 f224a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hv0(InputConnection inputConnection, l6 l6Var) {
        super(inputConnection, false);
        this.f224a = l6Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        Bundle bundle2;
        ux0 ux0Var = inputContentInfo == null ? null : new ux0(18, new ux0(inputContentInfo));
        View view = (View) this.f224a.c;
        if ((i & 1) != 0) {
            try {
                ux0Var.b();
                InputContentInfo inputContentInfo2 = (InputContentInfo) ((iv0) ux0Var.d).s();
                bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle2.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo2);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
            }
        } else {
            bundle2 = bundle;
        }
        ClipData clipData = new ClipData(ux0Var.p(), new ClipData.Item(ux0Var.t()));
        wy vyVar = Build.VERSION.SDK_INT >= 31 ? new vy(clipData, 2) : new xy(clipData, 2);
        vyVar.d(ux0Var.e());
        vyVar.b(bundle2);
        if (qt1.k(view, vyVar.a()) == null) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        return super.performPrivateCommand(str, bundle);
    }
}
