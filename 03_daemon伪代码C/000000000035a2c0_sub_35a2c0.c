// sub_35a2c0 at 0x35a2c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35a2c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35a390:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
label_35a358:
    x6 = *(void*)(x4 + (x5 << 3));
    stack_60[0] = x6; stack_60[1] = x0;
    x4 = 2;
    sub_358eb0(stack_70, stack_50, 0x13, sp + 0x60, x4, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_80 = x30;
    stack_8 = x29;
    stack_98 = w2;
    x0 = sub_358bc0(x0, x1, 2, 1);
    stack_70 = x0;
    stack_50 = x1;
    w4 = stack_98;
    stack_48 = x4;
    x4 = stack_58;
    x4 &= 1;
    x4 = 0x18;
    __asm("csel x4, x4, xzr, ne");
    stack_40 = x4;
    x4 = 0x130;
    __asm("csel x4, x4, xzr, ne");
    x5 += 0xc20;
    sub_35af10(xzr, xzr, x5 + x4);
    stack_60[0] = xzr; stack_60[1] = xzr;
    x4 += 0x3f0;
    x5 = stack_40;
    x4 += x5;
    x5 = stack_48;
    if (x5 >= 3 /* unsigned */) {
        sub_36bea0();
        goto label_35a390;
    }
    goto label_35a358;
}

