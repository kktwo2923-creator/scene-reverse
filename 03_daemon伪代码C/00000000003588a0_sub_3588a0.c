// sub_3588a0 at 0x3588a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3588a0()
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
    stack_30 = x30;
    stack_8 = x29;
    x1 = x0 & 1;
    x2 += 0x398;
    x1 = *(void*)(x2 + (x1 << 3));
    if (x1 != 0) {
        x2 = &sub_358910;
        stack_18[0] = x1; stack_18[1] = x0;
        x0 = sp + 16;
        sub_3699f0(x0, x1, x2);
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

