// sub_359b80 at 0x359b80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_359b80()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_359c5c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
label_359bbc:
    stack_50 = x1;
    stack_70 = x0;
    x5 += 0x340;
    x4 = x5 + (x4 << 4);
    x2 = *(void*)(x4)[0]; x3 = *(void*)(x4)[1];
    x1 = stack_58;
    x4 = x1 & 1;
    x4 = 0x140;
    __asm("csel x4, x4, xzr, ne");
    x5 = 0x130;
    __asm("csel x5, x5, xzr, ne");
    stack_48 = x5;
    x5 += 0xe80;
    x0 = sub_35c2a0(x5 + x4);
    stack_40 = x0;
    x4 += 0xc20;
    x5 = stack_48;
    x0 = sub_35af10(2, xzr, x4 + x5);
    x4 = stack_40;
    stack_60[0] = x4; stack_60[1] = x0;
    x4 = 2;
    sub_358eb0(stack_70, stack_50, 0x1a, sp + 0x60, x4, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_80 = x30;
    stack_8 = x29;
    stack_98 = w2;
    sub_358bc0(x0, x1, 2, 1);
    w4 = stack_98;
    if (x4 >= 0x11 /* unsigned */) {
        sub_36bea0();
        goto label_359c5c;
    }
    goto label_359bbc;
}

