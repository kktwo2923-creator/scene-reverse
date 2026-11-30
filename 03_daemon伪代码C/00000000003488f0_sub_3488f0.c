// sub_3488f0 at 0x3488f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3488f0()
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
    stack_30 = x30;
    stack_8 = x29;
    x0 = *(void*)(x26 + 8);
    stack_10 = x0;
    x27 = *(void*)(x0);
    sub_30b8d0();
    x0 = stack_10;
    w1 = *(void*)(x0 + 16);
    if (w1 == 0) {
        x1 = *(void*)(x28 + 0x30);
        stack_18 = x1;
        x2 = *(void*)(x0 + 8);
        *(void*)(x1 + 0x168) = x2;
        x2 = x1 + 0x158;
        sub_30bda0(x0, x1, x2);
        sub_30b410(stack_20);
        x1 = stack_18;
        *(void*)(x1 + 0x158) = xzr;
    } else {
        x1 -= 1;
        sub_30bda0(x0, w1);
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

