// sub_332450 at 0x332450, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332450()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x0 = *(void*)(x26 + 8)[0]; x1 = *(void*)(x26 + 8)[1];
    x2 = *(void*)(x1);
    x3 = 0x50f00;
    stack_10[0] = x0; stack_10[1] = x1;
    x0 = &sub_369940;
    stack_20[0] = x2; stack_20[1] = x0;
    sub_36cc20(x0, x1, x2, w3);
    x0 = stack_30;
    if (((w0 >> 31) & 1) != 0) {
        x0 = xzr - x0;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

