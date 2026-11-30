// sub_313250 at 0x313250, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_313250()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(uint64_t*)0x6e6750;
    if (x2 != 0) {
        x1 = x0 + x1;
        x0 += x2;
        x0 -= 1;
        x2 = xzr - x2;
        x0 = x2 & x0;
        x1 = x2 & x1;
        if (x1 > x0 /* unsigned */) {
            x2 = x0;
            x1 -= x2;
            stack_8[0] = x0; stack_8[1] = x1;
            x0 = 14;
            sub_36cbd0(w0);
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

