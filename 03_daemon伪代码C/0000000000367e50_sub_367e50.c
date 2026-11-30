// sub_367e50 at 0x367e50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_367e50()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    w5 = *(void*)(x0 + 0x2b);
    if (w5 > 3 /* unsigned */) {
        x5 = x0 + 0x2b;
        x6 = *(void*)(x1 + 0x140);
        w7 = *(void*)(x0 + 0x1c);
        __asm("ubfiz x7, x7, #0x2, #0x20");
        x7 += 13;
        w5 = *(void*)(x5 + x7);
        x7 = x5;
        x6 += x7;
        wzr = w5 + 1;
        __asm("cset x5, eq");
        x5 -= 1;
        x5 = x6 & x5;
    } else {
        x5 = xzr;
    }
    if (x5 == 0) {
        x3 = x2;
        x4 = -1;
        x2 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_68 = x2;
        stack_38[0] = x1; stack_38[1] = x5;
        x0 = sub_352ab0(x0, x1, 2, x2, xzr);
        x5 = stack_30[0]; x1 = stack_30[1];
        x2 = stack_40;
        x3 = stack_68;
        x4 = x0;
        x0 = x5;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

