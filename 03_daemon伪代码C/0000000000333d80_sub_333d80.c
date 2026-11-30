// sub_333d80 at 0x333d80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_333d80()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    stack_17 = wzr;
    x1 = *(void*)(x0 + 0x30);
    if (x1 != 0) {
        x1 = &sub_333e00;
        stack_18[0] = x1; stack_18[1] = x28;
        x1 = sp + 0x17;
        stack_28[0] = x0; stack_28[1] = x1;
        x0 = sp + 0x18;
        sub_3699f0(x0);
        w0 = stack_17;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_17 = wzr;
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

